package com.wakafcorner.pro.LoginActivity;

import static com.wakafcorner.pro.Utility.Hash.decrypt;
import static com.wakafcorner.pro.Utility.Hash.encrypt;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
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
import com.wakafcorner.pro.AwalActivity.AwalActivity;
import com.wakafcorner.pro.DaftarActivity.DaftarActivity;
import com.wakafcorner.pro.MainActivity.MainActivity;
import com.wakafcorner.pro.PasswordActivity.PasswordLupaActivity;
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.Utility.Bearer;
import com.wakafcorner.pro.Utility.Biometrik;
import com.wakafcorner.pro.Utility.Key;
import com.wakafcorner.pro.Utility.PinTransaksi.PinLoginMasukkan;
import com.wakafcorner.pro.Utility.PinTransaksi.PinTransaksiCek;
import com.wakafcorner.pro.Utility.Server;
import com.wakafcorner.pro.Utility.Session;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LoginActivity extends AppCompatActivity {

    //SESSION
    Session session;

    //BIOMETRIK
    Biometrik biometrik;

    //QUEUE
    RequestQueue requestQueue;

    //VARIABLE
    EditText txt_mst_user_email;
    EditText txt_mst_user_password;
    ImageView img_mst_user_password;
    TextView txt_password_lupa;
    ProgressBar pgr_loading;
    CardView btn_login;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        try {
            //NEW TOOLBAR
            WindowCompat.setDecorFitsSystemWindows(getWindow(), false);

            EdgeToEdge.enable(this);

            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.activity_root), (v, insets) -> {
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

            //SESSION
            session = new Session(this);

            //BIOMETRIK
            biometrik = new Biometrik(this);

            //VARIABLE
            txt_mst_user_email = findViewById(R.id.txt_mst_user_email);
            txt_mst_user_password = findViewById(R.id.txt_mst_user_password);
            img_mst_user_password = findViewById(R.id.img_mst_user_password);
            txt_password_lupa = findViewById(R.id.txt_password_lupa);
            pgr_loading = findViewById(R.id.pgr_loading);
            btn_login = findViewById(R.id.btn_login);

            img_mst_user_password.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (txt_mst_user_password.getTransformationMethod().equals(PasswordTransformationMethod.getInstance())) {
                        img_mst_user_password.setBackgroundResource(R.drawable.ic_password_tutup);
                        txt_mst_user_password.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                    } else {
                        img_mst_user_password.setBackgroundResource(R.drawable.ic_password_lihat);
                        txt_mst_user_password.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    }
                }
            });

            txt_password_lupa.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        Intent intent = new Intent(LoginActivity.this, PasswordLupaActivity.class);
                        if (Build.VERSION.SDK_INT > 23) {
                            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                            startActivity(intent);
                            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                            finish();
                        } else {
                            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                            startActivity(intent);
                            finish();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }
            });

            btn_login.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (!isEmailValid(txt_mst_user_email.getText().toString())) {
                        txt_mst_user_email.setError("Silahkan masukkan email yang benar");
                    } else if (txt_mst_user_password.getText().toString().equals("") || txt_mst_user_password.getText().length() < 7) {
                        txt_mst_user_password.setError("Silahkan masukkan password minimal 7 karakter");
                    } else {
                        aksi_login();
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
            Intent intent = new Intent(LoginActivity.this, AwalActivity.class);
            if (Build.VERSION.SDK_INT > 23) {
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
                finish();
            } else {
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                finish();
            }
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }
    }

    //CEK EMAIL
    public static boolean isEmailValid(String email) {
        String expression = "^[\\w\\.-]+@([\\w\\-]+\\.)+[A-Z]{2,4}$";
        Pattern pattern = Pattern.compile(expression, Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }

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


    //AKSI
    private void aksi_login() {
        //GENERATE TOKEN BAREAR
        final String str_token_bearer = Bearer.generateToken();

        pgr_loading.setVisibility(View.VISIBLE);
        btn_login.setVisibility(View.GONE);

        final String mtxt_mst_user_email = encrypt(txt_mst_user_email.getText().toString().trim(), Key.key);
        final String mtxt_mst_user_password = encrypt(txt_mst_user_password.getText().toString().trim(), Key.key);

        StringRequest stringRequest = new StringRequest(Request.Method.POST, Server.api_login_activity_cek,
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

                                JSONArray jsonArray = jsonObjectData.getJSONArray("user");
                                for (int i = 0; i < jsonArray.length(); i++) {
                                    JSONObject object = jsonArray.getJSONObject(i);

                                    String mmst_user_kode = decrypt(object.getString("mst_user_kode").trim(), Key.key);
                                    String mmst_user_nama_lengkap = decrypt(object.getString("mst_user_nama_lengkap").trim(), Key.key);
                                    String mmst_user_nomor_hp = decrypt(object.getString("mst_user_nomor_hp").trim(), Key.key);
                                    String mmst_user_email = decrypt(object.getString("mst_user_email").trim(), Key.key);
                                    String mmst_user_tipe = decrypt(object.getString("mst_user_tipe").trim(), Key.key);
                                    String mmst_user_referal_kode = decrypt(object.getString("mst_user_referal_kode").trim(), Key.key);
                                    String mmst_user_referal_bonus = decrypt(object.getString("mst_user_referal_bonus").trim(), Key.key);
                                    String mmst_user_token = decrypt(object.getString("mst_user_token").trim(), Key.key);
                                    String mst_user_status = decrypt(object.getString("mst_user_status").trim(), Key.key);

                                    try {
                                        PinTransaksiCek.cek_pin_transaksi(LoginActivity.this, mmst_user_kode, mmst_user_token, new PinTransaksiCek.Callback() {
                                            @Override
                                            public void onResult(boolean isActive) {
                                                if (isActive) {
                                                    biometrik.createBiometric(
                                                            encrypt(mmst_user_kode, Key.key),
                                                            encrypt(mmst_user_email, Key.key),
                                                            encrypt(mmst_user_token, Key.key));

                                                    PinLoginMasukkan.aksi_dialog_pin_transaksi(LoginActivity.this, findViewById(android.R.id.content), mmst_user_kode, mmst_user_token, new PinLoginMasukkan.PinDialogCallback() {
                                                        @Override
                                                        public void onResult(boolean isCorrect) {
                                                            if (isCorrect) {
                                                                session.createSession(
                                                                        encrypt(mmst_user_kode, Key.key),
                                                                        encrypt(mmst_user_nama_lengkap, Key.key),
                                                                        encrypt(mmst_user_nomor_hp, Key.key),
                                                                        encrypt(mmst_user_email, Key.key),
                                                                        encrypt(mmst_user_tipe, Key.key),
                                                                        encrypt(mmst_user_referal_kode, Key.key),
                                                                        encrypt(mmst_user_referal_bonus, Key.key),
                                                                        encrypt(mmst_user_token, Key.key),
                                                                        encrypt("", Key.key),
                                                                        encrypt(mst_user_status, Key.key));

                                                                Intent intent = new Intent(LoginActivity.this, MainActivity.class);

                                                                if (Build.VERSION.SDK_INT > 23) {
                                                                    intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                                                                    startActivity(intent);
                                                                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                                                                    finish();
                                                                } else {
                                                                    intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                                                                    startActivity(intent);
                                                                    finish();
                                                                }
                                                            }
                                                        }

                                                        @Override
                                                        public void onError(String errorMessage) {

                                                        }

                                                        @Override
                                                        public void onDialogDismissed() {

                                                        }
                                                    });
                                                } else {
                                                    session.createSession(
                                                            encrypt(mmst_user_kode, Key.key),
                                                            encrypt(mmst_user_nama_lengkap, Key.key),
                                                            encrypt(mmst_user_nomor_hp, Key.key),
                                                            encrypt(mmst_user_email, Key.key),
                                                            encrypt(mmst_user_tipe, Key.key),
                                                            encrypt(mmst_user_referal_kode, Key.key),
                                                            encrypt(mmst_user_referal_bonus, Key.key),
                                                            encrypt(mmst_user_token, Key.key),
                                                            encrypt("", Key.key),
                                                            encrypt(mst_user_status, Key.key));

                                                    Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                                                    if (Build.VERSION.SDK_INT > 23) {
                                                        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                                                        startActivity(intent);
                                                        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                                                        finish();
                                                    } else {
                                                        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                                                        startActivity(intent);
                                                        finish();
                                                    }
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

                                pgr_loading.setVisibility(View.GONE);
                                btn_login.setVisibility(View.VISIBLE);
                            }

                            //USERNAME ATAU PASSWORD SALAH
                            if (status.equals("002")) {
                                dialog_salah(status, pesan);
                                pgr_loading.setVisibility(View.GONE);
                                btn_login.setVisibility(View.VISIBLE);
                            }

                            //BELUM TERDAFTAR
                            if (status.equals("007")) {
                                dialog_belumterdaftar(status, pesan);
                                pgr_loading.setVisibility(View.GONE);
                                btn_login.setVisibility(View.VISIBLE);
                            }

                            //LOGIN GAGAL
                            if (status.equals("003")) {
                                dialog_error(status, pesan);
                                pgr_loading.setVisibility(View.GONE);
                                btn_login.setVisibility(View.VISIBLE);
                            }

                            //AKUN PENDING
                            if (status.equals("005")) {
                                dialog_chat(status, pesan);
                                pgr_loading.setVisibility(View.GONE);
                                btn_login.setVisibility(View.VISIBLE);
                            }

                            //AKUN DIBLOKIR
                            if (status.equals("006")) {
                                dialog_chat(status, pesan);
                                pgr_loading.setVisibility(View.GONE);
                                btn_login.setVisibility(View.VISIBLE);
                            }

                            //TOKEN INVALID
                            if (status.equals("400")) {
                                dialog_error(status, pesan);
                                pgr_loading.setVisibility(View.GONE);
                                btn_login.setVisibility(View.VISIBLE);
                            }

                            //PARAMETER TOKEN INVALID
                            if (status.equals("004")) {
                                dialog_error(status, pesan);
                                pgr_loading.setVisibility(View.GONE);
                                btn_login.setVisibility(View.VISIBLE);
                            }

                        } catch (JSONException e) {
                            e.printStackTrace();
                            FirebaseCrashlytics.getInstance().recordException(e);
                            pgr_loading.setVisibility(View.GONE);
                            btn_login.setVisibility(View.VISIBLE);
                        }

                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        try {
                            error.printStackTrace();
                            FirebaseCrashlytics.getInstance().recordException(error);
                            pgr_loading.setVisibility(View.GONE);
                            btn_login.setVisibility(View.VISIBLE);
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
                return headers;
            }

            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("mst_user_email", mtxt_mst_user_email);
                params.put("mst_user_password", mtxt_mst_user_password);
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

    public void dialog_salah(String status, String pesan) {
        try {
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
            txt_infokiri.setText("Coba lagi");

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
                    if (!isEmailValid(txt_mst_user_email.getText().toString())) {
                        txt_mst_user_email.setError("Silahkan masukkan email yang benar");
                    } else if (txt_mst_user_password.getText().toString().equals("") || txt_mst_user_password.getText().length() < 7) {
                        txt_mst_user_password.setError("Silahkan masukkan password minimal 7 karakter");
                    } else {
                        aksi_login();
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

    public void dialog_belumterdaftar(String status, String pesan) {
        try {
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
            txt_infokanan.setText("Nanti");

            //KIRI
            CardView btn_infokiri = bottomSheetView.findViewById(R.id.btn_infokiri);
            TextView txt_infokiri = bottomSheetView.findViewById(R.id.txt_infokiri);
            txt_infokiri.setText("Daftar");

            txt_infojudul.setText("Belum terdaftar");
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
                        Intent intent = new Intent(LoginActivity.this, DaftarActivity.class);
                        if (Build.VERSION.SDK_INT > 23) {
                            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                            startActivity(intent);
                            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                            finish();
                        } else {
                            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                            startActivity(intent);
                            finish();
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
