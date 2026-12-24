package com.wakafcorner.pro.DepositActivity;

import static com.wakafcorner.pro.Utility.Hash.decrypt;
import static com.wakafcorner.pro.Utility.Hash.encrypt;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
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
import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.Utility.Bearer;
import com.wakafcorner.pro.Utility.Key;
import com.wakafcorner.pro.Utility.Server;
import com.wakafcorner.pro.Utility.Session;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

public class DepositRincianActivity extends AppCompatActivity {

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

    //STRING VARIABLE
    String str_trx_deposit_kode;
    String trx_deposit_tripay_reference;
    String str_trx_deposit_link;
    String str_trx_depsoit_string_qris;

    //VARIABLE
    LinearLayout linear_background;
    LinearLayout linear_toolbar;
    LinearLayout linear_tutup;
    SwipeRefreshLayout swipe_rincian;
    LinearLayout linear_loading;
    LinearLayout linear_rincian;
    LinearLayout linear_atas_nama;
    LinearLayout linear_nomor_rekening;
    LinearLayout linear_qris;

    TextView txt_trx_deposit_kode;
    TextView txt_trx_deposit_tanggal;
    TextView txt_trx_deposit_nama_rekening;
    TextView txt_trx_deposit_nomor_rekening;
    TextView txt_trx_deposit_keterangan;
    TextView txt_trx_deposit_channel;
    TextView txt_trx_deposit_jumlah;
    TextView txt_trx_deposit_admin;
    TextView txt_trx_deposit_total;
    TextView txt_trx_deposit_notasi;
    TextView txt_aksi_deposit;
    ImageView qris_no_avatar;
    CardView btn_bayar;
    private static final int REQUEST_STORAGE_PERMISSION = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_deposit_rincian);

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
            swipe_rincian = findViewById(R.id.swipe_rincian);
            linear_loading = findViewById(R.id.linear_loading);
            linear_rincian = findViewById(R.id.linear_rincian);
            linear_atas_nama = findViewById(R.id.linear_atas_nama);
            linear_nomor_rekening = findViewById(R.id.linear_nomor_rekening);
            linear_qris = findViewById(R.id.linear_qris);
            txt_trx_deposit_kode = findViewById(R.id.txt_trx_deposit_kode);
            txt_trx_deposit_nama_rekening = findViewById(R.id.txt_trx_deposit_nama_rekening);
            txt_trx_deposit_nomor_rekening = findViewById(R.id.txt_trx_deposit_nomor_rekening);
            txt_trx_deposit_tanggal = findViewById(R.id.txt_trx_deposit_tanggal);
            txt_trx_deposit_keterangan = findViewById(R.id.txt_trx_deposit_keterangan);
            txt_trx_deposit_channel = findViewById(R.id.txt_trx_deposit_channel);
            txt_trx_deposit_jumlah = findViewById(R.id.txt_trx_deposit_jumlah);
            txt_trx_deposit_admin = findViewById(R.id.txt_trx_deposit_admin);
            txt_trx_deposit_total = findViewById(R.id.txt_trx_deposit_total);
            txt_trx_deposit_notasi = findViewById(R.id.txt_trx_deposit_notasi);
            qris_no_avatar = findViewById(R.id.qris_no_avatar);
            btn_bayar = findViewById(R.id.btn_bayar);
            txt_aksi_deposit = findViewById(R.id.txt_aksi_deposit);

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
            str_trx_deposit_kode = getIntent().getStringExtra("trx_deposit_kode");
            trx_deposit_tripay_reference = getIntent().getStringExtra("trx_deposit_tripay_reference");

            //VARIBALE
            swipe_rincian.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
                @Override
                public void onRefresh() {
                    try {
                        aksi_cek();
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



            btn_bayar.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        if (str_trx_deposit_link.equals("-")) {
                            CustomTabsIntent.Builder builder = new CustomTabsIntent.Builder();
                            CustomTabsIntent customTabsIntent = builder.build();
                            String toNumber = getString(R.string.whatsapp);
                            customTabsIntent.launchUrl(DepositRincianActivity.this, Uri.parse("http://api.whatsapp.com/send?phone=" + toNumber));
                            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        } else if (str_trx_deposit_link.equals("QRIS-STATIS")) {
                            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                                saveImageToStorage();
                            } else {
                                if (ContextCompat.checkSelfPermission(DepositRincianActivity.this, Manifest.permission.WRITE_EXTERNAL_STORAGE)
                                        != PackageManager.PERMISSION_GRANTED) {
                                    ActivityCompat.requestPermissions(DepositRincianActivity.this,
                                            new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE
                                        }, REQUEST_STORAGE_PERMISSION);
                                } else {
                                    saveImageToStorage();
                                }
                            }
                        } else {
                            CustomTabsIntent.Builder builder = new CustomTabsIntent.Builder();
                            CustomTabsIntent customTabsIntent = builder.build();
                            customTabsIntent.launchUrl(DepositRincianActivity.this, Uri.parse(str_trx_deposit_link));
                            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        }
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
            //BROADCAST REGISTER
            LocalBroadcastManager.getInstance(DepositRincianActivity.this).registerReceiver(mMessageReceiverDeposit, new IntentFilter("broadcast_deposit"));

            //AKSI
            aksi_cek();
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }
    }

    @Override
    protected void onStop() {
        super.onStop();
        try {
            //BROADCAST UNREGISTER
            LocalBroadcastManager.getInstance(this).unregisterReceiver(mMessageReceiverDeposit);
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }
    }

    //BROADCAST
    public BroadcastReceiver mMessageReceiverDeposit = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            try {
                aksi_cek();
            } catch (Exception e) {
                e.printStackTrace();
                FirebaseCrashlytics.getInstance().recordException(e);
            }
        }
    };

    private void saveImageToStorage() {
        ProgressDialog progressDialog = new ProgressDialog(DepositRincianActivity.this);
        progressDialog.setMessage("Membuat dan menyimpan QR...");
        progressDialog.setCancelable(false);
        progressDialog.show();

        new Thread(() -> {
            try {
                // === GENERATE QR CODE DARI STRING ===
                QRCodeWriter writer = new QRCodeWriter();
                BitMatrix bitMatrix = writer.encode(str_trx_depsoit_string_qris, BarcodeFormat.QR_CODE, 512, 512);

                Bitmap bitmap = Bitmap.createBitmap(512, 512, Bitmap.Config.RGB_565);
                for (int x = 0; x < 512; x++) {
                    for (int y = 0; y < 512; y++) {
                        bitmap.setPixel(x, y, bitMatrix.get(x, y) ? Color.BLACK : Color.WHITE);
                    }
                }

                // === SIMPAN GAMBAR QR KE STORAGE ===
                OutputStream fos;
                boolean success = false;

                try {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                        // Untuk Android 10+
                        ContentResolver resolver = getContentResolver();
                        ContentValues contentValues = new ContentValues();
                        contentValues.put(MediaStore.MediaColumns.DISPLAY_NAME, "QRIS-WAKAFCORNER.png");
                        contentValues.put(MediaStore.MediaColumns.MIME_TYPE, "image/png");
                        contentValues.put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_PICTURES + "/Wakafcorner");

                        Uri imageUri = resolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                        fos = resolver.openOutputStream(imageUri);
                    } else {
                        // Untuk Android 9 ke bawah
                        File storageDir = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Wakafcorner");
                        if (!storageDir.exists()) {
                            storageDir.mkdirs();
                        }

                        String fileName = "QRIS-WAKAFCORNER.png";
                        File imageFile = new File(storageDir, fileName);
                        fos = new FileOutputStream(imageFile);
                    }

                    success = bitmap.compress(Bitmap.CompressFormat.PNG, 100, fos);
                    fos.flush();
                    fos.close();
                } catch (IOException e) {
                    success = false;
                }

                boolean finalSuccess = success;
                runOnUiThread(() -> {
                    progressDialog.dismiss();
                    if (finalSuccess) {
                        Toast.makeText(this, "QR Code berhasil disimpan ✅", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(this, "Gagal menyimpan QR Code ❎", Toast.LENGTH_SHORT).show();
                    }
                });

            } catch (WriterException e) {
                runOnUiThread(() -> {
                    progressDialog.dismiss();
                    Toast.makeText(this, "Gagal membuat QR Code ❎: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
            }
        }).start();
    }

    //AKSI
    private void aksi_cek() {

        //GENERATE TOKEN BAREAR
        final String str_token_bearer = Bearer.generateToken();

        linear_loading.setVisibility(View.VISIBLE);
        linear_rincian.setVisibility(View.GONE);
        btn_bayar.setVisibility(View.GONE);

        //USER
        final String v_mst_user_kode = encrypt(this.str_mst_user_kode, Key.key);

        //DEPOSIT
        final String v_trx_deposit_kode = encrypt(this.str_trx_deposit_kode, Key.key);

        StringRequest stringRequest = new StringRequest(Request.Method.POST, Server.api_deposit_activity_cek,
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

                                JSONArray jsonArray = jsonObjectData.getJSONArray("transaksi");
                                for (int i = 0; i < jsonArray.length(); i++) {
                                    JSONObject object = jsonArray.getJSONObject(i);
                                    String mtrx_deposit_kode = decrypt(object.getString("trx_deposit_kode").trim(), Key.key);
                                    String mtrx_deposit_user_kode = decrypt(object.getString("trx_deposit_user_kode").trim(), Key.key);
                                    String mtrx_deposit_nama_rekening = decrypt(object.getString("trx_deposit_nama_rekening").trim(), Key.key);
                                    String mtrx_deposit_nomor_rekening = decrypt(object.getString("trx_deposit_nomor_rekening").trim(), Key.key);
                                    String mtrx_deposit_tripay_reference = decrypt(object.getString("trx_deposit_tripay_reference").trim(), Key.key);
                                    String mtrx_deposit_tanggal = decrypt(object.getString("trx_deposit_tanggal").trim(), Key.key);
                                    String mtrx_deposit_jumlah = decrypt(object.getString("trx_deposit_jumlah").trim(), Key.key);
                                    String mtrx_deposit_admin = decrypt(object.getString("trx_deposit_admin").trim(), Key.key);
                                    String mtrx_deposit_total = decrypt(object.getString("trx_deposit_total").trim(), Key.key);
                                    String mtrx_deposit_channel = decrypt(object.getString("trx_deposit_channel").trim(), Key.key);
                                    String mtrx_deposit_link = decrypt(object.getString("trx_deposit_link").trim(), Key.key);
                                    String mtrx_deposit_string_qris = decrypt(object.getString("trx_deposit_string_qris").trim(), Key.key);
                                    String mtxt_trx_deposit_keterangan = decrypt(object.getString("trx_deposit_keterangan").trim(), Key.key);
                                    String mtrx_deposit_notasi = decrypt(object.getString("trx_deposit_notasi").trim(), Key.key);
                                    String mtrx_deposit_icon = decrypt(object.getString("trx_deposit_icon").trim(), Key.key);
                                    String mtrx_deposit_rc = decrypt(object.getString("trx_deposit_rc").trim(), Key.key);
                                    String mtrx_deposit_status = decrypt(object.getString("trx_deposit_status").trim(), Key.key);

                                    //SET STRING
                                    str_trx_deposit_link = mtrx_deposit_link;
                                    str_trx_depsoit_string_qris = mtrx_deposit_string_qris;

                                    if (mtrx_deposit_link.equals("QRIS-STATIS")) {
                                        generateQRCode(str_trx_depsoit_string_qris, qris_no_avatar);
                                    }


                                    //SET VARIABLE
                                    txt_trx_deposit_kode.setText("#" + mtrx_deposit_kode);
                                    txt_trx_deposit_nama_rekening.setText(mtrx_deposit_nama_rekening);
                                    txt_trx_deposit_nomor_rekening.setText(mtrx_deposit_nomor_rekening);
                                    txt_trx_deposit_tanggal.setText(mtrx_deposit_tanggal);
                                    txt_trx_deposit_keterangan.setText(mtxt_trx_deposit_keterangan);
                                    txt_trx_deposit_channel.setText(mtrx_deposit_channel);
                                    txt_trx_deposit_jumlah.setText(mtrx_deposit_jumlah);
                                    txt_trx_deposit_admin.setText(mtrx_deposit_admin);
                                    txt_trx_deposit_total.setText(mtrx_deposit_total);
                                    txt_trx_deposit_notasi.setText(mtrx_deposit_notasi);

                                    try {
                                        if (str_trx_deposit_link.equals("-")) {
                                            txt_aksi_deposit.setText("Konfirmasi Deposit");
                                        }

                                        if (str_trx_deposit_link.equals("QRIS-STATIS")) {
                                            txt_aksi_deposit.setText("Download QRIS");
                                        }
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                        FirebaseCrashlytics.getInstance().recordException(e);
                                    }

                                    try {
                                        if (mtrx_deposit_nama_rekening.equals("-") || mtrx_deposit_nomor_rekening.equals("-")) {
                                            linear_atas_nama.setVisibility(View.GONE);
                                            linear_nomor_rekening.setVisibility(View.GONE);
                                        } else {
                                            linear_atas_nama.setVisibility(View.VISIBLE);
                                            linear_nomor_rekening.setVisibility(View.VISIBLE);
                                        }

                                        linear_qris.setVisibility(mtrx_deposit_link.equals("QRIS-STATIS") ? View.VISIBLE : View.GONE);
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                        FirebaseCrashlytics.getInstance().recordException(e);
                                    }


                                    if (mtrx_deposit_rc.equals("1") || mtrx_deposit_rc.equals("2") || mtrx_deposit_rc.equals("3")) {
                                        try {
                                            Intent intent = new Intent(DepositRincianActivity.this, DepositDetailActivity.class);
                                            intent.putExtra("trx_deposit_kode", mtrx_deposit_kode);
                                            if (Build.VERSION.SDK_INT > 23) {
                                                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                                                startActivity(intent);
                                                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                                                finish();
                                            } else {
                                                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                                                startActivity(intent);
                                                finish();
                                            }
                                        } catch (Exception e) {
                                            e.printStackTrace();
                                            FirebaseCrashlytics.getInstance().recordException(e);
                                        }
                                    }

                                }

                                swipe_rincian.setRefreshing(false);
                                linear_loading.setVisibility(View.GONE);
                                linear_rincian.setVisibility(View.VISIBLE);
                                btn_bayar.setVisibility(View.VISIBLE);
                            }

                            //GAGAL
                            if (status.equals("002")) {
                                dialog_error(status, pesan);
                                swipe_rincian.setRefreshing(false);
                                linear_loading.setVisibility(View.VISIBLE);
                                linear_rincian.setVisibility(View.GONE);
                                btn_bayar.setVisibility(View.GONE);
                            }

                            //TOKEN INVALID
                            if (status.equals("400")) {
                                dialog_loginulang(status, pesan);
                                swipe_rincian.setRefreshing(false);
                                linear_loading.setVisibility(View.VISIBLE);
                                linear_rincian.setVisibility(View.GONE);
                                btn_bayar.setVisibility(View.GONE);
                            }

                            //PARAMETER TOKEN INVALID
                            if (status.equals("004")) {
                                dialog_error(status, pesan);
                                swipe_rincian.setRefreshing(false);
                                linear_loading.setVisibility(View.VISIBLE);
                                linear_rincian.setVisibility(View.GONE);
                                btn_bayar.setVisibility(View.GONE);
                            }

                        } catch (JSONException e) {
                            dialog_koneksiterputus();
                            e.printStackTrace();
                            FirebaseCrashlytics.getInstance().recordException(e);
                            swipe_rincian.setRefreshing(false);
                            linear_loading.setVisibility(View.VISIBLE);
                            linear_rincian.setVisibility(View.GONE);
                            btn_bayar.setVisibility(View.GONE);
                        }
                    }

                },

                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        dialog_koneksiterputus();
                        error.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(error);
                        swipe_rincian.setRefreshing(false);
                        linear_loading.setVisibility(View.VISIBLE);
                        linear_rincian.setVisibility(View.GONE);
                        btn_bayar.setVisibility(View.GONE);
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
                params.put("trx_deposit_kode", v_trx_deposit_kode);
                return params;
            }
        };

        stringRequest.setRetryPolicy(new DefaultRetryPolicy(0, DefaultRetryPolicy.DEFAULT_MAX_RETRIES, DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));

        if (requestQueue == null) {
            requestQueue = Volley.newRequestQueue(this);
        }
        requestQueue.add(stringRequest);
    }

    public void generateQRCode(String text, ImageView imageView) {
        QRCodeWriter writer = new QRCodeWriter();
        try {
            BitMatrix bitMatrix = writer.encode(text, BarcodeFormat.QR_CODE, 512, 512);
            int width = bitMatrix.getWidth();
            int height = bitMatrix.getHeight();
            Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.RGB_565);

            for (int x = 0; x < width; x++) {
                for (int y = 0; y < height; y++) {
                    bitmap.setPixel(x, y, bitMatrix.get(x, y) ? android.graphics.Color.BLACK : android.graphics.Color.WHITE);
                }
            }

            imageView.setImageBitmap(bitmap);
        } catch (WriterException e) {
            e.printStackTrace();
        }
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

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == REQUEST_STORAGE_PERMISSION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                saveImageToStorage();
            } else {
                Toast.makeText(this, "Izin tidak diberikan :)", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
