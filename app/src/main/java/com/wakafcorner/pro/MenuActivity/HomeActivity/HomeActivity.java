package com.wakafcorner.pro.MenuActivity.HomeActivity;

import static com.wakafcorner.pro.Utility.Hash.decrypt;
import static com.wakafcorner.pro.Utility.Hash.encrypt;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
import androidx.fragment.app.Fragment;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewpager2.widget.CompositePageTransformer;
import androidx.viewpager2.widget.MarginPageTransformer;
import androidx.viewpager2.widget.ViewPager2;

import com.android.volley.AuthFailureError;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.HttpHeaderParser;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.wakafcorner.pro.BuildConfig;
import com.wakafcorner.pro.CariMenuActivity.CariMenuActivity;
import com.wakafcorner.pro.DownlineActivity.DownlineActivity;
import com.wakafcorner.pro.HadiahActivity.HadiahActivity;
import com.wakafcorner.pro.MenuActivity.HomeActivity.BannerSection.BannerKategoriAdapter;
import com.wakafcorner.pro.MenuActivity.HomeActivity.BannerSection.BannerKategoriModel;
import com.wakafcorner.pro.MenuActivity.HomeActivity.BannerSection.BannerListAdapter;
import com.wakafcorner.pro.MenuActivity.HomeActivity.BannerSection.BannerListModel;
import com.wakafcorner.pro.MenuActivity.HomeActivity.MenuSection.MenuListAdapter;
import com.wakafcorner.pro.MenuActivity.HomeActivity.MenuSection.MenuListModel;
import com.wakafcorner.pro.PoinActivity.PoinActivity;
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.SaldoActivity.SaldoActivity;
import com.wakafcorner.pro.TransaksiRiwayatActivity.TransaksiRiwayatActivity;
import com.wakafcorner.pro.TransferActivity.TransferBank.TransferBankMasukkanActivity;
import com.wakafcorner.pro.TransferActivity.TransferMasukkanActivity;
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

public class HomeActivity extends Fragment {

    //SESSION MANAGER
    Session session;

    //STRING
    String str_mst_user_kode;
    String str_mst_user_token;

    //REQUEST
    RequestQueue requestQueue;

    //SWIPE
    SwipeRefreshLayout swipe_home;

    //VERSI
    TextView txt_versi;

    //HADIAH
    LinearLayout linear_hadiah;

    //CARI MENU
    CardView btn_cari_menu;

    //SALDO
    ShimmerFrameLayout shimmer_saldo;
    TextView txt_mst_saldo_jumlah;

    //POIN
    LinearLayout linear_poin;
    TextView txt_mst_poin_jumlah;

    //DEPOSIT
    CardView btn_deposit;

    //TRANSFER
    CardView btn_transfer;

    //DOWNLINE
    CardView btn_downline;

    //RIWAYAT
    CardView btn_riwayat;

    //KATEGORI BANNER
    private List<BannerKategoriModel> bannerKategoriListModels;
    private BannerKategoriAdapter bannerKategoriListAdapter;
    RecyclerView recyclerview_banner_kategori;
    ShimmerFrameLayout shimmer_banner_kategori;
    int banner_selected = 0;

    //BANNER
    ViewPager2 viewpager_banner;
    ShimmerFrameLayout shimmer_banner;
    List<BannerListModel> bannerListModels;
    BannerListAdapter bannerListAdapter;
    int viewpager_position;
    Handler handler = new Handler();

    //MENU ISI ULANG
    private List<MenuListModel> menuIsiUlangListModels;
    private MenuListAdapter menuIsiUlangListAdapter;
    RecyclerView recyclerview_isi_ulang;
    ShimmerFrameLayout shimmer_isi_ulang;

    //MENU BAYAR TAGIHAN
    private List<MenuListModel> menuBayarTagihanListModels;
    private MenuListAdapter menuBayarTagihanListAdapter;
    RecyclerView recyclerview_bayar_tagihan;
    ShimmerFrameLayout shimmer_bayar_tagihan;

    //MENU DOMPET DIGITAL
    private List<MenuListModel> menuDompetDigitalListModels;
    private MenuListAdapter menuDompetDigitalListAdapter;
    RecyclerView recyclerview_dompet_digital;
    ShimmerFrameLayout shimmer_dompet_digital;

    //MENU SALDO DRIVER
    private List<MenuListModel> menuSaldoDriverListModels;
    private MenuListAdapter menuSaldoDriverListAdapter;
    RecyclerView recyclerview_saldo_driver;
    ShimmerFrameLayout shimmer_saldo_driver;

    //MENU VOUCHER
    private List<MenuListModel> menuVoucherListModels;
    private MenuListAdapter menuVoucherListAdapter;
    RecyclerView recyclerview_voucher;
    ShimmerFrameLayout shimmer_voucher;

    //MENU UANG ELEKTRONIK
    private List<MenuListModel> menuUangElektronikListModels;
    private MenuListAdapter menuUangElektronikListAdapter;
    RecyclerView recyclerview_uang_elektronik;
    ShimmerFrameLayout shimmer_uang_elektronik;

    public HomeActivity() {
        // require a empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.activity_home, container, false);


        try {
            //NEW TOOLBAR
            WindowCompat.setDecorFitsSystemWindows(requireActivity().getWindow(), false);

            EdgeToEdge.enable(requireActivity());

            ViewCompat.setOnApplyWindowInsetsListener(view.findViewById(R.id.activity_root), (v, insets) -> {
                Insets sysBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(
                        sysBars.left,
                        sysBars.top,
                        sysBars.right,
                        0
                );
                return insets;
            });

            WindowInsetsControllerCompat insetsController =
                    new WindowInsetsControllerCompat(requireActivity().getWindow(), requireActivity().getWindow().getDecorView());
            insetsController.setAppearanceLightStatusBars(true);

            //CEK LOGIN
            session = new Session(getActivity());
            session.checkLogin();

            //AMBIL SESSION
            HashMap<String, String> user = session.getUserDetail();
            str_mst_user_kode = decrypt(user.get(session.MST_USER_KODE), Key.key);
            str_mst_user_token = decrypt(user.get(session.MST_USER_TOKEN), Key.key);

            //VERSI
            txt_versi = view.findViewById(R.id.txt_versi);
            txt_versi.setText("Versi " + BuildConfig.VERSION_NAME + "(" + BuildConfig.VERSION_CODE + ")");

            //HADIAH
            linear_hadiah = view.findViewById(R.id.linear_hadiah);
            linear_hadiah.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        Intent intent = new Intent(getActivity(), HadiahActivity.class);
                        if (Build.VERSION.SDK_INT > 23) {
                            startActivity(intent);
                            getActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        } else {
                            startActivity(intent);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }
            });

            //CARI MENU
            btn_cari_menu = view.findViewById(R.id.btn_cari_menu);
            btn_cari_menu.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        Intent intent = new Intent(getActivity(), CariMenuActivity.class);
                        if (Build.VERSION.SDK_INT > 23) {
                            startActivity(intent);
                            getActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        } else {
                            startActivity(intent);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }
            });

            //SWIPE
            swipe_home = view.findViewById(R.id.swipe_home);
            swipe_home.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
                @Override
                public void onRefresh() {
                    try {
                        aksi_saldo();
                        aksi_poin();
                        aksi_banner_kategori();
                        aksi_menu_isi_ulang();
                        aksi_menu_bayar_tagihan();
                        aksi_menu_dompet_digital();
                        aksi_menu_saldo_driver();
                        aksi_menu_voucher();
                        aksi_menu_uang_elektronik();
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }
            });

            //SALDO
            shimmer_saldo = view.findViewById(R.id.shimmer_saldo);
            txt_mst_saldo_jumlah = view.findViewById(R.id.txt_mst_saldo_jumlah);

            //POIN
            linear_poin = view.findViewById(R.id.linear_poin);
            txt_mst_poin_jumlah = view.findViewById(R.id.txt_mst_poin_jumlah);
            linear_poin.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        Intent intent = new Intent(getActivity(), PoinActivity.class);
                        if (Build.VERSION.SDK_INT > 23) {
                            startActivity(intent);
                            getActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        } else {
                            startActivity(intent);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }
            });

            //DEPOSIT
            btn_deposit = view.findViewById(R.id.btn_deposit);
            btn_deposit.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        dialog_deposit();
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }
            });

            //TRANSFER
            btn_transfer = view.findViewById(R.id.btn_transfer);
            btn_transfer.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        dialog_transfer();
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }
            });

            //DOWNLINE
            btn_downline = view.findViewById(R.id.btn_downline);
            btn_downline.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        Intent intent = new Intent(getActivity(), DownlineActivity.class);
                        if (Build.VERSION.SDK_INT > 23) {
                            startActivity(intent);
                            getActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        } else {
                            startActivity(intent);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }
            });

            //RIWAYAT
            btn_riwayat = view.findViewById(R.id.btn_riwayat);
            btn_riwayat.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        dialog_riwayat();
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }
            });

            //KATEGORI BANNER
            recyclerview_banner_kategori = view.findViewById(R.id.recyclerview_banner_kategori);
            shimmer_banner_kategori = view.findViewById(R.id.shimmer_banner_kategori);
            bannerKategoriListModels = new ArrayList<>();
            recyclerview_banner_kategori.setNestedScrollingEnabled(false);

            //BANNER
            viewpager_banner = view.findViewById(R.id.viewpager_banner);
            shimmer_banner = view.findViewById(R.id.shimmer_banner);
            bannerListModels = new ArrayList<>();

            //MENU ISI ULANG
            recyclerview_isi_ulang = view.findViewById(R.id.recyclerview_isi_ulang);
            shimmer_isi_ulang = view.findViewById(R.id.shimmer_isi_ulang);
            menuIsiUlangListModels = new ArrayList<>();
            recyclerview_isi_ulang.setNestedScrollingEnabled(false);

            //MENU BAYAR TAGIHAN
            recyclerview_bayar_tagihan = view.findViewById(R.id.recyclerview_bayar_tagihan);
            shimmer_bayar_tagihan = view.findViewById(R.id.shimmer_bayar_tagihan);
            menuBayarTagihanListModels = new ArrayList<>();
            recyclerview_bayar_tagihan.setNestedScrollingEnabled(false);

            //MENU DOMPET DIGITAL
            recyclerview_dompet_digital = view.findViewById(R.id.recyclerview_dompet_digital);
            shimmer_dompet_digital = view.findViewById(R.id.shimmer_dompet_digital);
            menuDompetDigitalListModels = new ArrayList<>();
            recyclerview_dompet_digital.setNestedScrollingEnabled(false);

            //MENU SALDO DRIVER
            recyclerview_saldo_driver = view.findViewById(R.id.recyclerview_saldo_driver);
            shimmer_saldo_driver = view.findViewById(R.id.shimmer_saldo_driver);
            menuSaldoDriverListModels = new ArrayList<>();
            recyclerview_saldo_driver.setNestedScrollingEnabled(false);

            //MENU VOUCHER
            recyclerview_voucher = view.findViewById(R.id.recyclerview_voucher);
            shimmer_voucher = view.findViewById(R.id.shimmer_voucher);
            menuVoucherListModels = new ArrayList<>();
            recyclerview_voucher.setNestedScrollingEnabled(false);

            //MENU UANG ELEKTRONIK
            recyclerview_uang_elektronik = view.findViewById(R.id.recyclerview_uang_elektronik);
            shimmer_uang_elektronik = view.findViewById(R.id.shimmer_uang_elektronik);
            menuUangElektronikListModels = new ArrayList<>();
            recyclerview_uang_elektronik.setNestedScrollingEnabled(false);

            aksi_banner_kategori();
            aksi_menu_isi_ulang();
            aksi_menu_bayar_tagihan();
            aksi_menu_dompet_digital();
            aksi_menu_saldo_driver();
            aksi_menu_voucher();
            aksi_menu_uang_elektronik();

        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        try {
            if (bannerListModels.size() > 0) {
                handler.postDelayed(runnable, 5000);
            }

            aksi_saldo();
            aksi_poin();

            //BROADCAST REGISTER
            LocalBroadcastManager.getInstance(getActivity()).registerReceiver(mMessageReceiverSaldo, new IntentFilter("broadcast_saldo"));
            LocalBroadcastManager.getInstance(getActivity()).registerReceiver(mMessageReceiverBanner, new IntentFilter("broadcast_banner"));
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        try {
            if (bannerListModels.size() > 0) {
                handler.removeCallbacks(runnable);
            }

            //BROADCAST UNREGISTER
            LocalBroadcastManager.getInstance(getActivity()).unregisterReceiver(mMessageReceiverSaldo);
            LocalBroadcastManager.getInstance(getActivity()).unregisterReceiver(mMessageReceiverBanner);
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
    }

    //BROADCAST
    public BroadcastReceiver mMessageReceiverSaldo = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            try {
                aksi_saldo();
                aksi_poin();
            } catch (Exception e) {
                e.printStackTrace();
                FirebaseCrashlytics.getInstance().recordException(e);
            }
        }
    };

    public BroadcastReceiver mMessageReceiverBanner = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            try {
                viewpager_banner.setVisibility(View.GONE);
                shimmer_banner.setVisibility(View.VISIBLE);
                shimmer_banner.startShimmer();
                if (banner_selected == 0) {
                    banner_selected = 1;
                    String str_mst_banner_kategori = intent.getStringExtra("mst_banner_kategori");
                    aksi_banner(encrypt(str_mst_banner_kategori, Key.key));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    };

    //AKSI
    private void aksi_saldo() {
        try {
            //GENERATE TOKEN BAREAR
            final String str_token_bearer = Bearer.generateToken();

            //SWIPE
            swipe_home.setRefreshing(false);

            //SALDO
            txt_mst_saldo_jumlah.setVisibility(View.GONE);
            shimmer_saldo.setVisibility(View.VISIBLE);
            shimmer_saldo.startShimmer();

            final String v_mst_user_kode = encrypt(str_mst_user_kode, Key.key);
            Cache stringRequest = new Cache(Request.Method.POST, Server.api_home_activity_saldo, new Response.Listener<NetworkResponse>() {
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

                            JSONArray jsonArray = jsonObjectData.getJSONArray("saldo");
                            for (int i = 0; i < jsonArray.length(); i++) {
                                JSONObject object = jsonArray.getJSONObject(i);
                                String mmst_saldo_user_kode = decrypt(object.getString("mst_saldo_user_kode").trim(), Key.key);
                                String mmst_saldo_jumlah = decrypt(object.getString("mst_saldo_jumlah").trim(), Key.key);

                                txt_mst_saldo_jumlah.setVisibility(View.VISIBLE);
                                txt_mst_saldo_jumlah.setText(mmst_saldo_jumlah);
                                shimmer_saldo.setVisibility(View.GONE);
                                shimmer_saldo.stopShimmer();
                            }
                        }

                        if (status.equals("002")) {
                            txt_mst_saldo_jumlah.setVisibility(View.VISIBLE);
                            txt_mst_saldo_jumlah.setText("Gagal memuat");
                            shimmer_saldo.setVisibility(View.GONE);
                            shimmer_saldo.stopShimmer();
                        }

                    } catch (UnsupportedEncodingException | JSONException e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                        txt_mst_saldo_jumlah.setVisibility(View.VISIBLE);
                        txt_mst_saldo_jumlah.setText("Gagal memuat");
                        shimmer_saldo.setVisibility(View.GONE);
                        shimmer_saldo.stopShimmer();
                    }
                }

            },

                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            error.printStackTrace();
                            FirebaseCrashlytics.getInstance().recordException(error);
                            txt_mst_saldo_jumlah.setVisibility(View.VISIBLE);
                            txt_mst_saldo_jumlah.setText("Gagal memuat");
                            shimmer_saldo.setVisibility(View.GONE);
                            shimmer_saldo.stopShimmer();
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
                    params.put("mst_user_kode", v_mst_user_kode);
                    return params;
                }
            };

            stringRequest.setRetryPolicy(new DefaultRetryPolicy(500000, DefaultRetryPolicy.DEFAULT_MAX_RETRIES, DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));

            if (requestQueue == null) {
                requestQueue = Volley.newRequestQueue(getActivity());
            }
            requestQueue.add(stringRequest);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    private void aksi_poin() {
        //GENERATE TOKEN BAREAR
        final String str_token_bearer = Bearer.generateToken();

        final String v_mst_user_kode = encrypt(this.str_mst_user_kode, Key.key);
        Cache stringRequest = new Cache(Request.Method.POST, Server.api_home_activity_poin, new Response.Listener<NetworkResponse>() {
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

                        JSONArray jsonArray = jsonObjectData.getJSONArray("poin");
                        for (int i = 0; i < jsonArray.length(); i++) {
                            JSONObject object = jsonArray.getJSONObject(i);
                            String mmst_poin_user_kode = decrypt(object.getString("mst_poin_user_kode").trim(), Key.key);
                            String mmst_poin_jumlah = decrypt(object.getString("mst_poin_jumlah").trim(), Key.key);

                            txt_mst_poin_jumlah.setVisibility(View.VISIBLE);
                            txt_mst_poin_jumlah.setText(mmst_poin_jumlah);
                        }
                    }

                } catch (UnsupportedEncodingException | JSONException e) {
                    e.printStackTrace();
                    FirebaseCrashlytics.getInstance().recordException(e);
                }
            }

        },

                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        error.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(error);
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
                params.put("mst_user_kode", v_mst_user_kode);
                return params;
            }
        };

        stringRequest.setRetryPolicy(new DefaultRetryPolicy(500000, DefaultRetryPolicy.DEFAULT_MAX_RETRIES, DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));

        if (requestQueue == null) {
            requestQueue = Volley.newRequestQueue(getActivity());
        }
        requestQueue.add(stringRequest);
    }

    private void aksi_banner_kategori() {
        //GENERATE TOKEN BAREAR
        final String str_token_bearer = Bearer.generateToken();

        recyclerview_banner_kategori.setVisibility(View.GONE);
        shimmer_banner_kategori.setVisibility(View.VISIBLE);
        shimmer_banner_kategori.startShimmer();

        StringRequest stringRequest = new StringRequest(Request.Method.POST, Server.api_home_activity_banner_kategori, new Response.Listener<String>() {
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

                        int sizet = bannerKategoriListModels.size();
                        if (sizet > 0) {
                            bannerKategoriListModels.clear();
                        }

                        JSONArray jsonArray = jsonObjectData.getJSONArray("banner");
                        for (int i = 0; i < jsonArray.length(); i++) {
                            JSONObject object = jsonArray.getJSONObject(i);

                            String mmst_banner_kategori = decrypt(object.getString("mst_banner_kategori"), Key.key);
                            BannerKategoriModel bannerKategoriModel = new BannerKategoriModel();
                            bannerKategoriModel.setMst_banner_kategori(mmst_banner_kategori);
                            bannerKategoriListModels.add(bannerKategoriModel);

                            bannerKategoriListAdapter = new BannerKategoriAdapter(bannerKategoriListModels, getActivity());
                            bannerKategoriListAdapter.notifyDataSetChanged();

                            recyclerview_banner_kategori.setLayoutManager(new GridLayoutManager(getActivity(), 1, LinearLayoutManager.HORIZONTAL, false));
                            recyclerview_banner_kategori.setItemAnimator(new DefaultItemAnimator());
                            recyclerview_banner_kategori.setAdapter(bannerKategoriListAdapter);
                        }

                        recyclerview_banner_kategori.setVisibility(View.VISIBLE);
                        shimmer_banner_kategori.setVisibility(View.GONE);
                        shimmer_banner_kategori.stopShimmer();

                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                    FirebaseCrashlytics.getInstance().recordException(e);
                }
            }

        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                error.printStackTrace();
                FirebaseCrashlytics.getInstance().recordException(error);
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

    private void aksi_banner(final String v_mst_banner_kategori) {
        //GENERATE TOKEN BAREAR
        final String str_token_bearer = Bearer.generateToken();

        viewpager_banner.setVisibility(View.GONE);
        shimmer_banner.setVisibility(View.VISIBLE);
        shimmer_banner.startShimmer();

        //SET VALUE
        banner_selected = 0;

        StringRequest stringRequest = new StringRequest(Request.Method.POST, Server.api_home_activity_banner,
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

                                int sizet = bannerListModels.size();
                                if (sizet > 0) {
                                    bannerListModels.clear();
                                }

                                JSONArray jsonArray = jsonObjectData.getJSONArray("banner");
                                for (int i = 0; i < jsonArray.length(); i++) {
                                    JSONObject object = jsonArray.getJSONObject(i);

                                    String mmst_banner_id = decrypt(object.getString("mst_banner_id"), Key.key);
                                    String mmst_banner_kode = decrypt(object.getString("mst_banner_kode"), Key.key);
                                    String mmst_banner_tipe = decrypt(object.getString("mst_banner_tipe"), Key.key);
                                    String mmst_banner_video = decrypt(object.getString("mst_banner_video"), Key.key);
                                    String mmst_banner_gambar = decrypt(object.getString("mst_banner_gambar"), Key.key);
                                    String mmst_banner_judul = decrypt(object.getString("mst_banner_judul"), Key.key);
                                    String mmst_banner_isi = decrypt(object.getString("mst_banner_isi"), Key.key);
                                    String mst_banner_link = decrypt(object.getString("mst_banner_link"), Key.key);
                                    String mmst_banner_status = decrypt(object.getString("mst_banner_status"), Key.key);

                                    BannerListModel bannerListModel = new BannerListModel();
                                    bannerListModel.setMst_banner_id(mmst_banner_id);
                                    bannerListModel.setMst_banner_kode(mmst_banner_kode);
                                    bannerListModel.setMst_banner_tipe(mmst_banner_tipe);
                                    bannerListModel.setMst_banner_video(mmst_banner_video);
                                    bannerListModel.setMst_banner_gambar(mmst_banner_gambar);
                                    bannerListModel.setMst_banner_judul(mmst_banner_judul);
                                    bannerListModel.setMst_banner_isi(mmst_banner_isi);
                                    bannerListModel.setMst_banner_link(mst_banner_link);
                                    bannerListModel.setMst_banner_status(mmst_banner_status);

                                    bannerListModels.add(bannerListModel);
                                    bannerListAdapter = new BannerListAdapter(bannerListModels, getActivity(), viewpager_banner);
                                    viewpager_banner.setAdapter(bannerListAdapter);
                                }

                                try {

                                    viewpager_banner.setClipToPadding(false);
                                    viewpager_banner.setClipChildren(false);
                                    viewpager_banner.setOffscreenPageLimit(bannerListAdapter.getItemCount());
                                    viewpager_banner.getChildAt(0).setOverScrollMode(RecyclerView.OVER_SCROLL_NEVER);

                                    CompositePageTransformer compositePageTransformer = new CompositePageTransformer();
                                    compositePageTransformer.addTransformer(new MarginPageTransformer(20));
                                    compositePageTransformer.addTransformer(new ViewPager2.PageTransformer() {
                                        @Override
                                        public void transformPage(@NonNull View page, float position) {
                                            float r = 1 - Math.abs(position);
                                            page.setScaleY(0.85f + r * 0.15f);
                                        }
                                    });

                                    viewpager_banner.setCurrentItem(1);
                                    viewpager_banner.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
                                        @Override
                                        public void onPageSelected(int position) {
                                            super.onPageSelected(position);
                                            viewpager_position = position;
                                            /* Log.d("TAG", "Position :" + position + "\n" + "Size :" + bannerListModels.size());*/
                                            handler.removeCallbacks(runnable);
                                            handler.postDelayed(runnable, 5000);
                                        }

                                        @Override
                                        public void onPageScrollStateChanged(int state) {
                                            super.onPageScrollStateChanged(state);
                                            if (state == ViewPager2.SCROLL_STATE_DRAGGING) {
                                                handler.removeCallbacks(runnable);
                                            } else if (state == ViewPager2.SCROLL_STATE_IDLE) {
                                                handler.postDelayed(runnable, 5000);
                                            }
                                        }

                                        @Override
                                        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                                            super.onPageScrolled(position, positionOffset, positionOffsetPixels);
                                        }
                                    });

                                    if (bannerListModels.size() > 0) {

                                    }


                                } catch (Exception e) {
                                    e.printStackTrace();
                                    FirebaseCrashlytics.getInstance().recordException(e);
                                }

                                viewpager_banner.setVisibility(View.VISIBLE);
                                shimmer_banner.setVisibility(View.GONE);
                                shimmer_banner.stopShimmer();

                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                            FirebaseCrashlytics.getInstance().recordException(e);
                        }
                    }

                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                error.printStackTrace();
                FirebaseCrashlytics.getInstance().recordException(error);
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
                params.put("mst_banner_kategori", v_mst_banner_kategori);
                return params;
            }
        };

        stringRequest.setRetryPolicy(new DefaultRetryPolicy(500000, DefaultRetryPolicy.DEFAULT_MAX_RETRIES, DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));

        if (requestQueue == null) {
            requestQueue = Volley.newRequestQueue(getActivity());
        }
        requestQueue.add(stringRequest);
    }

    private final Runnable runnable = new Runnable() {
        @Override
        public void run() {
            viewpager_banner.setCurrentItem(viewpager_banner.getCurrentItem() + 1);
        }
    };

    private void aksi_menu_isi_ulang() {
        //GENERATE TOKEN BAREAR
        final String str_token_bearer = Bearer.generateToken();

        recyclerview_isi_ulang.setVisibility(View.GONE);
        shimmer_isi_ulang.setVisibility(View.VISIBLE);
        shimmer_isi_ulang.startShimmer();

        Cache request = new Cache(Request.Method.POST, Server.api_home_activity_isi_ulang, new Response.Listener<NetworkResponse>() {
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

                        int sizet = menuIsiUlangListModels.size();
                        if (sizet > 0) {
                            menuIsiUlangListModels.clear();
                        }

                        JSONArray jsonArray = jsonObjectData.getJSONArray("menu");
                        for (int i = 0; i < jsonArray.length(); i++) {
                            JSONObject object = jsonArray.getJSONObject(i);

                            String mmst_menu_id = decrypt(object.getString("mst_menu_id"), Key.key);
                            String mmst_menu_kode = decrypt(object.getString("mst_menu_kode"), Key.key);
                            String mmst_menu_grup = decrypt(object.getString("mst_menu_grup"), Key.key);
                            String mmst_menu_nama = decrypt(object.getString("mst_menu_nama"), Key.key);
                            String mmst_menu_tipe = decrypt(object.getString("mst_menu_tipe"), Key.key);
                            String mmst_menu_link = decrypt(object.getString("mst_menu_link"), Key.key);
                            String mmst_menu_icon = decrypt(object.getString("mst_menu_icon"), Key.key);
                            String mmst_menu_urutan = decrypt(object.getString("mst_menu_urutan"), Key.key);
                            String mmst_menu_notasi = decrypt(object.getString("mst_menu_notasi"), Key.key);
                            String mmst_menu_keterangan = decrypt(object.getString("mst_menu_keterangan"), Key.key);
                            String mmst_menu_status = decrypt(object.getString("mst_menu_status"), Key.key);

                            MenuListModel menuListModel = new MenuListModel();
                            menuListModel.setMst_menu_id(mmst_menu_id);
                            menuListModel.setMst_menu_kode(mmst_menu_kode);
                            menuListModel.setMst_menu_grup(mmst_menu_grup);
                            menuListModel.setMst_menu_nama(mmst_menu_nama);
                            menuListModel.setMst_menu_tipe(mmst_menu_tipe);
                            menuListModel.setMst_menu_link(mmst_menu_link);
                            menuListModel.setMst_menu_icon(mmst_menu_icon);
                            menuListModel.setMst_menu_urutan(mmst_menu_urutan);
                            menuListModel.setMst_menu_notasi(mmst_menu_notasi);
                            menuListModel.setMst_menu_keterangan(mmst_menu_keterangan);
                            menuListModel.setMst_menu_status(mmst_menu_status);

                            menuIsiUlangListModels.add(menuListModel);

                            menuIsiUlangListAdapter = new MenuListAdapter(menuIsiUlangListModels, getActivity());
                            menuIsiUlangListAdapter.notifyDataSetChanged();

                            recyclerview_isi_ulang.setLayoutManager(new GridLayoutManager(getActivity(), 4, GridLayoutManager.VERTICAL, false));
                            recyclerview_isi_ulang.setItemAnimator(new DefaultItemAnimator());
                            recyclerview_isi_ulang.setAdapter(menuIsiUlangListAdapter);
                        }

                        recyclerview_isi_ulang.setVisibility(View.VISIBLE);
                        shimmer_isi_ulang.setVisibility(View.GONE);
                        shimmer_isi_ulang.stopShimmer();

                    }

                } catch (UnsupportedEncodingException | JSONException e) {
                    e.printStackTrace();
                    FirebaseCrashlytics.getInstance().recordException(e);
                }
            }

        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                error.printStackTrace();
                FirebaseCrashlytics.getInstance().recordException(error);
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

        request.setRetryPolicy(new DefaultRetryPolicy(500000, DefaultRetryPolicy.DEFAULT_MAX_RETRIES, DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));

        if (requestQueue == null) {
            requestQueue = Volley.newRequestQueue(getActivity());
        }
        requestQueue.add(request);
    }

    private void aksi_menu_bayar_tagihan() {
        //GENERATE TOKEN BAREAR
        final String str_token_bearer = Bearer.generateToken();

        recyclerview_bayar_tagihan.setVisibility(View.GONE);
        shimmer_bayar_tagihan.setVisibility(View.VISIBLE);
        shimmer_bayar_tagihan.startShimmer();

        Cache request = new Cache(Request.Method.POST, Server.api_home_activity_bayar_tagihan, new Response.Listener<NetworkResponse>() {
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

                        int sizet = menuBayarTagihanListModels.size();
                        if (sizet > 0) {
                            menuBayarTagihanListModels.clear();
                        }

                        JSONArray jsonArray = jsonObjectData.getJSONArray("menu");
                        for (int i = 0; i < jsonArray.length(); i++) {
                            JSONObject object = jsonArray.getJSONObject(i);

                            String mmst_menu_id = decrypt(object.getString("mst_menu_id"), Key.key);
                            String mmst_menu_kode = decrypt(object.getString("mst_menu_kode"), Key.key);
                            String mmst_menu_grup = decrypt(object.getString("mst_menu_grup"), Key.key);
                            String mmst_menu_nama = decrypt(object.getString("mst_menu_nama"), Key.key);
                            String mmst_menu_tipe = decrypt(object.getString("mst_menu_tipe"), Key.key);
                            String mmst_menu_link = decrypt(object.getString("mst_menu_link"), Key.key);
                            String mmst_menu_icon = decrypt(object.getString("mst_menu_icon"), Key.key);
                            String mmst_menu_urutan = decrypt(object.getString("mst_menu_urutan"), Key.key);
                            String mmst_menu_notasi = decrypt(object.getString("mst_menu_notasi"), Key.key);
                            String mmst_menu_keterangan = decrypt(object.getString("mst_menu_keterangan"), Key.key);
                            String mmst_menu_status = decrypt(object.getString("mst_menu_status"), Key.key);

                            MenuListModel menuListModel = new MenuListModel();
                            menuListModel.setMst_menu_id(mmst_menu_id);
                            menuListModel.setMst_menu_kode(mmst_menu_kode);
                            menuListModel.setMst_menu_grup(mmst_menu_grup);
                            menuListModel.setMst_menu_nama(mmst_menu_nama);
                            menuListModel.setMst_menu_tipe(mmst_menu_tipe);
                            menuListModel.setMst_menu_link(mmst_menu_link);
                            menuListModel.setMst_menu_icon(mmst_menu_icon);
                            menuListModel.setMst_menu_urutan(mmst_menu_urutan);
                            menuListModel.setMst_menu_notasi(mmst_menu_notasi);
                            menuListModel.setMst_menu_keterangan(mmst_menu_keterangan);
                            menuListModel.setMst_menu_status(mmst_menu_status);

                            menuBayarTagihanListModels.add(menuListModel);

                            menuBayarTagihanListAdapter = new MenuListAdapter(menuBayarTagihanListModels, getActivity());
                            menuBayarTagihanListAdapter.notifyDataSetChanged();

                            recyclerview_bayar_tagihan.setLayoutManager(new GridLayoutManager(getActivity(), 4, GridLayoutManager.VERTICAL, false));
                            recyclerview_bayar_tagihan.setItemAnimator(new DefaultItemAnimator());
                            recyclerview_bayar_tagihan.setAdapter(menuBayarTagihanListAdapter);
                        }

                        recyclerview_bayar_tagihan.setVisibility(View.VISIBLE);
                        shimmer_bayar_tagihan.setVisibility(View.GONE);
                        shimmer_bayar_tagihan.stopShimmer();

                    }

                } catch (UnsupportedEncodingException | JSONException e) {
                    e.printStackTrace();
                    FirebaseCrashlytics.getInstance().recordException(e);
                }
            }

        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                error.printStackTrace();
                FirebaseCrashlytics.getInstance().recordException(error);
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

        request.setRetryPolicy(new DefaultRetryPolicy(500000, DefaultRetryPolicy.DEFAULT_MAX_RETRIES, DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));

        if (requestQueue == null) {
            requestQueue = Volley.newRequestQueue(getActivity());
        }
        requestQueue.add(request);
    }

    private void aksi_menu_dompet_digital() {
        //GENERATE TOKEN BAREAR
        final String str_token_bearer = Bearer.generateToken();

        recyclerview_dompet_digital.setVisibility(View.GONE);
        shimmer_dompet_digital.setVisibility(View.VISIBLE);
        shimmer_dompet_digital.startShimmer();

        Cache request = new Cache(Request.Method.POST, Server.api_home_activity_dompet_digital, new Response.Listener<NetworkResponse>() {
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

                        int sizet = menuDompetDigitalListModels.size();
                        if (sizet > 0) {
                            menuDompetDigitalListModels.clear();
                        }

                        JSONArray jsonArray = jsonObjectData.getJSONArray("menu");
                        for (int i = 0; i < jsonArray.length(); i++) {
                            JSONObject object = jsonArray.getJSONObject(i);

                            String mmst_menu_id = decrypt(object.getString("mst_menu_id"), Key.key);
                            String mmst_menu_kode = decrypt(object.getString("mst_menu_kode"), Key.key);
                            String mmst_menu_grup = decrypt(object.getString("mst_menu_grup"), Key.key);
                            String mmst_menu_nama = decrypt(object.getString("mst_menu_nama"), Key.key);
                            String mmst_menu_tipe = decrypt(object.getString("mst_menu_tipe"), Key.key);
                            String mmst_menu_link = decrypt(object.getString("mst_menu_link"), Key.key);
                            String mmst_menu_icon = decrypt(object.getString("mst_menu_icon"), Key.key);
                            String mmst_menu_urutan = decrypt(object.getString("mst_menu_urutan"), Key.key);
                            String mmst_menu_notasi = decrypt(object.getString("mst_menu_notasi"), Key.key);
                            String mmst_menu_keterangan = decrypt(object.getString("mst_menu_keterangan"), Key.key);
                            String mmst_menu_status = decrypt(object.getString("mst_menu_status"), Key.key);

                            MenuListModel menuListModel = new MenuListModel();
                            menuListModel.setMst_menu_id(mmst_menu_id);
                            menuListModel.setMst_menu_kode(mmst_menu_kode);
                            menuListModel.setMst_menu_grup(mmst_menu_grup);
                            menuListModel.setMst_menu_nama(mmst_menu_nama);
                            menuListModel.setMst_menu_tipe(mmst_menu_tipe);
                            menuListModel.setMst_menu_link(mmst_menu_link);
                            menuListModel.setMst_menu_icon(mmst_menu_icon);
                            menuListModel.setMst_menu_urutan(mmst_menu_urutan);
                            menuListModel.setMst_menu_notasi(mmst_menu_notasi);
                            menuListModel.setMst_menu_keterangan(mmst_menu_keterangan);
                            menuListModel.setMst_menu_status(mmst_menu_status);

                            menuDompetDigitalListModels.add(menuListModel);

                            menuDompetDigitalListAdapter = new MenuListAdapter(menuDompetDigitalListModels, getActivity());
                            menuDompetDigitalListAdapter.notifyDataSetChanged();

                            recyclerview_dompet_digital.setLayoutManager(new GridLayoutManager(getActivity(), 4, GridLayoutManager.VERTICAL, false));
                            recyclerview_dompet_digital.setItemAnimator(new DefaultItemAnimator());
                            recyclerview_dompet_digital.setAdapter(menuDompetDigitalListAdapter);
                        }

                        recyclerview_dompet_digital.setVisibility(View.VISIBLE);
                        shimmer_dompet_digital.setVisibility(View.GONE);
                        shimmer_dompet_digital.stopShimmer();

                    }

                } catch (UnsupportedEncodingException | JSONException e) {
                    e.printStackTrace();
                    FirebaseCrashlytics.getInstance().recordException(e);
                }
            }

        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                error.printStackTrace();
                FirebaseCrashlytics.getInstance().recordException(error);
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

        request.setRetryPolicy(new DefaultRetryPolicy(500000, DefaultRetryPolicy.DEFAULT_MAX_RETRIES, DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));

        if (requestQueue == null) {
            requestQueue = Volley.newRequestQueue(getActivity());
        }
        requestQueue.add(request);
    }

    private void aksi_menu_saldo_driver() {
        //GENERATE TOKEN BAREAR
        final String str_token_bearer = Bearer.generateToken();

        recyclerview_saldo_driver.setVisibility(View.GONE);
        shimmer_saldo_driver.setVisibility(View.VISIBLE);
        shimmer_saldo_driver.startShimmer();

        Cache request = new Cache(Request.Method.POST, Server.api_home_activity_saldo_driver, new Response.Listener<NetworkResponse>() {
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

                        int sizet = menuSaldoDriverListModels.size();
                        if (sizet > 0) {
                            menuSaldoDriverListModels.clear();
                        }

                        JSONArray jsonArray = jsonObjectData.getJSONArray("menu");
                        for (int i = 0; i < jsonArray.length(); i++) {
                            JSONObject object = jsonArray.getJSONObject(i);

                            String mmst_menu_id = decrypt(object.getString("mst_menu_id"), Key.key);
                            String mmst_menu_kode = decrypt(object.getString("mst_menu_kode"), Key.key);
                            String mmst_menu_grup = decrypt(object.getString("mst_menu_grup"), Key.key);
                            String mmst_menu_nama = decrypt(object.getString("mst_menu_nama"), Key.key);
                            String mmst_menu_tipe = decrypt(object.getString("mst_menu_tipe"), Key.key);
                            String mmst_menu_link = decrypt(object.getString("mst_menu_link"), Key.key);
                            String mmst_menu_icon = decrypt(object.getString("mst_menu_icon"), Key.key);
                            String mmst_menu_urutan = decrypt(object.getString("mst_menu_urutan"), Key.key);
                            String mmst_menu_notasi = decrypt(object.getString("mst_menu_notasi"), Key.key);
                            String mmst_menu_keterangan = decrypt(object.getString("mst_menu_keterangan"), Key.key);
                            String mmst_menu_status = decrypt(object.getString("mst_menu_status"), Key.key);

                            MenuListModel menuListModel = new MenuListModel();
                            menuListModel.setMst_menu_id(mmst_menu_id);
                            menuListModel.setMst_menu_kode(mmst_menu_kode);
                            menuListModel.setMst_menu_grup(mmst_menu_grup);
                            menuListModel.setMst_menu_nama(mmst_menu_nama);
                            menuListModel.setMst_menu_tipe(mmst_menu_tipe);
                            menuListModel.setMst_menu_link(mmst_menu_link);
                            menuListModel.setMst_menu_icon(mmst_menu_icon);
                            menuListModel.setMst_menu_urutan(mmst_menu_urutan);
                            menuListModel.setMst_menu_notasi(mmst_menu_notasi);
                            menuListModel.setMst_menu_keterangan(mmst_menu_keterangan);
                            menuListModel.setMst_menu_status(mmst_menu_status);

                            menuSaldoDriverListModels.add(menuListModel);

                            menuSaldoDriverListAdapter = new MenuListAdapter(menuSaldoDriverListModels, getActivity());
                            menuSaldoDriverListAdapter.notifyDataSetChanged();

                            recyclerview_saldo_driver.setLayoutManager(new GridLayoutManager(getActivity(), 4, GridLayoutManager.VERTICAL, false));
                            recyclerview_saldo_driver.setItemAnimator(new DefaultItemAnimator());
                            recyclerview_saldo_driver.setAdapter(menuSaldoDriverListAdapter);
                        }

                        recyclerview_saldo_driver.setVisibility(View.VISIBLE);
                        shimmer_saldo_driver.setVisibility(View.GONE);
                        shimmer_saldo_driver.stopShimmer();

                    }

                } catch (UnsupportedEncodingException | JSONException e) {
                    e.printStackTrace();
                    FirebaseCrashlytics.getInstance().recordException(e);
                }
            }

        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                error.printStackTrace();
                FirebaseCrashlytics.getInstance().recordException(error);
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

        request.setRetryPolicy(new DefaultRetryPolicy(500000, DefaultRetryPolicy.DEFAULT_MAX_RETRIES, DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));

        if (requestQueue == null) {
            requestQueue = Volley.newRequestQueue(getActivity());
        }
        requestQueue.add(request);
    }

    private void aksi_menu_voucher() {
        //GENERATE TOKEN BAREAR
        final String str_token_bearer = Bearer.generateToken();

        recyclerview_voucher.setVisibility(View.GONE);
        shimmer_voucher.setVisibility(View.VISIBLE);
        shimmer_voucher.startShimmer();

        Cache request = new Cache(Request.Method.POST, Server.api_home_activity_voucher, new Response.Listener<NetworkResponse>() {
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

                        int sizet = menuVoucherListModels.size();
                        if (sizet > 0) {
                            menuVoucherListModels.clear();
                        }

                        JSONArray jsonArray = jsonObjectData.getJSONArray("menu");
                        for (int i = 0; i < jsonArray.length(); i++) {
                            JSONObject object = jsonArray.getJSONObject(i);

                            String mmst_menu_id = decrypt(object.getString("mst_menu_id"), Key.key);
                            String mmst_menu_kode = decrypt(object.getString("mst_menu_kode"), Key.key);
                            String mmst_menu_grup = decrypt(object.getString("mst_menu_grup"), Key.key);
                            String mmst_menu_nama = decrypt(object.getString("mst_menu_nama"), Key.key);
                            String mmst_menu_tipe = decrypt(object.getString("mst_menu_tipe"), Key.key);
                            String mmst_menu_link = decrypt(object.getString("mst_menu_link"), Key.key);
                            String mmst_menu_icon = decrypt(object.getString("mst_menu_icon"), Key.key);
                            String mmst_menu_urutan = decrypt(object.getString("mst_menu_urutan"), Key.key);
                            String mmst_menu_notasi = decrypt(object.getString("mst_menu_notasi"), Key.key);
                            String mmst_menu_keterangan = decrypt(object.getString("mst_menu_keterangan"), Key.key);
                            String mmst_menu_status = decrypt(object.getString("mst_menu_status"), Key.key);

                            MenuListModel menuListModel = new MenuListModel();
                            menuListModel.setMst_menu_id(mmst_menu_id);
                            menuListModel.setMst_menu_kode(mmst_menu_kode);
                            menuListModel.setMst_menu_grup(mmst_menu_grup);
                            menuListModel.setMst_menu_nama(mmst_menu_nama);
                            menuListModel.setMst_menu_tipe(mmst_menu_tipe);
                            menuListModel.setMst_menu_link(mmst_menu_link);
                            menuListModel.setMst_menu_icon(mmst_menu_icon);
                            menuListModel.setMst_menu_urutan(mmst_menu_urutan);
                            menuListModel.setMst_menu_notasi(mmst_menu_notasi);
                            menuListModel.setMst_menu_keterangan(mmst_menu_keterangan);
                            menuListModel.setMst_menu_status(mmst_menu_status);

                            menuVoucherListModels.add(menuListModel);

                            menuVoucherListAdapter = new MenuListAdapter(menuVoucherListModels, getActivity());
                            menuVoucherListAdapter.notifyDataSetChanged();

                            recyclerview_voucher.setLayoutManager(new GridLayoutManager(getActivity(), 4, GridLayoutManager.VERTICAL, false));
                            recyclerview_voucher.setItemAnimator(new DefaultItemAnimator());
                            recyclerview_voucher.setAdapter(menuVoucherListAdapter);
                        }

                        recyclerview_voucher.setVisibility(View.VISIBLE);
                        shimmer_voucher.setVisibility(View.GONE);
                        shimmer_voucher.stopShimmer();

                    }

                } catch (UnsupportedEncodingException | JSONException e) {
                    e.printStackTrace();
                    FirebaseCrashlytics.getInstance().recordException(e);
                }
            }

        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                error.printStackTrace();
                FirebaseCrashlytics.getInstance().recordException(error);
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

        request.setRetryPolicy(new DefaultRetryPolicy(500000, DefaultRetryPolicy.DEFAULT_MAX_RETRIES, DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));

        if (requestQueue == null) {
            requestQueue = Volley.newRequestQueue(getActivity());
        }
        requestQueue.add(request);
    }

    private void aksi_menu_uang_elektronik() {
        //GENERATE TOKEN BAREAR
        final String str_token_bearer = Bearer.generateToken();

        recyclerview_uang_elektronik.setVisibility(View.GONE);
        shimmer_uang_elektronik.setVisibility(View.VISIBLE);
        shimmer_uang_elektronik.startShimmer();

        Cache request = new Cache(Request.Method.POST, Server.api_home_activity_uang_elektronik, new Response.Listener<NetworkResponse>() {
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

                        int sizet = menuUangElektronikListModels.size();
                        if (sizet > 0) {
                            menuUangElektronikListModels.clear();
                        }

                        JSONArray jsonArray = jsonObjectData.getJSONArray("menu");
                        for (int i = 0; i < jsonArray.length(); i++) {
                            JSONObject object = jsonArray.getJSONObject(i);

                            String mmst_menu_id = decrypt(object.getString("mst_menu_id"), Key.key);
                            String mmst_menu_kode = decrypt(object.getString("mst_menu_kode"), Key.key);
                            String mmst_menu_grup = decrypt(object.getString("mst_menu_grup"), Key.key);
                            String mmst_menu_nama = decrypt(object.getString("mst_menu_nama"), Key.key);
                            String mmst_menu_tipe = decrypt(object.getString("mst_menu_tipe"), Key.key);
                            String mmst_menu_link = decrypt(object.getString("mst_menu_link"), Key.key);
                            String mmst_menu_icon = decrypt(object.getString("mst_menu_icon"), Key.key);
                            String mmst_menu_urutan = decrypt(object.getString("mst_menu_urutan"), Key.key);
                            String mmst_menu_notasi = decrypt(object.getString("mst_menu_notasi"), Key.key);
                            String mmst_menu_keterangan = decrypt(object.getString("mst_menu_keterangan"), Key.key);
                            String mmst_menu_status = decrypt(object.getString("mst_menu_status"), Key.key);

                            MenuListModel menuListModel = new MenuListModel();
                            menuListModel.setMst_menu_id(mmst_menu_id);
                            menuListModel.setMst_menu_kode(mmst_menu_kode);
                            menuListModel.setMst_menu_grup(mmst_menu_grup);
                            menuListModel.setMst_menu_nama(mmst_menu_nama);
                            menuListModel.setMst_menu_tipe(mmst_menu_tipe);
                            menuListModel.setMst_menu_link(mmst_menu_link);
                            menuListModel.setMst_menu_icon(mmst_menu_icon);
                            menuListModel.setMst_menu_urutan(mmst_menu_urutan);
                            menuListModel.setMst_menu_notasi(mmst_menu_notasi);
                            menuListModel.setMst_menu_keterangan(mmst_menu_keterangan);
                            menuListModel.setMst_menu_status(mmst_menu_status);

                            menuUangElektronikListModels.add(menuListModel);

                            menuUangElektronikListAdapter = new MenuListAdapter(menuUangElektronikListModels, getActivity());
                            menuUangElektronikListAdapter.notifyDataSetChanged();

                            recyclerview_uang_elektronik.setLayoutManager(new GridLayoutManager(getActivity(), 4, GridLayoutManager.VERTICAL, false));
                            recyclerview_uang_elektronik.setItemAnimator(new DefaultItemAnimator());
                            recyclerview_uang_elektronik.setAdapter(menuUangElektronikListAdapter);
                        }

                        recyclerview_uang_elektronik.setVisibility(View.VISIBLE);
                        shimmer_uang_elektronik.setVisibility(View.GONE);
                        shimmer_uang_elektronik.stopShimmer();

                    }

                } catch (UnsupportedEncodingException | JSONException e) {
                    e.printStackTrace();
                    FirebaseCrashlytics.getInstance().recordException(e);
                }
            }

        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                error.printStackTrace();
                FirebaseCrashlytics.getInstance().recordException(error);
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

        request.setRetryPolicy(new DefaultRetryPolicy(500000, DefaultRetryPolicy.DEFAULT_MAX_RETRIES, DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));

        if (requestQueue == null) {
            requestQueue = Volley.newRequestQueue(getActivity());
        }
        requestQueue.add(request);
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

    public void dialog_riwayat() {
        try {
            if (bottomSheetDialog != null) {
                bottomSheetDialog.dismiss();
            }

            bottomSheetView = getLayoutInflater().inflate(R.layout.info_riwayat, null);
            bottomSheetDialog = new BottomSheetDialog(requireContext());
            bottomSheetDialog.setContentView(bottomSheetView);
            bottomSheetBehavior = BottomSheetBehavior.from((View) bottomSheetView.getParent());
            bottomSheetBehavior.setBottomSheetCallback(bottomSheetCallback);

            LinearLayout linear_riwayat_saldo = bottomSheetView.findViewById(R.id.linear_riwayat_saldo);
            LinearLayout linear_riwayat_transaksi = bottomSheetView.findViewById(R.id.linear_riwayat_transaksi);

            linear_riwayat_saldo.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        bottomSheetDialog.dismiss();
                        Intent intent = new Intent(getActivity(), SaldoActivity.class);
                        if (Build.VERSION.SDK_INT > 23) {
                            startActivity(intent);
                            getActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        } else {
                            startActivity(intent);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }
            });

            linear_riwayat_transaksi.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        bottomSheetDialog.dismiss();
                        Intent intent = new Intent(getActivity(), TransaksiRiwayatActivity.class);
                        if (Build.VERSION.SDK_INT > 23) {
                            startActivity(intent);
                            getActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        } else {
                            startActivity(intent);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }
            });

            bottomSheetDialog.setCancelable(true);
            bottomSheetDialog.show();
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }
    }

    public void dialog_transfer() {
        try {
            if (bottomSheetDialog != null) {
                bottomSheetDialog.dismiss();
            }

            bottomSheetView = getLayoutInflater().inflate(R.layout.info_transfer, null);
            bottomSheetDialog = new BottomSheetDialog(requireContext());
            bottomSheetDialog.setContentView(bottomSheetView);
            bottomSheetBehavior = BottomSheetBehavior.from((View) bottomSheetView.getParent());
            bottomSheetBehavior.setBottomSheetCallback(bottomSheetCallback);

            LinearLayout linear_transfer_pengguna = bottomSheetView.findViewById(R.id.linear_transfer_pengguna);
            LinearLayout linear_transfer_bank = bottomSheetView.findViewById(R.id.linear_transfer_bank);

            linear_transfer_pengguna.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        bottomSheetDialog.dismiss();
                        Intent intent = new Intent(getActivity(), TransferMasukkanActivity.class);
                        if (Build.VERSION.SDK_INT > 23) {
                            startActivity(intent);
                            getActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        } else {
                            startActivity(intent);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }
            });

            linear_transfer_bank.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        bottomSheetDialog.dismiss();
                        Intent intent = new Intent(getActivity(), TransferBankMasukkanActivity.class);
                        if (Build.VERSION.SDK_INT > 23) {
                            startActivity(intent);
                            getActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        } else {
                            startActivity(intent);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }
            });

            bottomSheetDialog.setCancelable(true);
            bottomSheetDialog.show();
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }
    }

    public void dialog_deposit() {
        try {
            if (bottomSheetDialog != null) {
                bottomSheetDialog.dismiss();
            }

            bottomSheetView = getLayoutInflater().inflate(R.layout.info_deposit, null);
            bottomSheetDialog = new BottomSheetDialog(requireContext());
            bottomSheetDialog.setContentView(bottomSheetView);
            bottomSheetBehavior = BottomSheetBehavior.from((View) bottomSheetView.getParent());
            bottomSheetBehavior.setBottomSheetCallback(bottomSheetCallback);

            LinearLayout linear_transfer_bank = bottomSheetView.findViewById(R.id.linear_transfer_bank);
            LinearLayout linear_virtual_account = bottomSheetView.findViewById(R.id.linear_virtual_account);

            linear_transfer_bank.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        bottomSheetDialog.dismiss();
                        Intent intent = new Intent(getActivity(), com.wakafcorner.pro.DepositActivity.DepositManual.DepositMasukkanActivity.class);
                        if (Build.VERSION.SDK_INT > 23) {
                            startActivity(intent);
                            getActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        } else {
                            startActivity(intent);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }
            });

            linear_virtual_account.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        bottomSheetDialog.dismiss();
                        Intent intent = new Intent(getActivity(), com.wakafcorner.pro.DepositActivity.DepositMasukkanActivity.class);
                        if (Build.VERSION.SDK_INT > 23) {
                            startActivity(intent);
                            getActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        } else {
                            startActivity(intent);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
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
