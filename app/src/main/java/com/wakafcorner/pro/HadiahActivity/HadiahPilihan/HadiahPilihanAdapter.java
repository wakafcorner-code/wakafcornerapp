package com.wakafcorner.pro.HadiahActivity.HadiahPilihan;

import static com.wakafcorner.pro.Utility.Hash.decrypt;
import static com.wakafcorner.pro.Utility.Hash.encrypt;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.cardview.widget.CardView;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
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
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.Utility.Bearer;
import com.wakafcorner.pro.Utility.Key;
import com.wakafcorner.pro.Utility.PinTransaksi.PinTransaksiCek;
import com.wakafcorner.pro.Utility.PinTransaksi.PinTransaksiMasukkan;
import com.wakafcorner.pro.Utility.RandomKey;
import com.wakafcorner.pro.Utility.Server;
import com.wakafcorner.pro.Utility.Session;
import com.wakafcorner.pro.Utility.URLImageParser;
import com.squareup.picasso.Picasso;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import ng.max.slideview.SlideView;

public class HadiahPilihanAdapter extends RecyclerView.Adapter<HadiahPilihanAdapter.Holder> {

    private List<HadiahPilihanModel> mListData;
    private Context mContext;

    public HadiahPilihanAdapter(List<HadiahPilihanModel> mListData, Context mContext) {
        this.mListData = mListData;
        this.mContext = mContext;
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
    String str_mst_user_token;
    String str_mst_user_zona_waktu;
    String str_mst_user_status;

    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_hadiah_pilihan, parent, false);

        //SESSION CHECK LOGIN
        try {
            session = new Session(mContext);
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

        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final HadiahPilihanModel model = mListData.get(position);

        //SESSION CHECK LOGIN
        try {
            session = new Session(mContext);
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

        Picasso.get().load(Server.api_gambar_hadiah + model.getMst_hadiah_foto())
                .into(holder.img_mst_hadiah_foto);

        holder.txt_mst_hadiah_harga.setText(model.getMst_hadiah_harga() + " Poin");
        holder.txt_mst_hadiah_periode.setText(model.getMst_hadiah_periode());
        holder.txt_mst_hadiah_sisa.setText("Tersisa " + model.getMst_hadiah_sisa());
        holder.txt_mst_hadiah_nama.setText(model.getMst_hadiah_nama());

        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                holder.txt_mst_hadiah_keterangan.setText(
                        Html.fromHtml(
                                model.getMst_hadiah_keterangan(),
                                Html.FROM_HTML_MODE_LEGACY,
                                new URLImageParser(
                                        holder.txt_mst_hadiah_keterangan,
                                        mContext
                                ), null));
            } else {
                holder.txt_mst_hadiah_keterangan.setText(
                        Html.fromHtml(
                                model.getMst_hadiah_keterangan(),
                                new URLImageParser(
                                        holder.txt_mst_hadiah_keterangan,
                                        mContext
                                ), null));
            }
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }

        holder.btn_redeem.setOnSlideCompleteListener(new SlideView.OnSlideCompleteListener() {
            @Override
            public void onSlideComplete(SlideView slideView) {
                if (model.getMst_hadiah_sisa().equals("0")) {
                    Toast.makeText(mContext, "Hadiah sudah habis, silahkan coba pada kesempatan berikutnya", Toast.LENGTH_SHORT).show();
                } else {
                    try {
                        PinTransaksiCek.cek_pin_transaksi(mContext, str_mst_user_kode, str_mst_user_token, new PinTransaksiCek.Callback() {
                            @Override
                            public void onResult(boolean isActive) {
                                if (isActive) {
                                    PinTransaksiMasukkan.aksi_dialog_pin_transaksi(mContext, ((Activity) mContext).findViewById(android.R.id.content), str_mst_user_kode, str_mst_user_token, new PinTransaksiMasukkan.PinDialogCallback() {
                                        @Override
                                        public void onResult(boolean isCorrect) {
                                            if (isCorrect) {
                                                aksi_transaksi(model.getMst_hadiah_kode(), model.getMst_hadiah_nama());
                                            }
                                        }

                                        @Override
                                        public void onError(String errorMessage) {

                                        }

                                        @Override
                                        public void onDialogDismissed() {

                                        }
                                    });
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
            }
        });
    }

    @Override
    public int getItemCount() {
        return mListData.size();
    }

    public static class Holder extends RecyclerView.ViewHolder {

        ImageView img_mst_hadiah_foto;
        TextView txt_mst_hadiah_harga;
        TextView txt_mst_hadiah_periode;
        TextView txt_mst_hadiah_sisa;
        SlideView btn_redeem;
        TextView txt_mst_hadiah_nama;
        TextView txt_mst_hadiah_keterangan;

        public Holder(View itemView) {
            super(itemView);
            img_mst_hadiah_foto = itemView.findViewById(R.id.img_mst_hadiah_foto);
            txt_mst_hadiah_harga = itemView.findViewById(R.id.txt_mst_hadiah_harga);
            txt_mst_hadiah_periode = itemView.findViewById(R.id.txt_mst_hadiah_periode);
            txt_mst_hadiah_sisa = itemView.findViewById(R.id.txt_mst_hadiah_sisa);
            btn_redeem = itemView.findViewById(R.id.btn_redeem);
            txt_mst_hadiah_nama = itemView.findViewById(R.id.txt_mst_hadiah_nama);
            txt_mst_hadiah_keterangan = itemView.findViewById(R.id.txt_mst_hadiah_keterangan);


        }
    }

    //AKSI
    private void aksi_transaksi(String v_mst_hadiah_kode, String v_mst_hadiah_nama) {
        try {
            //GENERATE TOKEN BAREAR
            final String str_token_bearer = Bearer.generateToken();

            //LOADING
            alert_loading();

            //TRANSAKSI
            RandomKey randomKeyStringGenerator = new RandomKey();
            String key_transaksi = randomKeyStringGenerator.generateRandomString();
            final String v_mst_transaksi = encrypt(key_transaksi, Key.key);

            //USER
            final String v_mst_user_kode = encrypt(str_mst_user_kode, key_transaksi);
            final String v_mst_user_zona_waktu = encrypt(str_mst_user_zona_waktu, key_transaksi);

            //MENJADIKAN ARRAY DAN DI ENSKRIPSI
            String v_transaksi_hadiah = encrypt("mst_transaksi", Key.key) + ":" + v_mst_transaksi + Key.keysplit +
                    encrypt("mst_user_kode", Key.key) + ":" + v_mst_user_kode + Key.keysplit +
                    encrypt("mst_user_zona_waktu", Key.key) + ":" + v_mst_user_zona_waktu  + Key.keysplit +
                    encrypt("mst_hadiah_kode", Key.key) + ":" + encrypt(v_mst_hadiah_kode, key_transaksi) + Key.keysplit +
                    encrypt("mst_hadiah_nama", Key.key) + ":" + encrypt(v_mst_hadiah_nama, key_transaksi);

            //JADIKAN ARRAY
            String[] array_transaksi_hadiah = v_transaksi_hadiah.split(Key.keysplit);

            //CONVERT ARRAT KE STRING
            String transaksi_hadiah = encrypt(TextUtils.join(".....", array_transaksi_hadiah), Key.key);

            
            StringRequest stringRequest = new StringRequest(Request.Method.POST, Server.api_hadiah_activity_transaksi,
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

                                //TRANSAKSI BERHASIL JENIS SALDO
                                if (status.equals("11")) {
                                    dialog_error(status, pesan);
                                    alertLoading.dismiss();
                                }

                                //TRANSAKSI BERHASIL JENIS PRODUK
                                if (status.equals("22")) {
                                    alertLoading.dismiss();
                                    dialog_error(status, pesan);
                                }

                                //POIN TIDAK CUKUP
                                if (status.equals("33")) {
                                    alertLoading.dismiss();
                                    dialog_error(status, pesan);
                                }

                                //STOK HABIS
                                if (status.equals("34")) {
                                    alertLoading.dismiss();
                                    dialog_error(status, pesan);
                                }

                                //KADALUARSA
                                if (status.equals("35")) {
                                    alertLoading.dismiss();
                                    dialog_error(status, pesan);
                                }

                                //LIMIT TRANSAKSI
                                if (status.equals("002")) {
                                    alertLoading.dismiss();
                                    dialog_error(status, pesan);
                                }

                                //TOKEN INVALID
                                if (status.equals("400")) {
                                    alertLoading.dismiss();
                                    dialog_loginulang(status, pesan);
                                }

                                //PARAMETER TOKEN INVALID
                                if (status.equals("004")) {
                                    alertLoading.dismiss();
                                    dialog_error(status, pesan);
                                }

                                //BROADCAST
                                try {
                                    Intent bonus = new Intent("broadcast_hadiah");
                                    LocalBroadcastManager.getInstance(mContext).sendBroadcast(bonus);
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    FirebaseCrashlytics.getInstance().recordException(e);
                                }

                            } catch (JSONException e) {
                                alertLoading.dismiss();
                                dialog_koneksiterputus();
                                e.printStackTrace();
                                FirebaseCrashlytics.getInstance().recordException(e);
                            }
                        }

                    },

                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            alertLoading.dismiss();
                            dialog_koneksiterputus();
                            error.printStackTrace();
                            FirebaseCrashlytics.getInstance().recordException(error);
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
                    params.put("transaksi_hadiah", transaksi_hadiah);
                    return params;
                }
            };

            stringRequest.setRetryPolicy(new DefaultRetryPolicy(0, DefaultRetryPolicy.DEFAULT_MAX_RETRIES, DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
            if (requestQueue == null) {
                requestQueue = Volley.newRequestQueue(mContext);
            }
            requestQueue.add(stringRequest);

        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }
    }

    //ALERT LOADING
    LayoutInflater inflater;
    View dialogView;
    AlertDialog alertLoading;

    public void alert_loading() {
        alertLoading = new AlertDialog.Builder(mContext).create();
        inflater = ((Activity) mContext).getLayoutInflater();
        dialogView = inflater.inflate(R.layout.alert_loading, null);
        alertLoading.setView(dialogView);
        ColorDrawable back = new ColorDrawable(Color.TRANSPARENT);
        InsetDrawable inset = new InsetDrawable(back, 0);
        alertLoading.getWindow().setBackgroundDrawable(inset);
        alertLoading.setCancelable(true);

        alertLoading.setOnCancelListener(new DialogInterface.OnCancelListener() {
            @Override
            public void onCancel(DialogInterface dialog) {
                alertLoading.setCancelable(true);
                alertLoading.dismiss();
                requestQueue.stop();
            }
        });
        alertLoading.show();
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
            bottomSheetView = ((Activity) mContext).getLayoutInflater().inflate(R.layout.info_tombol_satu, null);
            bottomSheetDialog = new BottomSheetDialog(mContext);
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

            bottomSheetView = ((Activity) mContext).getLayoutInflater().inflate(R.layout.info_tombol_satu, null);
            bottomSheetDialog = new BottomSheetDialog(mContext);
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

            bottomSheetView = ((Activity) mContext).getLayoutInflater().inflate(R.layout.info_tombol_dua, null);
            bottomSheetDialog = new BottomSheetDialog(mContext);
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
