package com.wakafcorner.pro.MenuActivity.ProdukActivity.ProdukDetailActivity;

import static com.wakafcorner.pro.Utility.Hash.decrypt;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.Html;
import android.text.method.LinkMovementMethod;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.app.ActivityCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.Target;
import com.wakafcorner.pro.BuildConfig;
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.Utility.Key;
import com.wakafcorner.pro.Utility.Server;
import com.wakafcorner.pro.Utility.Session;
import com.wakafcorner.pro.Utility.URLImageParser;

import java.io.ByteArrayOutputStream;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;


public class ProdukDetailActivity extends BottomSheetDialogFragment {


    //SESSION MANAGER
    Session session;

    //STRING
    String str_mst_user_kode;
    String str_mst_user_token;

    //STRING
    String str_mst_produk_kode;
    String str_mst_produk_kategori_kode;
    String str_mst_produk_nama;
    String str_mst_produk_satuan;
    String str_mst_produk_harga;
    String str_mst_produk_diskon;
    String str_mst_produk_deskripsi;
    String str_mst_produk_foto;
    String str_mst_produk_nama_penjual;
    String str_mst_produk_nohp_penjual;
    String str_mst_produk_rekomendasi;
    String str_mst_produk_status;

    //VARIABLE
    CardView card_mst_produk_foto;
    ImageView img_mst_produk_foto;
    CardView btn_bagikan;
    TextView txt_mst_produk_nama;
    TextView txt_mst_produk_satuan;
    TextView txt_mst_produk_harga;
    TextView txt_mst_produk_diskon;
    TextView txt_mst_produk_nama_penjual;
    TextView txt_mst_produk_nohp_penjual;
    TextView txt_mst_produk_deskripsi;
    CardView btn_chat;

    //BITMAP
    Bitmap bitmap_img_mst_produk_foto;


    public ProdukDetailActivity() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @SuppressLint("MissingPermission")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.activity_produk_detail, container, false);

        try {
            //NEW TOOLBAR
            WindowCompat.setDecorFitsSystemWindows(requireActivity().getWindow(), false);

            EdgeToEdge.enable(requireActivity());

            ViewCompat.setOnApplyWindowInsetsListener(view.findViewById(R.id.bottom_sheet), (v, insets) -> {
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

            //NAVBAR NEW
            ViewCompat.setOnApplyWindowInsetsListener(view.findViewById(R.id.bottom_sheet), (v, insets) -> {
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
            //CEK LOGIN
            session = new Session(getActivity());
            session.checkLogin();

            //AMBIL SESSION
            HashMap<String, String> user = session.getUserDetail();
            str_mst_user_kode = decrypt(user.get(session.MST_USER_KODE), Key.key);
            str_mst_user_token = decrypt(user.get(session.MST_USER_TOKEN), Key.key);
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }

        card_mst_produk_foto = view.findViewById(R.id.card_mst_produk_foto);
        img_mst_produk_foto = view.findViewById(R.id.img_mst_produk_foto);
        btn_bagikan = view.findViewById(R.id.btn_bagikan);
        txt_mst_produk_nama = view.findViewById(R.id.txt_mst_produk_nama);
        txt_mst_produk_satuan = view.findViewById(R.id.txt_mst_produk_satuan);
        txt_mst_produk_harga = view.findViewById(R.id.txt_mst_produk_harga);
        txt_mst_produk_diskon = view.findViewById(R.id.txt_mst_produk_diskon);
        txt_mst_produk_nama_penjual = view.findViewById(R.id.txt_mst_produk_nama_penjual);
        txt_mst_produk_nohp_penjual = view.findViewById(R.id.txt_mst_produk_nohp_penjual);
        txt_mst_produk_deskripsi = view.findViewById(R.id.txt_mst_produk_deskripsi);
        btn_chat = view.findViewById(R.id.btn_chat);

        //SIZE FOTO
        DisplayMetrics displaymetrics = new DisplayMetrics();
        getActivity().getWindowManager().getDefaultDisplay().getMetrics(displaymetrics);
        int screenHeight = displaymetrics.heightPixels;
        int screenWidth = displaymetrics.widthPixels;
        int imgHeight = (int) (screenHeight * 0.55);
        int imgWidth = (int) (screenWidth * 0.98);
        card_mst_produk_foto.getLayoutParams().height = imgHeight;
        //card_mst_produk_foto.getLayoutParams().width = imgWidth;


        //GET STRING
        try {
            str_mst_produk_kode = getArguments().getString("mst_produk_kode");
            str_mst_produk_kategori_kode = getArguments().getString("mst_produk_kategori_kode");
            str_mst_produk_nama = getArguments().getString("mst_produk_nama");
            str_mst_produk_satuan = getArguments().getString("mst_produk_satuan");
            str_mst_produk_harga = getArguments().getString("mst_produk_harga");
            str_mst_produk_diskon = getArguments().getString("mst_produk_diskon");
            str_mst_produk_deskripsi = getArguments().getString("mst_produk_deskripsi");
            str_mst_produk_foto = getArguments().getString("mst_produk_foto");
            str_mst_produk_nama_penjual = getArguments().getString("mst_produk_nama_penjual");
            str_mst_produk_nohp_penjual = getArguments().getString("mst_produk_nohp_penjual");
            str_mst_produk_rekomendasi = getArguments().getString("mst_produk_rekomendasi");
            str_mst_produk_status = getArguments().getString("mst_produk_status");
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }

        //SET VALUE
        //FOTO
        try {
            Picasso.get().load(Server.api_gambar_produk + str_mst_produk_foto)
                    .fit()
                    .placeholder(R.drawable.rect_abu)
                    .into(img_mst_produk_foto);
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }

        //BITMAP FOTO
        try {
            Picasso.get().load(Server.api_gambar_produk + str_mst_produk_foto)
                    .into(new Target() {
                        @Override
                        public void onBitmapLoaded(Bitmap bitmap, Picasso.LoadedFrom from) {
                            bitmap_img_mst_produk_foto = bitmap;
                        }

                        @Override
                        public void onBitmapFailed(Exception e, Drawable errorDrawable) {
                            //do nothing
                        }

                        @Override
                        public void onPrepareLoad(Drawable placeHolderDrawable) {
                            //do nothing
                        }
                    });
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }

        txt_mst_produk_nama.setText(str_mst_produk_nama);
        txt_mst_produk_satuan.setText(str_mst_produk_satuan);

        //DISKON
        Locale localeID = new Locale("in", "ID");
        DecimalFormat decimalFormat = (DecimalFormat) NumberFormat.getCurrencyInstance(localeID);
        decimalFormat.setMaximumFractionDigits(0);
        DecimalFormatSymbols symbols = decimalFormat.getDecimalFormatSymbols();
        symbols.setCurrencySymbol("");
        decimalFormat.setDecimalFormatSymbols(symbols);

        Double dbl_mst_produk_harga = Double.parseDouble(str_mst_produk_harga.replace(".", ""));
        Double dbl_mst_produk_diskon = Double.parseDouble(str_mst_produk_diskon.replace(".", ""));
        Double dbl_mst_produk_total = dbl_mst_produk_harga - dbl_mst_produk_diskon;
        String var_mst_produk_diskon = decimalFormat.format(dbl_mst_produk_total);

        if (dbl_mst_produk_diskon > 0) {
            txt_mst_produk_harga.setText(str_mst_produk_harga);
            txt_mst_produk_harga.setPaintFlags(txt_mst_produk_harga.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
            txt_mst_produk_diskon.setVisibility(View.VISIBLE);
            txt_mst_produk_diskon.setText(var_mst_produk_diskon);
        } else {
            txt_mst_produk_harga.setText(str_mst_produk_harga);
            txt_mst_produk_diskon.setVisibility(View.GONE);
        }

        txt_mst_produk_nama_penjual.setText(str_mst_produk_nama_penjual);
        txt_mst_produk_nohp_penjual.setText(str_mst_produk_nohp_penjual);

        //DESKRIPSI
        if (str_mst_produk_deskripsi.length() > 0) {
            txt_mst_produk_deskripsi.setMovementMethod(LinkMovementMethod.getInstance());
            txt_mst_produk_deskripsi.setText(str_mst_produk_deskripsi);
            try {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                    txt_mst_produk_deskripsi.setText(
                            Html.fromHtml(
                                    str_mst_produk_deskripsi,
                                    Html.FROM_HTML_MODE_LEGACY,
                                    new URLImageParser(
                                            txt_mst_produk_deskripsi,
                                            getActivity()
                                    ), null));
                } else {
                    txt_mst_produk_deskripsi.setText(
                            Html.fromHtml(
                                    str_mst_produk_deskripsi,
                                    new URLImageParser(
                                            txt_mst_produk_deskripsi,
                                            getActivity()
                                    ), null));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            txt_mst_produk_deskripsi.setText("Tidak ada deskripsi dari produk ini");
        }

        btn_bagikan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    if (checkPermissionsFile()) {
                        try {
                            aksi_bagikan("Temukan produk terbaik pilihanmu di aplikasi *" + getString(R.string.app_name) + "* ✨\n\n" +
                                            "📦 *" + str_mst_produk_nama + "*" +
                                            "\n💰 *Harga : Rp " + str_mst_produk_harga + "*" +
                                            "\n⚖️ *Satuan : " + str_mst_produk_satuan + "* \n\n" +
                                            "👤 Penjual :\n" +
                                            "*" + str_mst_produk_nama_penjual + "*" + "\n" +
                                            "📱 Hubungi penjual: https://wa.me/62" + str_mst_produk_nohp_penjual + "\n\n" +
                                            "--- Transaksi Sambil Berwakaf ---\n" +
                                            "📥 Download Aplikasi di Play Store:\n" +
                                            "https://play.google.com/store/apps/details?id=" + BuildConfig.APPLICATION_ID + "\n\n" +
                                            "🌐 Kunjungi Website kami:\n" +
                                            "https://wakafcorner.com\n\n" +
                                            "*" + getString(R.string.app_name) + "*\n" +
                                            "Transaksi Mudah, Wakaf Mengalir Pas. 🍃"
                                    , bitmap_img_mst_produk_foto);
                        } catch (Exception e) {
                            e.printStackTrace();
                            FirebaseCrashlytics.getInstance().recordException(e);
                        }
                    } else {
                        dialog_izinfile();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    FirebaseCrashlytics.getInstance().recordException(e);
                }
            }
        });

        btn_chat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    String toNumber = "62" + str_mst_produk_nohp_penjual;
                    Intent intent = new Intent(Intent.ACTION_VIEW);
                    intent.setData(Uri.parse("http://api.whatsapp.com/send?phone=" + toNumber + "&text=" +
                            "Saya ingin beli produk\n" +
                            "Nama : " + str_mst_produk_nama + "\n" +
                            "Satuan : " + str_mst_produk_satuan + "\n" +
                            "Harga : Rp. " + str_mst_produk_harga + "\n\n" +
                            "Apakah masih tersedia?"));
                    getActivity().startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }

            }
        });


        return view;
    }


    //AKSI
    public void aksi_bagikan(String isi, Bitmap foto) {
        try {
            SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyyy_HHmm");
            ByteArrayOutputStream bytes = new ByteArrayOutputStream();
            foto.compress(Bitmap.CompressFormat.JPEG, 100, bytes);
            String path = MediaStore.Images.Media.insertImage(getActivity().getContentResolver(), foto, getString(R.string.app_name) + "-" + dateFormat.format(Calendar.getInstance().getTime()), null);
            Uri imageUri = Uri.parse(path);

            Intent waIntent = new Intent(Intent.ACTION_SEND);
            waIntent.setType("image/*");
            waIntent.setPackage("com.whatsapp");
            waIntent.putExtra(Intent.EXTRA_STREAM, imageUri);
            waIntent.putExtra(Intent.EXTRA_TEXT, isi);
            startActivity(Intent.createChooser(waIntent, "Share with"));
        } catch (Exception e) {
            e.printStackTrace();
            Picasso.get().load(Server.api_gambar_produk + str_mst_produk_foto)
                    .into(new Target() {
                        @Override
                        public void onBitmapLoaded(Bitmap bitmap, Picasso.LoadedFrom from) {
                            bitmap_img_mst_produk_foto = bitmap;
                        }

                        @Override
                        public void onBitmapFailed(Exception e, Drawable errorDrawable) {
                            //do nothing
                        }

                        @Override
                        public void onPrepareLoad(Drawable placeHolderDrawable) {
                            //do nothing
                        }
                    });
        }

    }

    @Override
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            View bottomSheet = dialog.findViewById(R.id.design_bottom_sheet);
            bottomSheet.getLayoutParams().height = ViewGroup.LayoutParams.MATCH_PARENT; //Can write to the height you want
        }
        final View view = getView();
        view.post(new Runnable() {
            @Override
            public void run() {
                View parent = (View) view.getParent();
                CoordinatorLayout.LayoutParams params = (CoordinatorLayout.LayoutParams) (parent).getLayoutParams();
                CoordinatorLayout.Behavior behavior = params.getBehavior();
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) behavior;
                bottomSheetBehavior.setPeekHeight(view.getMeasuredHeight());
                parent.setBackgroundColor(Color.WHITE);
            }
        });
    }

    //BOTTOM DIALOG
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


    //PERMISSION
    private boolean checkPermissionsFile() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            return true;
        } else {
            if (ActivityCompat.checkSelfPermission(getActivity(), Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED) {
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

    //IZIN
    public void dialog_izinfile() {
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
            CardView btn_infokiri = bottomSheetView.findViewById(R.id.btn_infokiri);
            TextView txt_infokiri = bottomSheetView.findViewById(R.id.txt_infokiri);
            CardView btn_infokanan = bottomSheetView.findViewById(R.id.btn_infokanan);
            TextView txt_infokanan = bottomSheetView.findViewById(R.id.txt_infokanan);

            txt_infojudul.setText("Izin Meyimpan Foto Produk");
            txt_infojuduldetail.setText("Agar bisa membagikan produk, izinkan aplikasi menyimpan fotonya diperangkat kamu!");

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

                    if (!hasPermissions(getActivity(), STR_FILE)) {
                        bottomSheetDialog.dismiss();
                        ActivityCompat.requestPermissions(getActivity(), STR_FILE, INT_FILE);
                    }
                }
            });

            bottomSheetDialog.setCancelable(false);
            bottomSheetDialog.show();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}
