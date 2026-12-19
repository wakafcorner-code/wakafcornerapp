package com.wakafcorner.pro.DompetDigital.EmoneyActivity;

import static com.wakafcorner.pro.Utility.Hash.decrypt;
import static com.wakafcorner.pro.Utility.Hash.encrypt;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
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
import androidx.localbroadcastmanager.content.LocalBroadcastManager;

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
import com.wakafcorner.pro.DepositActivity.DepositMasukkanActivity;
import com.wakafcorner.pro.KYC.KycActivity;
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.Utility.Bearer;
import com.wakafcorner.pro.Utility.Key;
import com.wakafcorner.pro.Utility.PinTransaksi.PinTransaksiCek;
import com.wakafcorner.pro.Utility.PinTransaksi.PinTransaksiMasukkan;
import com.wakafcorner.pro.Utility.RandomKey;
import com.wakafcorner.pro.Utility.Server;
import com.wakafcorner.pro.Utility.Session;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

import ng.max.slideview.SlideView;

public class EmoneyRincianActivity extends AppCompatActivity {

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
    String str_mst_user_zona_waktu;
    String str_mst_user_status;

    //TOOLBAR
    LinearLayout linear_background;
    LinearLayout linear_toolbar;
    LinearLayout linear_tutup;

    //STRING RINCIAN
    String str_mst_emoney_lainnya_kode;
    String str_trx_emoney_lainnya_kategori;
    String str_trx_emoney_lainnya_nomor;
    String str_trx_emoney_lainnya_nama;
    String str_trx_emoney_lainnya_pelanggan_nama;
    String str_trx_emoney_lainnya_keterangan;
    String str_trx_emoney_lainnya_notasi;
    String str_trx_emoney_lainnya_poin;
    String str_trx_emoney_lainnya_harga;
    String str_trx_emoney_lainnya_admin;
    String str_trx_emoney_lainnya_total;

    //RINCIAN
    LinearLayout linear_rincian;
    TextView txt_trx_emoney_lainnya_kategori;
    TextView txt_trx_emoney_lainnya_nomor;
    TextView txt_trx_emoney_lainnya_nama;
    TextView txt_trx_emoney_lainnya_pelanggan_nama;
    LinearLayout linear_pelanggan_nama;
    TextView txt_trx_emoney_lainnya_keterangan;
    LinearLayout linear_notasi;
    TextView txt_trx_emoney_lainnya_notasi;
    TextView txt_trx_emoney_lainnya_poin;
    TextView txt_poin;
    TextView txt_trx_emoney_lainnya_harga;
    TextView txt_trx_emoney_lainnya_admin;
    TextView txt_trx_emoney_lainnya_total;
    ProgressBar pgr_loading;
    SlideView btn_transaksi;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_emoney_lainnya_rincian);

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
            str_mst_user_zona_waktu = decrypt(user.get(session.MST_USER_ZONA_WAKTU), Key.key);
            str_mst_user_status = decrypt(user.get(session.MST_USER_STATUS), Key.key);
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }

        try {
            //TOOLBAR
            linear_background = findViewById(R.id.linear_background);
            linear_toolbar = findViewById(R.id.linear_toolbar);
            linear_tutup = findViewById(R.id.linear_tutup);


            //RINCIAN
            linear_rincian = findViewById(R.id.linear_rincian);
            txt_trx_emoney_lainnya_kategori = findViewById(R.id.txt_trx_emoney_lainnya_kategori);
            txt_trx_emoney_lainnya_nomor = findViewById(R.id.txt_trx_emoney_lainnya_nomor);
            txt_trx_emoney_lainnya_nama = findViewById(R.id.txt_trx_emoney_lainnya_nama);
            linear_pelanggan_nama = findViewById(R.id.linear_pelanggan_nama);
            txt_trx_emoney_lainnya_pelanggan_nama = findViewById(R.id.txt_trx_emoney_lainnya_pelanggan_nama);
            txt_trx_emoney_lainnya_keterangan = findViewById(R.id.txt_trx_emoney_lainnya_keterangan);
            linear_notasi = findViewById(R.id.linear_notasi);
            txt_trx_emoney_lainnya_notasi = findViewById(R.id.txt_trx_emoney_lainnya_notasi);
            txt_trx_emoney_lainnya_poin = findViewById(R.id.txt_trx_emoney_lainnya_poin);
            txt_poin = findViewById(R.id.txt_poin);
            txt_trx_emoney_lainnya_harga = findViewById(R.id.txt_trx_emoney_lainnya_harga);
            txt_trx_emoney_lainnya_admin = findViewById(R.id.txt_trx_emoney_lainnya_admin);
            txt_trx_emoney_lainnya_total = findViewById(R.id.txt_trx_emoney_lainnya_total);
            pgr_loading = findViewById(R.id.pgr_loading);
            btn_transaksi = findViewById(R.id.btn_transaksi);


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


            try {
                //GET INTENT STRING
                str_mst_emoney_lainnya_kode = getIntent().getStringExtra("mst_emoney_lainnya_kode");
                str_trx_emoney_lainnya_kategori = getIntent().getStringExtra("trx_emoney_lainnya_kategori");
                str_trx_emoney_lainnya_nomor = getIntent().getStringExtra("trx_emoney_lainnya_nomor");
                str_trx_emoney_lainnya_nama = getIntent().getStringExtra("trx_emoney_lainnya_nama");
                str_trx_emoney_lainnya_pelanggan_nama = getIntent().getStringExtra("trx_emoney_lainnya_pelanggan_nama");
                str_trx_emoney_lainnya_keterangan = getIntent().getStringExtra("trx_emoney_lainnya_keterangan");
                str_trx_emoney_lainnya_notasi = getIntent().getStringExtra("trx_emoney_lainnya_notasi");
                str_trx_emoney_lainnya_poin = getIntent().getStringExtra("trx_emoney_lainnya_poin");
                str_trx_emoney_lainnya_harga = getIntent().getStringExtra("trx_emoney_lainnya_harga");
                str_trx_emoney_lainnya_admin = getIntent().getStringExtra("trx_emoney_lainnya_admin");
                str_trx_emoney_lainnya_total = getIntent().getStringExtra("trx_emoney_lainnya_total");
            } catch (Exception e) {
                e.printStackTrace();
                FirebaseCrashlytics.getInstance().recordException(e);
            }


            try {
                //SET RINCIAN
                txt_trx_emoney_lainnya_kategori.setText(str_trx_emoney_lainnya_kategori);
                txt_trx_emoney_lainnya_nomor.setText(str_trx_emoney_lainnya_nomor);
                txt_trx_emoney_lainnya_nama.setText(str_trx_emoney_lainnya_nama);
                txt_trx_emoney_lainnya_pelanggan_nama.setText(str_trx_emoney_lainnya_pelanggan_nama);

                txt_trx_emoney_lainnya_keterangan.setText(str_trx_emoney_lainnya_keterangan);
                if (str_trx_emoney_lainnya_notasi.length() > 0) {
                    linear_notasi.setVisibility(View.VISIBLE);
                    txt_trx_emoney_lainnya_notasi.setText(str_trx_emoney_lainnya_notasi);
                } else {
                    linear_notasi.setVisibility(View.GONE);
                    txt_trx_emoney_lainnya_notasi.setText(str_trx_emoney_lainnya_notasi);
                }

                if (str_trx_emoney_lainnya_kategori.equals("Top Up Bebas Nominal")) {
                    linear_pelanggan_nama.setVisibility(View.VISIBLE);
                } else {
                    linear_pelanggan_nama.setVisibility(View.GONE);
                }

                txt_trx_emoney_lainnya_poin.setText(str_trx_emoney_lainnya_poin);
                txt_poin.setText("Poin akan masuk apabila transaksi sukses");

                if (str_trx_emoney_lainnya_kategori.equals("Top Up Bebas Nominal")) {
                    txt_trx_emoney_lainnya_harga.setText(str_trx_emoney_lainnya_harga);
                    txt_trx_emoney_lainnya_admin.setText(str_trx_emoney_lainnya_admin);
                    txt_trx_emoney_lainnya_total.setText(str_trx_emoney_lainnya_total);
                } else {
                    txt_trx_emoney_lainnya_harga.setText(str_trx_emoney_lainnya_total);
                    txt_trx_emoney_lainnya_admin.setText("0");
                    txt_trx_emoney_lainnya_total.setText(str_trx_emoney_lainnya_total);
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

            btn_transaksi.setOnSlideCompleteListener(new SlideView.OnSlideCompleteListener() {
                @Override
                public void onSlideComplete(SlideView slideView) {
                    try {
                        PinTransaksiCek.cek_pin_transaksi(EmoneyRincianActivity.this, str_mst_user_kode, str_mst_user_token, new PinTransaksiCek.Callback() {
                            @Override
                            public void onResult(boolean isActive) {
                                if (isActive) {
                                    PinTransaksiMasukkan.aksi_dialog_pin_transaksi(EmoneyRincianActivity.this, findViewById(android.R.id.content), str_mst_user_kode, str_mst_user_token, new PinTransaksiMasukkan.PinDialogCallback() {
                                        @Override
                                        public void onResult(boolean isCorrect) {
                                            if (isCorrect) {
                                                aksi_emoney();
                                            }
                                        }

                                        @Override
                                        public void onError(String errorMessage) {

                                        }

                                        @Override
                                        public void onDialogDismissed() {

                                        }
                                    });
                                }
                            }

                            @Override
                            public void onError(String errorMessage) {

                            }
                        });
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }
            });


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

    @Override
    protected void onResume() {
        super.onResume();
        try {

        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }
    }


    //AKSI
    private void aksi_emoney() {
        //GENERATE TOKEN BAREAR
        final String str_token_bearer = Bearer.generateToken();

        btn_transaksi.setVisibility(View.GONE);
        pgr_loading.setVisibility(View.VISIBLE);

        //TRANSAKSI
        RandomKey randomKeyStringGenerator = new RandomKey();
        String key_transaksi = randomKeyStringGenerator.generateRandomString();
        final String v_mst_transaksi = encrypt(key_transaksi, Key.key);

        //USER
        final String v_mst_user_kode = encrypt(this.str_mst_user_kode, key_transaksi);
        final String v_mst_user_zona_waktu = encrypt(this.str_mst_user_zona_waktu, key_transaksi);

        //EMONEY
        final String v_mst_emoney_lainnya_kode = encrypt(this.str_mst_emoney_lainnya_kode, key_transaksi);
        final String v_trx_emoney_lainnya_kategori = encrypt(this.str_trx_emoney_lainnya_kategori, key_transaksi);
        final String v_trx_emoney_lainnya_nomor = encrypt(this.str_trx_emoney_lainnya_nomor, key_transaksi);
        final String v_trx_emoney_lainnya_nama = encrypt(this.str_trx_emoney_lainnya_nama, key_transaksi);
        final String v_trx_emoney_lainnya_pelanggan_nama = encrypt(this.str_trx_emoney_lainnya_pelanggan_nama, key_transaksi);
        final String v_trx_emoney_lainnya_harga = encrypt(this.str_trx_emoney_lainnya_harga, key_transaksi);
        final String v_trx_emoney_lainnya_admin = encrypt(this.str_trx_emoney_lainnya_admin, key_transaksi);
        final String v_trx_emoney_lainnya_poin = encrypt(this.str_trx_emoney_lainnya_poin, key_transaksi);
        final String v_trx_emoney_lainnya_keterangan = encrypt(this.str_trx_emoney_lainnya_keterangan, key_transaksi);
        final String v_trx_emoney_lainnya_notasi = encrypt(this.str_trx_emoney_lainnya_notasi, key_transaksi);

        //MENJADIKAN ARRAY DAN DI ENSKRIPSI
        String v_transaksi_emoney_lainnya = encrypt("mst_transaksi", Key.key) + ":" + v_mst_transaksi + Key.keysplit +
                encrypt("mst_user_kode", Key.key) + ":" + v_mst_user_kode + Key.keysplit +
                encrypt("mst_user_zona_waktu", Key.key) + ":" + v_mst_user_zona_waktu + Key.keysplit +
                encrypt("mst_emoney_lainnya_kode", Key.key) + ":" + v_mst_emoney_lainnya_kode + Key.keysplit +
                encrypt("trx_emoney_lainnya_kategori", Key.key) + ":" + v_trx_emoney_lainnya_kategori + Key.keysplit +
                encrypt("trx_emoney_lainnya_nomor", Key.key) + ":" + v_trx_emoney_lainnya_nomor + Key.keysplit +
                encrypt("trx_emoney_lainnya_nama", Key.key) + ":" + v_trx_emoney_lainnya_nama + Key.keysplit +
                encrypt("trx_emoney_lainnya_pelanggan_nama", Key.key) + ":" + v_trx_emoney_lainnya_pelanggan_nama + Key.keysplit +
                encrypt("trx_emoney_lainnya_harga", Key.key) + ":" + v_trx_emoney_lainnya_harga + Key.keysplit +
                encrypt("trx_emoney_lainnya_admin", Key.key) + ":" + v_trx_emoney_lainnya_admin + Key.keysplit +
                encrypt("trx_emoney_lainnya_poin", Key.key) + ":" + v_trx_emoney_lainnya_poin + Key.keysplit +
                encrypt("trx_emoney_lainnya_keterangan", Key.key) + ":" + v_trx_emoney_lainnya_keterangan + Key.keysplit +
                encrypt("trx_emoney_lainnya_notasi", Key.key) + ":" + v_trx_emoney_lainnya_notasi;

        //JADIKAN ARRAY
        String[] array_transaksi_emoney_lainnya = v_transaksi_emoney_lainnya.split(Key.keysplit);

        //CONVERT ARRAT KE STRING
        String transaksi_emoney_lainnya = encrypt(TextUtils.join(".....", array_transaksi_emoney_lainnya), Key.key);

        StringRequest stringRequest = new StringRequest(Request.Method.POST, Server.api_emoney_lainnya_activity_transaksi,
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

                                JSONArray jsonArray = jsonObjectData.getJSONArray("transaksi");
                                for (int i = 0; i < jsonArray.length(); i++) {
                                    JSONObject object = jsonArray.getJSONObject(i);
                                    String mtrx_emoney_lainnya_kode = decrypt(object.getString("trx_emoney_lainnya_kode").trim(), Key.key);
                                    try {
                                        Intent intent = new Intent(EmoneyRincianActivity.this, EmoneyDetailActivity.class);
                                        intent.putExtra("trx_emoney_lainnya_kode", mtrx_emoney_lainnya_kode);
                                        if (Build.VERSION.SDK_INT > 23) {
                                            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                                            startActivity(intent);
                                            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                                            finish();
                                        } else {
                                            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                                            startActivity(intent);
                                            finish();
                                        }

                                        //BROADCAST
                                        try {
                                            Intent bonspay = new Intent("broadcast_reset");
                                            LocalBroadcastManager.getInstance(getApplicationContext()).sendBroadcast(bonspay);
                                        } catch (Exception e) {
                                            e.printStackTrace();
                                            FirebaseCrashlytics.getInstance().recordException(e);
                                        }
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                        FirebaseCrashlytics.getInstance().recordException(e);
                                    }
                                }

                                btn_transaksi.setVisibility(View.VISIBLE);
                                pgr_loading.setVisibility(View.GONE);
                            }

                            //TRANSAKSI GAGAL
                            if (status.equals("22")) {
                                dialog_error(status, pesan);
                                btn_transaksi.setVisibility(View.VISIBLE);
                                pgr_loading.setVisibility(View.GONE);
                            }

                            //TRANSAKSI GAGAL
                            if (status.equals("33")) {
                                dialog_error(status, pesan);
                                btn_transaksi.setVisibility(View.VISIBLE);
                                pgr_loading.setVisibility(View.GONE);
                            }

                            //RC KOSONG
                            if (status.equals("34")) {
                                dialog_error(status, pesan);
                                btn_transaksi.setVisibility(View.VISIBLE);
                                pgr_loading.setVisibility(View.GONE);
                            }

                            //SALDO TIDAK CUKUP
                            if (status.equals("35")) {
                                dialog_saldo(status, pesan);
                                btn_transaksi.setVisibility(View.VISIBLE);
                                pgr_loading.setVisibility(View.GONE);
                            }

                            //LIMIT TRANSAKSI
                            if (status.equals("002")) {
                                dialog_error(status, pesan);
                                btn_transaksi.setVisibility(View.VISIBLE);
                                pgr_loading.setVisibility(View.GONE);
                            }

                            //TOKEN INVALID
                            if (status.equals("400")) {
                                dialog_loginulang(status, pesan);
                                btn_transaksi.setVisibility(View.VISIBLE);
                                pgr_loading.setVisibility(View.GONE);
                            }

                            //PARAMETER TOKEN INVALID
                            if (status.equals("004")) {
                                dialog_error(status, pesan);
                                btn_transaksi.setVisibility(View.VISIBLE);
                                pgr_loading.setVisibility(View.GONE);
                            }

                            //BELUM KYC
                            if (status.equals("010")) {
                                dialog_kyc(status, pesan);
                                btn_transaksi.setVisibility(View.VISIBLE);
                                pgr_loading.setVisibility(View.GONE);
                            }

                        } catch (JSONException e) {
                            dialog_koneksiterputus();
                            e.printStackTrace();
                            FirebaseCrashlytics.getInstance().recordException(e);
                            btn_transaksi.setVisibility(View.VISIBLE);
                            pgr_loading.setVisibility(View.GONE);
                        }
                    }

                },

                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        dialog_koneksiterputus();
                        error.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(error);
                        btn_transaksi.setVisibility(View.VISIBLE);
                        pgr_loading.setVisibility(View.GONE);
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
                params.put("transaksi_emoney_lainnya", transaksi_emoney_lainnya);
                return params;
            }
        };

        stringRequest.setRetryPolicy(new DefaultRetryPolicy(0, DefaultRetryPolicy.DEFAULT_MAX_RETRIES, DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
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


    public void dialog_saldo(String status, String pesan) {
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
            txt_infokiri.setText("Isi Saldo");

            txt_infojudul.setText("Informasi");
            txt_infojuduldetail.setText(status + " " + pesan);


            btn_infokanan.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    bottomSheetDialog.dismiss();
                }
            });

            btn_infokiri.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    bottomSheetDialog.dismiss();
                    try {
                        Intent intent = new Intent(EmoneyRincianActivity.this, DepositMasukkanActivity.class);
                        if (Build.VERSION.SDK_INT > 23) {
                            startActivity(intent);
                            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        } else {
                            startActivity(intent);
                        }
                        finish();
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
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

            txt_infojudul.setText("Ada kesalahan");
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

    public void dialog_kyc(String status, String pesan) {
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

            //KANAN
            CardView btn_infokanan = bottomSheetView.findViewById(R.id.btn_infokanan);
            TextView txt_infokanan = bottomSheetView.findViewById(R.id.txt_infokanan);
            txt_infokanan.setText("Upgrade");

            txt_infojudul.setText("Belum bisa transaksi ini");
            txt_infojuduldetail.setText(status + " " + pesan);


            btn_infokanan.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    bottomSheetDialog.dismiss();
                    try {
                        Intent intent = new Intent(EmoneyRincianActivity.this, KycActivity.class);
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

            bottomSheetDialog.setCancelable(false);
            bottomSheetDialog.show();
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }
    }
}
