package com.wakafcorner.pro.MenuActivity.BonusActivity;

import static com.wakafcorner.pro.Utility.Hash.decrypt;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.fragment.app.Fragment;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.android.volley.AuthFailureError;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.HttpHeaderParser;
import com.android.volley.toolbox.Volley;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.wakafcorner.pro.BuildConfig;
import com.wakafcorner.pro.MenuActivity.BonusActivity.BonusLeaderboard.BonusLeaderboardAdapter;
import com.wakafcorner.pro.MenuActivity.BonusActivity.BonusLeaderboard.BonusLeaderboardModel;
import com.wakafcorner.pro.MenuActivity.BonusActivity.BonusPilihan.BonusPilihanAdapter;
import com.wakafcorner.pro.MenuActivity.BonusActivity.BonusPilihan.BonusPilihanModel;
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.Utility.Bearer;
import com.wakafcorner.pro.Utility.Cache;
import com.wakafcorner.pro.Utility.Key;
import com.wakafcorner.pro.Utility.Server;
import com.wakafcorner.pro.Utility.Session;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.UnsupportedEncodingException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;


public class BonusActivity extends Fragment {

    public BonusActivity() {
        // require a empty public constructor
    }

    //SESSION MANAGER
    Session session;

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

    //VARIABLE POIN
    LinearLayout linear_tipe;
    TextView txt_mst_user_tipe;
    TextView txt_mst_user_referal_bonus;
    TextView txt_mst_user_referal_kode;

    //BAGIKAN
    LinearLayout linear_bagikan;

    //SWIPE
    SwipeRefreshLayout swipe_bonus;

    //BONUS
    LinearLayout linear_bonus;
    LinearLayout linear_loading_bonus;
    LinearLayout linear_kosong_bonus;
    RecyclerView recyclerview_bonus;
    List<BonusPilihanModel> bonusPilihanModels;
    BonusPilihanAdapter bonusPilihanAdapter;

    //LEADERBOARD
    LinearLayout linear_leaderboard;
    LinearLayout linear_loading_leaderboard;
    LinearLayout linear_kosong_leaderboard;
    RecyclerView recyclerview_leaderboard;
    List<BonusLeaderboardModel> bonusLeaderboardModels;
    BonusLeaderboardAdapter bonusLeaderboardAdapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.activity_bonus, container, false);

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

            //VARIABLE POIN
            linear_tipe = view.findViewById(R.id.linear_tipe);
            txt_mst_user_tipe = view.findViewById(R.id.txt_mst_user_tipe);
            txt_mst_user_referal_bonus = view.findViewById(R.id.txt_mst_user_referal_bonus);
            txt_mst_user_referal_kode = view.findViewById(R.id.txt_mst_user_referal_kode);

            //BAGIKAN
            linear_bagikan = view.findViewById(R.id.linear_bagikan);

            //SWIPE
            swipe_bonus = view.findViewById(R.id.swipe_bonus);

            //BONUS
            linear_bonus = view.findViewById(R.id.linear_bonus);
            linear_loading_bonus = view.findViewById(R.id.linear_loading_bonus);
            linear_kosong_bonus = view.findViewById(R.id.linear_kosong_bonus);
            recyclerview_bonus = view.findViewById(R.id.recyclerview_bonus);
            bonusPilihanModels = new ArrayList<>();

            //LEADERBOARD
            linear_leaderboard = view.findViewById(R.id.linear_leaderboard);
            linear_loading_leaderboard = view.findViewById(R.id.linear_loading_leaderboard);
            linear_kosong_leaderboard = view.findViewById(R.id.linear_kosong_leaderboard);
            recyclerview_leaderboard = view.findViewById(R.id.recyclerview_leaderboard);
            bonusLeaderboardModels = new ArrayList<>();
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
                    int height = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 190, getResources().getDisplayMetrics());
                    FrameLayout.LayoutParams backgroundparams = new FrameLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            result + height
                    );
                    linear_background.setLayoutParams(backgroundparams);
                }
            }

            //LOGIKA
            try {
                if (str_mst_user_tipe.equals("Normal") || str_mst_user_tipe.equals("Silver")) {
                    linear_bonus.setVisibility(View.VISIBLE);
                } else {
                    linear_bonus.setVisibility(View.GONE);
                }
            } catch (Exception e) {
                e.printStackTrace();
                FirebaseCrashlytics.getInstance().recordException(e);
            }

            //SET VARIAVBLE
            try {
                txt_mst_user_tipe.setText(str_mst_user_tipe);
                txt_mst_user_referal_bonus.setText(str_mst_user_referal_bonus + " Poin");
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
                        String date = new SimpleDateFormat("dd-MM-yyyy-HH:mm:ss", Locale.getDefault()).format(new Date());
                        try {
                            Drawable drawable = getResources().getDrawable(R.drawable.icon_bagikan);
                            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                            Uri imageUri = Uri.parse(MediaStore.Images.Media.insertImage(getActivity().getContentResolver(), bitmap, "wakafcorner_" + date, null));
                            Intent shareIntent = new Intent(Intent.ACTION_SEND);
                            shareIntent.setType("image/*");
                            shareIntent.setPackage("com.whatsapp");
                            shareIntent.putExtra(Intent.EXTRA_STREAM, imageUri);
                            shareIntent.putExtra(Intent.EXTRA_TEXT, "" +
                                    "Assalamualaikum! ✨ Sudahkah transaksi Anda bernilai jariyah hari ini?" +
                                    "\n" +
                                    "\n" +
                                    "Yuk, gunakan aplikasi *wakafcorner* ❓" +
                                    "\n" +
                                    "Solusi cerdas transaksi digital, belanja, dan kulineran sambil menabung pahala wakaf." +
                                    "\n" +
                                    "\n" +
                                    "Gunakan kode referral 🔴 *" + str_mst_user_referal_kode + "* 🔴 saat mendaftar untuk mendapatkan bonus keberkahan berlipat-lipat." +
                                    "\n" +
                                    "\n" +
                                    "Apa saja keunggulan *wakafcorner*? ❓\n" +
                                    "✅ *Sedekah Otomatis:* Rp100 tiap transaksi dialokasikan untuk Wakaf (Bekerja sama dengan BWI Belitung)\n" +
                                    "✅ *Harga Agen:* Pulsa & Paket Internet termurah, cocok untuk bisnis atau pemakaian pribadi\n" +
                                    "✅ *Produk Terlengkap:* Lebih dari 2.000 produk digital, PPOB, hingga fitur Food & Mart\n" +
                                    "✅ *Lapak UMKM:* Dukung produk lokal Belitung melalui fitur Wakaf Corner Food & Mart\n" +
                                    "✅ *MIKA (Mitra Kebaikan):* Ajak teman dan maksimalkan bonus melalui jaringan kebaikan\n" +
                                    "✅ *Topup Mudah:* Tersedia QRIS, Virtual Account, Indomaret, dan Alfamart\n" +
                                    "✅ *Tanpa Ribet:* Pendaftaran cepat dan aman tanpa verifikasi yang menyulitkan\n" +
                                    "✅ *Hadiah Menarik:* Redeem poin transaksi dengan berbagai hadiah tiap bulannya" +
                                    "\n" +
                                    "\n" +
                                    "Download di Google Play Store 👇\n" +
                                    "https://play.google.com/store/apps/details?id=" + BuildConfig.APPLICATION_ID +
                                    "\n" +
                                    "\n" +
                                    "Punya produk yang ingin dipasarkan di aplikasi kami? ❓\n" +
                                    "Daftarkan produk Anda melalui formulir ini: " + getString(R.string.tambah_produk) +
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
                            Uri imageUri = Uri.parse(MediaStore.Images.Media.insertImage(getActivity().getContentResolver(), bitmap, "wakafcorner_" + date, null));
                            Intent shareIntent = new Intent(Intent.ACTION_SEND);
                            shareIntent.setType("image/*");
                            shareIntent.putExtra(Intent.EXTRA_STREAM, imageUri);
                            shareIntent.putExtra(Intent.EXTRA_TEXT, "" +
                                    "Assalamualaikum! ✨ Sudahkah transaksi Anda bernilai jariyah hari ini?" +
                                    "\n" +
                                    "\n" +
                                    "Yuk, gunakan aplikasi *wakafcorner* ❓" +
                                    "\n" +
                                    "Solusi cerdas transaksi digital, belanja, dan kulineran sambil menabung pahala wakaf." +
                                    "\n" +
                                    "\n" +
                                    "Gunakan kode referral 🔴 *" + str_mst_user_referal_kode + "* 🔴 saat mendaftar untuk mendapatkan bonus keberkahan berlipat-lipat." +
                                    "\n" +
                                    "\n" +
                                    "Apa saja keunggulan *wakafcorner*? ❓\n" +
                                    "✅ *Sedekah Otomatis:* Rp100 tiap transaksi dialokasikan untuk Wakaf (Bekerja sama dengan BWI Belitung)\n" +
                                    "✅ *Harga Agen:* Pulsa & Paket Internet termurah, cocok untuk bisnis atau pemakaian pribadi\n" +
                                    "✅ *Produk Terlengkap:* Lebih dari 2.000 produk digital, PPOB, hingga fitur Food & Mart\n" +
                                    "✅ *Lapak UMKM:* Dukung produk lokal Belitung melalui fitur Wakaf Corner Food & Mart\n" +
                                    "✅ *MIKA (Mitra Kebaikan):* Ajak teman dan maksimalkan bonus melalui jaringan kebaikan\n" +
                                    "✅ *Topup Mudah:* Tersedia QRIS, Virtual Account, Indomaret, dan Alfamart\n" +
                                    "✅ *Tanpa Ribet:* Pendaftaran cepat dan aman tanpa verifikasi yang menyulitkan\n" +
                                    "✅ *Hadiah Menarik:* Redeem poin transaksi dengan berbagai hadiah tiap bulannya" +
                                    "\n" +
                                    "\n" +
                                    "Download di Google Play Store 👇\n" +
                                    "https://play.google.com/store/apps/details?id=" + BuildConfig.APPLICATION_ID +
                                    "\n" +
                                    "\n" +
                                    "Punya produk yang ingin dipasarkan di aplikasi kami? ❓\n" +
                                    "Daftarkan produk Anda melalui formulir ini: " + getString(R.string.tambah_produk) +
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
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }
            });

            //SWIPE
            swipe_bonus.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
                @Override
                public void onRefresh() {
                    try {
                        aksi_pilihan();
                        aksi_leaderboard();
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }
            });

            linear_tipe.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (str_mst_user_tipe.equals("Normal") || str_mst_user_tipe.equals("Silver")) {
                        linear_bonus.setVisibility(View.VISIBLE);
                    } else {
                        if (linear_bonus.getVisibility() == View.VISIBLE) {
                            linear_bonus.setVisibility(View.GONE);
                        } else {
                            linear_bonus.setVisibility(View.VISIBLE);
                        }
                    }

                }
            });

            //AKSI
            aksi_pilihan();
            aksi_leaderboard();
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }


        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        try {
            //BROADCAST REGISTER
            LocalBroadcastManager.getInstance(getActivity()).registerReceiver(mMessageReceiverBonus, new IntentFilter("broadcast_bonus"));
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        try {
            //BROADCAST UNREGISTER
            LocalBroadcastManager.getInstance(getActivity()).unregisterReceiver(mMessageReceiverBonus);
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }
    }

    //BROADCAST
    public BroadcastReceiver mMessageReceiverBonus = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            try {
                str_mst_user_tipe = intent.getStringExtra("mst_user_tipe");
                str_mst_user_referal_bonus = intent.getStringExtra("mst_user_referal_bonus");

                txt_mst_user_tipe.setText(str_mst_user_tipe);
                txt_mst_user_referal_bonus.setText(str_mst_user_referal_bonus + " Poin");

                //LOGIKA
                try {
                    if (str_mst_user_tipe.equals("Normal") || str_mst_user_tipe.equals("Silver")) {
                        linear_bonus.setVisibility(View.VISIBLE);
                    } else {
                        linear_bonus.setVisibility(View.GONE);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    FirebaseCrashlytics.getInstance().recordException(e);
                }
                aksi_pilihan();
                aksi_leaderboard();
            } catch (Exception e) {
                e.printStackTrace();
                FirebaseCrashlytics.getInstance().recordException(e);
            }
        }
    };

    //AKSI
    private void aksi_pilihan() {
        //GENERATE TOKEN BAREAR
        final String str_token_bearer = Bearer.generateToken();

        swipe_bonus.setRefreshing(false);
        linear_loading_bonus.setVisibility(View.VISIBLE);
        linear_kosong_bonus.setVisibility(View.GONE);
        recyclerview_bonus.setVisibility(View.GONE);

        //REQUEST
        Cache stringRequest = new Cache(Request.Method.POST, Server.api_bonus_activity_pilihan, new Response.Listener<NetworkResponse>() {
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

                    //DATA ADA
                    if (status.equals("001")) {
                        jsonObjectData = new JSONObject(data);
                        String token = decrypt(jsonObjectData.getString("token"), Key.keytoken);
                        String value = decrypt(jsonObjectData.getString("value"), token);
                        jsonObjectData = new JSONObject(value);

                        int sizet = bonusPilihanModels.size();
                        if (sizet > 0) {
                            bonusPilihanModels.clear();
                        }

                        JSONArray jsonArray = jsonObjectData.getJSONArray("bonus");
                        for (int i = 0; i < jsonArray.length(); i++) {
                            JSONObject object = jsonArray.getJSONObject(i);

                            String mmst_bonus_kode = decrypt(object.getString("mst_bonus_kode").trim(), Key.key);
                            String mmst_bonus_nama = decrypt(object.getString("mst_bonus_nama").trim(), Key.key);
                            String mmst_bonus_keterangan = decrypt(object.getString("mst_bonus_keterangan").trim(), Key.key);
                            String mmst_bonus_notasi = decrypt(object.getString("mst_bonus_notasi").trim(), Key.key);
                            String mmst_bonus_harga = decrypt(object.getString("mst_bonus_harga").trim(), Key.key);
                            String mmst_bonus_admin = decrypt(object.getString("mst_bonus_admin").trim(), Key.key);
                            String mmst_bonus_total = decrypt(object.getString("mst_bonus_total").trim(), Key.key);
                            String mmst_bonus_poin = decrypt(object.getString("mst_bonus_poin").trim(), Key.key);
                            String mmst_bonus_status = decrypt(object.getString("mst_bonus_status").trim(), Key.key);

                            BonusPilihanModel bonusPilihanModel = new BonusPilihanModel();
                            bonusPilihanModel.setMst_bonus_kode(mmst_bonus_kode);
                            bonusPilihanModel.setMst_bonus_nama(mmst_bonus_nama);
                            bonusPilihanModel.setMst_bonus_keterangan(mmst_bonus_keterangan);
                            bonusPilihanModel.setMst_bonus_notasi(mmst_bonus_notasi);
                            bonusPilihanModel.setMst_bonus_harga(mmst_bonus_harga);
                            bonusPilihanModel.setMst_bonus_admin(mmst_bonus_admin);
                            bonusPilihanModel.setMst_bonus_total(mmst_bonus_total);
                            bonusPilihanModel.setMst_bonus_poin(mmst_bonus_poin);
                            bonusPilihanModel.setMst_bonus_status(mmst_bonus_status);

                            bonusPilihanModels.add(bonusPilihanModel);
                            bonusPilihanAdapter = new BonusPilihanAdapter(bonusPilihanModels, getActivity(), str_mst_user_tipe);
                            bonusPilihanAdapter.notifyDataSetChanged();

                            recyclerview_bonus.setLayoutManager(new GridLayoutManager(
                                    getActivity(), 3,
                                    GridLayoutManager.VERTICAL,
                                    false)
                            );
                            recyclerview_bonus.setItemAnimator(new DefaultItemAnimator());
                            recyclerview_bonus.setAdapter(bonusPilihanAdapter);
                        }


                        linear_loading_bonus.setVisibility(View.GONE);
                        linear_kosong_bonus.setVisibility(View.GONE);
                        recyclerview_bonus.setVisibility(View.VISIBLE);
                    }

                    //DATA KOSONG
                    if (status.equals("002")) {
                        linear_loading_bonus.setVisibility(View.GONE);
                        linear_kosong_bonus.setVisibility(View.VISIBLE);
                        recyclerview_bonus.setVisibility(View.GONE);
                    }

                    //TOKEN INVALID
                    if (status.equals("400")) {
                        dialog_loginulang(status, pesan);
                    }

                    //PARAMETER TOKEN INVALID
                    if (status.equals("004")) {
                        dialog_error(status, pesan);
                    }

                } catch (UnsupportedEncodingException | JSONException e) {
                    e.printStackTrace();
                    FirebaseCrashlytics.getInstance().recordException(e);
                    linear_loading_bonus.setVisibility(View.GONE);
                    linear_kosong_bonus.setVisibility(View.VISIBLE);
                    recyclerview_bonus.setVisibility(View.GONE);
                }

            }
        },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        FirebaseCrashlytics.getInstance().recordException(error);

                        linear_loading_bonus.setVisibility(View.GONE);
                        linear_kosong_bonus.setVisibility(View.VISIBLE);
                        recyclerview_bonus.setVisibility(View.GONE);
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
                return params;
            }
        };

        stringRequest.setRetryPolicy(new

                DefaultRetryPolicy(
                0,
                DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));

        if (requestQueue == null) {
            requestQueue = Volley.newRequestQueue(getActivity());
        }
        requestQueue.add(stringRequest);
    }

    private void aksi_leaderboard() {
        //GENERATE TOKEN BAREAR
        final String str_token_bearer = Bearer.generateToken();

        swipe_bonus.setRefreshing(false);
        linear_loading_leaderboard.setVisibility(View.VISIBLE);
        linear_kosong_leaderboard.setVisibility(View.GONE);
        recyclerview_leaderboard.setVisibility(View.GONE);

        //REQUEST
        Cache stringRequest = new Cache(Request.Method.POST, Server.api_bonus_activity_leaderboard, new Response.Listener<NetworkResponse>() {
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

                    //DATA ADA
                    if (status.equals("001")) {
                        jsonObjectData = new JSONObject(data);
                        String token = decrypt(jsonObjectData.getString("token"), Key.keytoken);
                        String value = decrypt(jsonObjectData.getString("value"), token);
                        jsonObjectData = new JSONObject(value);

                        int sizet = bonusLeaderboardModels.size();
                        if (sizet > 0) {
                            bonusLeaderboardModels.clear();
                        }

                        JSONArray jsonArray = jsonObjectData.getJSONArray("leaderboard");
                        for (int i = 0; i < jsonArray.length(); i++) {
                            JSONObject object = jsonArray.getJSONObject(i);

                            String mnomor = decrypt(object.getString("nomor").trim(), Key.key);
                            String mmst_user_nama_lengkap = decrypt(object.getString("mst_user_nama_lengkap").trim(), Key.key);
                            String mmst_user_nomor_hp = decrypt(object.getString("mst_user_nomor_hp").trim(), Key.key);
                            String mmst_user_email = decrypt(object.getString("mst_user_email").trim(), Key.key);
                            String mmst_poin_jumlah = decrypt(object.getString("mst_poin_jumlah").trim(), Key.key);

                            BonusLeaderboardModel bonusLeaderboardModel = new BonusLeaderboardModel();
                            bonusLeaderboardModel.setNomor(mnomor);
                            bonusLeaderboardModel.setMst_user_nama_lengkap(mmst_user_nama_lengkap);
                            bonusLeaderboardModel.setMst_user_nomor_hp(mmst_user_nomor_hp);
                            bonusLeaderboardModel.setMst_user_email(mmst_user_email);
                            bonusLeaderboardModel.setMst_poin_jumlah(mmst_poin_jumlah);

                            bonusLeaderboardModels.add(bonusLeaderboardModel);
                            bonusLeaderboardAdapter = new BonusLeaderboardAdapter(bonusLeaderboardModels, getActivity());
                            bonusLeaderboardAdapter.notifyDataSetChanged();

                            recyclerview_leaderboard.setLayoutManager(new GridLayoutManager(
                                    getActivity(), 1,
                                    GridLayoutManager.VERTICAL,
                                    false)
                            );
                            recyclerview_leaderboard.setItemAnimator(new DefaultItemAnimator());
                            recyclerview_leaderboard.setAdapter(bonusLeaderboardAdapter);
                        }


                        linear_loading_leaderboard.setVisibility(View.GONE);
                        linear_kosong_leaderboard.setVisibility(View.GONE);
                        recyclerview_leaderboard.setVisibility(View.VISIBLE);
                    }

                    //DATA KOSONG
                    if (status.equals("002")) {
                        linear_loading_leaderboard.setVisibility(View.GONE);
                        linear_kosong_leaderboard.setVisibility(View.VISIBLE);
                        recyclerview_leaderboard.setVisibility(View.GONE);
                    }

                } catch (UnsupportedEncodingException | JSONException e) {
                    e.printStackTrace();
                    FirebaseCrashlytics.getInstance().recordException(e);
                    linear_loading_leaderboard.setVisibility(View.GONE);
                    linear_kosong_leaderboard.setVisibility(View.VISIBLE);
                    recyclerview_leaderboard.setVisibility(View.GONE);
                }

            }
        },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        error.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(error);
                        FirebaseCrashlytics.getInstance().recordException(error);
                        linear_loading_leaderboard.setVisibility(View.GONE);
                        linear_kosong_leaderboard.setVisibility(View.VISIBLE);
                        recyclerview_leaderboard.setVisibility(View.GONE);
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
                return params;
            }
        };

        stringRequest.setRetryPolicy(new

                DefaultRetryPolicy(
                0,
                DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));

        if (requestQueue == null) {
            requestQueue = Volley.newRequestQueue(getActivity());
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


    public void dialog_loginulang(String status, String pesan) {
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


}
