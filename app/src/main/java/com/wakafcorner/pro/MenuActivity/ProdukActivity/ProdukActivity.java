package com.wakafcorner.pro.MenuActivity.ProdukActivity;

import static com.wakafcorner.pro.Utility.Hash.decrypt;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.android.volley.AuthFailureError;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.HttpHeaderParser;
import com.android.volley.toolbox.Volley;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.wakafcorner.pro.MenuActivity.ProdukActivity.ProdukCariActivity.ProdukCariActivity;
import com.wakafcorner.pro.MenuActivity.ProdukActivity.ProdukKategoriSection.ProdukKategoriListAdapter;
import com.wakafcorner.pro.MenuActivity.ProdukActivity.ProdukKategoriSection.ProdukKategoriListModel;
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.Utility.Bearer;
import com.wakafcorner.pro.Utility.Cache;
import com.wakafcorner.pro.Utility.Key;
import com.wakafcorner.pro.Utility.Server;
import com.wakafcorner.pro.Utility.Session;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class ProdukActivity extends Fragment {

    public ProdukActivity() {
        // require a empty public constructor
    }

    //SESSION MANAGER
    Session session;

    //STRING
    String str_mst_user_kode;
    String str_mst_user_token;

    //REQUEST
    RequestQueue requestQueue;

    //VARIABLE
    LinearLayout linear_background;
    LinearLayout linear_toolbar;
    LinearLayout linear_cari;
    LinearLayout linear_tambah;

    //VARIABLE
    SwipeRefreshLayout swipe_produk;
    LinearLayout linear_loading;
    LinearLayout linear_kosong;

    //KATEGORI
    private List<ProdukKategoriListModel> produkKategoriListModels;
    private ProdukKategoriListAdapter produkKategoriListAdapter;
    LinearLayout linear_kategori;
    RecyclerView recyclerview_kategori;

    //REKOMENDASI
    private List<ProdukListModel> produkListModels;
    private ProdukListAdapter produkListAdapter;
    LinearLayout linear_produk;
    RecyclerView recyclerview_produk;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.activity_produk, container, false);

        try {
            try {
                //NEW TOOLBAR
                WindowCompat.setDecorFitsSystemWindows(requireActivity().getWindow(), false);

                EdgeToEdge.enable(requireActivity());

                ViewCompat.setOnApplyWindowInsetsListener(view.findViewById(R.id.linear_background), (v, insets) -> {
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

                //NEW NAVBAR
                ViewCompat.setOnApplyWindowInsetsListener(view.findViewById(R.id.activity_root), (v, insets) -> {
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
            linear_background = view.findViewById(R.id.linear_background);
            linear_toolbar = view.findViewById(R.id.linear_toolbar);
            linear_cari = view.findViewById(R.id.linear_cari);
            linear_tambah = view.findViewById(R.id.linear_tambah);

            //VARIABLE
            swipe_produk = view.findViewById(R.id.swipe_produk);
            linear_loading = view.findViewById(R.id.linear_loading);
            linear_kosong = view.findViewById(R.id.linear_kosong);

            //STATUSBAR
            try {
                if (Build.VERSION.SDK_INT >= 21) {
                    @SuppressLint("InternalInsetResource")
                    int resourceId = getResources().getIdentifier("status_bar_height", "dimen", "android");
                    if (resourceId > 0) {
                        int result = getResources().getDimensionPixelSize(resourceId);

                        //ATUR MARGIN STATUS BAR
                        FrameLayout.LayoutParams statusparams = new FrameLayout.LayoutParams(
                                LinearLayout.LayoutParams.MATCH_PARENT,
                                LinearLayout.LayoutParams.MATCH_PARENT
                        );
                        statusparams.setMargins(0, result, 0, 0);
                        linear_toolbar.setLayoutParams(statusparams);

                        //ATUR MARGIN BACKGROUND
                        int height = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 130, getResources().getDisplayMetrics());
                        FrameLayout.LayoutParams backgroundparams = new FrameLayout.LayoutParams(
                                LinearLayout.LayoutParams.MATCH_PARENT,
                                result + height
                        );
                        linear_background.setLayoutParams(backgroundparams);
                    }
                }

            } catch (Exception e) {
                e.printStackTrace();
                FirebaseCrashlytics.getInstance().recordException(e);
            }

            linear_cari.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        ProdukCariActivity bottomSheetFragment = new ProdukCariActivity();
                        bottomSheetFragment.show(getActivity().getSupportFragmentManager(), bottomSheetFragment.getTag());
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }
            });


            //KATEGORI
            linear_kategori = view.findViewById(R.id.linear_kategori);
            recyclerview_kategori = view.findViewById(R.id.recyclerview_kategori);
            produkKategoriListModels = new ArrayList<>();
            recyclerview_kategori.setNestedScrollingEnabled(false);


            //PRODUK
            linear_produk = view.findViewById(R.id.linear_produk);
            recyclerview_produk = view.findViewById(R.id.recyclerview_produk);
            produkListModels = new ArrayList<>();
            recyclerview_produk.setNestedScrollingEnabled(false);

            //SWIPE
            swipe_produk.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
                @Override
                public void onRefresh() {
                    try {
                        aksi_kategori();
                        aksi_produk();
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }
            });

            linear_tambah.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                       dialog_tambahproduk();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });

        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }

        try {
            aksi_kategori();
            aksi_produk();
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }
        return view;
    }

    //AKSI
    private void aksi_kategori() {
        //GENERATE TOKEN BAREAR
        final String str_token_bearer = Bearer.generateToken();

        //SWIPE
        swipe_produk.setRefreshing(false);

        //KATEGORI
        linear_kosong.setVisibility(View.GONE);
        linear_loading.setVisibility(View.VISIBLE);
        linear_kategori.setVisibility(View.GONE);

        Cache stringRequest = new Cache(Request.Method.POST, Server.api_produk_activity_kategori, new Response.Listener<NetworkResponse>() {
            @Override
            public void onResponse(NetworkResponse response) {
                JSONObject jsonObjectResponse = null;
                JSONObject jsonObjectData = null;
                try {
                    final String jsonString = new String(response.data, HttpHeaderParser.parseCharset(response.headers));

                    jsonObjectResponse = new JSONObject(jsonString);
                    String status = jsonObjectResponse.getString("status");
                    String pesan = jsonObjectResponse.getString("pesan");
                    String data = jsonObjectResponse.getString("data");

                    if (status.equals("001")) {
                        jsonObjectData = new JSONObject(data);
                        String token = decrypt(jsonObjectData.getString("token"), Key.keytoken);
                        String value = decrypt(jsonObjectData.getString("value"), token);
                        jsonObjectData = new JSONObject(value);

                        int sizet = produkKategoriListModels.size();
                        if (sizet > 0) {
                            produkKategoriListModels.clear();
                        }

                        JSONArray jsonArray = jsonObjectData.getJSONArray("kategori");
                        for (int i = 0; i < jsonArray.length(); i++) {
                            JSONObject object = jsonArray.getJSONObject(i);
                            String mktg_produk_kode = decrypt(object.getString("ktg_produk_kode").trim(), Key.key);
                            String mktg_produk_nama = decrypt(object.getString("ktg_produk_nama").trim(), Key.key);
                            String mktg_produk_icon = decrypt(object.getString("ktg_produk_icon").trim(), Key.key);
                            String mktg_produk_keterangan = decrypt(object.getString("ktg_produk_keterangan").trim(), Key.key);
                            String mktg_produk_status = decrypt(object.getString("ktg_produk_status").trim(), Key.key);

                            ProdukKategoriListModel produkKategoriListModel = new ProdukKategoriListModel();
                            produkKategoriListModel.setKtg_produk_kode(mktg_produk_kode);
                            produkKategoriListModel.setKtg_produk_nama(mktg_produk_nama);
                            produkKategoriListModel.setKtg_produk_icon(mktg_produk_icon);
                            produkKategoriListModel.setKtg_produk_keterangan(mktg_produk_keterangan);
                            produkKategoriListModel.setKtg_produk_status(mktg_produk_status);

                            produkKategoriListModels.add(produkKategoriListModel);

                            produkKategoriListAdapter = new ProdukKategoriListAdapter(produkKategoriListModels, getActivity());
                            produkKategoriListAdapter.notifyDataSetChanged();

                            recyclerview_kategori.setLayoutManager(new GridLayoutManager(
                                    getActivity(), 4,
                                    GridLayoutManager.VERTICAL,
                                    false)
                            );
                            recyclerview_kategori.setItemAnimator(new DefaultItemAnimator());
                            recyclerview_kategori.setAdapter(produkKategoriListAdapter);

                        }

                        linear_kosong.setVisibility(View.GONE);
                        linear_loading.setVisibility(View.GONE);
                        linear_kategori.setVisibility(View.VISIBLE);
                    }

                    if (status.equals("002")) {
                        linear_kosong.setVisibility(View.VISIBLE);
                        linear_loading.setVisibility(View.GONE);
                        linear_kategori.setVisibility(View.GONE);
                    }


                } catch (UnsupportedEncodingException | JSONException e) {
                    e.printStackTrace();
                    FirebaseCrashlytics.getInstance().recordException(e);
                    linear_kosong.setVisibility(View.VISIBLE);
                    linear_loading.setVisibility(View.GONE);
                    linear_kategori.setVisibility(View.GONE);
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
                        linear_kategori.setVisibility(View.GONE);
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
                return params;
            }
        };

        stringRequest.setRetryPolicy(new DefaultRetryPolicy(500000, DefaultRetryPolicy.DEFAULT_MAX_RETRIES, DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));

        if (requestQueue == null) {
            requestQueue = Volley.newRequestQueue(getActivity());
        }
        requestQueue.add(stringRequest);
    }

    private void aksi_produk() {
        //GENERATE TOKEN BAREAR
        final String str_token_bearer = Bearer.generateToken();

        //SWIPE
        swipe_produk.setRefreshing(false);

        //PRODUK
        linear_kosong.setVisibility(View.GONE);
        linear_loading.setVisibility(View.GONE);
        linear_produk.setVisibility(View.GONE);

        Cache stringRequest = new Cache(Request.Method.POST, Server.api_produk_activity_rekomendasi, new Response.Listener<NetworkResponse>() {
            @Override
            public void onResponse(NetworkResponse response) {
                JSONObject jsonObjectResponse = null;
                JSONObject jsonObjectData = null;
                try {
                    final String jsonString = new String(response.data, HttpHeaderParser.parseCharset(response.headers));

                    jsonObjectResponse = new JSONObject(jsonString);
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
                        linear_kosong.setVisibility(View.GONE);
                        linear_loading.setVisibility(View.GONE);
                        linear_produk.setVisibility(View.GONE);
                    }


                } catch (UnsupportedEncodingException | JSONException e) {
                    e.printStackTrace();
                    FirebaseCrashlytics.getInstance().recordException(e);
                    linear_kosong.setVisibility(View.GONE);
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
                        linear_kosong.setVisibility(View.GONE);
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
                return params;
            }
        };

        stringRequest.setRetryPolicy(new DefaultRetryPolicy(500000, DefaultRetryPolicy.DEFAULT_MAX_RETRIES, DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));

        if (requestQueue == null) {
            requestQueue = Volley.newRequestQueue(getActivity());
        }
        requestQueue.add(stringRequest);
    }


    //BOTTOMSHEET DIALOG
    BottomSheetDialog bottomSheetDialog;
    BottomSheetBehavior bottomSheetBehavior;
    View bottomSheetView;

    BottomSheetBehavior.BottomSheetCallback bottomSheetCallback = new BottomSheetBehavior.BottomSheetCallback() {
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


    public void dialog_tambahproduk() {
        //
        try {
            bottomSheetView = getLayoutInflater().inflate(R.layout.info_tombol_dua, null);
            bottomSheetDialog = new BottomSheetDialog(getActivity());
            bottomSheetDialog.setContentView(bottomSheetView);
            bottomSheetBehavior = BottomSheetBehavior.from((View) bottomSheetView.getParent());
            bottomSheetBehavior.setBottomSheetCallback(bottomSheetCallback);

            TextView txt_infojudul = bottomSheetView.findViewById(R.id.txt_infojudul);
            TextView txt_infojuduldetail = bottomSheetView.findViewById(R.id.txt_infojuduldetail);

            //KANAN
            CardView btn_infokanan = bottomSheetView.findViewById(R.id.btn_infokanan);
            TextView txt_infokanan = bottomSheetView.findViewById(R.id.txt_infokanan);
            txt_infokanan.setText("Isi Formulir");

            //KIRI
            CardView btn_infokiri = bottomSheetView.findViewById(R.id.btn_infokiri);
            TextView txt_infokiri = bottomSheetView.findViewById(R.id.txt_infokiri);
            txt_infokiri.setText("Nanti");

            txt_infojudul.setText("Mau nambahin produk?");
            txt_infojuduldetail.setText("Produk kamu bisa muncul di aplikasi wakafcorner dan bisa dilihat diseluruh indonesia. Hubungi admin untuk menambahkan produk kamu sekarang!");


            btn_infokanan.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    bottomSheetDialog.dismiss();
                    try {
                        CustomTabsIntent.Builder builder = new CustomTabsIntent.Builder();
                        CustomTabsIntent customTabsIntent = builder.build();
                        customTabsIntent.launchUrl(getActivity(), Uri.parse(getString(R.string.tambah_produk)));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });

            btn_infokiri.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    bottomSheetDialog.dismiss();
                }
            });

            bottomSheetDialog.setCancelable(true);
            bottomSheetDialog.show();
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }

    }

}
