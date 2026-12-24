package com.wakafcorner.pro.DepositActivity;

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
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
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
import com.wakafcorner.pro.Utility.Server;
import com.wakafcorner.pro.Utility.Session;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Map;

public class DepositDetailActivity extends AppCompatActivity {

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
    String str_trx_deposit_nomor;
    String str_trx_deposit_status;

    //VARIABLE
    LinearLayout linear_background;
    LinearLayout linear_toolbar;
    LinearLayout linear_tutup;
    SwipeRefreshLayout swipe_detail;
    LinearLayout linear_loading;
    LinearLayout linear_detail;
    TextView txt_trx_deposit_kode;
    TextView txt_trx_deposit_tanggal;
    TextView txt_trx_deposit_status;
    TextView txt_trx_deposit_channel;
    TextView txt_trx_deposit_keterangan;
    TextView txt_trx_deposit_jumlah;
    TextView txt_trx_deposit_admin;
    TextView txt_trx_deposit_total;
    TextView txt_trx_deposit_notasi;
    CardView btn_print;
    CardView btn_download;
    TextView txt_kendala;

    //PERMISSION
    int PERMISSION_FILE = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_deposit_detail);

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
            swipe_detail = findViewById(R.id.swipe_detail);
            linear_loading = findViewById(R.id.linear_loading);
            linear_detail = findViewById(R.id.linear_detail);
            txt_trx_deposit_kode = findViewById(R.id.txt_trx_deposit_kode);
            txt_trx_deposit_tanggal = findViewById(R.id.txt_trx_deposit_tanggal);
            txt_trx_deposit_status = findViewById(R.id.txt_trx_deposit_status);
            txt_trx_deposit_channel = findViewById(R.id.txt_trx_deposit_channel);
            txt_trx_deposit_keterangan = findViewById(R.id.txt_trx_deposit_keterangan);
            txt_trx_deposit_jumlah = findViewById(R.id.txt_trx_deposit_jumlah);
            txt_trx_deposit_admin = findViewById(R.id.txt_trx_deposit_admin);
            txt_trx_deposit_total = findViewById(R.id.txt_trx_deposit_total);
            txt_trx_deposit_notasi = findViewById(R.id.txt_trx_deposit_notasi);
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

            //GET INTENT STRING
            try {
                str_trx_deposit_kode = getIntent().getStringExtra("trx_deposit_kode");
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
                        aksi_download(Pdf.getAppPath(DepositDetailActivity.this) + "wakafcorner.pdf");
                    } else {
                        dialog_izin_file();
                    }
                }
            });

            txt_kendala.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dialog_kendala(
                            DepositDetailActivity.this,
                            str_trx_deposit_kode,
                            str_trx_deposit_nomor,
                            str_mst_user_nama_lengkap,
                            txt_trx_deposit_status.getText().toString().trim()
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
                                    String mtrx_deposit_tripay_reference = decrypt(object.getString("trx_deposit_tripay_reference").trim(), Key.key);
                                    String mtrx_deposit_tanggal = decrypt(object.getString("trx_deposit_tanggal").trim(), Key.key);
                                    String mtrx_deposit_jumlah = decrypt(object.getString("trx_deposit_jumlah").trim(), Key.key);
                                    String mtrx_deposit_admin = decrypt(object.getString("trx_deposit_admin").trim(), Key.key);
                                    String mtrx_deposit_total = decrypt(object.getString("trx_deposit_total").trim(), Key.key);
                                    String mtrx_deposit_channel = decrypt(object.getString("trx_deposit_channel").trim(), Key.key);
                                    String mtrx_deposit_link = decrypt(object.getString("trx_deposit_link").trim(), Key.key);
                                    String mtxt_trx_deposit_keterangan = decrypt(object.getString("trx_deposit_keterangan").trim(), Key.key);
                                    String mtrx_deposit_notasi = decrypt(object.getString("trx_deposit_notasi").trim(), Key.key);
                                    String mtrx_deposit_icon = decrypt(object.getString("trx_deposit_icon").trim(), Key.key);
                                    String mtrx_deposit_rc = decrypt(object.getString("trx_deposit_rc").trim(), Key.key);
                                    String mtrx_deposit_status = decrypt(object.getString("trx_deposit_status").trim(), Key.key);

                                    //SET STRING
                                    str_trx_deposit_status = mtrx_deposit_status;
                                    str_trx_deposit_nomor = mtrx_deposit_tripay_reference;

                                    //SET VARIABLE
                                    txt_trx_deposit_kode.setText("#" + mtrx_deposit_kode);
                                    txt_trx_deposit_tanggal.setText(mtrx_deposit_tanggal);
                                    txt_trx_deposit_status.setText(mtrx_deposit_status);
                                    txt_trx_deposit_channel.setText(mtrx_deposit_channel);
                                    txt_trx_deposit_keterangan.setText(mtxt_trx_deposit_keterangan);
                                    txt_trx_deposit_jumlah.setText(mtrx_deposit_jumlah);
                                    txt_trx_deposit_admin.setText(mtrx_deposit_admin);
                                    txt_trx_deposit_total.setText(mtrx_deposit_total);
                                    txt_trx_deposit_notasi.setText(mtrx_deposit_notasi);
                                }

                                swipe_detail.setRefreshing(false);
                                linear_loading.setVisibility(View.GONE);
                                linear_detail.setVisibility(View.VISIBLE);

                                //PRINT && DOWNLOAD
                                if (str_trx_deposit_status.equals("Sukses")) {
                                    btn_print.setVisibility(View.VISIBLE);
                                    btn_download.setVisibility(View.VISIBLE);
                                    txt_kendala.setVisibility(View.VISIBLE);
                                } else {
                                    btn_print.setVisibility(View.GONE);
                                    btn_download.setVisibility(View.GONE);
                                    txt_kendala.setVisibility(View.VISIBLE);
                                }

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


    //PRINT
    private void aksi_print() {
        try {
            Print.aksi_print(
                    DepositDetailActivity.this, "" +
                            "[C]<b>" + getString(R.string.app_name) + "</b>\n" +
                            "[C]" + getString(R.string.tag_line) + "\n" +
                            "[C]" + getString(R.string.website) + "\n" +
                            "\n" +
                            teks_centre("ISI SALDO") +
                            teks_centre(txt_trx_deposit_kode.getText().toString()) +
                            "[C]" + txt_trx_deposit_tanggal.getText().toString() + "\n" +
                            "\n" +
                            "[L]<b>Detail isi saldo</b>\n" +
                            "[L]Nomor " + teks_right(str_trx_deposit_nomor) +
                            "[L]Nama " + teks_right(str_mst_user_nama_lengkap) +
                            "[L]Keterangan " + teks_right(txt_trx_deposit_keterangan.getText().toString()) +
                            "[L]<b>Status</b> [R]<b>" + txt_trx_deposit_status.getText().toString() + "</b>\n" +
                            "\n" +
                            "[L]<b>Metode isi saldo</b>\n" +
                            "[L]Channel " + teks_right(txt_trx_deposit_channel.getText().toString().trim()) +
                            "\n" +
                            "[L]<b>Pembayaran</b>\n" +
                            "[L]Jumlah [R]" + txt_trx_deposit_jumlah.getText().toString() + "\n" +
                            "[L]Admin [R]" + txt_trx_deposit_admin.getText().toString() + "\n" +
                            "[L]<b>Total</b> [R]<b>" + txt_trx_deposit_total.getText().toString() + "</b>\n" +
                            "\n" +
                            "[C]================================\n" +
                            teks_centre(getString(R.string.perusahaan)) +
                            teks_centre(getString(R.string.print_footer))
            );
        }catch (Exception e){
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
            Drawable logo = DepositDetailActivity.this.getResources().getDrawable(R.drawable.icon);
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
            addNewItem(document, "ISI SALDO", Element.ALIGN_LEFT, font_biru_body_bold);

            //DETAIL PEMBELIAN
            addLineSeperator(document);
            addNewItem(document, "Detail isi saldo", Element.ALIGN_LEFT, font_hitam_body_bold);
            addNewItemWithLeftAndRight(document, "Kode transaksi", str_trx_deposit_kode, font_hitam_body, font_hitam_body);
            addNewItemWithLeftAndRight(document, "Tanggal", txt_trx_deposit_tanggal.getText().toString().trim(), font_hitam_body, font_hitam_body);
            addNewItemWithLeftAndRight(document, "Nomor", str_trx_deposit_nomor, font_hitam_body, font_hitam_body);
            addNewItemWithLeftAndRight(document, "Nama", str_mst_user_nama_lengkap, font_hitam_body, font_hitam_body);
            addNewItemWithLeftAndRight(document, "Keterangan", txt_trx_deposit_keterangan.getText().toString().trim(), font_hitam_body, font_hitam_body);
            addNewItemWithLeftAndRight(document, "Status", txt_trx_deposit_status.getText().toString().trim(), font_hitam_body_bold, font_biru_body_bold);

            //METODE
            addLineSeperator(document);
            addNewItem(document, "Metode isi saldo", Element.ALIGN_LEFT, font_hitam_body_bold);
            addNewItemWithLeftAndRight(document, "Channel", txt_trx_deposit_channel.getText().toString().trim(), font_hitam_body, font_hitam_body);

            //DETAIL PEMBELIAN
            addLineSeperator(document);
            addNewItem(document, "Pembayaran", Element.ALIGN_LEFT, font_hitam_body_bold);
            addNewItemWithLeftAndRight(document, "Jumlah", txt_trx_deposit_jumlah.getText().toString().trim(), font_hitam_body, font_hitam_body);
            addNewItemWithLeftAndRight(document, "Admin", txt_trx_deposit_admin.getText().toString().trim(), font_hitam_body, font_hitam_body);
            addNewItemWithLeftAndRight(document, "Total", txt_trx_deposit_total.getText().toString().trim(), font_hitam_body_bold, font_hitam_body_bold);

            addLineSeperator(document);
            addNewItem(document, getString(R.string.perusahaan), Element.ALIGN_LEFT, font_hitam_body);
            addNewItem(document, getString(R.string.download_footer), Element.ALIGN_LEFT, font_hitam_body);

            //CLOSE
            document.close();

            //PRINT
            PrintManager printManager = (PrintManager) getSystemService(Context.PRINT_SERVICE);
            try {
                Pdf printDocumentAdapter = new Pdf(DepositDetailActivity.this, Pdf.getAppPath(DepositDetailActivity.this) + "wakafcorner.pdf");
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

                    if (!hasPermissions(DepositDetailActivity.this, STR_FILE)) {
                        bottomSheetDialog.dismiss();
                        ActivityCompat.requestPermissions(DepositDetailActivity.this, STR_FILE, INT_FILE);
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