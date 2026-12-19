package com.wakafcorner.pro.KYC;

import static com.wakafcorner.pro.Utility.Hash.decrypt;
import static com.wakafcorner.pro.Utility.Hash.encrypt;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.InsetDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.Html;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.core.widget.NestedScrollView;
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
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.Utility.Bearer;
import com.wakafcorner.pro.Utility.Key;
import com.wakafcorner.pro.Utility.Server;
import com.wakafcorner.pro.Utility.Session;
import com.wakafcorner.pro.Utility.URLImageParser;
import com.wakafcorner.pro.Utility.VolleyMultipartRequest;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class KycActivity extends AppCompatActivity {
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

    //STRING TANGGAL
    String str_mst_user_tanggal_lahir;

    //VARIABLE TOOLBAR
    LinearLayout linear_background;
    LinearLayout linear_toolbar;
    LinearLayout linear_tutup;

    //VARIABLE PILIHAN
    LinearLayout linear_loading;
    LinearLayout linear_kyc_status;
    NestedScrollView scroll_input_kyc;
    LinearLayout linear_pesan_kyc;
    TextView txt_pesan_kyc;
    ImageView img_kyc_pending;
    ImageView img_kyc_sukses;
    TextView txt_kyc_deskripsi;

    //FOTO KTP
    ImageView get_identity_card;
    TextView txt_identity_card;
    ImageView result_identity_card;
    ImageView btn_ulangi_ktp;

    //FOTO WAJAH
    ImageView get_face;
    TextView txt_face;
    ImageView result_face;
    ImageView btn_ulangi_wajah;

    //DATA IDENTITAS
    EditText input_nik;
    EditText input_nama_lengkap;
    EditText input_tempat_lahir;
    EditText input_tanggal_lahir;
    EditText input_alamat;

    //TANGGAL
    DatePickerDialog datePickerDialog;
    SimpleDateFormat simpleDateFormat;

    //VARIABEL
    CardView btn_verifikasi_kyc;

    SwipeRefreshLayout swipe_detail;


    private static final int REQUEST_IMAGE_KTP = 1001;
    private static final int REQUEST_IMAGE_FACE = 1002;
    private static final int PERMISSION_REQUEST_CAMERA_KTP = 2001;
    private static final int PERMISSION_REQUEST_CAMERA_FACE = 2002;

    private boolean isKycChecked = false;

    Uri imageUri;
    private Uri imageUriKTP;
    private Uri imageUriFace;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kyc);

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

            //VARIABEL
            btn_verifikasi_kyc = findViewById(R.id.btn_verifikasi_kyc);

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
            //VARIABLE TOOLBAR
            linear_background = findViewById(R.id.linear_background);
            linear_toolbar = findViewById(R.id.linear_toolbar);
            linear_tutup = findViewById(R.id.linear_tutup);

            //VARIABEL IDENTITAS
            input_nik = findViewById(R.id.input_nik);
            input_nama_lengkap = findViewById(R.id.input_nama_lengkap);
            input_tempat_lahir = findViewById(R.id.input_tempat_lahir);
            input_tanggal_lahir = findViewById(R.id.input_tanggal_lahir);
            input_alamat = findViewById(R.id.input_alamat);

            //VARIABEL FOTO KTP
            get_identity_card = findViewById(R.id.get_identity_card);
            txt_identity_card = findViewById(R.id.txt_identity_card);
            result_identity_card = findViewById(R.id.result_identity_card);
            btn_ulangi_ktp = findViewById(R.id.btn_ulangi_ktp);

            //VARIABEL FOTO WAJAH
            get_face = findViewById(R.id.get_face);
            txt_face = findViewById(R.id.txt_face);
            result_face = findViewById(R.id.result_face);
            btn_ulangi_wajah = findViewById(R.id.btn_ulangi_wajah);

            //VARIABEL PILIHAN
            linear_kyc_status = findViewById(R.id.linear_kyc_status);
            img_kyc_pending = findViewById(R.id.img_kyc_pending);
            img_kyc_sukses = findViewById(R.id.img_kyc_sukses);
            txt_kyc_deskripsi = findViewById(R.id.txt_kyc_deskripsi);
            linear_loading = findViewById(R.id.linear_loading);
            scroll_input_kyc = findViewById(R.id.scroll_input_kyc);
            linear_pesan_kyc = findViewById(R.id.linear_pesan_kyc);
            txt_pesan_kyc = findViewById(R.id.txt_pesan_kyc);

            swipe_detail = findViewById(R.id.swipe_detail);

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
                        int height = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 150, getResources().getDisplayMetrics());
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

            input_tanggal_lahir.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    showTanggalAwal();
                }
            });

            get_identity_card.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    checkCameraPermission(PERMISSION_REQUEST_CAMERA_KTP);
                }
            });

            get_face.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    checkCameraPermission(PERMISSION_REQUEST_CAMERA_FACE);
                }
            });

            btn_ulangi_ktp.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    checkCameraPermission(PERMISSION_REQUEST_CAMERA_KTP);
                }
            });

            btn_ulangi_wajah.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    checkCameraPermission(PERMISSION_REQUEST_CAMERA_FACE);
                }
            });

            btn_verifikasi_kyc.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (imageUriKTP == null) {
                        dialog_belum_ambil_foto("020", "Ambil dulu foto identitas buat lanjutin verifikasi kamu.");
                    } else if (imageUriFace == null) {
                        dialog_belum_ambil_foto("021", "Buat pengenalan wajah upload foto wajah-nya.");
                    } else if (input_nik.getText().toString().equals("")) {
                        input_nik.setError("Masukkan NIK");
                    } else if (!isNIKValid(input_nik.getText().toString().trim())) {
                        input_nik.setError("NIK-nya gak valid masukkan NIK yang Benar");
                    } else if (input_nama_lengkap.getText().toString().equals("")) {
                        input_nama_lengkap.setError("Masukkan Nama Lengkap");
                    } else if (input_tempat_lahir.getText().toString().equals("")) {
                        input_tempat_lahir.setError("Masukkan Tempat Lahir");
                    } else if (input_tanggal_lahir.getText().toString().equals("")) {
                        input_tanggal_lahir.setError("Masukkan Tanggal Lahir");
                    } else if (input_alamat.getText().toString().equals("")) {
                        input_alamat.setError("Masukkan Alamat");
                    } else {
                        try {
                            aksi_verifikasi_user_kyc();
                        } catch (UnsupportedEncodingException e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
            });

            swipe_detail.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
                @Override
                public void onRefresh() {
                    try {
                        aksi_cek_verifikasi_kyc();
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
                    getOnBackPressedDispatcher().onBackPressed();
                }
            });

        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }
    }


    private void aksi_verifikasi_user_kyc() throws UnsupportedEncodingException {

        AlertDialog alertLoading = new AlertDialog.Builder(this).create();
        LayoutInflater inflater = ((Activity) this).getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.alert_loading, null);
        alertLoading.setView(dialogView);
        ColorDrawable back = new ColorDrawable(Color.TRANSPARENT);
        InsetDrawable inset = new InsetDrawable(back, 0);
        alertLoading.getWindow().setBackgroundDrawable(inset);
        alertLoading.setCancelable(false);

        //GENERATE TOKEN BAREAR
        final String str_token_bearer = Bearer.generateToken();
        alertLoading.show();

        final String v_mst_user_kyc_kode = encrypt(str_mst_user_kode, Key.key);
        final String v_mst_user_kyc_nik = encrypt(input_nik.getText().toString().trim(), Key.key);
        final String v_mst_user_kyc_nama_lengkap = encrypt(input_nama_lengkap.getText().toString().trim(), Key.key);
        final String v_mst_user_kyc_tempat_lahir = encrypt(input_tempat_lahir.getText().toString().trim(), Key.key);
        final String v_mst_user_kyc_tanggal_lahir = encrypt(str_mst_user_tanggal_lahir, Key.key);
        final String v_mst_user_kyc_alamat = encrypt(URLEncoder.encode(input_alamat.getText().toString().trim(), "UTF-8"), Key.key);

        VolleyMultipartRequest multipartRequest = new VolleyMultipartRequest(Request.Method.POST, Server.api_kyc_activity_verifikasi,
                response -> {
                    String result = new String(response.data);
                    JSONObject jsonObjectData = null;

                    try {
                        JSONObject jsonObjectResponse = new JSONObject(result);
                        String status = jsonObjectResponse.getString("status");
                        String pesan = jsonObjectResponse.getString("pesan");
                        String data = jsonObjectResponse.getString("data");

                        if (status.equals("001")) {
                            jsonObjectData = new JSONObject(data);
                            String token = decrypt(jsonObjectData.getString("token"), Key.keytoken);
                            String value = decrypt(jsonObjectData.getString("value"), token);
                            //jsonObjectData = new JSONObject(value);

                            alertLoading.dismiss();
                            aksi_cek_verifikasi_kyc();
                        }

                        //GAGAL UPLOAD FOTO
                        if (status.equals("009")) {
                            dialog_chat(status, pesan);
                            alertLoading.dismiss();
                        }

                        //NIK TELAH TERDAFTAR
                        if (status.equals("010")) {
                            dialog_nik_terpakai(status, pesan);
                            alertLoading.dismiss();
                        }

                        //SUDAH VERIFIKASI KYC
                        if (status.equals("003")) {
                            dialog_sudah_verifikasi(status, pesan);
                            alertLoading.dismiss();
                        }

                        //VERIFIKASI KYC PENDING
                        if (status.equals("008")) {
                            dialog_kyc_pending(status, pesan);
                            alertLoading.dismiss();
                        }

                        //BELUM TERDAFTAR
                        if (status.equals("007")) {
                            dialog_belum_terdaftar(status, pesan);
                            alertLoading.dismiss();
                        }

                        //AKUN PENDING
                        if (status.equals("005")) {
                            dialog_chat(status, pesan);
                            alertLoading.dismiss();
                        }

                        //AKUN DIBLOKIR
                        if (status.equals("006")) {
                            dialog_chat(status, pesan);
                            alertLoading.dismiss();
                        }

                        //LIMIT REQUEST
                        if (status.equals("002")) {
                            dialog_error(status, pesan);
                            alertLoading.dismiss();
                        }

                        //TOKEN INVALID
                        if (status.equals("400")) {
                            dialog_login_ulang(status, pesan);
                            alertLoading.dismiss();
                        }

                        //PARAMETER TOKEN INVALID
                        if (status.equals("004")) {
                            dialog_error(status, pesan);
                            alertLoading.dismiss();
                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                        alertLoading.dismiss();
                    }
                },
                error -> {
                    error.printStackTrace();
                    FirebaseCrashlytics.getInstance().recordException(error);
                    alertLoading.dismiss();
                    dialog_koneksiterputus();
                });

        Map<String, String> headers = new HashMap<>();
        headers.put("Authorization", "Bearer " + str_token_bearer);
        headers.put("api-key", str_mst_user_token);
        multipartRequest.setHeaders(headers);

        Map<String, String> params = new HashMap<>();
        params.put("mst_user_kyc_kode", v_mst_user_kyc_kode);
        params.put("mst_user_kyc_nik", v_mst_user_kyc_nik);
        params.put("mst_user_kyc_nama_lengkap", v_mst_user_kyc_nama_lengkap);
        params.put("mst_user_kyc_tempat_lahir", v_mst_user_kyc_tempat_lahir);
        params.put("mst_user_kyc_tanggal_lahir", v_mst_user_kyc_tanggal_lahir);
        params.put("mst_user_kyc_alamat", v_mst_user_kyc_alamat);
        multipartRequest.setParams(params);

        Map<String, VolleyMultipartRequest.DataPart> byteData = new HashMap<>();
        if (imageUriKTP != null) {
            byteData.put("mst_user_kyc_ktp", new VolleyMultipartRequest.DataPart("ktp.jpg", getFileDataFromUri(imageUriKTP), "image/jpeg"));
        }

        if (imageUriFace != null) {
            byteData.put("mst_user_kyc_wajah", new VolleyMultipartRequest.DataPart("wajah.jpg", getFileDataFromUri(imageUriFace), "image/jpeg"));
        }
        multipartRequest.setByteData(byteData);

        if (requestQueue == null) {
            requestQueue = Volley.newRequestQueue(this);
        }

        multipartRequest.setRetryPolicy(new DefaultRetryPolicy(
                60000,
                DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));

        requestQueue.add(multipartRequest);
    }


    private void aksi_cek_verifikasi_kyc() {

        AlertDialog alertLoading = new AlertDialog.Builder(this).create();
        LayoutInflater inflater = (this).getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.alert_loading, null);
        alertLoading.setView(dialogView);
        ColorDrawable back = new ColorDrawable(Color.TRANSPARENT);
        InsetDrawable inset = new InsetDrawable(back, 0);
        alertLoading.getWindow().setBackgroundDrawable(inset);
        alertLoading.setCancelable(false);

        //GENERATE TOKEN BAREAR
        final String str_token_bearer = Bearer.generateToken();

        final String v_mst_user_kyc_kode = encrypt(str_mst_user_kode, Key.key);
        final String v_mst_user_kyc_email = encrypt(str_mst_user_email, Key.key);

        swipe_detail.setRefreshing(false);
        alertLoading.show();

        StringRequest stringRequest = new StringRequest(Request.Method.POST, Server.api_kyc_activity_cek,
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

                            //KYC SUDAH BERHASIL
                            if (status.equals("003")) {
                                jsonObjectData = new JSONObject(data);
                                String token = decrypt(jsonObjectData.getString("token"), Key.keytoken);
                                String value = decrypt(jsonObjectData.getString("value"), token);
                                //jsonObjectData = new JSONObject(value);

                                alertLoading.dismiss();
                                scroll_input_kyc.setVisibility(View.GONE);
                                btn_verifikasi_kyc.setVisibility(View.GONE);
                                linear_pesan_kyc.setVisibility(View.GONE);
                                linear_kyc_status.setVisibility(View.VISIBLE);
                                img_kyc_sukses.setVisibility(View.VISIBLE);
                                img_kyc_pending.setVisibility(View.GONE);
                                txt_kyc_deskripsi.setText("Sip akun kamu udah berhasil diupgrade.\nSaatnya nikmati fitur tanpa batas!");
                            }

                            //KYC SEDANG SIPROSES
                            if (status.equals("005")) {
                                alertLoading.dismiss();
                                scroll_input_kyc.setVisibility(View.GONE);
                                btn_verifikasi_kyc.setVisibility(View.GONE);
                                linear_pesan_kyc.setVisibility(View.GONE);
                                linear_kyc_status.setVisibility(View.VISIBLE);
                                img_kyc_sukses.setVisibility(View.GONE);
                                img_kyc_pending.setVisibility(View.VISIBLE);
                                txt_kyc_deskripsi.setText("Akun kamu lagi proses upgrade.\nMohon tunggu sebentar!");
                            }

                            //KYC GAGAL
                            if (status.equals("006")) {
                                alertLoading.dismiss();
                                scroll_input_kyc.setVisibility(View.VISIBLE);
                                btn_verifikasi_kyc.setVisibility(View.VISIBLE);
                                linear_pesan_kyc.setVisibility(View.VISIBLE);
                                linear_kyc_status.setVisibility(View.GONE);
                                img_kyc_sukses.setVisibility(View.GONE);
                                img_kyc_pending.setVisibility(View.GONE);

                                try {
                                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                                        txt_pesan_kyc.setText(
                                                Html.fromHtml(
                                                        pesan,
                                                        Html.FROM_HTML_MODE_LEGACY,
                                                        new URLImageParser(
                                                                txt_pesan_kyc,
                                                                KycActivity.this
                                                        ), null));
                                    } else {
                                        txt_pesan_kyc.setText(
                                                Html.fromHtml(
                                                        pesan,
                                                        new URLImageParser(
                                                                txt_pesan_kyc,
                                                                KycActivity.this
                                                        ), null));
                                    }
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    FirebaseCrashlytics.getInstance().recordException(e);
                                }
                            }

                            //AKUN BELUM DIUPGRADE
                            if (status.equals("007")) {
                                alertLoading.dismiss();
                                scroll_input_kyc.setVisibility(View.VISIBLE);
                                btn_verifikasi_kyc.setVisibility(View.VISIBLE);
                                linear_pesan_kyc.setVisibility(View.GONE);
                                linear_kyc_status.setVisibility(View.GONE);
                                img_kyc_sukses.setVisibility(View.GONE);
                                img_kyc_pending.setVisibility(View.GONE);
                            }

                            //TOKEN INVALID
                            if (status.equals("400")) {
                                dialog_login_ulang(status, pesan);
                                alertLoading.dismiss();
                            }

                            //PARAMETER TOKEN INVALID
                            if (status.equals("004")) {
                                dialog_error(status, pesan);
                                alertLoading.dismiss();
                            }

                        } catch (JSONException e) {
                            e.printStackTrace();
                            FirebaseCrashlytics.getInstance().recordException(e);
                            alertLoading.dismiss();
                        }

                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        try {
                            error.printStackTrace();
                            FirebaseCrashlytics.getInstance().recordException(error);
                            alertLoading.dismiss();
                            dialog_koneksiterputus();
                        } catch (Exception e) {
                            e.printStackTrace();
                            FirebaseCrashlytics.getInstance().recordException(e);
                        }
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
                params.put("mst_user_kyc_kode", v_mst_user_kyc_kode);
                params.put("mst_user_kyc_email", v_mst_user_kyc_email);
                return params;
            }
        };

        stringRequest.setRetryPolicy(new DefaultRetryPolicy(0, DefaultRetryPolicy.DEFAULT_MAX_RETRIES, DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));

        if (requestQueue == null) {
            requestQueue = Volley.newRequestQueue(this);
        }
        requestQueue.add(stringRequest);
    }


    private byte[] getFileDataFromUri(Uri uri) {
        try {
            // 1. Dapatkan input stream dari URI
            InputStream inputStream = getContentResolver().openInputStream(uri);

            // 2. Decode bitmap dengan opsi untuk kompresi memori
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeStream(inputStream, null, options);

            // Hitung sample size untuk mengurangi ukuran bitmap
            options.inSampleSize = calculateInSampleSize(options, 1024, 1024);
            options.inJustDecodeBounds = false;

            // Reset input stream karena sudah dibaca
            inputStream.close();
            inputStream = getContentResolver().openInputStream(uri);

            // 3. Decode lagi dengan ukuran yang disesuaikan
            Bitmap bitmap = BitmapFactory.decodeStream(inputStream, null, options);

            // 4. Kompres gambar ke JPEG kualitas 75%
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.JPEG, 75, baos); // 75 = kualitas cukup bagus & kecil

            return baos.toByteArray();

        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    private int calculateInSampleSize(BitmapFactory.Options options, int reqWidth, int reqHeight) {
        final int height = options.outHeight;
        final int width = options.outWidth;
        int inSampleSize = 1;

        if (height > reqHeight || width > reqWidth) {
            final int halfHeight = height / 2;
            final int halfWidth = width / 2;

            while ((halfHeight / inSampleSize) >= reqHeight && (halfWidth / inSampleSize) >= reqWidth) {
                inSampleSize *= 2;
            }
        }

        return inSampleSize;
    }


    //BOTTOMSHEET DIALOG
    BottomSheetDialog bottomSheetDialog;
    BottomSheetBehavior bottomSheetBehavior;
    View bottomSheetView;

    // CEK NIK
    public static boolean isNIKValid(String nik) {
        if (nik == null || !nik.matches("\\d{16}")) {
            return false; // Harus 16 digit angka
        }

        String kodeWilayah = nik.substring(0, 6);
        String tanggalLahir = nik.substring(6, 12);
        String nomorUrut = nik.substring(12, 16);

        // Cek kode wilayah (6 digit) - bisa kamu kembangkan lebih lanjut jika perlu validasi dengan data wilayah resmi
        if (!kodeWilayah.matches("\\d{6}")) {
            return false;
        }

        // Cek tanggal lahir (DDMMYY)
        int tanggal = Integer.parseInt(tanggalLahir.substring(0, 2));
        int bulan = Integer.parseInt(tanggalLahir.substring(2, 4));
        int tahun = Integer.parseInt(tanggalLahir.substring(4, 6));

        // Jika tanggal > 40, berarti perempuan â†’ kurangi 40
        if (tanggal > 40) {
            tanggal -= 40;
        }

        // Validasi tanggal, bulan
        if (tanggal < 1 || tanggal > 31 || bulan < 1 || bulan > 12) {
            return false;
        }

        // Nomor urut juga harus angka 0001 - 9999
        if (!nomorUrut.matches("\\d{4}")) {
            return false;
        }

        return true;
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (!isKycChecked) {
            try {
                aksi_cek_verifikasi_kyc();
                isKycChecked = true;
            } catch (Exception e) {
                e.printStackTrace();
                FirebaseCrashlytics.getInstance().recordException(e);
            }
        }
    }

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

    public void dialog_nik_terpakai(String status, String pesan) {
        try {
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
            txt_infokanan.setText("Tutup");

            txt_infojudul.setText("NIK Nya sudah terpakai !");
            txt_infojuduldetail.setText(status + " " + pesan);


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

    public void dialog_kyc_gagal(String status, String pesan) {
        try {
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
            txt_infokanan.setText("Tutup");

            txt_infojudul.setText("Upgrade Akun Kamu Gagal ðŸ˜ž");
            txt_infojuduldetail.setText(status + " " + pesan);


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

    public void dialog_belum_terdaftar(String status, String pesan) {
        try {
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
            txt_infokanan.setText("Tutup");

            txt_infojudul.setText("Belum Terdaftar");
            txt_infojuduldetail.setText(status + " " + pesan);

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

    public void dialog_belum_ambil_foto(String status, String pesan) {
        try {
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
            txt_infokanan.setText("Tutup");

            txt_infojudul.setText("Foto-nya belum di ambil ðŸ˜ž");
            txt_infojuduldetail.setText(status + " " + pesan);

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

    public void dialog_sudah_verifikasi(String status, String pesan) {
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

            txt_infojudul.setText("Akun kamu udah di upgrade!");
            txt_infojuduldetail.setText(status + " " + pesan);

            txt_infokanan.setText("Oke");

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

    public void dialog_kyc_pending(String status, String pesan) {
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

            txt_infojudul.setText("Harap tunggu sebentarâœ‹");
            txt_infojuduldetail.setText(status + " " + pesan);

            txt_infokanan.setText("Oke");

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

    public void dialog_chat(String status, String pesan) {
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
            txt_infokiri.setText("Chat");

            txt_infojudul.setText("Ada kesalahan!");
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
                    try {
                        bottomSheetDialog.dismiss();
                        String text = "";
                        String toNumber = getString(R.string.whatsapp);
                        Intent intent = new Intent(Intent.ACTION_VIEW);
                        intent.setData(Uri.parse("http://api.whatsapp.com/send?phone=" + toNumber + "&text=" + text));
                        startActivity(intent);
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


    public void dialog_login_ulang(String status, String pesan) {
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

    //TANGGAL
    private void showTanggalAwal() {
        try {
            Calendar newCalendar = Calendar.getInstance();

            if (str_mst_user_tanggal_lahir != null && !str_mst_user_tanggal_lahir.isEmpty()) {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
                Date date = sdf.parse(str_mst_user_tanggal_lahir);
                if (date != null) {
                    newCalendar.setTime(date);
                }
            }

            datePickerDialog = new DatePickerDialog(this, new DatePickerDialog.OnDateSetListener() {
                @Override
                public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                    Calendar newDate = Calendar.getInstance();
                    newDate.set(year, monthOfYear, dayOfMonth);

                    simpleDateFormat = new SimpleDateFormat("dd-MM-yyyy", Locale.US);
                    input_tanggal_lahir.setText(simpleDateFormat.format(newDate.getTime()));

                    simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
                    str_mst_user_tanggal_lahir = simpleDateFormat.format(newDate.getTime());
                }

            }, newCalendar.get(Calendar.YEAR), newCalendar.get(Calendar.MONTH), newCalendar.get(Calendar.DAY_OF_MONTH));
            datePickerDialog.show();
            datePickerDialog.getButton(DatePickerDialog.BUTTON_NEGATIVE).setTextColor(getResources().getColor(R.color.gray));
            datePickerDialog.getButton(DatePickerDialog.BUTTON_POSITIVE).setTextColor(getResources().getColor(R.color.biru));
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }
    }

    private void checkCameraPermission(int requestCode) {
        if (ContextCompat.checkSelfPermission(this, android.Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{android.Manifest.permission.CAMERA}, requestCode);
        } else {
            if (requestCode == PERMISSION_REQUEST_CAMERA_KTP) {
                openCamera(REQUEST_IMAGE_KTP);
            } else if (requestCode == PERMISSION_REQUEST_CAMERA_FACE) {
                openCamera(REQUEST_IMAGE_FACE);
            }
        }
    }

    private void openCamera(int requestCode) {
        try {
            Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            if (intent.resolveActivity(getPackageManager()) != null) {
                File photoFile = createImageFile();
                if (photoFile != null) {
                    imageUri = FileProvider.getUriForFile(this, getPackageName() + ".provider", photoFile);
                    intent.putExtra(MediaStore.EXTRA_OUTPUT, imageUri);
                    startActivityForResult(intent, requestCode);
                }
            }
        } catch (Exception e) {
            FirebaseCrashlytics.getInstance().recordException(e);
        }
    }

    private File createImageFile() throws IOException {
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(new Date());
        String imageFileName = "JPEG_" + timeStamp + "_";
        File storageDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        return File.createTempFile(imageFileName, ".jpg", storageDir);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode == RESULT_OK) {
            if (requestCode == REQUEST_IMAGE_KTP) {
                imageUriKTP = imageUri;
                result_identity_card.setImageURI(imageUriKTP);
                result_identity_card.setVisibility(View.VISIBLE);
                get_identity_card.setVisibility(View.GONE);
                txt_identity_card.setVisibility(View.GONE);
                btn_ulangi_ktp.setVisibility(View.VISIBLE);
            } else if (requestCode == REQUEST_IMAGE_FACE) {
                imageUriFace = imageUri;
                result_face.setImageURI(imageUriFace);
                result_face.setVisibility(View.VISIBLE);
                get_face.setVisibility(View.GONE);
                txt_face.setVisibility(View.GONE);
                btn_ulangi_wajah.setVisibility(View.VISIBLE);
            }
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            if (requestCode == PERMISSION_REQUEST_CAMERA_KTP) {
                openCamera(REQUEST_IMAGE_KTP);
            } else if (requestCode == PERMISSION_REQUEST_CAMERA_FACE) {
                openCamera(REQUEST_IMAGE_FACE);
            }
        } else {
            Toast.makeText(this, "Izin kamera diperlukan untuk mengambil foto", Toast.LENGTH_SHORT).show();
        }
    }

}
