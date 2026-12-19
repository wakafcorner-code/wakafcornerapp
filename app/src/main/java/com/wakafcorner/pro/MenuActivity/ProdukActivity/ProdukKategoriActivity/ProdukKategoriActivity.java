package com.wakafcorner.pro.MenuActivity.ProdukActivity.ProdukKategoriActivity;

import static com.wakafcorner.pro.Utility.Hash.decrypt;
import static com.wakafcorner.pro.Utility.Hash.encrypt;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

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
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.wakafcorner.pro.MenuActivity.ProdukActivity.ProdukCariActivity.ProdukCariActivity;
import com.wakafcorner.pro.MenuActivity.ProdukActivity.ProdukListAdapter;
import com.wakafcorner.pro.MenuActivity.ProdukActivity.ProdukListModel;
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.Utility.Bearer;
import com.wakafcorner.pro.Utility.Endless;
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

public class ProdukKategoriActivity extends AppCompatActivity {

    //SESSION MANAGER
    Session session;

    //REQUEST
    RequestQueue requestQueue;

    //STRING SESSION
    String str_mst_user_kode;
    String str_mst_user_nama_lengkap;
    String str_mst_user_nomor_hp;
    String str_mst_user_email;
    String str_mst_user_token;
    String str_mst_user_status;

    //STRING
    String str_ktg_produk_kode;
    String str_ktg_produk_nama;
    String str_ktg_produk_keterangan;

    //VARIABLE
    LinearLayout linear_background;
    LinearLayout linear_toolbar;
    LinearLayout linear_tutup;
    LinearLayout linear_cari;
    TextView txt_ktg_produk_nama;
    TextView txt_ktg_produk_keterangan;
    SwipeRefreshLayout swipe_produk;
    LinearLayout linear_loading;
    LinearLayout linear_kosong;
    LinearLayout linear_produk;

    //PRODUK
    List<ProdukListModel> produkListModels;
    ProdukListAdapter produkListAdapter;
    LinearLayoutManager linearLayoutManager;
    int page_number;
    RecyclerView recyclerview_produk;
    ProgressBar pgr_loading;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_produk_kategori);

        try {
            //NEW TOOLBAR
            WindowCompat.setDecorFitsSystemWindows(getWindow(), false);

            EdgeToEdge.enable(this);

            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.linear_background), (v, insets) -> {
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
                    new WindowInsetsControllerCompat(getWindow(), getWindow().getDecorView());
            insetsController.setAppearanceLightStatusBars(false);

            //NAVBAR NEW
            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.activity_root), (v, insets) -> {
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
            session = new Session(this);
            session.checkLogin();
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }

        //SESSION USER
        try {
            final HashMap<String, String> user = session.getUserDetail();
            str_mst_user_kode = decrypt(user.get(session.MST_USER_KODE), Key.key);
            str_mst_user_nama_lengkap = decrypt(user.get(session.MST_USER_NAMA_LENGKAP), Key.key);
            str_mst_user_nomor_hp = decrypt(user.get(session.MST_USER_NOMOR_HP), Key.key);
            str_mst_user_email = decrypt(user.get(session.MST_USER_EMAIL), Key.key);
            str_mst_user_token = decrypt(user.get(session.MST_USER_TOKEN), Key.key);
            str_mst_user_status = decrypt(user.get(session.MST_USER_STATUS), Key.key);
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }

        try {
            //VARIABLE
            linear_background = findViewById(R.id.linear_background);
            linear_toolbar = findViewById(R.id.linear_toolbar);
            linear_tutup = findViewById(R.id.linear_tutup);
            linear_cari = findViewById(R.id.linear_cari);
            txt_ktg_produk_nama = findViewById(R.id.txt_ktg_produk_nama);
            txt_ktg_produk_keterangan = findViewById(R.id.txt_ktg_produk_keterangan);
            swipe_produk = findViewById(R.id.swipe_produk);
            linear_loading = findViewById(R.id.linear_loading);
            linear_kosong = findViewById(R.id.linear_kosong);
            linear_produk = findViewById(R.id.linear_produk);
            recyclerview_produk = findViewById(R.id.recyclerview_produk);
            pgr_loading = findViewById(R.id.pgr_loading);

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

            //GET INTENT STRING
            str_ktg_produk_kode = getIntent().getStringExtra("ktg_produk_kode");
            str_ktg_produk_nama = getIntent().getStringExtra("ktg_produk_nama");
            str_ktg_produk_keterangan = getIntent().getStringExtra("ktg_produk_keterangan");

            //SET VALUE
            txt_ktg_produk_nama.setText(str_ktg_produk_nama);
            txt_ktg_produk_keterangan.setText(str_ktg_produk_keterangan);

            //ENDLESS RECYCLERVIEW
            try {
                produkListModels = new ArrayList<>();
                produkListAdapter = new ProdukListAdapter(produkListModels, this);
                linearLayoutManager = new GridLayoutManager(
                        this, 2,
                        LinearLayoutManager.VERTICAL,
                        false);
                recyclerview_produk.setLayoutManager(linearLayoutManager);
                recyclerview_produk.setItemAnimator(new DefaultItemAnimator());
                recyclerview_produk.setAdapter(produkListAdapter);
            } catch (Exception e) {
                e.printStackTrace();
                FirebaseCrashlytics.getInstance().recordException(e);
            }

            //ACTION
            swipe_produk.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
                @Override
                public void onRefresh() {
                    try {
                        //CLEAR
                        if (produkListModels.size() > 0) {
                            produkListModels.clear();
                            produkListAdapter.notifyDataSetChanged();
                        }

                        //PANGGIL
                        page_number = 1;
                        aksi_produk(page_number);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }
            });

            //ACTION
            linear_tutup.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    onBackPressed();
                }
            });

            linear_cari.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        ProdukCariActivity bottomSheetFragment = new ProdukCariActivity();
                        bottomSheetFragment.show(getSupportFragmentManager(), bottomSheetFragment.getTag());
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }
            });

            //AKSI
            try {
                page_number = 1;
                aksi_produk(page_number);
            } catch (Exception e) {
                e.printStackTrace();
                FirebaseCrashlytics.getInstance().recordException(e);
            }


        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }

    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        try {
            if (Build.VERSION.SDK_INT > 23) {
                overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
                finish();
            } else {
                finish();
            }
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }
    }

    //AKSI
    private void aksi_produk(int v_page_number) {
        //GENERATE TOKEN BAREAR
        final String str_token_bearer = Bearer.generateToken();

        //KATEGORI
        final String v_str_ktg_produk_kode = encrypt(this.str_ktg_produk_kode, Key.key);

        //SWIPE
        swipe_produk.setRefreshing(false);

        //LOGIC
        if (produkListModels.size() > 0) {
            recyclerview_produk.setVisibility(View.VISIBLE);
            linear_loading.setVisibility(View.GONE);
            linear_kosong.setVisibility(View.GONE);
        } else {
            recyclerview_produk.setVisibility(View.GONE);
            linear_loading.setVisibility(View.VISIBLE);
            linear_kosong.setVisibility(View.GONE);
        }

        //REQUEST
        StringRequest stringRequest = new StringRequest(Request.Method.POST, Server.api_produk_activity_produk,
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

                            //DATA ADA
                            if (status.equals("001")) {
                                jsonObjectData = new JSONObject(data);
                                String token = decrypt(jsonObjectData.getString("token"), Key.keytoken);
                                String value = decrypt(jsonObjectData.getString("value"), token);
                                jsonObjectData = new JSONObject(value);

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
                                }

                                //ENDLESS SCROLLVIEW
                                recyclerview_produk.addOnScrollListener(new Endless(linearLayoutManager) {
                                    @Override
                                    public void onLoadMore(int page, int totalItemsCount, RecyclerView view) {
                                        pgr_loading.setVisibility(View.VISIBLE);
                                        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                                                LinearLayout.LayoutParams.MATCH_PARENT,
                                                LinearLayout.LayoutParams.WRAP_CONTENT
                                        );
                                        params.setMargins(0, 0, 0, 150);
                                        linear_produk.setLayoutParams(params);

                                        page_number = page_number + 1;
                                        aksi_produk(page_number);
                                    }
                                });

                                recyclerview_produk.setVisibility(View.VISIBLE);
                                linear_loading.setVisibility(View.GONE);
                                linear_kosong.setVisibility(View.GONE);
                                pgr_loading.setVisibility(View.GONE);
                                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                                        LinearLayout.LayoutParams.MATCH_PARENT,
                                        LinearLayout.LayoutParams.WRAP_CONTENT
                                );
                                params.setMargins(0, 0, 0, 0);
                                linear_produk.setLayoutParams(params);
                                produkListAdapter.notifyDataSetChanged();
                            }

                            //DATA KOSONG
                            if (status.equals("002")) {
                                if (produkListModels.size() > 0) {
                                    recyclerview_produk.setVisibility(View.VISIBLE);
                                    linear_loading.setVisibility(View.GONE);
                                    linear_kosong.setVisibility(View.GONE);
                                    pgr_loading.setVisibility(View.GONE);
                                    LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                                            LinearLayout.LayoutParams.MATCH_PARENT,
                                            LinearLayout.LayoutParams.WRAP_CONTENT
                                    );
                                    params.setMargins(0, 0, 0, 0);
                                    linear_produk.setLayoutParams(params);
                                } else {
                                    recyclerview_produk.setVisibility(View.GONE);
                                    linear_loading.setVisibility(View.GONE);
                                    linear_kosong.setVisibility(View.VISIBLE);
                                    pgr_loading.setVisibility(View.GONE);
                                    LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                                            LinearLayout.LayoutParams.MATCH_PARENT,
                                            LinearLayout.LayoutParams.WRAP_CONTENT
                                    );
                                    params.setMargins(0, 0, 0, 0);
                                    linear_produk.setLayoutParams(params);
                                }
                            }

                            //TOKEN INVALID
                            if (status.equals("400")) {
                                dialog_loginulang(status, pesan);
                            }

                            //PARAMETER TOKEN INVALID
                            if (status.equals("004")) {
                                dialog_error(status, pesan);
                            }

                        } catch (JSONException e) {
                            e.printStackTrace();
                            FirebaseCrashlytics.getInstance().recordException(e);
                            if (produkListModels.size() > 0) {
                                recyclerview_produk.setVisibility(View.VISIBLE);
                                linear_loading.setVisibility(View.GONE);
                                linear_kosong.setVisibility(View.GONE);
                                pgr_loading.setVisibility(View.GONE);
                                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                                        LinearLayout.LayoutParams.MATCH_PARENT,
                                        LinearLayout.LayoutParams.WRAP_CONTENT
                                );
                                params.setMargins(0, 0, 0, 0);
                                linear_produk.setLayoutParams(params);
                            } else {
                                recyclerview_produk.setVisibility(View.GONE);
                                linear_loading.setVisibility(View.GONE);
                                linear_kosong.setVisibility(View.VISIBLE);
                                pgr_loading.setVisibility(View.GONE);
                                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                                        LinearLayout.LayoutParams.MATCH_PARENT,
                                        LinearLayout.LayoutParams.WRAP_CONTENT
                                );
                                params.setMargins(0, 0, 0, 0);
                                linear_produk.setLayoutParams(params);
                            }
                        }

                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        error.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(error);
                        if (produkListModels.size() > 0) {
                            recyclerview_produk.setVisibility(View.VISIBLE);
                            linear_loading.setVisibility(View.GONE);
                            linear_kosong.setVisibility(View.GONE);
                            pgr_loading.setVisibility(View.GONE);
                            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                                    LinearLayout.LayoutParams.MATCH_PARENT,
                                    LinearLayout.LayoutParams.WRAP_CONTENT
                            );
                            params.setMargins(0, 0, 0, 0);
                            linear_produk.setLayoutParams(params);
                        } else {
                            recyclerview_produk.setVisibility(View.GONE);
                            linear_loading.setVisibility(View.GONE);
                            linear_kosong.setVisibility(View.VISIBLE);
                            pgr_loading.setVisibility(View.GONE);
                            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                                    LinearLayout.LayoutParams.MATCH_PARENT,
                                    LinearLayout.LayoutParams.WRAP_CONTENT
                            );
                            params.setMargins(0, 0, 0, 0);
                            linear_produk.setLayoutParams(params);
                        }
                        dialog_koneksiterputus();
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
                //PRODUK
                params.put("ktg_produk_kode", v_str_ktg_produk_kode);
                //PAGING
                params.put("page_number", String.valueOf(v_page_number));
                return params;
            }
        };

        stringRequest.setRetryPolicy(new

                DefaultRetryPolicy(
                0,
                DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));

        if (requestQueue == null) {
            requestQueue = Volley.newRequestQueue(this);
        }
        requestQueue.add(stringRequest);
    }


    //BOTTOMSHEET DIALOG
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

    public void dialog_koneksiterputus() {
        try {
            bottomSheetView = getLayoutInflater().inflate(R.layout.info_tombol_satu, null);
            bottomSheetDialog = new BottomSheetDialog(this);
            bottomSheetDialog.setContentView(bottomSheetView);
            bottomSheetBehavior = BottomSheetBehavior.from((View) bottomSheetView.getParent());
            bottomSheetBehavior.setBottomSheetCallback(bottomSheetCallback);

            TextView txt_infojudul = bottomSheetView.findViewById(R.id.txt_infojudul);
            TextView txt_infojuduldetail = bottomSheetView.findViewById(R.id.txt_infojuduldetail);
            CardView btn_infokanan = bottomSheetView.findViewById(R.id.btn_infokanan);
            TextView txt_infokanan = bottomSheetView.findViewById(R.id.txt_infokanan);

            txt_infojudul.setText("Ada kesalahan!");
            txt_infojuduldetail.setText("Gagal terhubung ke server kami, silahkan coba beberapa saat lagi atau hubungi customer service");

            txt_infokanan.setText("Tutup");

            btn_infokanan.setOnClickListener(new View.OnClickListener() {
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


    public void dialog_error(String status, String pesan) {
        try {
            if (bottomSheetDialog != null) {
                bottomSheetDialog.dismiss();
            }

            bottomSheetView = getLayoutInflater().inflate(R.layout.info_tombol_satu, null);
            bottomSheetDialog = new BottomSheetDialog(this);
            bottomSheetDialog.setContentView(bottomSheetView);
            bottomSheetBehavior = BottomSheetBehavior.from((View) bottomSheetView.getParent());
            bottomSheetBehavior.setBottomSheetCallback(bottomSheetCallback);

            TextView txt_infojudul = bottomSheetView.findViewById(R.id.txt_infojudul);
            TextView txt_infojuduldetail = bottomSheetView.findViewById(R.id.txt_infojuduldetail);
            CardView btn_infokanan = bottomSheetView.findViewById(R.id.btn_infokanan);
            TextView txt_infokanan = bottomSheetView.findViewById(R.id.txt_infokanan);

            txt_infojudul.setText("Informasi");
            txt_infojuduldetail.setText(status + " " + pesan);

            txt_infokanan.setText("Tutup");

            btn_infokanan.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    bottomSheetDialog.dismiss();
                }
            });

            bottomSheetDialog.setCancelable(false);
            bottomSheetDialog.show();
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }
    }


    public void dialog_loginulang(String status, String pesan) {
        try {
            if (bottomSheetDialog != null) {
                bottomSheetDialog.dismiss();
            }

            bottomSheetView = getLayoutInflater().inflate(R.layout.info_tombol_dua, null);
            bottomSheetDialog = new BottomSheetDialog(this);
            bottomSheetDialog.setContentView(bottomSheetView);
            bottomSheetBehavior = BottomSheetBehavior.from((View) bottomSheetView.getParent());
            bottomSheetBehavior.setBottomSheetCallback(bottomSheetCallback);

            TextView txt_infojudul = bottomSheetView.findViewById(R.id.txt_infojudul);
            TextView txt_infojuduldetail = bottomSheetView.findViewById(R.id.txt_infojuduldetail);

            //KANAN
            CardView btn_infokanan = bottomSheetView.findViewById(R.id.btn_infokanan);
            TextView txt_infokanan = bottomSheetView.findViewById(R.id.txt_infokanan);
            txt_infokanan.setText("Tutup");

            //KIRI
            CardView btn_infokiri = bottomSheetView.findViewById(R.id.btn_infokiri);
            TextView txt_infokiri = bottomSheetView.findViewById(R.id.txt_infokiri);
            txt_infokiri.setText("Login Ulang");

            txt_infojudul.setText("Ada kesalahan!");
            txt_infojuduldetail.setText(status + " " + pesan);

            btn_infokanan.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    bottomSheetDialog.dismiss();
                    session.keluar();
                }
            });

            btn_infokiri.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    bottomSheetDialog.dismiss();
                    session.keluar();
                }
            });

            bottomSheetDialog.setCancelable(false);
            bottomSheetDialog.show();
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }
    }

}
