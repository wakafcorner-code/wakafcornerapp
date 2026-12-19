package com.wakafcorner.pro.DepositActivity.DepositManual;

import static com.wakafcorner.pro.Utility.Hash.decrypt;
import static com.wakafcorner.pro.Utility.Hash.encrypt;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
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
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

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
import com.wakafcorner.pro.DepositActivity.DepositManual.DepositPilihan.DepositPilihanAdapter;
import com.wakafcorner.pro.DepositActivity.DepositManual.DepositPilihan.DepositPilihanModel;
import com.wakafcorner.pro.DepositActivity.DepositRiwayatActivity.DepositRiwayatActivity;
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.Utility.Bearer;
import com.wakafcorner.pro.Utility.Key;
import com.wakafcorner.pro.Utility.Server;
import com.wakafcorner.pro.Utility.Session;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

public class DepositMasukkanActivity extends AppCompatActivity {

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

    //VARIABLE
    LinearLayout linear_background;
    LinearLayout linear_toolbar;
    LinearLayout linear_tutup;
    LinearLayout linear_riwayat;
    EditText txt_trx_deposit_jumlah;

    //VARIABLE PILIHAN
    LinearLayout linear_loading;
    LinearLayout linear_kosong;
    LinearLayout linear_pilihan;
    RecyclerView recyclerview_pilihan;

    //BUTTON NOMINAL CEPAT
    Button btn_nominal_10000;
    Button btn_nominal_20000;
    Button btn_nominal_50000;
    Button btn_nominal_100000;
    Button btn_nominal_200000;
    Button btn_nominal_500000;

    //TIMER
    Timer timer;

    //PILIHAN
    List<DepositPilihanModel> depositPilihanModels;
    DepositPilihanAdapter depositPilihanAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_deposit_masukkan_manual);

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
            //VARIABLE TOOLBAR
            linear_background = findViewById(R.id.linear_background);
            linear_toolbar = findViewById(R.id.linear_toolbar);
            linear_tutup = findViewById(R.id.linear_tutup);
            linear_riwayat = findViewById(R.id.linear_riwayat);

            //BUTTON NOMINAL CEPAT
            btn_nominal_10000 = findViewById(R.id.btn_nominal_10000);
            btn_nominal_20000 = findViewById(R.id.btn_nominal_20000);
            btn_nominal_50000 = findViewById(R.id.btn_nominal_50000);
            btn_nominal_100000 = findViewById(R.id.btn_nominal_100000);
            btn_nominal_200000 = findViewById(R.id.btn_nominal_200000);
            btn_nominal_500000 = findViewById(R.id.btn_nominal_500000);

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

            //VARIABLE DEPOSIT
            txt_trx_deposit_jumlah = findViewById(R.id.txt_trx_deposit_jumlah);

            //VARIABLE PILIHAN
            linear_loading = findViewById(R.id.linear_loading);
            linear_kosong = findViewById(R.id.linear_kosong);
            linear_pilihan = findViewById(R.id.linear_pilihan);
            recyclerview_pilihan = findViewById(R.id.recyclerview_pilihan);

            //MODEL
            depositPilihanModels = new ArrayList<>();

            //ACTION
            linear_tutup.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    onBackPressed();
                }
            });

            btn_nominal_10000.setOnClickListener(v -> txt_trx_deposit_jumlah.setText("10000"));
            btn_nominal_20000.setOnClickListener(v -> txt_trx_deposit_jumlah.setText("20000"));
            btn_nominal_50000.setOnClickListener(v -> txt_trx_deposit_jumlah.setText("50000"));
            btn_nominal_100000.setOnClickListener(v -> txt_trx_deposit_jumlah.setText("100000"));
            btn_nominal_200000.setOnClickListener(v -> txt_trx_deposit_jumlah.setText("200000"));
            btn_nominal_500000.setOnClickListener(v -> txt_trx_deposit_jumlah.setText("500000"));

            linear_riwayat.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        Intent intent = new Intent(DepositMasukkanActivity.this, DepositRiwayatActivity.class);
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

            //JUMLAH
            txt_trx_deposit_jumlah.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    try {
                        if (timer != null) {
                            timer.cancel();
                        }

                        linear_kosong.setVisibility(View.GONE);
                        linear_pilihan.setVisibility(View.GONE);
                        linear_loading.setVisibility(View.GONE);

                        if (txt_trx_deposit_jumlah.length() > 3) {
                            try {
                                String str_trx_deposit_jumlah = txt_trx_deposit_jumlah.getText().toString().replace(".", "");
                                if (Double.parseDouble(str_trx_deposit_jumlah) < 10000) {
                                    linear_kosong.setVisibility(View.GONE);
                                    linear_pilihan.setVisibility(View.GONE);
                                    linear_loading.setVisibility(View.GONE);
                                } else if (Double.parseDouble(str_trx_deposit_jumlah) > 5000000) {
                                    linear_kosong.setVisibility(View.GONE);
                                    linear_pilihan.setVisibility(View.GONE);
                                    linear_loading.setVisibility(View.GONE);
                                    Toast.makeText(getApplicationContext(), "Maksimal Rp.5.000.000", Toast.LENGTH_LONG).show();
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                                FirebaseCrashlytics.getInstance().recordException(e);
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                private String current = "";


                @Override
                public void afterTextChanged(Editable s) {
                    try {
                        //FORMAT RUPIAH
                        if (!s.toString().equals(current)) {
                            txt_trx_deposit_jumlah.removeTextChangedListener(this);
                            Locale local = new Locale("id", "id");
                            String replaceable = String.format("[Rp,.\\s]", NumberFormat.getCurrencyInstance().getCurrency().getSymbol(local));
                            String cleanString = s.toString().replaceAll(replaceable, "");
                            double parsed;
                            try {
                                parsed = Double.parseDouble(cleanString);
                            } catch (NumberFormatException e) {
                                parsed = 0.00;
                            }

                            NumberFormat formatter = NumberFormat.getCurrencyInstance(local);
                            formatter.setMaximumFractionDigits(0);
                            formatter.setParseIntegerOnly(true);
                            String formatted = formatter.format((parsed));

                            String replace = String.format("[Rp\\s]", NumberFormat.getCurrencyInstance().getCurrency().getSymbol(local));
                            String clean = formatted.replaceAll(replace, "");

                            current = formatted;

                            txt_trx_deposit_jumlah.setText(clean);
                            txt_trx_deposit_jumlah.setSelection(clean.length());
                            txt_trx_deposit_jumlah.addTextChangedListener(this);

                            //PANGGIL
                            if (s.length() > 3) {
                                String str_trx_deposit_jumlah = txt_trx_deposit_jumlah.getText().toString().replace(".", "");
                                if (Double.parseDouble(str_trx_deposit_jumlah) < 10000) {
                                    linear_kosong.setVisibility(View.GONE);
                                    linear_pilihan.setVisibility(View.GONE);
                                    linear_loading.setVisibility(View.GONE);
                                } else if (Double.parseDouble(str_trx_deposit_jumlah) > 5000000) {
                                    linear_kosong.setVisibility(View.GONE);
                                    linear_pilihan.setVisibility(View.GONE);
                                    linear_loading.setVisibility(View.GONE);
                                    Toast.makeText(getApplicationContext(), "Maksimal Rp 5.000.000", Toast.LENGTH_SHORT).show();
                                } else {
                                    timer = new Timer();
                                    timer.schedule(new TimerTask() {
                                        @Override
                                        public void run() {
                                            runOnUiThread(new Runnable() {
                                                @Override
                                                public void run() {
                                                    aksi_pilihan();
                                                }
                                            });

                                        }
                                    }, 600);
                                }
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }
            });

            //ON PRESS
            txt_trx_deposit_jumlah.setOnEditorActionListener(new TextView.OnEditorActionListener() {
                @Override
                public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                    String str_trx_deposit_jumlah = txt_trx_deposit_jumlah.getText().toString().replace(".", "");
                    try {
                        switch (actionId) {
                            case EditorInfo.IME_ACTION_DONE:
                                if (Double.parseDouble(str_trx_deposit_jumlah) < 10000) {
                                    linear_kosong.setVisibility(View.GONE);
                                    linear_pilihan.setVisibility(View.GONE);
                                    linear_loading.setVisibility(View.GONE);
                                } else if (Double.parseDouble(str_trx_deposit_jumlah) > 5000000) {
                                    linear_kosong.setVisibility(View.GONE);
                                    linear_pilihan.setVisibility(View.GONE);
                                    linear_loading.setVisibility(View.GONE);
                                    Toast.makeText(getApplicationContext(), "Maksimal Rp 5.000.000", Toast.LENGTH_SHORT).show();
                                } else {
                                    aksi_pilihan();
                                }
                                break;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                    return false;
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

    //AKSI
    private void aksi_pilihan() {
        //GENERATE TOKEN BAREAR
        final String str_token_bearer = Bearer.generateToken();

        //DEPOSIT
        final String v_trx_deposit_jumlah = encrypt(txt_trx_deposit_jumlah.getText().toString().trim(), Key.key);

        linear_kosong.setVisibility(View.GONE);
        linear_loading.setVisibility(View.VISIBLE);
        linear_pilihan.setVisibility(View.GONE);

        //REQUEST
        StringRequest stringRequest = new StringRequest(Request.Method.POST, Server.api_deposit_activity_masukkan_manual,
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

                                int sizet = depositPilihanModels.size();
                                if (sizet > 0) {
                                    depositPilihanModels.clear();
                                }

                                JSONArray jsonArray = jsonObjectData.getJSONArray("deposit");
                                for (int i = 0; i < jsonArray.length(); i++) {
                                    JSONObject object = jsonArray.getJSONObject(i);

                                    String mmst_deposit_kode = decrypt(object.getString("mst_deposit_kode").trim(), Key.key);
                                    String mmst_deposit_nama_bank = decrypt(object.getString("mst_deposit_nama_bank").trim(), Key.key);
                                    String mmst_deposit_nomor_rekening = decrypt(object.getString("mst_deposit_nomor_rekening").trim(), Key.key);
                                    String mmst_deposit_nama_rekening = decrypt(object.getString("mst_deposit_nama_rekening").trim(), Key.key);
                                    String mmst_deposit_icon = decrypt(object.getString("mst_deposit_icon").trim(), Key.key);
                                    String mmst_deposit_admin = decrypt(object.getString("mst_deposit_admin").trim(), Key.key);
                                    String mmst_deposit_persen = decrypt(object.getString("mst_deposit_persen").trim(), Key.key);
                                    String mmst_deposit_kode_unik = decrypt(object.getString("mst_deposit_kode_unik").trim(), Key.key);
                                    String mmst_deposit_total = decrypt(object.getString("mst_deposit_total").trim(), Key.key);
                                    String mmst_deposit_keterangan = decrypt(object.getString("mst_deposit_keterangan").trim(), Key.key);
                                    String mmst_deposit_notasi = decrypt(object.getString("mst_deposit_notasi").trim(), Key.key);
                                    String mmst_deposit_status = decrypt(object.getString("mst_deposit_status").trim(), Key.key);

                                    com.wakafcorner.pro.DepositActivity.DepositManual.DepositPilihan.DepositPilihanModel depositPilihanModel = new com.wakafcorner.pro.DepositActivity.DepositManual.DepositPilihan.DepositPilihanModel();
                                    depositPilihanModel.setMst_deposit_kode(mmst_deposit_kode);
                                    depositPilihanModel.setMst_deposit_nama_bank(mmst_deposit_nama_bank);
                                    depositPilihanModel.setMst_deposit_nomor_rekening(mmst_deposit_nomor_rekening);
                                    depositPilihanModel.setMst_deposit_nama_rekening(mmst_deposit_nama_rekening);
                                    depositPilihanModel.setMst_deposit_icon(mmst_deposit_icon);
                                    depositPilihanModel.setMst_deposit_admin(mmst_deposit_admin);
                                    depositPilihanModel.setMst_deposit_persen(mmst_deposit_persen);
                                    depositPilihanModel.setMst_deposit_kode_unik(mmst_deposit_kode_unik);
                                    depositPilihanModel.setMst_deposit_total(mmst_deposit_total);
                                    depositPilihanModel.setMst_deposit_keterangan(mmst_deposit_keterangan);
                                    depositPilihanModel.setMst_deposit_notasi(mmst_deposit_notasi);
                                    depositPilihanModel.setMst_deposit_status(mmst_deposit_status);

                                    depositPilihanModels.add(depositPilihanModel);
                                    depositPilihanAdapter = new DepositPilihanAdapter(depositPilihanModels, DepositMasukkanActivity.this, txt_trx_deposit_jumlah.getText().toString().trim());
                                    depositPilihanAdapter.notifyDataSetChanged();

                                    recyclerview_pilihan.setLayoutManager(new GridLayoutManager(
                                            DepositMasukkanActivity.this, 1,
                                            GridLayoutManager.VERTICAL,
                                            false)
                                    );
                                    recyclerview_pilihan.setItemAnimator(new DefaultItemAnimator());
                                    recyclerview_pilihan.setAdapter(depositPilihanAdapter);
                                }


                                linear_kosong.setVisibility(View.GONE);
                                linear_loading.setVisibility(View.GONE);
                                linear_pilihan.setVisibility(View.VISIBLE);
                            }

                            //DATA KOSONG
                            if (status.equals("002")) {
                                linear_kosong.setVisibility(View.VISIBLE);
                                linear_loading.setVisibility(View.GONE);
                                linear_pilihan.setVisibility(View.GONE);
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
                            linear_kosong.setVisibility(View.VISIBLE);
                            linear_loading.setVisibility(View.GONE);
                            linear_pilihan.setVisibility(View.GONE);
                        }

                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        error.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(error);
                        FirebaseCrashlytics.getInstance().recordException(error);
                        linear_kosong.setVisibility(View.VISIBLE);
                        linear_loading.setVisibility(View.GONE);
                        linear_pilihan.setVisibility(View.GONE);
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
                params.put("trx_deposit_jumlah", v_trx_deposit_jumlah);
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
