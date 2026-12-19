package com.wakafcorner.pro.PasswordActivity;

import static com.wakafcorner.pro.Utility.Hash.decrypt;
import static com.wakafcorner.pro.Utility.Hash.encrypt;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.util.TypedValue;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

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
import com.wakafcorner.pro.LoginActivity.LoginActivity;
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.Utility.Bearer;
import com.wakafcorner.pro.Utility.Key;
import com.wakafcorner.pro.Utility.Server;
import com.wakafcorner.pro.Utility.Session;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class PasswordEditActivity extends AppCompatActivity {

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

    //VARIABLE TOOLBAR
    LinearLayout linear_background;
    LinearLayout linear_toolbar;
    LinearLayout linear_tutup;

    //VARIABLE PASSWORD SEKARANG
    EditText txt_mst_user_password_sekarang;
    ImageView img_mst_user_password_sekarang;

    //VARIABLE PASSWORD baru satu
    EditText txt_mst_user_password_baru_satu;
    ImageView img_mst_user_password_baru_satu;

    //VARIABLE PASSWORD SEKARANG
    EditText txt_mst_user_password_baru_dua;
    ImageView img_mst_user_password_baru_dua;

    ProgressBar pgr_loading;
    CardView btn_simpan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_password_edit);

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

            //VARIABLE TOOLBAR
            linear_background = findViewById(R.id.linear_background);
            linear_toolbar = findViewById(R.id.linear_toolbar);
            linear_tutup = findViewById(R.id.linear_tutup);

            //VARIABLE PASSWORD SEKARANG
            txt_mst_user_password_sekarang = findViewById(R.id.txt_mst_user_password_sekarang);
            img_mst_user_password_sekarang = findViewById(R.id.img_mst_user_password_sekarang);

            //VARIABLE PASSWORD baru satu
            txt_mst_user_password_baru_satu = findViewById(R.id.txt_mst_user_password_baru_satu);
            img_mst_user_password_baru_satu = findViewById(R.id.img_mst_user_password_baru_satu);

            //VARIABLE PASSWORD SEKARANG
            txt_mst_user_password_baru_dua = findViewById(R.id.txt_mst_user_password_baru_dua);
            img_mst_user_password_baru_dua = findViewById(R.id.img_mst_user_password_baru_dua);

            pgr_loading = findViewById(R.id.pgr_loading);
            btn_simpan = findViewById(R.id.btn_simpan);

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

            img_mst_user_password_sekarang.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (txt_mst_user_password_sekarang.getTransformationMethod().equals(PasswordTransformationMethod.getInstance())) {
                        img_mst_user_password_sekarang.setBackgroundResource(R.drawable.ic_password_tutup);
                        txt_mst_user_password_sekarang.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                    } else {
                        img_mst_user_password_sekarang.setBackgroundResource(R.drawable.ic_password_lihat);
                        txt_mst_user_password_sekarang.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    }
                }
            });

            img_mst_user_password_baru_satu.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (txt_mst_user_password_baru_satu.getTransformationMethod().equals(PasswordTransformationMethod.getInstance())) {
                        img_mst_user_password_baru_satu.setBackgroundResource(R.drawable.ic_password_tutup);
                        txt_mst_user_password_baru_satu.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                    } else {
                        img_mst_user_password_baru_satu.setBackgroundResource(R.drawable.ic_password_lihat);
                        txt_mst_user_password_baru_satu.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    }
                }
            });

            img_mst_user_password_baru_dua.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (txt_mst_user_password_baru_dua.getTransformationMethod().equals(PasswordTransformationMethod.getInstance())) {
                        img_mst_user_password_baru_dua.setBackgroundResource(R.drawable.ic_password_tutup);
                        txt_mst_user_password_baru_dua.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                    } else {
                        img_mst_user_password_baru_dua.setBackgroundResource(R.drawable.ic_password_lihat);
                        txt_mst_user_password_baru_dua.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    }
                }
            });


            //ACTION
            btn_simpan.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (txt_mst_user_password_sekarang.getText().length() < 8) {
                        txt_mst_user_password_sekarang.setError("Silahkan masukkan password minimal 8 karakter");
                    } else if (txt_mst_user_password_baru_satu.getText().length() < 8) {
                        txt_mst_user_password_baru_satu.setError("Silahkan masukkan password minimal 8 karakter");
                    } else if (txt_mst_user_password_baru_dua.getText().length() < 8) {
                        txt_mst_user_password_baru_dua.setError("Silahkan masukkan password minimal 8 karakter");
                    } else {
                        if (txt_mst_user_password_baru_satu.getText().toString().trim().equals(txt_mst_user_password_baru_dua.getText().toString().trim())) {
                            aksi_simpan();
                        } else {
                            Toast.makeText(PasswordEditActivity.this, "Password baru kamu tidak sama", Toast.LENGTH_SHORT).show();
                        }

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

    //CEK EMAIL
    public static boolean isEmailValid(String email) {
        String expression = "^[\\w\\.-]+@([\\w\\-]+\\.)+[A-Z]{2,4}$";
        Pattern pattern = Pattern.compile(expression, Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }

    //AKSI
    private void aksi_simpan() {
        //GENERATE TOKEN BAREAR
        final String str_token_bearer = Bearer.generateToken();

        pgr_loading.setVisibility(View.VISIBLE);
        btn_simpan.setVisibility(View.GONE);

        final String v_mst_user_kode = encrypt(str_mst_user_kode, Key.key);
        final String v_mst_user_password_sekarang = encrypt(txt_mst_user_password_sekarang.getText().toString().trim(), Key.key);
        final String v_mst_user_password_baru_satu = encrypt(txt_mst_user_password_baru_satu.getText().toString().trim(), Key.key);
        final String v_mst_user_password_baru_dua = encrypt(txt_mst_user_password_baru_dua.getText().toString().trim(), Key.key);

        StringRequest stringRequest = new StringRequest(Request.Method.POST, Server.api_password_activity_simpan,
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
                                //jsonObjectData = new JSONObject(value);

                                try {
                                    session.keluar();
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    FirebaseCrashlytics.getInstance().recordException(e);
                                }

                                pgr_loading.setVisibility(View.GONE);
                                btn_simpan.setVisibility(View.VISIBLE);
                            }

                            //TOKEN INVALID
                            if (status.equals("002")) {
                                dialog_error(status, pesan);
                                pgr_loading.setVisibility(View.GONE);
                                btn_simpan.setVisibility(View.VISIBLE);
                            }

                            //TOKEN INVALID
                            if (status.equals("400")) {
                                dialog_error(status, pesan);
                                pgr_loading.setVisibility(View.GONE);
                                btn_simpan.setVisibility(View.VISIBLE);
                            }

                            //PARAMETER TOKEN INVALID
                            if (status.equals("004")) {
                                dialog_error(status, pesan);
                                pgr_loading.setVisibility(View.GONE);
                                btn_simpan.setVisibility(View.VISIBLE);
                            }

                        } catch (JSONException e) {
                            e.printStackTrace();
                            FirebaseCrashlytics.getInstance().recordException(e);
                            pgr_loading.setVisibility(View.GONE);
                            btn_simpan.setVisibility(View.VISIBLE);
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
                            btn_simpan.setVisibility(View.VISIBLE);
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
                params.put("mst_user_kode", v_mst_user_kode);
                params.put("mst_user_password_sekarang", v_mst_user_password_sekarang);
                params.put("mst_user_password_baru_satu", v_mst_user_password_baru_satu);
                params.put("mst_user_password_baru_dua", v_mst_user_password_baru_dua);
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

    public void dialog_sudahterdaftar(String status, String pesan) {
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
            txt_infokiri.setText("Login Sekarang");

            txt_infojudul.setText("Sudah terdaftar");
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
                    Intent intent = new Intent(PasswordEditActivity.this, LoginActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                    startActivity(intent);
                    finish();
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
