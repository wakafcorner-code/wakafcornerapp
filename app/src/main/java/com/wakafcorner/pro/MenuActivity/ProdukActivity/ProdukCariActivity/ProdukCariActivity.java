package com.wakafcorner.pro.MenuActivity.ProdukActivity.ProdukCariActivity;

import static com.wakafcorner.pro.Utility.Hash.decrypt;
import static com.wakafcorner.pro.Utility.Hash.encrypt;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.AuthFailureError;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.wakafcorner.pro.MenuActivity.ProdukActivity.ProdukListAdapter;
import com.wakafcorner.pro.MenuActivity.ProdukActivity.ProdukListModel;
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.Utility.Bearer;
import com.wakafcorner.pro.Utility.Key;
import com.wakafcorner.pro.Utility.Server;
import com.wakafcorner.pro.Utility.Session;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

public class ProdukCariActivity extends BottomSheetDialogFragment {

    //SESSION MANAGER
    Session session;

    //STRING
    String str_mst_user_kode;
    String str_mst_user_token;

    //REQUEST
    RequestQueue requestQueue;

    //VARIABLE
    CardView btn_kembali;
    EditText txt_cari;
    LinearLayout linear_loading;
    LinearLayout linear_kosong;

    //PRODUK
    private List<ProdukListModel> produkListModels;
    private ProdukListAdapter produkListAdapter;
    LinearLayout linear_produk;
    RecyclerView recyclerview_produk;

    //TIMER
    Timer timer;

    public ProdukCariActivity() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }


    @SuppressLint("MissingPermission")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.activity_produk_cari, container, false);

        try {
            //NEW TOOLBAR
            WindowCompat.setDecorFitsSystemWindows(requireActivity().getWindow(), false);

            EdgeToEdge.enable(requireActivity());

            ViewCompat.setOnApplyWindowInsetsListener(view.findViewById(R.id.bottom_sheet), (v, insets) -> {
                Insets sysBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(
                        sysBars.left,
                        sysBars.top,
                        sysBars.right,
                        sysBars.bottom
                );
                return insets;
            });

            WindowInsetsControllerCompat insetsController =
                    new WindowInsetsControllerCompat(requireActivity().getWindow(), requireActivity().getWindow().getDecorView());
            insetsController.setAppearanceLightStatusBars(false);

            //NAVBAR NEW
            ViewCompat.setOnApplyWindowInsetsListener(view.findViewById(R.id.bottom_sheet), (v, insets) -> {
                Insets sysBars = insets.getInsets(WindowInsetsCompat.Type.navigationBars());
                v.setPadding(
                        sysBars.left,
                        sysBars.top,
                        sysBars.right,
                        sysBars.bottom
                );
                return insets;
            });
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }


        //SESSION CHECK LOGIN
        try {
            //CEK LOGIN
            session = new Session(getActivity());
            session.checkLogin();

            //AMBIL SESSION
            HashMap<String, String> user = session.getUserDetail();
            str_mst_user_kode = decrypt(user.get(session.MST_USER_KODE), Key.key);
            str_mst_user_token = decrypt(user.get(session.MST_USER_TOKEN), Key.key);
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }

        //VARIABLE
        btn_kembali = view.findViewById(R.id.btn_kembali);
        txt_cari = view.findViewById(R.id.txt_cari);
        linear_loading = view.findViewById(R.id.linear_loading);
        linear_kosong = view.findViewById(R.id.linear_kosong);

        btn_kembali.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });

        //PRODUK
        linear_produk = view.findViewById(R.id.linear_produk);
        recyclerview_produk = view.findViewById(R.id.recyclerview_produk);
        produkListModels = new ArrayList<>();
        recyclerview_produk.setNestedScrollingEnabled(false);

        linear_kosong.setVisibility(View.GONE);
        linear_produk.setVisibility(View.GONE);
        linear_loading.setVisibility(View.GONE);

        //CARI
        txt_cari.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                try {
                    if (timer != null) {
                        timer.cancel();
                    }

                    linear_kosong.setVisibility(View.VISIBLE);
                    linear_produk.setVisibility(View.GONE);
                    linear_loading.setVisibility(View.GONE);
                } catch (Exception e) {
                    e.printStackTrace();
                    FirebaseCrashlytics.getInstance().recordException(e);
                }


            }

            @Override
            public void afterTextChanged(Editable s) {
                try {
                    if (s.length() > 1) {
                        timer = new Timer();
                        timer.schedule(new TimerTask() {
                            @Override
                            public void run() {
                                getActivity().runOnUiThread(new Runnable() {
                                    @Override
                                    public void run() {
                                        aksi_produk();
                                    }
                                });

                            }
                        }, 600);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    FirebaseCrashlytics.getInstance().recordException(e);
                }
            }
        });

        //ON PRESS
        txt_cari.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                try {
                    switch (actionId) {
                        case EditorInfo.IME_ACTION_DONE:
                            if (txt_cari.getText().toString().trim().length() > 1) {
                                aksi_produk();
                            }
                            break;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    FirebaseCrashlytics.getInstance().recordException(e);
                }
                return false;
            }
        });

        return view;
    }

    //AKSI
    private void aksi_produk() {
        //GENERATE TOKEN BAREAR
        final String str_token_bearer = Bearer.generateToken();

        //CARI
        final String v_mst_produk_nama = encrypt(txt_cari.getText().toString(), Key.key);

        //PRODUK
        linear_kosong.setVisibility(View.GONE);
        linear_loading.setVisibility(View.VISIBLE);
        linear_produk.setVisibility(View.GONE);

        StringRequest stringRequest = new StringRequest(Request.Method.POST, Server.api_produk_activity_cari,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        JSONObject jsonObjectResponse = null;
                        JSONObject jsonObjectData = null;
                        try {

                            jsonObjectResponse = new JSONObject(response);
                            String status = jsonObjectResponse.getString("status");
                            String pesan = jsonObjectResponse.getString("pesan");
                            String data = jsonObjectResponse.getString("data");

                    if (status.equals("001")) {
                        jsonObjectData = new JSONObject(data);
                        String token = decrypt(jsonObjectData.getString("token"), Key.keytoken);
                        String value = decrypt(jsonObjectData.getString("value"), token);
                        jsonObjectData = new JSONObject(value);

                        int sizet = produkListModels.size();
                        if (sizet > 0) {
                            produkListModels.clear();
                        }

                        JSONArray jsonArray = jsonObjectData.getJSONArray("produk");
                        for (int i = 0; i < jsonArray.length(); i++) {
                            JSONObject object = jsonArray.getJSONObject(i);
                            String mmst_produk_kode = decrypt(object.getString("mst_produk_kode").trim(), Key.key);
                            String mmst_produk_kategori_kode = decrypt(object.getString("mst_produk_kategori_kode").trim(), Key.key);
                            String mmst_produk_nama = decrypt(object.getString("mst_produk_nama").trim(), Key.key);
                            String mmst_produk_satuan = decrypt(object.getString("mst_produk_satuan").trim(), Key.key);
                            String mmst_produk_harga = decrypt(object.getString("mst_produk_harga").trim(), Key.key);
                            String mmst_produk_diskon = decrypt(object.getString("mst_produk_diskon").trim(), Key.key);
                            String mmst_produk_deskripsi = decrypt(object.getString("mst_produk_deskripsi").trim(), Key.key);
                            String mmst_produk_foto = decrypt(object.getString("mst_produk_foto").trim(), Key.key);
                            String mmst_produk_nama_penjual = decrypt(object.getString("mst_produk_nama_penjual").trim(), Key.key);
                            String mmst_produk_nohp_penjual = decrypt(object.getString("mst_produk_nohp_penjual").trim(), Key.key);
                            String mmst_produk_rekomendasi = decrypt(object.getString("mst_produk_rekomendasi").trim(), Key.key);
                            String mmst_produk_status = decrypt(object.getString("mst_produk_status").trim(), Key.key);

                            ProdukListModel produkListModel = new ProdukListModel();
                            produkListModel.setMst_produk_kode(mmst_produk_kode);
                            produkListModel.setMst_produk_kategori_kode(mmst_produk_kategori_kode);
                            produkListModel.setMst_produk_nama(mmst_produk_nama);
                            produkListModel.setMst_produk_satuan(mmst_produk_satuan);
                            produkListModel.setMst_produk_harga(mmst_produk_harga);
                            produkListModel.setMst_produk_diskon(mmst_produk_diskon);
                            produkListModel.setMst_produk_deskripsi(mmst_produk_deskripsi);
                            produkListModel.setMst_produk_foto(mmst_produk_foto);
                            produkListModel.setMst_produk_nama_penjual(mmst_produk_nama_penjual);
                            produkListModel.setMst_produk_nohp_penjual(mmst_produk_nohp_penjual);
                            produkListModel.setMst_produk_rekomendasi(mmst_produk_rekomendasi);
                            produkListModel.setMst_produk_status(mmst_produk_status);

                            produkListModels.add(produkListModel);

                            produkListAdapter = new ProdukListAdapter(produkListModels, getActivity());
                            produkListAdapter.notifyDataSetChanged();

                            recyclerview_produk.setLayoutManager(new GridLayoutManager(
                                    getActivity(), 2,
                                    GridLayoutManager.VERTICAL,
                                    false)
                            );
                            recyclerview_produk.setItemAnimator(new DefaultItemAnimator());
                            recyclerview_produk.setAdapter(produkListAdapter);

                        }

                        linear_kosong.setVisibility(View.GONE);
                        linear_loading.setVisibility(View.GONE);
                        linear_produk.setVisibility(View.VISIBLE);
                    }

                    if (status.equals("002")) {
                        linear_kosong.setVisibility(View.VISIBLE);
                        linear_loading.setVisibility(View.GONE);
                        linear_produk.setVisibility(View.GONE);
                    }


                } catch (JSONException e) {
                    e.printStackTrace();
                    FirebaseCrashlytics.getInstance().recordException(e);
                    linear_kosong.setVisibility(View.VISIBLE);
                    linear_loading.setVisibility(View.GONE);
                    linear_produk.setVisibility(View.GONE);
                }
            }

        },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        error.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(error);
                        linear_kosong.setVisibility(View.VISIBLE);
                        linear_loading.setVisibility(View.GONE);
                        linear_produk.setVisibility(View.GONE);
                    }
                }) {
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                Map<String, String> headers = new HashMap<String, String>();
                headers.put("Authorization", "Bearer " + str_token_bearer);
                headers.put("api-key", str_mst_user_token);
                return headers;
            }

            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("mst_produk_nama", v_mst_produk_nama);
                return params;
            }
        };

        stringRequest.setRetryPolicy(new DefaultRetryPolicy(500000, DefaultRetryPolicy.DEFAULT_MAX_RETRIES, DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));

        if (requestQueue == null) {
            requestQueue = Volley.newRequestQueue(getActivity());
        }
        requestQueue.add(stringRequest);
    }


    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialog = super.onCreateDialog(savedInstanceState);
        dialog.setOnShowListener(new DialogInterface.OnShowListener() {
            @Override
            public void onShow(DialogInterface dialogInterface) {
                BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogInterface;
                setupFullHeight(bottomSheetDialog);
            }
        });
        return dialog;
    }

    private void setupFullHeight(BottomSheetDialog bottomSheetDialog) {
        FrameLayout bottomSheet = (FrameLayout) bottomSheetDialog.findViewById(R.id.design_bottom_sheet);
        BottomSheetBehavior behavior = BottomSheetBehavior.from(bottomSheet);
        ViewGroup.LayoutParams layoutParams = bottomSheet.getLayoutParams();

        int windowHeight = getWindowHeight();
        if (layoutParams != null) {
            layoutParams.height = windowHeight;
        }
        bottomSheet.setLayoutParams(layoutParams);
        behavior.setState(BottomSheetBehavior.STATE_EXPANDED);
    }

    private int getWindowHeight() {
        // Calculate window height for fullscreen use
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((Activity) getContext()).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }


    //BOTTOM DIALOG
    BottomSheetDialog bottomSheetDialog;
    BottomSheetBehavior bottomSheetBehavior;
    View bottomSheetView;

    BottomSheetBehavior.BottomSheetCallback bottomSheetCallback =
            new BottomSheetBehavior.BottomSheetCallback() {
                @Override
                public void onStateChanged(@NonNull View bottomSheet, int newState) {
                    switch (newState) {
                        case BottomSheetBehavior.STATE_COLLAPSED:

                            break;
                        case BottomSheetBehavior.STATE_DRAGGING:

                            break;
                        case BottomSheetBehavior.STATE_EXPANDED:

                            break;
                        case BottomSheetBehavior.STATE_HIDDEN:
                            bottomSheetDialog.dismiss();
                            break;
                        case BottomSheetBehavior.STATE_SETTLING:

                            break;
                        default:

                    }
                }

                @Override
                public void onSlide(@NonNull View bottomSheet, float slideOffset) {

                }
            };

}
