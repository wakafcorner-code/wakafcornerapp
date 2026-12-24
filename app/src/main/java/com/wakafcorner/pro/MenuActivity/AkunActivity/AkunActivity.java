package com.wakafcorner.pro.MenuActivity.AkunActivity;

import static com.wakafcorner.pro.Utility.Cs.dialog_cs;
import static com.wakafcorner.pro.Utility.Hash.decrypt;
import static com.wakafcorner.pro.Utility.Hash.encrypt;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.biometric.BiometricManager;
import androidx.biometric.BiometricPrompt;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.fragment.app.Fragment;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.android.volley.AuthFailureError;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.HttpHeaderParser;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.wakafcorner.pro.BuildConfig;
import com.wakafcorner.pro.KYC.KycActivity;
import com.wakafcorner.pro.PasswordActivity.PasswordEditActivity;
import com.wakafcorner.pro.PinTransaksi.PinTransaksiUpdateActivity;
import com.wakafcorner.pro.ProfilEditActivity.ProfilEditActivity;
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.Utility.Bearer;
import com.wakafcorner.pro.Utility.Biometrik;
import com.wakafcorner.pro.Utility.Cache;
import com.wakafcorner.pro.Utility.Key;
import com.wakafcorner.pro.Utility.PinTransaksi.PinTransaksiCek;
import com.wakafcorner.pro.Utility.PinTransaksi.PinTransaksiMasukkan;
import com.wakafcorner.pro.Utility.Print.PrintStruk;
import com.wakafcorner.pro.Utility.Server;
import com.wakafcorner.pro.Utility.Session;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.UnsupportedEncodingException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;

public class AkunActivity extends Fragment {

    //SESSION MANAGER
    Session session;

    //BIOMETRIK
    Biometrik biometrik;

    //REQUEST
    RequestQueue requestQueue;

    //STRING SESSION
    String str_mst_user_kode;
    String str_mst_user_nama_lengkap;
    String str_mst_user_nomor_hp;
    String str_mst_user_email;
    String str_mst_user_tipe;
    String str_mst_user_referal_kode;
    String str_mst_user_referal_bonus;
    String str_mst_user_token;
    String str_mst_user_zona_waktu;
    String str_mst_user_status;

    //VARIABLE TOOLBAR
    LinearLayout linear_background;
    LinearLayout linear_toolbar;

    //VARIABLE USER
    TextView txt_mst_user_nama_lengkap;
    TextView txt_mst_user_email;

    ImageView img_verified_badge;
    ImageView img_warning_badge;

    //VARIABLE SALDO & POIN
    TextView txt_mst_saldo_jumlah;
    TextView txt_mst_poin_jumlah;

    //VARIABLE BONUS
    LinearLayout linear_tipe;
    TextView txt_mst_user_tipe;
    TextView txt_mst_user_referal_kode;

    //BAGIKAN
    LinearLayout linear_bagikan;

    //LINEAR
    LinearLayout linear_kerjasama;
    LinearLayout linear_edit_profile;
    LinearLayout linear_ganti_password;
    LinearLayout linear_ganti_pin;
    LinearLayout linear_edit_struk;
    LinearLayout linear_customer_service;
    LinearLayout linear_kebijakan_privasi;
    LinearLayout linear_ketentuan_layanan;
    LinearLayout linear_review;
    LinearLayout linear_keluar;

    SwipeRefreshLayout swipe_detail;

    private Switch switchBiometric;
    private SharedPreferences sharedPreferences;
    private static final String PREF_NAME = "BIOMETRIK";
    private static final String IS_BIOMETRIK = "IS_BIOMETRIK";

    public AkunActivity() {
        // require a empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.activity_akun, container, false);

        try {
            sharedPreferences = requireContext().getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);

            switchBiometric = view.findViewById(R.id.switch_aksi_biometrik);

            boolean isBiometricEnabled = sharedPreferences.getBoolean(IS_BIOMETRIK, false);
            switchBiometric.setChecked(isBiometricEnabled);

            switchBiometric.setOnCheckedChangeListener((buttonView, isChecked) -> {
                if (isChecked) {
                    aksi_aktifkan_biometrik();
                } else {
                    aksi_matikan_biometrik();
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }

        try {
            //NEW TOOLBAR
            WindowCompat.setDecorFitsSystemWindows(requireActivity().getWindow(), false);

            EdgeToEdge.enable(requireActivity());

            ViewCompat.setOnApplyWindowInsetsListener(view.findViewById(R.id.linear_background), (v, insets) -> {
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
                    new WindowInsetsControllerCompat(requireActivity().getWindow(), requireActivity().getWindow().getDecorView());
            insetsController.setAppearanceLightStatusBars(false);

            //NEW NAVBAR
            ViewCompat.setOnApplyWindowInsetsListener(view.findViewById(R.id.activity_root), (v, insets) -> {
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
            session = new Session(getActivity());
            biometrik = new Biometrik(getContext());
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
            str_mst_user_tipe = decrypt(user.get(session.MST_USER_TIPE), Key.key);
            str_mst_user_referal_kode = decrypt(user.get(session.MST_USER_REFERAL_KODE), Key.key);
            str_mst_user_referal_bonus = decrypt(user.get(session.MST_USER_REFERAL_BONUS), Key.key);
            str_mst_user_token = decrypt(user.get(session.MST_USER_TOKEN), Key.key);
            str_mst_user_zona_waktu = decrypt(user.get(session.MST_USER_ZONA_WAKTU), Key.key);
            str_mst_user_status = decrypt(user.get(session.MST_USER_STATUS), Key.key);
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }

        try {
            //VARIABLE TOOLBAR
            linear_background = view.findViewById(R.id.linear_background);
            linear_toolbar = view.findViewById(R.id.linear_toolbar);

            //VARIABLE USER
            txt_mst_user_nama_lengkap = view.findViewById(R.id.txt_mst_user_nama_lengkap);
            txt_mst_user_email = view.findViewById(R.id.txt_mst_user_email);

            img_verified_badge = view.findViewById(R.id.img_verified_badge);
            img_warning_badge = view.findViewById(R.id.img_warning_badge);

            swipe_detail = view.findViewById(R.id.swipe_detail);

            //VARIABLE SALDO & POIN
            txt_mst_saldo_jumlah = view.findViewById(R.id.txt_mst_saldo_jumlah);
            txt_mst_poin_jumlah = view.findViewById(R.id.txt_mst_poin_jumlah);

            //VARIABLE BONUS
            linear_tipe = view.findViewById(R.id.linear_tipe);
            txt_mst_user_tipe = view.findViewById(R.id.txt_mst_user_tipe);
            txt_mst_user_referal_kode = view.findViewById(R.id.txt_mst_user_referal_kode);

            //BAGIKAN
            linear_bagikan = view.findViewById(R.id.linear_bagikan);

            //LINEAR
            linear_kerjasama = view.findViewById(R.id.linear_kerjasama);
            linear_edit_profile = view.findViewById(R.id.linear_edit_profile);
            linear_edit_struk = view.findViewById(R.id.linear_edit_struk);
            linear_ganti_password = view.findViewById(R.id.linear_ganti_password);
            linear_ganti_pin = view.findViewById(R.id.linear_ganti_pin);
            linear_customer_service = view.findViewById(R.id.linear_customer_service);
            linear_kebijakan_privasi = view.findViewById(R.id.linear_kebijakan_privasi);
            linear_ketentuan_layanan = view.findViewById(R.id.linear_ketentuan_layanan);
            linear_review = view.findViewById(R.id.linear_review);
            linear_keluar = view.findViewById(R.id.linear_keluar);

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
                        int height = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 190, getResources().getDisplayMetrics());
                        FrameLayout.LayoutParams backgroundparams = new FrameLayout.LayoutParams(
                                LinearLayout.LayoutParams.MATCH_PARENT,
                                result + height
                        );
                        linear_background.setLayoutParams(backgroundparams);
                    }
                }


                //SET VARIAVBLE
                try {
                    //USER
                    txt_mst_user_nama_lengkap.setText(str_mst_user_nama_lengkap);
                    txt_mst_user_email.setText(str_mst_user_email);

                    //BONUS
                    txt_mst_user_tipe.setText(str_mst_user_tipe);
                    txt_mst_user_referal_kode.setText(str_mst_user_referal_kode);
                } catch (Exception e) {
                    e.printStackTrace();
                    FirebaseCrashlytics.getInstance().recordException(e);
                }

                //BAGIKAN
                linear_bagikan.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        try {
                            try {
                                String date = new SimpleDateFormat("dd-MM-yyyy-HH:mm:ss", Locale.getDefault()).format(new Date());
                                Drawable drawable = getResources().getDrawable(R.drawable.icon_bagikan);
                                Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                                Uri imageUri = Uri.parse(MediaStore.Images.Media.insertImage(getActivity().getContentResolver(), bitmap, "wakafcorner_" + date, null));
                                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                                shareIntent.setType("image/*");
                                shareIntent.setPackage("com.whatsapp");
                                shareIntent.putExtra(Intent.EXTRA_STREAM, imageUri);
                                shareIntent.putExtra(Intent.EXTRA_TEXT, "" +
                                        "Assalamualaikum! Sudahkah transaksi kita hari ini bernilai jariyah? ✨" +
                                        "\n" +
                                        "\n" +
                                        "Yuk, kenalan dengan aplikasi *wakafcorner* ❓" +
                                        "\n" +
                                        "Solusi cerdas transaksi digital sambil menabung pahala wakaf untuk umat." +
                                        "\n" +
                                        "\n" +
                                        "Gunakan kode referral 🔴 *" + str_mst_user_referal_kode + "* 🔴 saat mendaftar dan dapatkan keberkahan serta bonus berlipat!" +
                                        "\n" +
                                        "\n" +
                                        "Kenapa harus transaksi di *wakafcorner*? ❓\n" +
                                        "✅ *Sedekah Otomatis:* Rp100 tiap transaksi dialokasikan untuk Wakaf bekerja sama dengan BWI Belitung.\n" +
                                        "✅ *Ekonomi Syariah:* Dukung UMKM Lokal melalui fitur Wakaf Corner Food & Mart.\n" +
                                        "✅ *Harga Termurah:* Pulsa, Paket Data, dan PPOB dengan harga agen untuk pemakaian pribadi atau bisnis.\n" +
                                        "✅ *Produk Terlengkap:* Tersedia lebih dari 2.000 produk digital dalam satu genggaman.\n" +
                                        "✅ *MIKA (Mitra Kebaikan):* Bangun jaringan kebaikanmu, ajak teman & maksimalkan bonus pasif setiap saat.\n" +
                                        "✅ *Top Up Mudah:* Tersedia via QRIS, Virtual Account, Indomaret, dan Alfamart.\n" +
                                        "✅ *Tanpa Ribet:* Pendaftaran cepat, aman, dan tanpa verifikasi yang menyulitkan." +
                                        "\n" +
                                        "\n" +
                                        "Download aplikasinya di Google Play Store 👇\n" +
                                        "https://play.google.com/store/apps/details?id=" + BuildConfig.APPLICATION_ID +
                                        "\n" +
                                        "\n" +
                                        "Mari jadikan setiap klikmu sebagai bekal di akhirat. Insya Allah amanah, cepat, dan CS standby 24 jam untuk melayanimu." +
                                        "\n" +
                                        "\n" +
                                        "Punya produk UMKM yang ingin dipasarkan? ❓\n" +
                                        "Daftarkan produkmu sekarang melalui link ini: " + getString(R.string.tambah_produk) +
                                        "\n" +
                                        "\n" +
                                        "Cek info lengkap dan harga terbaru di website kami 👇\n" +
                                        "https://wakafcorner.com" +
                                        "\n" +
                                        "\n" +
                                        "*wakafcorner* \n" +
                                        "Transaksi Mudah, Wakaf Mengalir Pas. 🍃\n" +
                                        "⭐⭐⭐⭐⭐");
                                startActivity(Intent.createChooser(shareIntent, "Share image"));
                            } catch (Exception e) {
                                Drawable drawable = getResources().getDrawable(R.drawable.icon_bagikan);
                                Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                                Uri imageUri = Uri.parse(MediaStore.Images.Media.insertImage(getActivity().getContentResolver(), bitmap, "wakafcorner", null));
                                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                                shareIntent.setType("image/*");
                                shareIntent.putExtra(Intent.EXTRA_STREAM, imageUri);
                                shareIntent.putExtra(Intent.EXTRA_TEXT, "" +
                                        "Hai, sudah pernah mencoba aplikasi *wakafcorner* ❓" +
                                        "\n" +
                                        "\n" +
                                        "Gunakan kode referral \uD83D\uDD34 " + str_mst_user_referal_kode + " \uD83D\uDD34 saat mendaftar dan kamu akan mendapatkan bonus berlipat-lipat." +
                                        "\n" +
                                        "\n" +
                                        "Dengan wakafcorner kamu bisa apa aja ya❓\n" +
                                        "✅Cocok untuk yang ingin bisnis Pulsa dan PPOB\n" +
                                        "*✅Tersedia fitur lapak UMKM, dimana kamu bisa melihat produk-produk UMKM*\n" +
                                        "✅Cocok untuk pemakaian pribadi, karna tidak perlu verifikasi yang ribet\n" +
                                        "✅Beli pulsa, paket internet harga termurah\n" +
                                        "✅Produk terlengkap, tersedia lebih dari 2.000 produk\n" +
                                        "✅Bonus setiap melakukan transaksi\n" +
                                        "✅Redeem hadiah menarik tiap bulannya\n" +
                                        "✅Channel topup saldo yang beragam. Ada QRIS, Virtual Account, Indomaret dan Alfamart" +
                                        "\n" +
                                        "\n" +
                                        "Download di google playsotre\uD83D\uDC47\n" +
                                        "https://play.google.com/store/apps/details?id=" + BuildConfig.APPLICATION_ID +
                                        "\n" +
                                        "\n" +
                                        "✅Support sistem downline, maksimalkan bonus kamu sepuasnya\n" +
                                        "✅Aman dan cepat\n" +
                                        "✅Customer service 24 Jam\n" +
                                        "✅Dan masih banyak lagi\n" +
                                        "\n" +
                                        "\n" +
                                        "✅Kamu punya produk yang ingin ditambahkan ke aplikasi wakafcorner?\nBisa, cukup isi formulir dengan klik " +
                                        "link google berikut ini " + getString(R.string.tambah_produk) +
                                        "\n" +
                                        "\n" +
                                        "Atau kunjungi webiste wakafcorner untuk melihat harga\uD83D\uDC47\n" +
                                        "https://wakafcorner.com" +
                                        "\n" +
                                        "\n" +
                                        "wakafcorner \n" +
                                        "⭐⭐⭐⭐⭐");
                                startActivity(Intent.createChooser(shareIntent, "Share image"));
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

            //ACTION
            linear_kerjasama.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        Intent sendIntent = new Intent(Intent.ACTION_SENDTO, Uri.parse("smsto:" + "" + getString(R.string.whatsapp) + "?body=" + ""));
                        sendIntent.setPackage("com.whatsapp");
                        startActivity(sendIntent);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                        CustomTabsIntent.Builder builder = new CustomTabsIntent.Builder();
                        CustomTabsIntent customTabsIntent = builder.build();
                        customTabsIntent.launchUrl(getActivity(), Uri.parse("https://wa.me/" + getString(R.string.whatsapp)));
                        getActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    }
                }
            });

            linear_edit_profile.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        Intent intent = new Intent(getActivity(), ProfilEditActivity.class);
                        if (Build.VERSION.SDK_INT > 23) {
                            startActivity(intent);
                            getActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        } else {
                            startActivity(intent);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }
            });

            linear_ganti_password.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        Intent intent = new Intent(getActivity(), PasswordEditActivity.class);
                        if (Build.VERSION.SDK_INT > 23) {
                            startActivity(intent);
                            getActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        } else {
                            startActivity(intent);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }
            });

            linear_ganti_pin.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        Intent intent = new Intent(getActivity(), PinTransaksiUpdateActivity.class);
                        if (Build.VERSION.SDK_INT > 23) {
                            startActivity(intent);
                            getActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        } else {
                            startActivity(intent);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }
            });

            linear_edit_struk.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    aksi_edit_struk();
                }
            });


            linear_customer_service.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dialog_cs(getActivity());
                }
            });

            linear_kebijakan_privasi.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        CustomTabsIntent.Builder builder = new CustomTabsIntent.Builder();
                        CustomTabsIntent customTabsIntent = builder.build();
                        customTabsIntent.launchUrl(getActivity(), Uri.parse(getString(R.string.kebijakan_privasi)));
                        getActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }
            });

            linear_ketentuan_layanan.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        CustomTabsIntent.Builder builder = new CustomTabsIntent.Builder();
                        CustomTabsIntent customTabsIntent = builder.build();
                        customTabsIntent.launchUrl(getActivity(), Uri.parse(getString(R.string.ketentuan_layanan)));
                        getActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }
            });

            //ACTION
            linear_review.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        CustomTabsIntent.Builder builder = new CustomTabsIntent.Builder();
                        CustomTabsIntent customTabsIntent = builder.build();
                        customTabsIntent.launchUrl(getActivity(), Uri.parse("https://play.google.com/store/apps/details?id=" + BuildConfig.APPLICATION_ID));
                        getActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=" + BuildConfig.APPLICATION_ID)));
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }
            });

            linear_keluar.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                   aksi_keluar();
                }
            });

            img_warning_badge.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dialog_kyc("010", "Upgrade akun buat transaksi tanpa batas! dan dapatkan proteksi ektra🔒");
                }
            });

            img_verified_badge.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dialog_kyc_terverifikasi();
                }
            });


            swipe_detail.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
                @Override
                public void onRefresh() {
                    try {
                        aksi_cek_verifikasi_kyc();
                        aksi_saldo();
                        aksi_poin();
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }
            });

            //AKSI
            aksi_saldo();
            aksi_poin();
            aksi_cek_verifikasi_kyc();
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }
        return view;
    }

    //AKSI
    private void aksi_saldo() {
        //GENERATE TOKEN BAREAR
        final String str_token_bearer = Bearer.generateToken();

        final String v_mst_user_kode = encrypt(this.str_mst_user_kode, Key.key);
        Cache stringRequest = new Cache(Request.Method.POST, Server.api_akun_activity_saldo, new Response.Listener<NetworkResponse>() {
            @Override
            public void onResponse(NetworkResponse response) {
                JSONObject jsonObjectResponse = null;
                JSONObject jsonObjectData = null;
                try {
                    final String jsonString = new String(response.data, HttpHeaderParser.parseCharset(response.headers));

                    jsonObjectResponse = new JSONObject(jsonString);
                    String status = jsonObjectResponse.getString("status");
                    String pesan = jsonObjectResponse.getString("pesan");
                    String data = jsonObjectResponse.getString("data");

                    if (status.equals("001")) {
                        jsonObjectData = new JSONObject(data);
                        String token = decrypt(jsonObjectData.getString("token"), Key.keytoken);
                        String value = decrypt(jsonObjectData.getString("value"), token);
                        jsonObjectData = new JSONObject(value);

                        JSONArray jsonArray = jsonObjectData.getJSONArray("saldo");
                        for (int i = 0; i < jsonArray.length(); i++) {
                            JSONObject object = jsonArray.getJSONObject(i);
                            String mmst_saldo_user_kode = decrypt(object.getString("mst_saldo_user_kode").trim(), Key.key);
                            String mmst_saldo_jumlah = decrypt(object.getString("mst_saldo_jumlah").trim(), Key.key);

                            txt_mst_saldo_jumlah.setVisibility(View.VISIBLE);
                            txt_mst_saldo_jumlah.setText(mmst_saldo_jumlah);
                        }
                    }

                    if (status.equals("002")) {
                        txt_mst_saldo_jumlah.setVisibility(View.VISIBLE);
                        txt_mst_saldo_jumlah.setText("Gagal memuat");
                    }


                } catch (UnsupportedEncodingException | JSONException e) {
                    e.printStackTrace();
                    FirebaseCrashlytics.getInstance().recordException(e);
                    txt_mst_saldo_jumlah.setVisibility(View.VISIBLE);
                    txt_mst_saldo_jumlah.setText("Gagal memuat");
                }
            }

        },

                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        error.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(error);
                        txt_mst_saldo_jumlah.setVisibility(View.VISIBLE);
                        txt_mst_saldo_jumlah.setText("Gagal memuat");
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
                return params;
            }
        };

        stringRequest.setRetryPolicy(new DefaultRetryPolicy(0, DefaultRetryPolicy.DEFAULT_MAX_RETRIES, DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));

        if (requestQueue == null) {
            requestQueue = Volley.newRequestQueue(getActivity());
        }
        requestQueue.add(stringRequest);
    }

    private void aksi_keluar() {
        //GENERATE TOKEN BAREAR
        final String str_token_bearer = Bearer.generateToken();

        AlertDialog alertLoading = new AlertDialog.Builder(requireActivity()).create();
        LayoutInflater inflater = (requireActivity()).getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.alert_loading, null);
        alertLoading.setView(dialogView);
        ColorDrawable back = new ColorDrawable(Color.TRANSPARENT);
        InsetDrawable inset = new InsetDrawable(back, 0);
        alertLoading.getWindow().setBackgroundDrawable(inset);
        alertLoading.setCancelable(false);

        final String mtxt_mst_user_kode = encrypt(str_mst_user_kode, Key.key);

        alertLoading.show();

        StringRequest stringRequest = new StringRequest(Request.Method.POST, Server.api_logout_activity,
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
                                    biometrik.keluar_biometrik();
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    FirebaseCrashlytics.getInstance().recordException(e);
                                }

                                alertLoading.dismiss();
                            }

                            //GAGAL LOGOUT
                            if (status.equals("002")) {
                                alertLoading.dismiss();
                                dialog_error(status, pesan);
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
                params.put("mst_user_kode", mtxt_mst_user_kode);
                return params;
            }
        };

        stringRequest.setRetryPolicy(new DefaultRetryPolicy(0, DefaultRetryPolicy.DEFAULT_MAX_RETRIES, DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));

        if (requestQueue == null) {
            requestQueue = Volley.newRequestQueue(requireActivity());
        }
        requestQueue.add(stringRequest);
    }

    private void aksi_poin() {
        //GENERATE TOKEN BAREAR
        final String str_token_bearer = Bearer.generateToken();

        final String v_mst_user_kode = encrypt(this.str_mst_user_kode, Key.key);
        Cache stringRequest = new Cache(Request.Method.POST, Server.api_akun_activity_poin, new Response.Listener<NetworkResponse>() {
            @Override
            public void onResponse(NetworkResponse response) {
                JSONObject jsonObjectResponse = null;
                JSONObject jsonObjectData = null;
                try {
                    final String jsonString = new String(response.data, HttpHeaderParser.parseCharset(response.headers));

                    jsonObjectResponse = new JSONObject(jsonString);
                    String status = jsonObjectResponse.getString("status");
                    String pesan = jsonObjectResponse.getString("pesan");
                    String data = jsonObjectResponse.getString("data");

                    if (status.equals("001")) {
                        jsonObjectData = new JSONObject(data);
                        String token = decrypt(jsonObjectData.getString("token"), Key.keytoken);
                        String value = decrypt(jsonObjectData.getString("value"), token);
                        jsonObjectData = new JSONObject(value);

                        JSONArray jsonArray = jsonObjectData.getJSONArray("poin");
                        for (int i = 0; i < jsonArray.length(); i++) {
                            JSONObject object = jsonArray.getJSONObject(i);
                            String mmst_poin_user_kode = decrypt(object.getString("mst_poin_user_kode").trim(), Key.key);
                            String mmst_poin_jumlah = decrypt(object.getString("mst_poin_jumlah").trim(), Key.key);

                            txt_mst_poin_jumlah.setVisibility(View.VISIBLE);
                            txt_mst_poin_jumlah.setText(mmst_poin_jumlah);
                        }
                    }

                } catch (UnsupportedEncodingException | JSONException e) {
                    e.printStackTrace();
                    FirebaseCrashlytics.getInstance().recordException(e);
                    txt_mst_poin_jumlah.setText("Gagal memuat");
                }
            }

        },

                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        error.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(error);
                        txt_mst_poin_jumlah.setText("Gagal memuat");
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
                return params;
            }
        };

        stringRequest.setRetryPolicy(new DefaultRetryPolicy(0, DefaultRetryPolicy.DEFAULT_MAX_RETRIES, DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));

        if (requestQueue == null) {
            requestQueue = Volley.newRequestQueue(getActivity());
        }
        requestQueue.add(stringRequest);
    }

    private void aksi_cek_verifikasi_kyc() {

        AlertDialog alertLoading = new AlertDialog.Builder(requireActivity()).create();
        LayoutInflater inflater = (requireActivity()).getLayoutInflater();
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
                                img_verified_badge.setVisibility(View.VISIBLE);
                                img_warning_badge.setVisibility(View.GONE);
                            }

                            //KYC SEDANG SIPROSES
                            if (status.equals("005")) {
                                alertLoading.dismiss();
                                img_verified_badge.setVisibility(View.GONE);
                                img_warning_badge.setVisibility(View.VISIBLE);
                            }

                            //KYC GAGAL
                            if (status.equals("006")) {
                                alertLoading.dismiss();
                                img_verified_badge.setVisibility(View.GONE);
                                img_warning_badge.setVisibility(View.VISIBLE);
                            }

                            //AKUN BELUM DIUPGRADE
                            if (status.equals("007")) {
                                alertLoading.dismiss();
                                img_verified_badge.setVisibility(View.GONE);
                                img_warning_badge.setVisibility(View.VISIBLE);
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
            requestQueue = Volley.newRequestQueue(getActivity());
        }
        requestQueue.add(stringRequest);
    }

    private void aksi_edit_struk() {
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_edit_struk_temp, null);

        final PopupWindow popupWindow = new PopupWindow(dialogView,
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT,
                true);

        EditText header = dialogView.findViewById(R.id.header);
        EditText footer = dialogView.findViewById(R.id.footer);
        CardView buttonBatal = dialogView.findViewById(R.id.btn_edit_struk_batal);
        CardView buttonSimpan = dialogView.findViewById(R.id.btn_edit_struk_simpan);

        // Load header dan footer yang tersimpan
        String[] headerFooter = PrintStruk.loadHeaderFooter(requireContext());
        header.setText(headerFooter[0]);
        footer.setText(headerFooter[1]);

        buttonSimpan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String headerText = header.getText().toString();
                String footerText = footer.getText().toString();

                if (!headerText.isEmpty() && !footerText.isEmpty()) {
                    PrintStruk.saveHeaderFooter(requireContext(), headerText, footerText);

                    popupWindow.dismiss();
                    Toast.makeText(requireContext(), "Struk berhasil disimpan", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(requireContext(), "Ada yang masih kosong :(", Toast.LENGTH_SHORT).show();
                }
            }
        });

        buttonBatal.setOnClickListener(new View.OnClickListener() {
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

    private void aksi_aktifkan_biometrik() {
        BiometricManager biometricManager = BiometricManager.from(requireContext());

        switch (biometricManager.canAuthenticate(BiometricManager.Authenticators.BIOMETRIC_STRONG)) {
            case BiometricManager.BIOMETRIC_SUCCESS:
                // AKSI VERIFIKASI
                aksi_autentikasi_user();
                break;
            case BiometricManager.BIOMETRIC_ERROR_NO_HARDWARE:
                Toast.makeText(requireContext(), "Sensor biometrik tidak ditemukan :(", Toast.LENGTH_SHORT).show();
                aksi_reset_switch();
                break;
            case BiometricManager.BIOMETRIC_ERROR_NONE_ENROLLED:
                Toast.makeText(requireContext(), "Belum ada biometrik terdaftar :(", Toast.LENGTH_SHORT).show();
                aksi_reset_switch();
                break;
            default:
                Toast.makeText(requireContext(), "Biometrik tidak didukung :(", Toast.LENGTH_SHORT).show();
                aksi_reset_switch();
                break;
        }
    }

    private void aksi_autentikasi_user() {
        Executor executor = ContextCompat.getMainExecutor(requireContext());

        BiometricPrompt biometricPrompt = new BiometricPrompt(this, executor, new BiometricPrompt.AuthenticationCallback() {
            @Override
            public void onAuthenticationError(int errorCode, @NonNull CharSequence errString) {
                super.onAuthenticationError(errorCode, errString);
                //Toast.makeText(requireContext(), "Autentikasi error " + errString, Toast.LENGTH_SHORT).show();
                aksi_reset_switch();
            }

            @Override
            public void onAuthenticationSucceeded(@NonNull BiometricPrompt.AuthenticationResult result) {
                super.onAuthenticationSucceeded(result);
                //Toast.makeText(requireContext(), "Autentikasi sukses", Toast.LENGTH_SHORT).show();
                try {
                    PinTransaksiCek.cek_pin_transaksi(requireContext(), str_mst_user_kode, str_mst_user_token, new PinTransaksiCek.Callback() {
                        @Override
                        public void onResult(boolean isActive) {
                            if (isActive) {
                                PinTransaksiMasukkan.aksi_dialog_pin_transaksi(requireContext(), requireActivity().findViewById(android.R.id.content), str_mst_user_kode, str_mst_user_token, new PinTransaksiMasukkan.PinDialogCallback() {
                                    @Override
                                    public void onResult(boolean isCorrect) {
                                        if (isCorrect) {
                                            aksi_simpan_biometrik(true);
                                        }
                                    }

                                    @Override
                                    public void onError(String errorMessage) {
                                        aksi_reset_switch();
                                    }

                                    @Override
                                    public void onDialogDismissed() {
                                        aksi_reset_switch();
                                    }
                                });
                            } else {
                                aksi_reset_switch();
                            }
                        }

                        @Override
                        public void onError(String errorMessage) {
                            aksi_reset_switch();
                        }
                    });
                } catch (Exception e) {
                    e.printStackTrace();
                    FirebaseCrashlytics.getInstance().recordException(e);
                }
            }

            @Override
            public void onAuthenticationFailed() {
                super.onAuthenticationFailed();
                //Toast.makeText(requireContext(), "Autentikasi gagal", Toast.LENGTH_SHORT).show();
            }
        });

        BiometricPrompt.PromptInfo promptInfo = new BiometricPrompt.PromptInfo.Builder()
                .setTitle("Verifikasi Biometrik " + getString(R.string.app_name))
                .setSubtitle("")
                .setNegativeButtonText("Batal")
                .build();

        biometricPrompt.authenticate(promptInfo);
    }

    private void aksi_matikan_biometrik() {
        try {
            PinTransaksiCek.cek_pin_transaksi(requireContext(), str_mst_user_kode, str_mst_user_token, new PinTransaksiCek.Callback() {
                @Override
                public void onResult(boolean isActive) {
                    if (isActive) {
                        PinTransaksiMasukkan.aksi_dialog_pin_transaksi(requireContext(), requireActivity().findViewById(android.R.id.content), str_mst_user_kode, str_mst_user_token, new PinTransaksiMasukkan.PinDialogCallback() {
                            @Override
                            public void onResult(boolean isCorrect) {
                                if (isCorrect) {
                                    aksi_simpan_biometrik(false);
                                }
                            }

                            @Override
                            public void onError(String errorMessage) {
                                aksi_reset_switch();
                            }

                            @Override
                            public void onDialogDismissed() {
                                aksi_reset_switch();
                            }
                        });
                    } else {
                        aksi_reset_switch();
                    }
                }

                @Override
                public void onError(String errorMessage) {
                    aksi_reset_switch();
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }
    }

    private void aksi_simpan_biometrik(boolean isEnabled) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean(IS_BIOMETRIK, isEnabled);
        editor.apply();
    }

    //RESET SWITCH SAAT TERJADI KESALAHN
    private void aksi_reset_switch() {
        boolean isBiometricEnabled = sharedPreferences.getBoolean(IS_BIOMETRIK, false);
        switchBiometric.setOnCheckedChangeListener(null);
        switchBiometric.setChecked(isBiometricEnabled);
        switchBiometric.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                aksi_aktifkan_biometrik();
            } else {
                aksi_matikan_biometrik();
            }
        });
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

    public void dialog_login_ulang(String status, String pesan) {
        try {
            if (bottomSheetDialog != null) {
                bottomSheetDialog.dismiss();
            }

            bottomSheetView = getLayoutInflater().inflate(R.layout.info_tombol_dua, null);
            bottomSheetDialog = new BottomSheetDialog(getActivity());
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

    public void dialog_error(String status, String pesan) {
        try {
            if (bottomSheetDialog != null) {
                bottomSheetDialog.dismiss();
            }

            bottomSheetView = getLayoutInflater().inflate(R.layout.info_tombol_satu, null);
            bottomSheetDialog = new BottomSheetDialog(getActivity());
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

    public void dialog_koneksiterputus() {
        try {
            bottomSheetView = getLayoutInflater().inflate(R.layout.info_tombol_satu, null);
            bottomSheetDialog = new BottomSheetDialog(getActivity());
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

    public void dialog_kyc(String status, String pesan) {
        try {
            if (bottomSheetDialog != null) {
                bottomSheetDialog.dismiss();
            }

            bottomSheetView = getLayoutInflater().inflate(R.layout.info_tombol_satu, null);
            bottomSheetDialog = new BottomSheetDialog(getActivity());
            bottomSheetDialog.setContentView(bottomSheetView);
            bottomSheetBehavior = BottomSheetBehavior.from((View) bottomSheetView.getParent());
            bottomSheetBehavior.setBottomSheetCallback(bottomSheetCallback);

            TextView txt_infojudul = bottomSheetView.findViewById(R.id.txt_infojudul);
            TextView txt_infojuduldetail = bottomSheetView.findViewById(R.id.txt_infojuduldetail);

            //KANAN
            CardView btn_infokanan = bottomSheetView.findViewById(R.id.btn_infokanan);
            TextView txt_infokanan = bottomSheetView.findViewById(R.id.txt_infokanan);
            txt_infokanan.setText("Upgrade");

            txt_infojudul.setText("Bisa transaksi apapun makin aman");
            txt_infojuduldetail.setText(status + " " + pesan);


            btn_infokanan.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    bottomSheetDialog.dismiss();
                    try {
                        Intent intent = new Intent(getActivity(), KycActivity.class);
                        if (Build.VERSION.SDK_INT > 23) {
                            startActivity(intent);
                            getActivity().overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        } else {
                            startActivity(intent);
                        }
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

    public void dialog_kyc_terverifikasi() {
        try {
            if (bottomSheetDialog != null) {
                bottomSheetDialog.dismiss();
            }

            bottomSheetView = getLayoutInflater().inflate(R.layout.info_tombol_satu, null);
            bottomSheetDialog = new BottomSheetDialog(getActivity());
            bottomSheetDialog.setContentView(bottomSheetView);
            bottomSheetBehavior = BottomSheetBehavior.from((View) bottomSheetView.getParent());
            bottomSheetBehavior.setBottomSheetCallback(bottomSheetCallback);

            TextView txt_infojudul = bottomSheetView.findViewById(R.id.txt_infojudul);
            TextView txt_infojuduldetail = bottomSheetView.findViewById(R.id.txt_infojuduldetail);

            //KANAN
            CardView btn_infokanan = bottomSheetView.findViewById(R.id.btn_infokanan);
            TextView txt_infokanan = bottomSheetView.findViewById(R.id.txt_infokanan);
            txt_infokanan.setText("Sip 👌");

            txt_infojudul.setText("Yeey akun kamu sudah terverifikasi✨");
            txt_infojuduldetail.setText("Saatnya nikmati fitur tanpa batas dan proteksi ekstra🔒🚀");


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
}
