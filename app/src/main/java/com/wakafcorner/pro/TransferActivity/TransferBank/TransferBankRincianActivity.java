package com.wakafcorner.pro.TransferActivity.TransferBank;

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

import androidx.activity.OnBackPressedCallback;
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
import com.wakafcorner.pro.TransferActivity.TransferDetailActivity;
import com.wakafcorner.pro.Utility.Bearer;
import com.wakafcorner.pro.Utility.PaymentGateway.PaymentGatewayHelper;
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

public class TransferBankRincianActivity extends AppCompatActivity {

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
    String str_trx_bank_transfer_kode;
    String str_trx_bank_transfer_jenis;
    String str_trx_bank_transfer_kode_trx;
    String str_trx_bank_transfer_nomor_rekening;
    String str_trx_bank_transfer_pelanggan_nama;
    String str_trx_bank_transfer_keterangan;
    String str_trx_bank_transfer_nama;
    String str_trx_bank_transfer_admin;
    String str_trx_bank_transfer_jumlah;
    String str_trx_bank_transfer_total;


    //RINCIAN
    LinearLayout linear_rincian;
    TextView txt_trx_bank_transfer_pelanggan_nama;
    TextView txt_trx_bank_transfer_title;
    TextView txt_trx_bank_transfer_nomor_rekening;
    TextView txt_trx_bank_transfer_keterangan;
    TextView txt_trx_bank_transfer_nama;
    TextView txt_trx_bank_transfer_jumlah;
    TextView txt_trx_bank_transfer_admin;
    TextView txt_trx_bank_transfer_total;
    ProgressBar pgr_loading;
    SlideView btn_transaksi;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_transfer_bank_rincian);

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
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
        });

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
            str_mst_user_nomor_hp =  decrypt(user.get(session.MST_USER_NOMOR_HP), Key.key);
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
                //RINCIAN
                linear_rincian = findViewById(R.id.linear_rincian);
                txt_trx_bank_transfer_pelanggan_nama = findViewById(R.id.txt_trx_bank_transfer_pelanggan_nama);
                txt_trx_bank_transfer_title = findViewById(R.id.txt_trx_bank_transfer_title);
                txt_trx_bank_transfer_nomor_rekening = findViewById(R.id.txt_trx_bank_transfer_nomor_rekening);
                txt_trx_bank_transfer_keterangan = findViewById(R.id.txt_trx_bank_transfer_keterangan);
                txt_trx_bank_transfer_nama = findViewById(R.id.txt_trx_bank_transfer_nama);
                txt_trx_bank_transfer_jumlah = findViewById(R.id.txt_trx_bank_transfer_jumlah);
                txt_trx_bank_transfer_admin = findViewById(R.id.txt_trx_bank_transfer_admin);
                txt_trx_bank_transfer_total = findViewById(R.id.txt_trx_bank_transfer_total);
                pgr_loading = findViewById(R.id.pgr_loading);
                btn_transaksi = findViewById(R.id.btn_transaksi);
            } catch (Exception e) {
                e.printStackTrace();
                FirebaseCrashlytics.getInstance().recordException(e);
            }


            try {
                //GET INTENT STRING
                str_trx_bank_transfer_kode = getIntent().getStringExtra("trx_bank_transfer_kode");
                str_trx_bank_transfer_jenis = getIntent().getStringExtra("trx_bank_transfer_jenis");
                str_trx_bank_transfer_kode_trx = getIntent().getStringExtra("trx_bank_transfer_kode_trx");
                str_trx_bank_transfer_nomor_rekening = getIntent().getStringExtra("trx_bank_transfer_nomor_rekening");
                str_trx_bank_transfer_pelanggan_nama = getIntent().getStringExtra("trx_bank_transfer_pelanggan_nama");
                str_trx_bank_transfer_keterangan = getIntent().getStringExtra("trx_bank_transfer_keterangan");
                str_trx_bank_transfer_nama = getIntent().getStringExtra("trx_bank_transfer_nama");
                str_trx_bank_transfer_admin = getIntent().getStringExtra("trx_bank_transfer_admin");
                str_trx_bank_transfer_jumlah = getIntent().getStringExtra("trx_bank_transfer_jumlah");
                str_trx_bank_transfer_total = getIntent().getStringExtra("trx_bank_transfer_total");

            } catch (Exception e) {
                e.printStackTrace();
                FirebaseCrashlytics.getInstance().recordException(e);
            }


            try {
                //SET RINCIAN
                txt_trx_bank_transfer_pelanggan_nama.setText(str_trx_bank_transfer_pelanggan_nama);
                txt_trx_bank_transfer_nomor_rekening.setText(str_trx_bank_transfer_nomor_rekening);
                txt_trx_bank_transfer_keterangan.setText(str_trx_bank_transfer_keterangan);
                txt_trx_bank_transfer_nama.setText(str_trx_bank_transfer_nama);
                txt_trx_bank_transfer_jumlah.setText(str_trx_bank_transfer_jumlah);
                txt_trx_bank_transfer_admin.setText(str_trx_bank_transfer_admin);
                txt_trx_bank_transfer_total.setText(str_trx_bank_transfer_total);

                txt_trx_bank_transfer_title.setText(
                        str_trx_bank_transfer_jenis.equals("Bank") ? "Nomor rekening" : "Nomor HP"
                );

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
                        PinTransaksiCek.cek_pin_transaksi(TransferBankRincianActivity.this, str_mst_user_kode, str_mst_user_token, new PinTransaksiCek.Callback() {
                            @Override
                            public void onResult(boolean isActive) {
                                if (isActive) {
                                    PinTransaksiMasukkan.aksi_dialog_pin_transaksi(TransferBankRincianActivity.this, findViewById(android.R.id.content), str_mst_user_kode, str_mst_user_token, new PinTransaksiMasukkan.PinDialogCallback() {
                                        @Override
                                        public void onResult(boolean isCorrect) {
                                            if (isCorrect) {
                                                aksi_transfer();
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
    protected void onResume() {
        super.onResume();
        try {

        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }
    }


    //AKSI
    private void aksi_transfer() {
        String bankNamaLower = str_trx_bank_transfer_nama != null ? str_trx_bank_transfer_nama.toLowerCase() : "";
        String providerParam = getIntent().getStringExtra("provider");
        if (providerParam == null) providerParam = "";
        String providerLower = providerParam.toLowerCase();

        if (bankNamaLower.contains("doku") || providerLower.contains("doku") ||
                bankNamaLower.contains("midtrans") || providerLower.contains("midtrans") ||
                bankNamaLower.contains("xendit") || providerLower.contains("xendit")) {

            String provider = "midtrans";
            if (bankNamaLower.contains("doku") || providerLower.contains("doku")) {
                provider = "doku";
            } else if (bankNamaLower.contains("xendit") || providerLower.contains("xendit")) {
                provider = "xendit";
            }

            String referenceId = "TRX-" + System.currentTimeMillis();
            String amount = str_trx_bank_transfer_jumlah;
            String bankCode = str_trx_bank_transfer_nama;
            String accountNumber = str_trx_bank_transfer_nomor_rekening;
            String accountName = str_trx_bank_transfer_pelanggan_nama;
            String description = "Transfer via " + provider.toUpperCase();
            String email = str_mst_user_email;

            btn_transaksi.setVisibility(View.GONE);
            pgr_loading.setVisibility(View.VISIBLE);

            PaymentGatewayHelper.processTransfer(TransferBankRincianActivity.this, provider, referenceId, amount, bankCode, accountNumber, accountName, description, email, new PaymentGatewayHelper.PaymentGatewayCallback() {
                @Override
                public void onSuccess(String status, String message, String paymentUrl, org.json.JSONObject data) {
                    btn_transaksi.setVisibility(View.VISIBLE);
                    pgr_loading.setVisibility(View.GONE);
                    dialog_error("001", message);
                }

                @Override
                public void onError(String errorMessage) {
                    btn_transaksi.setVisibility(View.VISIBLE);
                    pgr_loading.setVisibility(View.GONE);
                    dialog_error("400", errorMessage);
                }
            });
            return;
        }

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
        final String v_mst_user_nama_lengkap = encrypt(this.str_mst_user_nama_lengkap, key_transaksi);
        final String v_mst_user_nomor_hp = encrypt(this.str_mst_user_nomor_hp, key_transaksi);
        final String v_mst_user_email = encrypt(this.str_mst_user_email, key_transaksi);
        final String v_mst_user_zona_waktu = encrypt(this.str_mst_user_zona_waktu, key_transaksi);

        //TRANSFER BANK
        final String v_trx_bank_transfer_kode = encrypt(this.str_trx_bank_transfer_kode, key_transaksi);
        final String v_trx_bank_transfer_jenis = encrypt(this.str_trx_bank_transfer_jenis, key_transaksi);
        final String v_trx_bank_transfer_kode_trx = encrypt(this.str_trx_bank_transfer_kode_trx, key_transaksi);
        final String v_trx_bank_transfer_nomor_rekening = encrypt(this.str_trx_bank_transfer_nomor_rekening, key_transaksi);
        final String v_trx_bank_transfer_pelanggan_nama = encrypt(this.str_trx_bank_transfer_pelanggan_nama, key_transaksi);
        final String v_trx_bank_transfer_keterangan = encrypt(this.str_trx_bank_transfer_keterangan, key_transaksi);
        final String v_trx_bank_transfer_nama = encrypt(this.str_trx_bank_transfer_nama, key_transaksi);
        final String v_trx_bank_transfer_admin = encrypt(this.str_trx_bank_transfer_admin, key_transaksi);
        final String v_trx_bank_transfer_jumlah = encrypt(this.str_trx_bank_transfer_jumlah, key_transaksi);
        final String v_trx_bank_transfer_total = encrypt(this.str_trx_bank_transfer_total, key_transaksi);

        //JADIKAN ARRAY DAN ENKRIPSI
        String v_transaksi_transfer = encrypt("mst_transaksi", Key.key) + ":" + v_mst_transaksi + Key.keysplit +
                encrypt("mst_user_kode", Key.key) + ":" + v_mst_user_kode + Key.keysplit +
                encrypt("mst_user_nama_lengkap", Key.key) + ":" + v_mst_user_nama_lengkap + Key.keysplit +
                encrypt("mst_user_nomor_hp", Key.key) + ":" + v_mst_user_nomor_hp + Key.keysplit +
                encrypt("mst_user_email", Key.key) + ":" + v_mst_user_email + Key.keysplit +
                encrypt("mst_user_zona_waktu", Key.key) + ":" + v_mst_user_zona_waktu + Key.keysplit +
                encrypt("trx_bank_transfer_kode", Key.key) + ":" + v_trx_bank_transfer_kode + Key.keysplit +
                encrypt("trx_bank_transfer_jenis", Key.key) + ":" + v_trx_bank_transfer_jenis + Key.keysplit +
                encrypt("trx_bank_transfer_kode_trx", Key.key) + ":" + v_trx_bank_transfer_kode_trx + Key.keysplit +
                encrypt("trx_bank_transfer_nomor_rekening", Key.key) + ":" + v_trx_bank_transfer_nomor_rekening + Key.keysplit +
                encrypt("trx_bank_transfer_pelanggan_nama", Key.key) + ":" + v_trx_bank_transfer_pelanggan_nama + Key.keysplit +
                encrypt("trx_bank_transfer_keterangan", Key.key) + ":" + v_trx_bank_transfer_keterangan + Key.keysplit +
                encrypt("trx_bank_transfer_nama", Key.key) + ":" + v_trx_bank_transfer_nama + Key.keysplit +
                encrypt("trx_bank_transfer_admin", Key.key) + ":" + v_trx_bank_transfer_admin + Key.keysplit +
                encrypt("trx_bank_transfer_jumlah", Key.key) + ":" + v_trx_bank_transfer_jumlah + Key.keysplit +
                encrypt("trx_bank_transfer_total", Key.key) + ":" + v_trx_bank_transfer_total;

        //JADIKAN ARRAY
        String[] array_transaksi_transfer = v_transaksi_transfer.split(Key.keysplit);

        //CONVERT ARRAY KE STRING
        String transaksi_transfer = encrypt(TextUtils.join(".....", array_transaksi_transfer), Key.key);

        StringRequest stringRequest = new StringRequest(Request.Method.POST, Server.api_transfer_bank_activity_transaksi,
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
                                    String mtrx_transfer_kode = decrypt(object.getString("trx_transfer_kode").trim(), Key.key);
                                    try {
                                        Intent intent = new Intent(TransferBankRincianActivity.this, TransferDetailActivity.class);
                                        intent.putExtra("trx_transfer_kode", mtrx_transfer_kode);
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
                //TRANSFER BANK
                params.put("transaksi_transfer", transaksi_transfer);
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
                        Intent intent = new Intent(TransferBankRincianActivity.this, DepositMasukkanActivity.class);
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
                        Intent intent = new Intent(TransferBankRincianActivity.this, KycActivity.class);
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

}
