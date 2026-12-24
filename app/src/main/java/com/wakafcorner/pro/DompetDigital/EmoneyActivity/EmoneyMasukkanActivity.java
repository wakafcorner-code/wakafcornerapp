package com.wakafcorner.pro.DompetDigital.EmoneyActivity;

import static com.wakafcorner.pro.Utility.Hash.decrypt;
import static com.wakafcorner.pro.Utility.Hash.encrypt;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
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
import com.wakafcorner.pro.DompetDigital.EmoneyActivity.EmoneyPilihan.EmoneyPilihanAdapter;
import com.wakafcorner.pro.DompetDigital.EmoneyActivity.EmoneyPilihan.EmoneyPilihanModel;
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

public class EmoneyMasukkanActivity extends AppCompatActivity {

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

    //STRING MENU
    String str_mst_menu_nama;
    String str_mst_menu_keterangan;
    String str_mst_menu_notasi;

    //VARIABLE TOOLBAR
    LinearLayout linear_background;
    LinearLayout linear_toolbar;
    LinearLayout linear_tutup;

    //VARIABLE MASUKKAN
    ImageView img_kontak;
    TextView txt_judul;
    TextView txt_keterangan;
    EditText txt_nomor;
    EditText txt_masukkan_nominal;
    LinearLayout linear_notasi;
    TextView txt_notasi;
    LinearLayout linear_bebas_nominal;
    LinearLayout linear_pembatas;

    //STRING EMONEY
    String str_mst_emoney_lainnya_kategori;

    //VARIABLE PILIHAN

    LinearLayout linear_loading;
    LinearLayout linear_kosong;
    LinearLayout linear_pilihan;
    RecyclerView recyclerview_pilihan;

    //TIMER
    Timer timer;

    //PILIHAN
    List<EmoneyPilihanModel> emoneyPilihanModels;
    EmoneyPilihanAdapter emoneyPilihanAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_emoney_lainnya_masukkan);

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

            //VARIABLE EMONEY
            txt_judul = findViewById(R.id.txt_judul);
            txt_keterangan = findViewById(R.id.txt_keterangan);
            txt_nomor = findViewById(R.id.txt_nomor);
            txt_masukkan_nominal = findViewById(R.id.txt_masukkan_nominal);
            img_kontak = findViewById(R.id.img_kontak);
            linear_notasi = findViewById(R.id.linear_notasi);
            txt_notasi = findViewById(R.id.txt_notasi);
            linear_bebas_nominal = findViewById(R.id.linear_bebas_nominal);
            linear_pembatas = findViewById(R.id.linear_pembatas);

            //VARIABLE PILIHAN
            linear_loading = findViewById(R.id.linear_loading);
            linear_kosong = findViewById(R.id.linear_kosong);
            linear_pilihan = findViewById(R.id.linear_pilihan);
            recyclerview_pilihan = findViewById(R.id.recyclerview_pilihan);

            //GET INTENT STRING
            try {
                str_mst_emoney_lainnya_kategori = getIntent().getStringExtra("mst_menu_nama");
                str_mst_menu_nama = getIntent().getStringExtra("mst_menu_nama");
                str_mst_menu_keterangan = getIntent().getStringExtra("mst_menu_keterangan");
                str_mst_menu_notasi = getIntent().getStringExtra("mst_menu_notasi");
            } catch (Exception e) {
                e.printStackTrace();
                FirebaseCrashlytics.getInstance().recordException(e);
            }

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

            //SET VARIABLE
            try {
                txt_judul.setText(str_mst_menu_nama);
                if (str_mst_menu_keterangan.length() > 0) {
                    txt_keterangan.setVisibility(View.VISIBLE);
                    txt_keterangan.setText(str_mst_menu_keterangan);
                } else {
                    txt_keterangan.setVisibility(View.GONE);
                    txt_keterangan.setText(str_mst_menu_keterangan);
                }
                if (str_mst_menu_notasi.length() > 0) {
                    linear_notasi.setVisibility(View.VISIBLE);
                    txt_notasi.setText(str_mst_menu_notasi);
                } else {
                    linear_notasi.setVisibility(View.GONE);
                    txt_notasi.setText(str_mst_menu_notasi);
                }

                if  (str_mst_menu_nama.equals("Top Up Bebas Nominal")) {
                    linear_bebas_nominal.setVisibility(View.VISIBLE);
                    linear_pembatas.setVisibility(View.VISIBLE);
                } else {
                    linear_bebas_nominal.setVisibility(View.GONE);
                    linear_pembatas.setVisibility(View.GONE);
                }
            } catch (Exception e) {
                e.printStackTrace();
                FirebaseCrashlytics.getInstance().recordException(e);
            }

            //MODEL
            emoneyPilihanModels = new ArrayList<>();

            //NOMOR
            txt_nomor.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    try {
                        if (timer != null) {
                            timer.cancel();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }


                }

                @Override
                public void afterTextChanged(Editable s) {
                    try {
                        String spasi = s.toString().replaceAll(" ", "");
                        if (!s.toString().equals(spasi)) {
                            txt_nomor.setText(spasi);
                            txt_nomor.setSelection(spasi.length());
                        }

                        String ed = s.toString().replaceAll("\\+62", "0");
                        if (!s.toString().equals(ed)) {
                            txt_nomor.setText(ed);
                            txt_nomor.setSelection(ed.length());
                        }

                        String minus = s.toString().replaceAll("-", "");
                        if (!s.toString().equals(minus)) {
                            txt_nomor.setText(minus);
                            txt_nomor.setSelection(minus.length());
                        }

                        if (s.length() > 3) {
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
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }
            });

            //NOMOR
            txt_nomor.addTextChangedListener(new TextWatcher() {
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
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }


                }

                @Override
                public void afterTextChanged(Editable s) {
                    try {
                        if (s.length() > 5) {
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
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }
            });

            //NOMOR
            txt_nomor.addTextChangedListener(new TextWatcher() {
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
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }


                }

                @Override
                public void afterTextChanged(Editable s) {
                    try {
                        String spasi = s.toString().replaceAll(" ", "");
                        if (!s.toString().equals(spasi)) {
                            txt_nomor.setText(spasi);
                            txt_nomor.setSelection(spasi.length());
                        }

                        String ed = s.toString().replaceAll("\\+62", "0");
                        if (!s.toString().equals(ed)) {
                            txt_nomor.setText(ed);
                            txt_nomor.setSelection(ed.length());
                        }

                        String minus = s.toString().replaceAll("-", "");
                        if (!s.toString().equals(minus)) {
                            txt_nomor.setText(minus);
                            txt_nomor.setSelection(minus.length());
                        }

                        if (s.length() > 7) {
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
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }
            });

            //ON PRESS
            txt_nomor.setOnEditorActionListener(new TextView.OnEditorActionListener() {
                @Override
                public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                    try {
                        switch (actionId) {
                            case EditorInfo.IME_ACTION_DONE:
                                if (txt_nomor.getText().toString().trim().length() > 7) {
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

            //JUMLAH
            txt_masukkan_nominal.addTextChangedListener(new TextWatcher() {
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

                        if (txt_masukkan_nominal.length() > 3) {
                            try {
                                String str_trx_deposit_jumlah = txt_masukkan_nominal.getText().toString().replace(".", "");
                                if (Double.parseDouble(str_trx_deposit_jumlah) < 10000) {
                                    linear_kosong.setVisibility(View.GONE);
                                    linear_pilihan.setVisibility(View.GONE);
                                    linear_loading.setVisibility(View.GONE);
                                } else if (Double.parseDouble(str_trx_deposit_jumlah) > 1000000) {
                                    linear_kosong.setVisibility(View.GONE);
                                    linear_pilihan.setVisibility(View.GONE);
                                    linear_loading.setVisibility(View.GONE);
                                    Toast.makeText(getApplicationContext(), "Maksimal Rp.1.000.000", Toast.LENGTH_LONG).show();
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
                            txt_masukkan_nominal.removeTextChangedListener(this);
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

                            txt_masukkan_nominal.setText(clean);
                            txt_masukkan_nominal.setSelection(clean.length());
                            txt_masukkan_nominal.addTextChangedListener(this);

                            //PANGGIL
                            if (s.length() > 3) {
                                String str_trx_deposit_jumlah = txt_masukkan_nominal.getText().toString().replace(".", "");
                                if (Double.parseDouble(str_trx_deposit_jumlah) < 10000) {
                                    linear_kosong.setVisibility(View.GONE);
                                    linear_pilihan.setVisibility(View.GONE);
                                    linear_loading.setVisibility(View.GONE);
                                } else if (Double.parseDouble(str_trx_deposit_jumlah) > 1000000) {
                                    linear_kosong.setVisibility(View.GONE);
                                    linear_pilihan.setVisibility(View.GONE);
                                    linear_loading.setVisibility(View.GONE);
                                    Toast.makeText(getApplicationContext(), "Maksimal Rp.1.000.000", Toast.LENGTH_SHORT).show();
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
            txt_masukkan_nominal.setOnEditorActionListener(new TextView.OnEditorActionListener() {
                @Override
                public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                    String str_trx_deposit_jumlah = txt_masukkan_nominal.getText().toString().replace(".", "");
                    try {
                        switch (actionId) {
                            case EditorInfo.IME_ACTION_DONE:
                                if (Double.parseDouble(str_trx_deposit_jumlah) < 10000) {
                                    linear_kosong.setVisibility(View.GONE);
                                    linear_pilihan.setVisibility(View.GONE);
                                    linear_loading.setVisibility(View.GONE);
                                } else if (Double.parseDouble(str_trx_deposit_jumlah) > 1000000) {
                                    linear_kosong.setVisibility(View.GONE);
                                    linear_pilihan.setVisibility(View.GONE);
                                    linear_loading.setVisibility(View.GONE);
                                    Toast.makeText(getApplicationContext(), "Maksimal Rp.1.000.000", Toast.LENGTH_SHORT).show();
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

            //KONTAK
            img_kontak.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (ContextCompat.checkSelfPermission(EmoneyMasukkanActivity.this, Manifest.permission.READ_CONTACTS) != PackageManager.PERMISSION_GRANTED &&
                            ContextCompat.checkSelfPermission(EmoneyMasukkanActivity.this, Manifest.permission.WRITE_CONTACTS)
                                    != PackageManager.PERMISSION_GRANTED) {
                        dialog_izin();
                    } else {
                        Intent in = new Intent(Intent.ACTION_PICK, ContactsContract.CommonDataKinds.Phone.CONTENT_URI);
                        activityResultLauncher.launch(in);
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
    protected void onResume() {
        super.onResume();
        try {
            //BROADCAST REGISTER
            LocalBroadcastManager.getInstance(EmoneyMasukkanActivity.this).registerReceiver(mMessageReceiverReset, new IntentFilter("broadcast_reset"));
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        try {
            //BROADCAST UNREGISTER
            LocalBroadcastManager.getInstance(this).unregisterReceiver(mMessageReceiverReset);
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }
    }

    //BROADCAST
    public BroadcastReceiver mMessageReceiverReset = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            try {
                txt_nomor.setText("");
                str_mst_emoney_lainnya_kategori = "";
                linear_kosong.setVisibility(View.GONE);
                linear_pilihan.setVisibility(View.GONE);
                linear_loading.setVisibility(View.GONE);
                emoneyPilihanModels.clear();
            } catch (Exception e) {
                e.printStackTrace();
                FirebaseCrashlytics.getInstance().recordException(e);
            }
        }
    };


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

    //KONTAK
    private void contactPicked(Intent data) {
        Cursor cursor = null;
        txt_nomor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(20)});
        try {
            String phoneNo = null;
            Uri uri = data.getData();
            cursor = getContentResolver().query(uri, null, null, null, null);
            cursor.moveToFirst();
            int phoneIndex = cursor.getColumnIndex(ContactsContract.CommonDataKinds.Phone.NUMBER);

            phoneNo = cursor.getString(phoneIndex);

            txt_nomor.setText(phoneNo);
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }
    }

    //AKSI
    private void aksi_pilihan() {
        //GENERATE TOKEN BAREAR
        final String str_token_bearer = Bearer.generateToken();

        //OPERATOR
        final String v_mst_emoney_lainnya_kategori = encrypt(this.str_mst_emoney_lainnya_kategori, Key.key);

        linear_kosong.setVisibility(View.GONE);
        linear_loading.setVisibility(View.VISIBLE);
        linear_pilihan.setVisibility(View.GONE);

        //REQUEST
        StringRequest stringRequest = new StringRequest(Request.Method.POST, Server.api_emoney_lainnya_activity_masukkan,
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

                                int sizet = emoneyPilihanModels.size();
                                if (sizet > 0) {
                                    emoneyPilihanModels.clear();
                                }

                                JSONArray jsonArray = jsonObjectData.getJSONArray("emoney");
                                for (int i = 0; i < jsonArray.length(); i++) {
                                    JSONObject object = jsonArray.getJSONObject(i);

                                    String mmst_emoney_lainnya_kode = decrypt(object.getString("mst_emoney_lainnya_kode").trim(), Key.key);
                                    String mmst_emoney_lainnya_kategori = decrypt(object.getString("mst_emoney_lainnya_kategori").trim(), Key.key);
                                    String mmst_emoney_lainnya_nama = decrypt(object.getString("mst_emoney_lainnya_nama").trim(), Key.key);
                                    String mmst_emoney_lainnya_keterangan = decrypt(object.getString("mst_emoney_lainnya_keterangan").trim(), Key.key);
                                    String mmst_emoney_lainnya_notasi = decrypt(object.getString("mst_emoney_lainnya_notasi").trim(), Key.key);
                                    String mmst_emoney_lainnya_harga = decrypt(object.getString("mst_emoney_lainnya_harga").trim(), Key.key);
                                    String mmst_emoney_lainnya_admin = decrypt(object.getString("mst_emoney_lainnya_admin").trim(), Key.key);
                                    String mmst_emoney_lainnya_total = decrypt(object.getString("mst_emoney_lainnya_total").trim(), Key.key);
                                    String mmst_emoney_lainnya_poin = decrypt(object.getString("mst_emoney_lainnya_poin").trim(), Key.key);
                                    String mmst_emoney_lainnya_urutan = decrypt(object.getString("mst_emoney_lainnya_urutan").trim(), Key.key);
                                    String mmst_emoney_lainnya_status = decrypt(object.getString("mst_emoney_lainnya_status").trim(), Key.key);

                                    EmoneyPilihanModel emoneyPilihanModel = new EmoneyPilihanModel();
                                    emoneyPilihanModel.setMst_emoney_lainnya_kode(mmst_emoney_lainnya_kode);
                                    emoneyPilihanModel.setMst_emoney_lainnya_kategori(mmst_emoney_lainnya_kategori);
                                    emoneyPilihanModel.setMst_emoney_lainnya_nama(mmst_emoney_lainnya_nama);
                                    emoneyPilihanModel.setMst_emoney_lainnya_keterangan(mmst_emoney_lainnya_keterangan);
                                    emoneyPilihanModel.setMst_emoney_lainnya_notasi(mmst_emoney_lainnya_notasi);
                                    emoneyPilihanModel.setMst_emoney_lainnya_harga(mmst_emoney_lainnya_harga);
                                    emoneyPilihanModel.setMst_emoney_lainnya_admin(mmst_emoney_lainnya_admin);
                                    emoneyPilihanModel.setMst_emoney_lainnya_total(mmst_emoney_lainnya_total);
                                    emoneyPilihanModel.setMst_emoney_lainnya_poin(mmst_emoney_lainnya_poin);
                                    emoneyPilihanModel.setMst_emoney_lainnya_urutan(mmst_emoney_lainnya_urutan);
                                    emoneyPilihanModel.setMst_emoney_lainnya_status(mmst_emoney_lainnya_status);

                                    emoneyPilihanModels.add(emoneyPilihanModel);
                                    emoneyPilihanAdapter = new EmoneyPilihanAdapter(emoneyPilihanModels, EmoneyMasukkanActivity.this, txt_nomor.getText().toString().trim(), txt_masukkan_nominal.getText().toString().trim());
                                    emoneyPilihanAdapter.notifyDataSetChanged();

                                    recyclerview_pilihan.setLayoutManager(new GridLayoutManager(
                                            EmoneyMasukkanActivity.this, 1,
                                            GridLayoutManager.VERTICAL,
                                            false)
                                    );
                                    recyclerview_pilihan.setItemAnimator(new DefaultItemAnimator());
                                    recyclerview_pilihan.setAdapter(emoneyPilihanAdapter);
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
                params.put("mst_emoney_lainnya_kategori", v_mst_emoney_lainnya_kategori);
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

    //PERMISSION
    public static boolean hasPermissions(Context context, String... permissions) {
        if (context != null && permissions != null) {
            for (String permission : permissions) {
                if (ActivityCompat.checkSelfPermission(context, permission) != PackageManager.PERMISSION_GRANTED) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 1) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Intent in = new Intent(Intent.ACTION_PICK, ContactsContract.CommonDataKinds.Phone.CONTENT_URI);
                activityResultLauncher.launch(in);
            }
        }
    }

    //RESULT
    ActivityResultLauncher<Intent> activityResultLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult result) {
                    if (result.getResultCode() == Activity.RESULT_OK) {
                        Intent data = result.getData();
                        contactPicked(data);
                        aksi_pilihan();
                    }
                }
            });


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
            bottomSheetBehavior.setExpandedOffset(0);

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

    public void dialog_izin() {
        //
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
            txt_infokanan.setText("Izinkan");

            //KIRI
            CardView btn_infokiri = bottomSheetView.findViewById(R.id.btn_infokiri);
            TextView txt_infokiri = bottomSheetView.findViewById(R.id.txt_infokiri);
            txt_infokiri.setText("Nanti");

            txt_infojudul.setText("Izinkan akses");
            txt_infojuduldetail.setText("wakafcorner butuh izin agar bisa memilih nomor HP dari kontak kamu");


            btn_infokiri.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    bottomSheetDialog.dismiss();
                }
            });

            btn_infokanan.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    bottomSheetDialog.dismiss();
                    int PERMISSION_KONTAK = 1;
                    String[] PERMISSIONS_KONTAK = {
                            Manifest.permission.READ_CONTACTS,
                            Manifest.permission.WRITE_CONTACTS,
                    };

                    if (!hasPermissions(EmoneyMasukkanActivity.this, PERMISSIONS_KONTAK)) {
                        bottomSheetDialog.dismiss();
                        ActivityCompat.requestPermissions(EmoneyMasukkanActivity.this, PERMISSIONS_KONTAK, PERMISSION_KONTAK);
                    } else {
                        bottomSheetDialog.dismiss();
                        Intent in = new Intent(Intent.ACTION_PICK, ContactsContract.CommonDataKinds.Phone.CONTENT_URI);
                        activityResultLauncher.launch(in);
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
