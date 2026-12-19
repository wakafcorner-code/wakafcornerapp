package com.wakafcorner.pro.Voucher.TelkomselActivity.TelkomselOmni;

import static com.wakafcorner.pro.Utility.Hash.decrypt;
import static com.wakafcorner.pro.Utility.Hash.encrypt;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.InsetDrawable;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.android.volley.AuthFailureError;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.gms.security.ProviderInstaller;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.Utility.Bearer;
import com.wakafcorner.pro.Utility.Key;
import com.wakafcorner.pro.Utility.Server;
import com.wakafcorner.pro.Utility.Session;
import com.wakafcorner.pro.Voucher.TelkomselActivity.TelkomselRincianActivity;
import com.wakafcorner.pro.Voucher.TelkomselActivity.TelkomselRiwayatActvity.TelkomselRiwayatActivity;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TelkomselOmniPilihan extends AppCompatActivity {

    //REQUEST
    RequestQueue requestQueue;

    //SESSION MANAGER
    Session session;

    //STRING SESSION
    String str_mst_user_kode;
    String str_mst_user_nama_lengkap;
    String str_mst_user_nomor_hp;
    String str_mst_user_email;
    String str_mst_user_token;
    String str_mst_user_zona_waktu;
    String str_mst_user_status;

    //STRING MENU
    String str_mst_menu_kode;
    String str_mst_menu_nama;
    String str_mst_menu_keterangan;
    String str_mst_menu_notasi;

    //VARIABLE
    LinearLayout linear_background;
    LinearLayout linear_toolbar;
    LinearLayout linear_tutup;
    LinearLayout linear_riwayat;
    WebView webview_omni;
    SwipeRefreshLayout swipe_omni_pilihan;

    private Context mContext;

    public boolean isNetworkConnected(Context context) {
        ConnectivityManager cm = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
        if (cm != null) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                NetworkCapabilities capabilities = cm.getNetworkCapabilities(cm.getActiveNetwork());
                return capabilities != null &&
                        (capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) ||
                                capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR));
            } else {
                NetworkInfo activeNetworkInfo = cm.getActiveNetworkInfo();
                return activeNetworkInfo != null && activeNetworkInfo.isConnected();
            }
        }
        return false;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_omni_pilihan);

        mContext = TelkomselOmniPilihan.this;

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

            ProviderInstaller.installIfNeeded(TelkomselOmniPilihan.this);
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

        try {
            final HashMap<String, String> user = session.getUserDetail();
            str_mst_user_kode = decrypt(user.get(session.MST_USER_KODE), Key.key);
            str_mst_user_nama_lengkap = decrypt(user.get(session.MST_USER_NAMA_LENGKAP), Key.key);
            str_mst_user_nomor_hp =  decrypt(user.get(session.MST_USER_NOMOR_HP), Key.key);
            str_mst_user_email = decrypt(user.get(session.MST_USER_EMAIL), Key.key);
            str_mst_user_token = decrypt(user.get(session.MST_USER_TOKEN), Key.key);
            str_mst_user_zona_waktu = decrypt(user.get(session.MST_USER_ZONA_WAKTU), Key.key);
            str_mst_user_status = decrypt(user.get(session.MST_USER_STATUS), Key.key);
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }

        //VARIABLE PILIHAN
        webview_omni = findViewById(R.id.webview_omni);
        swipe_omni_pilihan = findViewById(R.id.swipe_omni_pilihan);

        //GET INTENT STRING
        try {
            str_mst_menu_kode = getIntent().getStringExtra("mst_menu_kode");
            str_mst_menu_nama = getIntent().getStringExtra("mst_menu_nama");
            str_mst_menu_keterangan = getIntent().getStringExtra("mst_menu_keterangan");
            str_mst_menu_notasi = getIntent().getStringExtra("mst_menu_notasi");
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }

        try {
            //VARIABLE TOOLBAR
            linear_background = findViewById(R.id.linear_background);
            linear_toolbar = findViewById(R.id.linear_toolbar);
            linear_tutup = findViewById(R.id.linear_tutup);
            linear_riwayat = findViewById(R.id.linear_riwayat);

            try {
                if (Build.VERSION.SDK_INT >= 21) {
                    @SuppressLint("InternalInsetResource")
                    int resourceId = getResources().getIdentifier("status_bar_height", "dimen", "android");
                    if (resourceId > 0) {
                        int result = getResources().getDimensionPixelSize(resourceId);

                        //ATUR MARGIN STATUS BAR
                        FrameLayout.LayoutParams statusparams = new FrameLayout.LayoutParams(
                                LinearLayout.LayoutParams.MATCH_PARENT,
                                LinearLayout.LayoutParams.WRAP_CONTENT
                        );
                        statusparams.setMargins(0, result, 0, 0);
                        linear_toolbar.setLayoutParams(statusparams);

                        //ATUR MARGIN BACKGROUND
                        int height = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 50, getResources().getDisplayMetrics());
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

            //ACTION
            linear_tutup.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    onBackPressed();
                }
            });

            linear_riwayat.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        Intent intent = new Intent(TelkomselOmniPilihan.this, TelkomselRiwayatActivity.class);
                        if (Build.VERSION.SDK_INT > 23) {
                            startActivity(intent);
                            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        } else {
                            startActivity(intent);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }
            });

            try {

                if (!isNetworkConnected(TelkomselOmniPilihan.this)) {
                    webview_omni.loadUrl("file:///android_asset/error.html");
                    dialog_koneksiterputus();
                } else {
                    webview_omni.loadUrl(Server.api_omni_telkomsel_shop);
                }

                //PENGATURAN WEBVIEW
                WebSettings webSettings = webview_omni.getSettings();
                webSettings.setJavaScriptEnabled(true);
                webSettings.setDomStorageEnabled(true);
                webSettings.setCacheMode(WebSettings.LOAD_CACHE_ELSE_NETWORK);
                webSettings.setTextZoom(100);
                webSettings.setSupportZoom(false);
                webSettings.setBuiltInZoomControls(false);
                webSettings.setDisplayZoomControls(false);
                webSettings.setLoadWithOverviewMode(true);
                webSettings.setUseWideViewPort(true);
                webSettings.setDatabaseEnabled(true);

                webview_omni.setWebViewClient(new WebViewClient() {
                    @Override
                    public void onPageStarted(WebView view, String url, Bitmap favicon) {
                        super.onPageStarted(view, url, favicon);
                        swipe_omni_pilihan.setRefreshing(true);
                    }

                    @Override
                    public void onPageFinished(WebView view, String url) {
                        super.onPageFinished(view, url);
                        swipe_omni_pilihan.setRefreshing(false);
                    }

                    @Override
                    public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
                        swipe_omni_pilihan.setRefreshing(false);
                        webview_omni.loadUrl("file:///android_asset/error.html");
                    }

                    @Override
                    public void onReceivedSslError(WebView view, final SslErrorHandler handler, SslError error) {
                        Log.e("WEBVIEW_SSL", "Error: " + error.toString());

                        String url = view.getUrl();
                        String host = null;
                        try {
                            if (url != null) host = Uri.parse(url).getHost();
                        } catch (Exception e) {
                            host = null;
                        }

                        // Hanya proceed kalau host mengandung telkomsel.com
                        if (host != null && host.endsWith("telkomsel.com")) {
                            // opsional: tampilkan dialog konfirmasi ke user (lebih aman)
                            AlertDialog dialog = new AlertDialog.Builder(mContext)
                                    .setTitle("Sambungan Aman?")
                                    .setMessage("Kami menemukan masalah verifikasi sertifikat untuk telkomsel.com.\n\n" +
                                            "Untuk melanjutkan ke halaman Telkomsel, tekan Lanjutkan. (Hanya untuk domain ini)")
                                    .setPositiveButton("Lanjutkan", (d, which) -> handler.proceed())
                                    .setNegativeButton("Batal", (d, which) -> handler.cancel())
                                    .setCancelable(true)
                                    .create();

                            dialog.show();

                            int colorPositive = ContextCompat.getColor(mContext, R.color.biru);
                            int colorNegative = ContextCompat.getColor(mContext, R.color.hitam);

                            dialog.getButton(AlertDialog.BUTTON_POSITIVE).setTextColor(colorPositive);
                            dialog.getButton(AlertDialog.BUTTON_NEGATIVE).setTextColor(colorNegative);
                        } else {
                            // Untuk domain lain, batalkan koneksi
                            handler.cancel();
                        }
                    }
                });

//                final String[] lastProcessedUrl = {""};
//                webview_omni.setWebChromeClient(new WebChromeClient() {
//                    @Override
//                    public void onProgressChanged(WebView view, int newProgress) {
//                        super.onProgressChanged(view, newProgress);
//
//                        String currentUrl = view.getUrl();
//
//                        if (!currentUrl.equals(lastProcessedUrl[0]) && currentUrl.startsWith(Server.api_omni_telkomsel_shop) && currentUrl.contains("/success")) {
//
//                            String[] url_parts = currentUrl.split("/");
//                            String payment_code = url_parts[url_parts.length - 2];
//                            String status = url_parts[url_parts.length - 1];
//
//                            if (status.equals("success")) {
//                                //Log.d("Omni Code", "Payment code: " + payment_code);
//                                aksi_transaksi(payment_code);
//                                webview_omni.loadUrl(Server.api_omni_telkomsel_shop);
//                                lastProcessedUrl[0] = currentUrl;
//                            }
//                        }
//                    }
//                });

                final String[] lastProcessedUrl = {""};
                webview_omni.setWebChromeClient(new WebChromeClient() {
                    @Override
                    public void onProgressChanged(WebView view, int newProgress) {
                        super.onProgressChanged(view, newProgress);

                        String currentUrl = view.getUrl();
                        if (currentUrl == null) return;

                        if (!currentUrl.equals(lastProcessedUrl[0])
                                && currentUrl.startsWith(Server.api_omni_telkomsel_shop)
                                && currentUrl.contains("/success")) {

                            try {
                                Uri uri = Uri.parse(currentUrl);
                                List<String> segments = uri.getPathSegments();

                                // Pastikan ada cukup segmen
                                if (segments.size() >= 2) {
                                    String payment_code = segments.get(segments.size() - 2);
                                    String status = segments.get(segments.size() - 1);

                                    // Sekarang status pasti "success"
                                    if ("success".equalsIgnoreCase(status)) {
                                        aksi_transaksi(payment_code);
                                        webview_omni.loadUrl(Server.api_omni_telkomsel_shop);
                                        lastProcessedUrl[0] = currentUrl;
                                    }
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    }
                });


                //SWIPE REFRESH
                swipe_omni_pilihan.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
                    @Override
                    public void onRefresh() {
                        if (!isNetworkConnected(TelkomselOmniPilihan.this)) {
                            webview_omni.loadUrl("file:///android_asset/error.html");
                            dialog_koneksiterputus();
                        } else {
                            webview_omni.loadUrl(Server.api_omni_telkomsel_shop);
                        }
                    }
                });

            } catch (Exception e) {
                e.printStackTrace();
                FirebaseCrashlytics.getInstance();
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

    private void aksi_transaksi(String v_mst_kode_bayar) {
        try {
            //GENERATE TOKEN BAREAR
            final String str_token_bearer = Bearer.generateToken();

            //LOADING
            alert_loading();

            //VOUCHER TELKOMSEL
            final String v_mst_voucher_telkomsel_kode = encrypt(str_mst_menu_kode, Key.key);
            final String v_mst_voucher_telkomsel_kategori = encrypt(str_mst_menu_nama, Key.key);
            final String v_mst_voucher_telkomsel_nomor = encrypt(v_mst_kode_bayar, Key.key);
            final String v_mst_voucher_telkomsel_keterangan = encrypt(str_mst_menu_keterangan, Key.key);
            final String v_mst_voucher_telkomsel_notasi = encrypt(str_mst_menu_notasi, Key.key);

            StringRequest stringRequest = new StringRequest(Request.Method.POST, Server.api_omni_activity_rincian,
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

                                //TRANSAKSI BERHASIL
                                if (status.equals("11")) {
                                    jsonObjectData = new JSONObject(data);
                                    String token = decrypt(jsonObjectData.getString("token"), Key.keytoken);
                                    String value = decrypt(jsonObjectData.getString("value"), token);
                                    jsonObjectData = new JSONObject(value);

                                    JSONArray jsonArray = jsonObjectData.getJSONArray("telkomsel");
                                    for (int i = 0; i < jsonArray.length(); i++) {
                                        JSONObject object = jsonArray.getJSONObject(i);
                                        String mtrx_voucher_telkomsel_kode = decrypt(object.getString("trx_voucher_telkomsel_kode").trim(), Key.key);
                                        String mmst_voucher_telkomsel_kode = decrypt(object.getString("mst_voucher_telkomsel_kode").trim(), Key.key);
                                        String mmst_voucher_telkomsel_kategori = decrypt(object.getString("mst_voucher_telkomsel_kategori").trim(), Key.key);
                                        String mmst_voucher_telkomsel_nomor = decrypt(object.getString("mst_voucher_telkomsel_nomor").trim(), Key.key);
                                        String mmst_voucher_telkomsel_nama = decrypt(object.getString("mst_voucher_telkomsel_nama").trim(), Key.key);
                                        String mmst_voucher_telkomsel_keterangan = decrypt(object.getString("mst_voucher_telkomsel_keterangan").trim(), Key.key);
                                        String mmst_voucher_telkomsel_notasi = decrypt(object.getString("mst_voucher_telkomsel_notasi").trim(), Key.key);
                                        String mmst_voucher_telkomsel_harga = decrypt(object.getString("mst_voucher_telkomsel_harga").trim(), Key.key);
                                        String mmst_voucher_telkomsel_admin = decrypt(object.getString("mst_voucher_telkomsel_admin").trim(), Key.key);
                                        String mmst_voucher_telkomsel_total = decrypt(object.getString("mst_voucher_telkomsel_total").trim(), Key.key);
                                        String mmst_voucher_telkomsel_poin = decrypt(object.getString("mst_voucher_telkomsel_poin").trim(), Key.key);
                                        try {
                                            Intent intent = new Intent(mContext, TelkomselRincianActivity.class);
                                            intent.putExtra("trx_voucher_telkomsel_kode", mtrx_voucher_telkomsel_kode);
                                            intent.putExtra("mst_voucher_telkomsel_kode", mmst_voucher_telkomsel_kode);
                                            intent.putExtra("trx_voucher_telkomsel_kategori", mmst_voucher_telkomsel_kategori);
                                            intent.putExtra("trx_voucher_telkomsel_nomor", mmst_voucher_telkomsel_nomor);
                                            intent.putExtra("trx_voucher_telkomsel_nama", mmst_voucher_telkomsel_nama);
                                            intent.putExtra("trx_voucher_telkomsel_keterangan", mmst_voucher_telkomsel_keterangan);
                                            intent.putExtra("trx_voucher_telkomsel_notasi", mmst_voucher_telkomsel_notasi);
                                            intent.putExtra("trx_voucher_telkomsel_harga", mmst_voucher_telkomsel_harga);
                                            intent.putExtra("trx_voucher_telkomsel_admin", mmst_voucher_telkomsel_admin);
                                            intent.putExtra("trx_voucher_telkomsel_total", mmst_voucher_telkomsel_total);
                                            intent.putExtra("trx_voucher_telkomsel_poin", mmst_voucher_telkomsel_poin);
                                            if (Build.VERSION.SDK_INT > 23) {
                                                mContext.startActivity(intent);
                                                ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                                            } else {
                                                mContext.startActivity(intent);
                                            }
                                        } catch (Exception e) {
                                            e.printStackTrace();
                                            FirebaseCrashlytics.getInstance().recordException(e);
                                        }
                                    }

                                    alertLoading.dismiss();

                                }

                                //TRANSAKSI GAGAL
                                if (status.equals("22")) {
                                    alertLoading.dismiss();
                                    dialog_error(status, pesan);
                                }

                                //TRANSAKSI GAGAL
                                if (status.equals("33")) {
                                    alertLoading.dismiss();
                                    dialog_error(status, pesan);
                                }

                                //LIMIT TRANSAKSI
                                if (status.equals("002")) {
                                    alertLoading.dismiss();
                                    dialog_error(status, pesan);
                                }

                                //TOKEN INVALID
                                if (status.equals("400")) {
                                    alertLoading.dismiss();
                                    dialog_loginulang(status, pesan);
                                }

                                //PARAMETER TOKEN INVALID
                                if (status.equals("004")) {
                                    alertLoading.dismiss();
                                    dialog_error(status, pesan);
                                }

                            } catch (JSONException e) {
                                alertLoading.dismiss();
                                dialog_koneksiterputus();
                                e.printStackTrace();
                                FirebaseCrashlytics.getInstance().recordException(e);
                            }
                        }

                    },

                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            alertLoading.dismiss();
                            dialog_koneksiterputus();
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

                    //TRANSAKSI
                    params.put("mst_voucher_telkomsel_nomor", v_mst_voucher_telkomsel_nomor);
                    params.put("mst_voucher_telkomsel_kode", v_mst_voucher_telkomsel_kode);
                    params.put("mst_voucher_telkomsel_kategori", v_mst_voucher_telkomsel_kategori);
                    params.put("mst_voucher_telkomsel_keterangan", v_mst_voucher_telkomsel_keterangan);
                    params.put("mst_voucher_telkomsel_notasi", v_mst_voucher_telkomsel_notasi);

                    return params;
                }
            };

            stringRequest.setRetryPolicy(new DefaultRetryPolicy(0, DefaultRetryPolicy.DEFAULT_MAX_RETRIES, DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
            if (requestQueue == null) {
                requestQueue = Volley.newRequestQueue(mContext);
            }
            requestQueue.add(stringRequest);
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }
    }

    //ALERT LOADING
    LayoutInflater inflater;
    View dialogView;
    AlertDialog alertLoading;

    public void alert_loading() {
        alertLoading = new AlertDialog.Builder(mContext).create();
        inflater = ((Activity) mContext).getLayoutInflater();
        dialogView = inflater.inflate(R.layout.alert_loading, null);
        alertLoading.setView(dialogView);
        ColorDrawable back = new ColorDrawable(Color.TRANSPARENT);
        InsetDrawable inset = new InsetDrawable(back, 0);
        alertLoading.getWindow().setBackgroundDrawable(inset);
        alertLoading.setCancelable(true);

        alertLoading.setOnCancelListener(new DialogInterface.OnCancelListener() {
            @Override
            public void onCancel(DialogInterface dialog) {
                alertLoading.setCancelable(true);
                alertLoading.dismiss();
                requestQueue.stop();
            }
        });
        alertLoading.show();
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

            bottomSheetView = ((Activity) mContext).getLayoutInflater().inflate(R.layout.info_tombol_satu, null);
            bottomSheetDialog = new BottomSheetDialog(mContext);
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

            bottomSheetView = ((Activity) mContext).getLayoutInflater().inflate(R.layout.info_tombol_dua, null);
            bottomSheetDialog = new BottomSheetDialog(mContext);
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
