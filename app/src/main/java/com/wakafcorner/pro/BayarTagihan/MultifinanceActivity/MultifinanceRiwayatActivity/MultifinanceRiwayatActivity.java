package com.wakafcorner.pro.BayarTagihan.MultifinanceActivity.MultifinanceRiwayatActivity;

import static com.wakafcorner.pro.Utility.Hash.decrypt;
import static com.wakafcorner.pro.Utility.Hash.encrypt;

import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.widget.DatePicker;
import android.widget.FrameLayout;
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
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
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
import com.wakafcorner.pro.Utility.Endless;
import com.wakafcorner.pro.Utility.Key;
import com.wakafcorner.pro.Utility.Server;
import com.wakafcorner.pro.Utility.Session;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class MultifinanceRiwayatActivity extends AppCompatActivity {

    //SESSION MANAGER
    Session session;

    //REQUEST
    RequestQueue requestQueue;

    //STRING SESSION
    String str_mst_user_kode;
    String str_mst_user_nama_lengkap;
    String str_mst_user_nomor_multifinance;
    String str_mst_user_email;
    String str_mst_user_token;
    String str_mst_user_status;

    //VARIABLE
    LinearLayout linear_background;
    LinearLayout linear_toolbar;
    LinearLayout linear_tutup;
    LinearLayout linear_filter;
    SwipeRefreshLayout swipe_riwayat;
    LinearLayout linear_loading;
    LinearLayout linear_kosong;
    LinearLayout linear_riwayat;

    //TANGGAL
    DatePickerDialog datePickerDialog;
    SimpleDateFormat simpleDateFormat;

    //FILTER
    TextView txt_trx_multifinance_tanggal_awal;
    TextView txt_trx_multifinance_tanggal_akhir;

    //RIWAYAT
    List<MultifinanceRiwayatModel> multifinanceRiwayatModels;
    MultifinanceRiwayatAdapter multifinanceRiwayatAdapter;
    LinearLayoutManager linearLayoutManager;
    int page_number;
    RecyclerView recyclerview_riwayat;
    ProgressBar pgr_loading;

    //STRING
    String str_trx_multifinance_tanggal_awal = "-";
    String str_trx_multifinance_tanggal_akhir = "-";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_multifinance_riwayat);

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
            str_mst_user_nomor_multifinance = user.get(session.MST_USER_NOMOR_HP);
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
            linear_filter = findViewById(R.id.linear_filter);
            swipe_riwayat = findViewById(R.id.swipe_riwayat);
            linear_loading = findViewById(R.id.linear_loading);
            linear_kosong = findViewById(R.id.linear_kosong);
            linear_riwayat = findViewById(R.id.linear_riwayat);
            recyclerview_riwayat = findViewById(R.id.recyclerview_riwayat);
            pgr_loading = findViewById(R.id.pgr_loading);

            //STATUSBAR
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

            //ENDLESS RECYCLERVIEW
            try {
                multifinanceRiwayatModels = new ArrayList<>();
                multifinanceRiwayatAdapter = new MultifinanceRiwayatAdapter(multifinanceRiwayatModels, this);
                linearLayoutManager = new GridLayoutManager(
                        this, 1,
                        LinearLayoutManager.VERTICAL,
                        false);
                recyclerview_riwayat.setLayoutManager(linearLayoutManager);
                recyclerview_riwayat.setItemAnimator(new DefaultItemAnimator());
                recyclerview_riwayat.setAdapter(multifinanceRiwayatAdapter);

                //ENDLESS SCROLLVIEW
                recyclerview_riwayat.addOnScrollListener(new Endless(linearLayoutManager) {
                    @Override
                    public void onLoadMore(int page, int totalItemsCount, RecyclerView view) {
                        pgr_loading.setVisibility(View.VISIBLE);
                        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                                LinearLayout.LayoutParams.MATCH_PARENT,
                                LinearLayout.LayoutParams.WRAP_CONTENT
                        );
                        params.setMargins(0, 0, 0, 150);
                        linear_riwayat.setLayoutParams(params);

                        page_number = page_number + 1;
                        aksi_riwayat(page_number);
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
                FirebaseCrashlytics.getInstance().recordException(e);
            }

            //ACTION
            swipe_riwayat.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
                @Override
                public void onRefresh() {
                    try {
                        //CLEAR
                        if (multifinanceRiwayatModels.size() > 0) {
                            multifinanceRiwayatModels.clear();
                            multifinanceRiwayatAdapter.notifyDataSetChanged();
                        }

                        //PANGGIL
                        page_number = 1;
                        aksi_riwayat(page_number);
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

            linear_filter.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dialog_filter();
                }
            });

            //AKSI
            try {
                page_number = 1;
                aksi_riwayat(page_number);
            } catch (Exception e) {
                e.printStackTrace();
                FirebaseCrashlytics.getInstance().recordException(e);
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
            LocalBroadcastManager.getInstance(MultifinanceRiwayatActivity.this).registerReceiver(mMessageReceiverDeposit, new IntentFilter("broadcast_deposit"));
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

    //BROADCAST
    public BroadcastReceiver mMessageReceiverDeposit = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            try {
                //CLEAR
                if (multifinanceRiwayatModels.size() > 0) {
                    multifinanceRiwayatModels.clear();
                    multifinanceRiwayatAdapter.notifyDataSetChanged();
                }
                page_number = 1;
                aksi_riwayat(page_number);
            } catch (Exception e) {
                e.printStackTrace();
                FirebaseCrashlytics.getInstance().recordException(e);
            }
        }
    };


    //TANGGAL
    private void showTanggalAwal() {
        try {
            Calendar newCalendar = Calendar.getInstance();
            datePickerDialog = new DatePickerDialog(this, new DatePickerDialog.OnDateSetListener() {
                @Override
                public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                    Calendar newDate = Calendar.getInstance();
                    newDate.set(year, monthOfYear, dayOfMonth);

                    simpleDateFormat = new SimpleDateFormat("dd-MM-yyyy", Locale.US);
                    txt_trx_multifinance_tanggal_awal.setText(simpleDateFormat.format(newDate.getTime()));

                    simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
                    str_trx_multifinance_tanggal_awal = simpleDateFormat.format(newDate.getTime());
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

    private void showTanggalAkhir() {
        try {
            Calendar newCalendar = Calendar.getInstance();
            datePickerDialog = new DatePickerDialog(this, new DatePickerDialog.OnDateSetListener() {
                @Override
                public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                    Calendar newDate = Calendar.getInstance();
                    newDate.set(year, monthOfYear, dayOfMonth);

                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                    Date date = null;
                    long millis = 0;
                    try {
                        date = sdf.parse(str_trx_multifinance_tanggal_awal);
                        millis = date.getTime();
                        view.setMinDate(System.currentTimeMillis() - millis);
                        Log.e("TAG", "" + millis);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                    if (newDate.getTimeInMillis() < millis) {
                        try {
                            Toast.makeText(getApplicationContext(), "Pilih tanggal lebih besar", Toast.LENGTH_SHORT).show();
                            str_trx_multifinance_tanggal_akhir = "";
                            txt_trx_multifinance_tanggal_akhir.setText("");
                            txt_trx_multifinance_tanggal_akhir.setHint("Pilih ulang");
                        } catch (Exception e) {
                            e.printStackTrace();
                            FirebaseCrashlytics.getInstance().recordException(e);
                        }
                    } else {
                        simpleDateFormat = new SimpleDateFormat("dd-MM-yyyy", Locale.US);
                        txt_trx_multifinance_tanggal_akhir.setText(simpleDateFormat.format(newDate.getTime()));

                        simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
                        str_trx_multifinance_tanggal_akhir = simpleDateFormat.format(newDate.getTime());
                    }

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


    //AKSI
    

    private void aksi_riwayat(int v_page_number) {
        //GENERATE TOKEN BAREAR
        final String str_token_bearer = Bearer.generateToken();

        //USER
        final String v_mst_user_kode = encrypt(this.str_mst_user_kode, Key.key);

        //FILTER
        final String v_trx_multifinance_tanggal_awal;
        final String v_trx_multifinance_tanggal_akhir;
        if (str_trx_multifinance_tanggal_awal.length() > 1 && str_trx_multifinance_tanggal_akhir.length() > 1) {
            v_trx_multifinance_tanggal_awal = encrypt(this.str_trx_multifinance_tanggal_awal, Key.key);
            v_trx_multifinance_tanggal_akhir = encrypt(this.str_trx_multifinance_tanggal_akhir, Key.key);
        } else {
            v_trx_multifinance_tanggal_awal = encrypt("-", Key.key);
            v_trx_multifinance_tanggal_akhir = encrypt("-", Key.key);
        }

        //SWIPE
        swipe_riwayat.setRefreshing(false);

        //LOGIC
        if (multifinanceRiwayatModels.size() > 0) {
            recyclerview_riwayat.setVisibility(View.VISIBLE);
            linear_loading.setVisibility(View.GONE);
            linear_kosong.setVisibility(View.GONE);
        } else {
            recyclerview_riwayat.setVisibility(View.GONE);
            linear_loading.setVisibility(View.VISIBLE);
            linear_kosong.setVisibility(View.GONE);
        }

        //REQUEST
        StringRequest stringRequest = new StringRequest(Request.Method.POST, Server.api_multifinance_activity_riwayat,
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

                                JSONArray jsonArray = jsonObjectData.getJSONArray("riwayat");
                                for (int i = 0; i < jsonArray.length(); i++) {
                                    JSONObject object = jsonArray.getJSONObject(i);

                                    String mtrx_multifinance_kode = decrypt(object.getString("trx_multifinance_kode").trim(), Key.key);
                                    String mtrx_multifinance_user_kode = decrypt(object.getString("trx_multifinance_user_kode").trim(), Key.key);
                                    String mtrx_multifinance_kategori_kode = decrypt(object.getString("trx_multifinance_kategori_kode").trim(), Key.key);
                                    String mtrx_multifinance_kategori_nama = decrypt(object.getString("trx_multifinance_kategori_nama").trim(), Key.key);
                                    String mtrx_multifinance_nomor = decrypt(object.getString("trx_multifinance_nomor").trim(), Key.key);
                                    String mtrx_multifinance_nama = decrypt(object.getString("trx_multifinance_nama").trim(), Key.key);
                                    String mtrx_multifinance_admin = decrypt(object.getString("trx_multifinance_admin").trim(), Key.key);
                                    String mtrx_multifinance_harga = decrypt(object.getString("trx_multifinance_harga").trim(), Key.key);
                                    String mtrx_multifinance_total = decrypt(object.getString("trx_multifinance_total").trim(), Key.key);
                                    String mtrx_multifinance_lembar_tagihan = decrypt(object.getString("trx_multifinance_lembar_tagihan").trim(), Key.key);
                                    String mtrx_multifinance_sn = decrypt(object.getString("trx_multifinance_sn").trim(), Key.key);
                                    String mtrx_multifinance_keterangan = decrypt(object.getString("trx_multifinance_keterangan").trim(), Key.key);
                                    String mtrx_multifinance_notasi = decrypt(object.getString("trx_multifinance_notasi").trim(), Key.key);
                                    String mtrx_multifinance_tanggal = decrypt(object.getString("trx_multifinance_tanggal").trim(), Key.key);
                                    String mtrx_multifinance_icon = decrypt(object.getString("trx_multifinance_icon").trim(), Key.key);
                                    String mtrx_multifinance_rc = decrypt(object.getString("trx_multifinance_rc").trim(), Key.key);
                                    String mtrx_multifinance_status = decrypt(object.getString("trx_multifinance_status").trim(), Key.key);

                                    MultifinanceRiwayatModel multifinanceRiwayatModel = new MultifinanceRiwayatModel();
                                    multifinanceRiwayatModel.setTrx_multifinance_kode(mtrx_multifinance_kode);
                                    multifinanceRiwayatModel.setTrx_multifinance_user_kode(mtrx_multifinance_user_kode);
                                    multifinanceRiwayatModel.setTrx_multifinance_kategori_kode(mtrx_multifinance_kategori_kode);
                                    multifinanceRiwayatModel.setTrx_multifinance_kategori_nama(mtrx_multifinance_kategori_nama);
                                    multifinanceRiwayatModel.setTrx_multifinance_nomor(mtrx_multifinance_nomor);
                                    multifinanceRiwayatModel.setTrx_multifinance_nama(mtrx_multifinance_nama);
                                    multifinanceRiwayatModel.setTrx_multifinance_admin(mtrx_multifinance_admin);
                                    multifinanceRiwayatModel.setTrx_multifinance_harga(mtrx_multifinance_harga);
                                    multifinanceRiwayatModel.setTrx_multifinance_total(mtrx_multifinance_total);
                                    multifinanceRiwayatModel.setTrx_multifinance_lembar_tagihan(mtrx_multifinance_lembar_tagihan);
                                    multifinanceRiwayatModel.setTrx_multifinance_sn(mtrx_multifinance_sn);
                                    multifinanceRiwayatModel.setTrx_multifinance_keterangan(mtrx_multifinance_keterangan);
                                    multifinanceRiwayatModel.setTrx_multifinance_notasi(mtrx_multifinance_notasi);
                                    multifinanceRiwayatModel.setTrx_multifinance_tanggal(mtrx_multifinance_tanggal);
                                    multifinanceRiwayatModel.setTrx_multifinance_icon(mtrx_multifinance_icon);
                                    multifinanceRiwayatModel.setTrx_multifinance_rc(mtrx_multifinance_rc);
                                    multifinanceRiwayatModel.setTrx_multifinance_status(mtrx_multifinance_status);

                                    multifinanceRiwayatModels.add(multifinanceRiwayatModel);
                                }


                                recyclerview_riwayat.setVisibility(View.VISIBLE);
                                linear_loading.setVisibility(View.GONE);
                                linear_kosong.setVisibility(View.GONE);
                                pgr_loading.setVisibility(View.GONE);
                                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                                        LinearLayout.LayoutParams.MATCH_PARENT,
                                        LinearLayout.LayoutParams.WRAP_CONTENT
                                );
                                params.setMargins(0, 0, 0, 0);
                                linear_riwayat.setLayoutParams(params);
                                multifinanceRiwayatAdapter.notifyDataSetChanged();
                            }

                            //DATA KOSONG
                            if (status.equals("002")) {
                                if (multifinanceRiwayatModels.size() > 0) {
                                    recyclerview_riwayat.setVisibility(View.VISIBLE);
                                    linear_loading.setVisibility(View.GONE);
                                    linear_kosong.setVisibility(View.GONE);
                                    pgr_loading.setVisibility(View.GONE);
                                    LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                                            LinearLayout.LayoutParams.MATCH_PARENT,
                                            LinearLayout.LayoutParams.WRAP_CONTENT
                                    );
                                    params.setMargins(0, 0, 0, 0);
                                    linear_riwayat.setLayoutParams(params);
                                } else {
                                    recyclerview_riwayat.setVisibility(View.GONE);
                                    linear_loading.setVisibility(View.GONE);
                                    linear_kosong.setVisibility(View.VISIBLE);
                                    pgr_loading.setVisibility(View.GONE);
                                    LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                                            LinearLayout.LayoutParams.MATCH_PARENT,
                                            LinearLayout.LayoutParams.WRAP_CONTENT
                                    );
                                    params.setMargins(0, 0, 0, 0);
                                    linear_riwayat.setLayoutParams(params);
                                }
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
                            if (multifinanceRiwayatModels.size() > 0) {
                                recyclerview_riwayat.setVisibility(View.VISIBLE);
                                linear_loading.setVisibility(View.GONE);
                                linear_kosong.setVisibility(View.GONE);
                                pgr_loading.setVisibility(View.GONE);
                                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                                        LinearLayout.LayoutParams.MATCH_PARENT,
                                        LinearLayout.LayoutParams.WRAP_CONTENT
                                );
                                params.setMargins(0, 0, 0, 0);
                                linear_riwayat.setLayoutParams(params);
                            } else {
                                recyclerview_riwayat.setVisibility(View.GONE);
                                linear_loading.setVisibility(View.GONE);
                                linear_kosong.setVisibility(View.VISIBLE);
                                pgr_loading.setVisibility(View.GONE);
                                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                                        LinearLayout.LayoutParams.MATCH_PARENT,
                                        LinearLayout.LayoutParams.WRAP_CONTENT
                                );
                                params.setMargins(0, 0, 0, 0);
                                linear_riwayat.setLayoutParams(params);
                            }
                        }

                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        error.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(error);
                        if (multifinanceRiwayatModels.size() > 0) {
                            recyclerview_riwayat.setVisibility(View.VISIBLE);
                            linear_loading.setVisibility(View.GONE);
                            linear_kosong.setVisibility(View.GONE);
                            pgr_loading.setVisibility(View.GONE);
                            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                                    LinearLayout.LayoutParams.MATCH_PARENT,
                                    LinearLayout.LayoutParams.WRAP_CONTENT
                            );
                            params.setMargins(0, 0, 0, 0);
                            linear_riwayat.setLayoutParams(params);
                        } else {
                            recyclerview_riwayat.setVisibility(View.GONE);
                            linear_loading.setVisibility(View.GONE);
                            linear_kosong.setVisibility(View.VISIBLE);
                            pgr_loading.setVisibility(View.GONE);
                            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                                    LinearLayout.LayoutParams.MATCH_PARENT,
                                    LinearLayout.LayoutParams.WRAP_CONTENT
                            );
                            params.setMargins(0, 0, 0, 0);
                            linear_riwayat.setLayoutParams(params);
                        }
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
                //USER
                params.put("mst_user_kode", v_mst_user_kode);

                //PAGING
                params.put("page_number", String.valueOf(v_page_number));

                //FILTER
                params.put("trx_multifinance_tanggal_awal", v_trx_multifinance_tanggal_awal);
                params.put("trx_multifinance_tanggal_akhir", v_trx_multifinance_tanggal_akhir);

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

    public void dialog_filter() {
        try {
            if (bottomSheetDialog != null) {
                bottomSheetDialog.dismiss();
            }

            bottomSheetView = getLayoutInflater().inflate(R.layout.activity_multifinance_filter, null);
            bottomSheetDialog = new BottomSheetDialog(this);
            bottomSheetDialog.setContentView(bottomSheetView);
            bottomSheetBehavior = BottomSheetBehavior.from((View) bottomSheetView.getParent());
            bottomSheetBehavior.setBottomSheetCallback(bottomSheetCallback);


            CardView btn_kembali = bottomSheetView.findViewById(R.id.btn_kembali);
            CardView btn_trx_multifinance_tanggal_awal = bottomSheetView.findViewById(R.id.btn_trx_multifinance_tanggal_awal);
            txt_trx_multifinance_tanggal_awal = bottomSheetView.findViewById(R.id.txt_trx_multifinance_tanggal_awal);
            CardView btn_trx_multifinance_tanggal_akhir = bottomSheetView.findViewById(R.id.btn_trx_multifinance_tanggal_akhir);
            txt_trx_multifinance_tanggal_akhir = bottomSheetView.findViewById(R.id.txt_trx_multifinance_tanggal_akhir);
            CardView btn_filter = bottomSheetView.findViewById(R.id.btn_filter);

            btn_kembali.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    bottomSheetDialog.dismiss();
                }
            });

            btn_trx_multifinance_tanggal_awal.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    showTanggalAwal();
                }
            });

            btn_trx_multifinance_tanggal_akhir.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    showTanggalAkhir();
                }
            });


            btn_filter.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    bottomSheetDialog.dismiss();
                    if (str_trx_multifinance_tanggal_awal.length() > 1 && str_trx_multifinance_tanggal_akhir.length() > 1) {
                        //CLEAR
                        if (multifinanceRiwayatModels.size() > 0) {
                            multifinanceRiwayatModels.clear();
                            multifinanceRiwayatAdapter.notifyDataSetChanged();
                        }
                        page_number = 1;
                        aksi_riwayat(page_number);
                    } else {
                        Toast.makeText(getApplicationContext(), "Pilih tanggal awal dan akhir untuk mem-filter riwayat!", Toast.LENGTH_SHORT).show();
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
