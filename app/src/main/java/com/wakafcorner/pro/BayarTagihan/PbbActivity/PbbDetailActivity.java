package com.wakafcorner.pro.BayarTagihan.PbbActivity;

import static com.wakafcorner.pro.Utility.Hash.decrypt;
import static com.wakafcorner.pro.Utility.Hash.encrypt;
import static com.wakafcorner.pro.Utility.Kendala.dialog_kendala;
import static com.wakafcorner.pro.Utility.Pdf.addLineSeperator;
import static com.wakafcorner.pro.Utility.Pdf.addLineSpace;
import static com.wakafcorner.pro.Utility.Pdf.addNewImage;
import static com.wakafcorner.pro.Utility.Pdf.addNewItem;
import static com.wakafcorner.pro.Utility.Pdf.addNewItemWithLeftAndRight;
import static com.wakafcorner.pro.Utility.Print.Print.teks_centre;
import static com.wakafcorner.pro.Utility.Print.Print.teks_right;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.print.PrintAttributes;
import android.print.PrintManager;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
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
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Image;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfWriter;
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.Utility.Bearer;
import com.wakafcorner.pro.Utility.Key;
import com.wakafcorner.pro.Utility.Pdf;
import com.wakafcorner.pro.Utility.Print.Print;
import com.wakafcorner.pro.Utility.Print.PrintStruk;
import com.wakafcorner.pro.Utility.Server;
import com.wakafcorner.pro.Utility.Session;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.text.NumberFormat;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class PbbDetailActivity extends AppCompatActivity {

    //SESSION MANAGER
    Session session;

    //REQUEST
    RequestQueue requestQueue;

    //STRING SESSION
    String str_mst_user_kode;
    String str_mst_user_nama_lengkap;
    String str_mst_user_nomor_pbb;
    String str_mst_user_email;
    String str_mst_user_token;
    String str_mst_user_zona_waktu;
    String str_mst_user_status;

    //TOOLBAR
    LinearLayout linear_background;
    LinearLayout linear_toolbar;
    LinearLayout linear_tutup;

    //STRING DETAIL
    String str_trx_pbb_kode;


    //DETAIL
    SwipeRefreshLayout swipe_detail;
    LinearLayout linear_loading;
    LinearLayout linear_detail;
    TextView txt_trx_pbb_kategori_nama;
    TextView txt_trx_pbb_nomor;
    TextView txt_trx_pbb_nama;
    TextView txt_trx_pbb_alamat;
    TextView txt_trx_pbb_kelurahan;
    TextView txt_trx_pbb_kecamatan;
    TextView txt_trx_pbb_kota;
    TextView txt_trx_pbb_luas_tanah;
    TextView txt_trx_pbb_luas_bangunan;
    TextView txt_trx_pbb_kode;
    TextView txt_trx_pbb_tanggal;
    TextView txt_trx_pbb_keterangan;
    TextView txt_trx_pbb_status;
    TextView txt_trx_pbb_sn;
    LinearLayout linear_notasi;
    TextView txt_trx_pbb_notasi;
    TextView txt_trx_pbb_lembar_tagihan;
    TextView txt_trx_pbb_tahun;
    TextView txt_trx_pbb_harga;
    TextView txt_trx_pbb_admin;
    TextView txt_trx_pbb_total;
    CardView btn_print;
    CardView btn_download;
    TextView txt_kendala;
    double total_tagihan_awal = 0.0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pbb_detail);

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
            str_mst_user_nomor_pbb = user.get(session.MST_USER_NOMOR_HP);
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

            //DETAIL
            swipe_detail = findViewById(R.id.swipe_detail);
            linear_loading = findViewById(R.id.linear_loading);
            linear_detail = findViewById(R.id.linear_detail);
            txt_trx_pbb_kategori_nama = findViewById(R.id.txt_trx_pbb_kategori_nama);
            txt_trx_pbb_nomor = findViewById(R.id.txt_trx_pbb_nomor);
            txt_trx_pbb_nama = findViewById(R.id.txt_trx_pbb_nama);
            txt_trx_pbb_alamat = findViewById(R.id.txt_trx_pbb_alamat);
            txt_trx_pbb_kelurahan = findViewById(R.id.txt_trx_pbb_kelurahan);
            txt_trx_pbb_kecamatan = findViewById(R.id.txt_trx_pbb_kecamatan);
            txt_trx_pbb_kota = findViewById(R.id.txt_trx_pbb_kota);
            txt_trx_pbb_luas_tanah = findViewById(R.id.txt_trx_pbb_luas_tanah);
            txt_trx_pbb_luas_bangunan = findViewById(R.id.txt_trx_pbb_luas_bangunan);
            txt_trx_pbb_kode = findViewById(R.id.txt_trx_pbb_kode);
            txt_trx_pbb_tanggal = findViewById(R.id.txt_trx_pbb_tanggal);
            txt_trx_pbb_keterangan = findViewById(R.id.txt_trx_pbb_keterangan);
            txt_trx_pbb_status = findViewById(R.id.txt_trx_pbb_status);
            txt_trx_pbb_sn = findViewById(R.id.txt_trx_pbb_sn);
            linear_notasi = findViewById(R.id.linear_notasi);
            txt_trx_pbb_notasi = findViewById(R.id.txt_trx_pbb_notasi);
            txt_trx_pbb_lembar_tagihan = findViewById(R.id.txt_trx_pbb_lembar_tagihan);
            txt_trx_pbb_tahun = findViewById(R.id.txt_trx_pbb_tahun);
            txt_trx_pbb_harga = findViewById(R.id.txt_trx_pbb_harga);
            txt_trx_pbb_admin = findViewById(R.id.txt_trx_pbb_admin);
            txt_trx_pbb_total = findViewById(R.id.txt_trx_pbb_total);
            btn_print = findViewById(R.id.btn_print);
            btn_download = findViewById(R.id.btn_download);
            txt_kendala = findViewById(R.id.txt_kendala);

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
                str_trx_pbb_kode = getIntent().getStringExtra("trx_pbb_kode");
            } catch (Exception e) {
                e.printStackTrace();
                FirebaseCrashlytics.getInstance().recordException(e);
            }

            //VARIBALE
            swipe_detail.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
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

            btn_print.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    aksi_print();
                }
            });

            btn_download.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (checkPermissionsFile()) {
                        aksi_download(Pdf.getAppPath(PbbDetailActivity.this) + "wakafcorner.pdf");
                    } else {
                        dialog_izin_file();
                    }
                }
            });

            txt_kendala.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dialog_kendala(
                            PbbDetailActivity.this,
                            str_trx_pbb_kode,
                            txt_trx_pbb_nomor.getText().toString().trim(),
                            txt_trx_pbb_nama.getText().toString().trim(),
                            txt_trx_pbb_status.getText().toString().trim()
                    );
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
            aksi_cek();
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }
    }


    //AKSI
    private void aksi_cek() {
        //GENERATE TOKEN BAREAR
        final String str_token_bearer = Bearer.generateToken();

        linear_loading.setVisibility(View.VISIBLE);
        linear_detail.setVisibility(View.GONE);
        btn_print.setVisibility(View.GONE);
        btn_download.setVisibility(View.GONE);
        txt_kendala.setVisibility(View.GONE);

        //USER
        final String v_mst_user_kode = encrypt(this.str_mst_user_kode, Key.key);

        //PBB
        final String v_trx_pbb_kode = encrypt(this.str_trx_pbb_kode, Key.key);

        StringRequest stringRequest = new StringRequest(Request.Method.POST, Server.api_pbb_activity_cek,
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

                                    String mtrx_pbb_kode = decrypt(object.getString("trx_pbb_kode").trim(), Key.key);
                                    String mtrx_pbb_user_kode = decrypt(object.getString("trx_pbb_user_kode").trim(), Key.key);
                                    String mtrx_pbb_kategori_kode = decrypt(object.getString("trx_pbb_kategori_kode").trim(), Key.key);
                                    String mtrx_pbb_kategori_nama = decrypt(object.getString("trx_pbb_kategori_nama").trim(), Key.key);
                                    String mtrx_pbb_nomor = decrypt(object.getString("trx_pbb_nomor").trim(), Key.key);
                                    String mtrx_pbb_nama = decrypt(object.getString("trx_pbb_nama").trim(), Key.key);
                                    String mtrx_pbb_alamat = decrypt(object.getString("trx_pbb_alamat").trim(), Key.key);
                                    String mtrx_pbb_kelurahan = decrypt(object.getString("trx_pbb_kelurahan").trim(), Key.key);
                                    String mtrx_pbb_kecamatan = decrypt(object.getString("trx_pbb_kecamatan").trim(), Key.key);
                                    String mtrx_pbb_kota = decrypt(object.getString("trx_pbb_kota").trim(), Key.key);
                                    String mtrx_pbb_luas_tanah = decrypt(object.getString("trx_pbb_luas_tanah").trim(), Key.key);
                                    String mtrx_pbb_luas_bangunan = decrypt(object.getString("trx_pbb_luas_bangunan").trim(), Key.key);
                                    String mtrx_pbb_admin = decrypt(object.getString("trx_pbb_admin").trim(), Key.key);
                                    String mtrx_pbb_harga = decrypt(object.getString("trx_pbb_harga").trim(), Key.key);
                                    String mtrx_pbb_total = decrypt(object.getString("trx_pbb_total").trim(), Key.key);
                                    String mtrx_pbb_lembar_tagihan = decrypt(object.getString("trx_pbb_lembar_tagihan").trim(), Key.key);
                                    String mtrx_pbb_tahun = decrypt(object.getString("trx_pbb_tahun").trim(), Key.key);
                                    String mtrx_pbb_sn = decrypt(object.getString("trx_pbb_sn").trim(), Key.key);
                                    String mtrx_pbb_keterangan = decrypt(object.getString("trx_pbb_keterangan").trim(), Key.key);
                                    String mtrx_pbb_notasi = decrypt(object.getString("trx_pbb_notasi").trim(), Key.key);
                                    String mtrx_pbb_tanggal = decrypt(object.getString("trx_pbb_tanggal").trim(), Key.key);
                                    String mtrx_pbb_icon = decrypt(object.getString("trx_pbb_icon").trim(), Key.key);
                                    String mtrx_pbb_rc = decrypt(object.getString("trx_pbb_rc").trim(), Key.key);
                                    String mtrx_pbb_status = decrypt(object.getString("trx_pbb_status").trim(), Key.key);

                                    //SET STRING
                                    str_trx_pbb_kode = mtrx_pbb_kode;

                                    //SET VARIABLE
                                    txt_trx_pbb_kategori_nama.setText(mtrx_pbb_kategori_nama);
                                    txt_trx_pbb_nomor.setText(mtrx_pbb_nomor);
                                    txt_trx_pbb_nama.setText(mtrx_pbb_nama);
                                    txt_trx_pbb_alamat.setText(mtrx_pbb_alamat);
                                    txt_trx_pbb_kelurahan.setText(mtrx_pbb_kelurahan);
                                    txt_trx_pbb_kecamatan.setText(mtrx_pbb_kecamatan);
                                    txt_trx_pbb_kota.setText(mtrx_pbb_kota);
                                    txt_trx_pbb_luas_tanah.setText(mtrx_pbb_luas_tanah);
                                    txt_trx_pbb_luas_bangunan.setText(mtrx_pbb_luas_bangunan);
                                    txt_trx_pbb_kode.setText("#" + mtrx_pbb_kode);
                                    txt_trx_pbb_tanggal.setText(mtrx_pbb_tanggal);
                                    txt_trx_pbb_keterangan.setText(mtrx_pbb_keterangan);
                                    txt_trx_pbb_status.setText(mtrx_pbb_status);
                                    txt_trx_pbb_sn.setText(mtrx_pbb_sn);
                                    if (mtrx_pbb_notasi.length() > 0) {
                                        linear_notasi.setVisibility(View.VISIBLE);
                                        txt_trx_pbb_notasi.setText(mtrx_pbb_notasi);
                                    } else {
                                        linear_notasi.setVisibility(View.GONE);
                                        txt_trx_pbb_notasi.setText(mtrx_pbb_notasi);
                                    }
                                    txt_trx_pbb_lembar_tagihan.setText(mtrx_pbb_lembar_tagihan);
                                    txt_trx_pbb_tahun.setText(mtrx_pbb_tahun);
                                    txt_trx_pbb_admin.setText(mtrx_pbb_admin);
                                    txt_trx_pbb_harga.setText(mtrx_pbb_harga);
                                    txt_trx_pbb_total.setText(mtrx_pbb_total);

                                    //PRINT && DOWNLOAD
                                    if (mtrx_pbb_status.equals("Sukses")) {
                                        btn_print.setVisibility(View.VISIBLE);
                                        btn_download.setVisibility(View.VISIBLE);
                                        txt_kendala.setVisibility(View.VISIBLE);
                                    } else {
                                        btn_print.setVisibility(View.GONE);
                                        btn_download.setVisibility(View.GONE);
                                        txt_kendala.setVisibility(View.VISIBLE);
                                    }

                                }

                                swipe_detail.setRefreshing(false);
                                linear_loading.setVisibility(View.GONE);
                                linear_detail.setVisibility(View.VISIBLE);


                            }

                            //GAGAL
                            if (status.equals("002")) {
                                dialog_error(status, pesan);
                                swipe_detail.setRefreshing(false);
                                linear_loading.setVisibility(View.VISIBLE);
                                linear_detail.setVisibility(View.GONE);
                                btn_print.setVisibility(View.GONE);
                                btn_download.setVisibility(View.GONE);
                                txt_kendala.setVisibility(View.GONE);
                            }

                            //TOKEN INVALID
                            if (status.equals("400")) {
                                dialog_loginulang(status, pesan);
                                swipe_detail.setRefreshing(false);
                                linear_loading.setVisibility(View.VISIBLE);
                                linear_detail.setVisibility(View.GONE);
                                btn_print.setVisibility(View.GONE);
                                btn_download.setVisibility(View.GONE);
                                txt_kendala.setVisibility(View.GONE);
                            }

                            //PARAMETER TOKEN INVALID
                            if (status.equals("004")) {
                                dialog_error(status, pesan);
                                swipe_detail.setRefreshing(false);
                                linear_loading.setVisibility(View.VISIBLE);
                                linear_detail.setVisibility(View.GONE);
                                btn_print.setVisibility(View.GONE);
                                btn_download.setVisibility(View.GONE);
                                txt_kendala.setVisibility(View.GONE);
                            }

                        } catch (JSONException e) {
                            dialog_koneksiterputus();
                            e.printStackTrace();
                            FirebaseCrashlytics.getInstance().recordException(e);
                            swipe_detail.setRefreshing(false);
                            linear_loading.setVisibility(View.VISIBLE);
                            linear_detail.setVisibility(View.GONE);
                            btn_print.setVisibility(View.GONE);
                            btn_download.setVisibility(View.GONE);
                            txt_kendala.setVisibility(View.GONE);
                        }
                    }

                },

                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        dialog_koneksiterputus();
                        error.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(error);
                        swipe_detail.setRefreshing(false);
                        linear_loading.setVisibility(View.VISIBLE);
                        linear_detail.setVisibility(View.GONE);
                        btn_print.setVisibility(View.GONE);
                        btn_download.setVisibility(View.GONE);
                        txt_kendala.setVisibility(View.GONE);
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
                params.put("trx_pbb_kode", v_trx_pbb_kode);
                return params;
            }
        };

        stringRequest.setRetryPolicy(new DefaultRetryPolicy(0, DefaultRetryPolicy.DEFAULT_MAX_RETRIES, DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));

        if (requestQueue == null) {
            requestQueue = Volley.newRequestQueue(this);
        }
        requestQueue.add(stringRequest);
    }

    private void aksi_print() {
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_edit_struk_tagihan, null);

        final PopupWindow popupWindow = new PopupWindow(dialogView,
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT,
                true);

        EditText admin_loket = dialogView.findViewById(R.id.admin_loket);
        EditText total_tagihan = dialogView.findViewById(R.id.total_tagihan);
        EditText header = dialogView.findViewById(R.id.header);
        EditText footer = dialogView.findViewById(R.id.footer);
        CardView buttonCancel = dialogView.findViewById(R.id.button_cancel);
        CardView buttonContinue = dialogView.findViewById(R.id.button_continue);

        total_tagihan.setText(txt_trx_pbb_total.getText().toString());
        String[] headerFooter = PrintStruk.loadHeaderFooter(this);
        header.setText(headerFooter[0]);
        footer.setText(headerFooter[1]);

        try {
            total_tagihan_awal = Double.parseDouble(txt_trx_pbb_total.getText().toString().replaceAll("[^\\d]", ""));
        } catch (NumberFormatException e) {
            total_tagihan_awal  = 0.0;
        }

        admin_loket.addTextChangedListener(new TextWatcher() {
            private String current = "";

            @Override
            public void afterTextChanged(Editable s) {
                if (!s.toString().equals(current)) {
                    admin_loket.removeTextChangedListener(this);

                    Locale locale = new Locale("id", "ID");
                    String cleanString = s.toString().replaceAll("[^\\d]", ""); // Hanya ambil angka
                    double parsed = cleanString.isEmpty() ? 0.0 : Double.parseDouble(cleanString);
                    NumberFormat formatter = NumberFormat.getCurrencyInstance(locale);
                    formatter.setMaximumFractionDigits(0);
                    formatter.setParseIntegerOnly(true);
                    String formatted = formatter.format(parsed);
                    current = formatted;

                    admin_loket.setText(formatted.replaceAll("[Rp\\s]", ""));
                    admin_loket.setSelection(admin_loket.getText().length());
                    admin_loket.addTextChangedListener(this);

                    // Update total_tagihan
                    double totalBaru = total_tagihan_awal + parsed;
                    total_tagihan.setText(formatter.format(totalBaru).replaceAll("[Rp\\s]", ""));
                }
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
        });

        buttonContinue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String adminLoket = admin_loket.getText().toString();
                String totalTagihan = total_tagihan.getText().toString();
                String headerText = header.getText().toString();
                String footerText = footer.getText().toString();

                if (!adminLoket.isEmpty() && !totalTagihan.isEmpty() && !headerText.isEmpty() && !footerText.isEmpty()) {
                    aksi_print_ekse(adminLoket, totalTagihan, headerText, footerText);
                    popupWindow.dismiss();
                } else {
                    Toast.makeText(PbbDetailActivity.this, "Data masih kosong :)", Toast.LENGTH_SHORT).show();
                }
            }
        });

        buttonCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                popupWindow.dismiss();
            }
        });

        popupWindow.setAnimationStyle(R.style.PopupAnimation);

        // Display the popup window
        popupWindow.setOutsideTouchable(true);
        popupWindow.setTouchable(true);
        popupWindow.setFocusable(true);
        popupWindow.showAtLocation(dialogView, Gravity.CENTER, 0, 0);
    }

    private void aksi_print_ekse(String adminLoket, String totalTagihan, String headerText, String footerText) {
        try {
            Print.aksi_print(
                    PbbDetailActivity.this, "" +
                            "[C]<b>" + headerText + "</b>\n" +
                            "\n" +
                            teks_centre("Pajak Bumi Bangunan") +
                            teks_centre(txt_trx_pbb_kode.getText().toString()) +
                            "[C]" + txt_trx_pbb_tanggal.getText().toString() + "\n" +
                            "\n" +
                            "[L]<b>Detail pelanggan</b>\n" +
                            "[L]Kategori " + teks_right(txt_trx_pbb_kategori_nama.getText().toString()) +
                            "[L]Nomor " + teks_right(txt_trx_pbb_nomor.getText().toString()) +
                            "[L]Nama " + teks_right(txt_trx_pbb_nama.getText().toString()) +
                            "[L]Alamat " + teks_right(txt_trx_pbb_alamat.getText().toString()) +
                            "[L]Kel. " + teks_right(txt_trx_pbb_kelurahan.getText().toString()) +
                            "[L]Kec. " + teks_right(txt_trx_pbb_kecamatan.getText().toString()) +
                            "[L]Kota/Kab. " + teks_right(txt_trx_pbb_kota.getText().toString()) +
                            "\n" +
                            "[L]<b>Bangunan</b>\n" +
                            "[L]Luas Tanah " + teks_right(txt_trx_pbb_luas_tanah.getText().toString()) +
                            "[L]Luas Bang. " + teks_right(txt_trx_pbb_luas_bangunan.getText().toString()) +
                            "\n" +
                            "[L]<b>Status</b>\n" +
                            "[L]Keterangan " + teks_right(txt_trx_pbb_keterangan.getText().toString()) +
                            "[L]<b>Status</b> [R]<b>" + txt_trx_pbb_status.getText().toString() + "</b>\n" +
                            "[L]<b>SN</b><b>" + teks_right(txt_trx_pbb_sn.getText().toString()) + "</b>" +
                            "\n" +
                            "[L]<b>Lembar tagihan</b>\n" +
                            "[L]Jumlah " + teks_right(txt_trx_pbb_lembar_tagihan.getText().toString()) +
                            "[L]Tahun " + teks_right(txt_trx_pbb_tahun.getText().toString()) +
                            "\n" +
                            "[L]<b>Pembayaran</b>\n" +
                            "[L]<b>Tagihan</b> [R]<b>" + txt_trx_pbb_harga.getText().toString() + "</b>\n" +
                            "[L]<b>Admin Bank</b> [R]<b>" + txt_trx_pbb_admin + "</b>\n" +
                            "[L]<b>Admin Loket</b> [R]<b>" + adminLoket + "</b>\n" +
                            "[L]<b>Total Tagihan</b> [R]<b>" + totalTagihan + "</b>\n" +
                            "\n" +
                            "[C]================================\n" +
                            teks_centre(footerText)
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //DOWNLOAD
    private void aksi_download(String path) {
        if (new File(path).exists())
            new File(path).delete();
        try {
            Document document = new Document();

            //SAVE
            PdfWriter.getInstance(document, new FileOutputStream(path));

            //OPEN
            document.open();

            //SETTING
            document.setPageSize(PageSize.A4);
            document.addCreationDate();
            document.addAuthor(getString(R.string.app_name));
            document.addCreator(getString(R.string.app_name));

            //FONT
            BaseColor colorAccent = new BaseColor(0, 153, 204, 255);
            float fontSizeHeader = 16.0f;
            float fontSizeBody = 14.0f;
            BaseFont font_bold = BaseFont.createFont("assets/fonts/semibold.ttf", "UTF-8", BaseFont.EMBEDDED);
            BaseFont font_reguler = BaseFont.createFont("assets/fonts/regular.ttf", "UTF-8", BaseFont.EMBEDDED);
            Font font_hitam_title = new Font(font_bold, fontSizeHeader, Font.NORMAL, BaseColor.BLACK);
            Font font_hitam_body = new Font(font_reguler, fontSizeBody, Font.NORMAL, BaseColor.BLACK);
            Font font_hitam_body_bold = new Font(font_reguler, fontSizeBody, Font.BOLD, BaseColor.BLACK);
            Font font_biru_body = new Font(font_reguler, fontSizeBody, Font.NORMAL, colorAccent);
            Font font_biru_body_bold = new Font(font_reguler, fontSizeBody, Font.BOLD, colorAccent);

            //LOGO
            Drawable logo = PbbDetailActivity.this.getResources().getDrawable(R.drawable.icon);
            Bitmap bitmap = ((BitmapDrawable) logo).getBitmap();
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream);
            byte[] bitmapLogo = stream.toByteArray();

            //BARIS LOGO
            Image image = Image.getInstance(bitmapLogo);
            image.scaleAbsolute(152, 33);
            addNewImage(document, image, Element.ALIGN_CENTER);

            //TAGLINE
            addNewItem(document, getString(R.string.tag_line), Element.ALIGN_CENTER, font_hitam_title);
            addNewItem(document, getString(R.string.website), Element.ALIGN_CENTER, font_biru_body);

            //MENU
            addLineSpace(document);
            addNewItem(document, "PAJAK BUMI BANGUNAN", Element.ALIGN_LEFT, font_biru_body_bold);

            //DETAIL PELANGGAN
            addLineSeperator(document);
            addNewItem(document, "Detail Pelanggan", Element.ALIGN_LEFT, font_hitam_body_bold);
            addNewItemWithLeftAndRight(document, "Kategori", txt_trx_pbb_kategori_nama.getText().toString().trim(), font_hitam_body, font_hitam_body);
            addNewItemWithLeftAndRight(document, "Nomor", txt_trx_pbb_nomor.getText().toString(), font_hitam_body, font_hitam_body);
            addNewItemWithLeftAndRight(document, "Nama", txt_trx_pbb_nama.getText().toString().trim(), font_hitam_body, font_hitam_body);
            addNewItemWithLeftAndRight(document, "Alamat", txt_trx_pbb_alamat.getText().toString().trim(), font_hitam_body, font_hitam_body);
            addNewItemWithLeftAndRight(document, "Kelurahan", txt_trx_pbb_kelurahan.getText().toString().trim(), font_hitam_body, font_hitam_body);
            addNewItemWithLeftAndRight(document, "Kecamatan", txt_trx_pbb_kecamatan.getText().toString().trim(), font_hitam_body, font_hitam_body);
            addNewItemWithLeftAndRight(document, "Kota/Kab.", txt_trx_pbb_kota.getText().toString().trim(), font_hitam_body, font_hitam_body);

            //DETAIL PELANGGAN
            addLineSeperator(document);
            addNewItem(document, "Bangunan", Element.ALIGN_LEFT, font_hitam_body_bold);
            addNewItemWithLeftAndRight(document, "Luas tanah", txt_trx_pbb_luas_tanah.getText().toString().trim(), font_hitam_body, font_hitam_body);
            addNewItemWithLeftAndRight(document, "Luas bangunan", txt_trx_pbb_luas_bangunan.getText().toString(), font_hitam_body, font_hitam_body);

            //TRANSAKSI
            addLineSeperator(document);
            addNewItem(document, "Status", Element.ALIGN_LEFT, font_hitam_body_bold);
            addNewItemWithLeftAndRight(document, "Kode transaksi", str_trx_pbb_kode, font_hitam_body, font_hitam_body);
            addNewItemWithLeftAndRight(document, "Tanggal", txt_trx_pbb_tanggal.getText().toString().trim(), font_hitam_body, font_hitam_body);
            addNewItemWithLeftAndRight(document, "Keterangan", txt_trx_pbb_keterangan.getText().toString().trim(), font_hitam_body, font_hitam_body);
            addNewItemWithLeftAndRight(document, "Status", txt_trx_pbb_status.getText().toString().trim(), font_hitam_body, font_hitam_body);
            addNewItemWithLeftAndRight(document, "SN", txt_trx_pbb_sn.getText().toString().trim(), font_hitam_body, font_hitam_body);

            //LEMBAR TAGIHAN
            addLineSeperator(document);
            addNewItem(document, "Lembar tagihan", Element.ALIGN_LEFT, font_hitam_body_bold);
            addNewItemWithLeftAndRight(document, "Jumlah", txt_trx_pbb_lembar_tagihan.getText().toString().trim(), font_hitam_body, font_hitam_body);
            addNewItemWithLeftAndRight(document, "Tahun", txt_trx_pbb_tahun.getText().toString().trim(), font_hitam_body, font_hitam_body);

            //DETAIL PEMBAYARAN
            addLineSeperator(document);
            addNewItem(document, "Pembayaran", Element.ALIGN_LEFT, font_hitam_body_bold);
            addNewItemWithLeftAndRight(document, "Jumlah", txt_trx_pbb_harga.getText().toString().trim(), font_hitam_body, font_hitam_body);
            addNewItemWithLeftAndRight(document, "Admin", txt_trx_pbb_admin.getText().toString().trim(), font_hitam_body, font_hitam_body);
            addNewItemWithLeftAndRight(document, "Total", txt_trx_pbb_total.getText().toString().trim(), font_hitam_body_bold, font_hitam_body_bold);

            addLineSeperator(document);
            addNewItem(document, getString(R.string.perusahaan), Element.ALIGN_LEFT, font_hitam_body);
            addNewItem(document, getString(R.string.download_footer), Element.ALIGN_LEFT, font_hitam_body);

            //CLOSE
            document.close();

            //PRINT
            PrintManager printManager = (PrintManager) getSystemService(Context.PRINT_SERVICE);
            try {
                Pdf printDocumentAdapter = new Pdf(PbbDetailActivity.this, Pdf.getAppPath(PbbDetailActivity.this) + "wakafcorner.pdf");
                printManager.print("Document", printDocumentAdapter, new PrintAttributes.Builder().build());
            } catch (Exception ex) {
                Toast.makeText(getApplicationContext(), "Gagal cetak pdf", Toast.LENGTH_SHORT).show();
            }

        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }
    }

    //PERMISSION
    private boolean checkPermissionsFile() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            return true;
        } else {
            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED) {
                return true;
            }
        }
        return false;
    }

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

    public void dialog_izin_file() {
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
            CardView btn_infokiri = bottomSheetView.findViewById(R.id.btn_infokiri);
            TextView txt_infokiri = bottomSheetView.findViewById(R.id.txt_infokiri);
            CardView btn_infokanan = bottomSheetView.findViewById(R.id.btn_infokanan);
            TextView txt_infokanan = bottomSheetView.findViewById(R.id.txt_infokanan);

            txt_infojudul.setText("Izin menyimpan file!");
            txt_infojuduldetail.setText("Kami butuh izin untuk menyimpan detail transaksi dalam bentuk PDF di hp kamu. Apakah dibolehkan?");

            txt_infokiri.setText("Nanti");
            txt_infokanan.setText("Ya, Izinkan!");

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
                    int INT_FILE = 1;
                    String[] STR_FILE;
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                        STR_FILE = new String[]{
                                Manifest.permission.READ_MEDIA_IMAGES,
                        };
                    } else {
                        STR_FILE = new String[]{
                                Manifest.permission.WRITE_EXTERNAL_STORAGE,
                                Manifest.permission.READ_EXTERNAL_STORAGE,
                        };
                    }

                    if (!hasPermissions(PbbDetailActivity.this, STR_FILE)) {
                        bottomSheetDialog.dismiss();
                        ActivityCompat.requestPermissions(PbbDetailActivity.this, STR_FILE, INT_FILE);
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
