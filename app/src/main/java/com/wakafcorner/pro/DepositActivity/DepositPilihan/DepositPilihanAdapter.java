package com.wakafcorner.pro.DepositActivity.DepositPilihan;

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
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.cardview.widget.CardView;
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
import com.wakafcorner.pro.DepositActivity.DepositRincianActivity;
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.Utility.Bearer;
import com.wakafcorner.pro.Utility.Key;
import com.wakafcorner.pro.Utility.PaymentGateway.PaymentGatewayHelper;
import com.wakafcorner.pro.Utility.Server;
import com.wakafcorner.pro.Utility.Session;
import com.squareup.picasso.Picasso;

import org.json.JSONObject;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DepositPilihanAdapter extends RecyclerView.Adapter<DepositPilihanAdapter.Holder> {

    private List<DepositPilihanModel> mListData;
    private Context mContext;
    String str_trx_deposit_jumlah;

    public DepositPilihanAdapter(List<DepositPilihanModel> mListData, Context mContext, String str_trx_deposit_jumlah) {
        this.mListData = mListData;
        this.mContext = mContext;
        this.str_trx_deposit_jumlah = str_trx_deposit_jumlah;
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
        View view = inflater.inflate(R.layout.list_item_pilihan_deposit, parent, false);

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
        final DepositPilihanModel model = mListData.get(position);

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

        Picasso.get().load(Server.api_gambar_bank + model.getMst_deposit_icon())
                .fit()
                .into(holder.img_mst_deposit_icon);

        holder.txt_mst_deposit_nama.setText(model.getMst_deposit_nama());
        holder.txt_mst_deposit_total.setText("Rp " + model.getMst_deposit_total());

        if (model.getMst_deposit_keterangan().length() > 0) {
            holder.txt_mst_deposit_keterangan.setVisibility(View.VISIBLE);
            holder.txt_mst_deposit_keterangan.setText(model.getMst_deposit_keterangan());
        } else {
            holder.txt_mst_deposit_keterangan.setVisibility(View.GONE);
            holder.txt_mst_deposit_keterangan.setText(model.getMst_deposit_keterangan());
        }


        //STATUS TIDAK AKTIF
        if (model.getMst_deposit_status().equals("1")) {
            holder.btn_deposit.setCardBackgroundColor(mContext.getResources().getColor(R.color.gray));
            holder.linear_notasi.setVisibility(View.GONE);
        } else {
            //STATUS AKTIF
            holder.btn_deposit.setCardBackgroundColor(mContext.getResources().getColor(R.color.putih));

            //CEK NOTASI JIKA STATUS AKTIF
            if (model.getMst_deposit_notasi().length() > 0) {
                holder.linear_notasi.setVisibility(View.VISIBLE);
                holder.txt_mst_deposit_notasi.setText(model.getMst_deposit_notasi());
            } else {
                holder.linear_notasi.setVisibility(View.GONE);
                holder.txt_mst_deposit_notasi.setText(model.getMst_deposit_notasi());
            }
        }

        holder.btn_deposit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getMst_deposit_status().equals("0")) {
                    String namaLower = model.getMst_deposit_nama() != null ? model.getMst_deposit_nama().toLowerCase() : "";
                    String kodeLower = model.getMst_deposit_kode() != null ? model.getMst_deposit_kode().toLowerCase() : "";

                    if (namaLower.contains("doku") || kodeLower.contains("doku") ||
                            namaLower.contains("midtrans") || kodeLower.contains("midtrans") ||
                            namaLower.contains("xendit") || kodeLower.contains("xendit")) {

                        String provider = "midtrans";
                        if (namaLower.contains("doku") || kodeLower.contains("doku")) {
                            provider = "doku";
                        } else if (namaLower.contains("xendit") || kodeLower.contains("xendit")) {
                            provider = "xendit";
                        }

                        String orderId = "TOPUP-" + System.currentTimeMillis();
                        String amount = str_trx_deposit_jumlah;
                        String customerName = str_mst_user_nama_lengkap;
                        String customerEmail = str_mst_user_email;
                        String customerPhone = str_mst_user_nomor_hp;
                        String description = "Topup Saldo via " + provider.toUpperCase();

                        alert_loading();
                        PaymentGatewayHelper.processTopup(mContext, provider, orderId, amount, customerName, customerEmail, customerPhone, description, new PaymentGatewayHelper.PaymentGatewayCallback() {
                            @Override
                            public void onSuccess(String status, String message, String paymentUrl, JSONObject data) {
                                try {
                                    if (alertLoading != null && alertLoading.isShowing()) {
                                        alertLoading.dismiss();
                                    }
                                } catch (Exception e) {}
                                Toast.makeText(mContext, message, Toast.LENGTH_SHORT).show();
                            }

                            @Override
                            public void onError(String errorMessage) {
                                try {
                                    if (alertLoading != null && alertLoading.isShowing()) {
                                        alertLoading.dismiss();
                                    }
                                } catch (Exception e) {}
                                Toast.makeText(mContext, errorMessage, Toast.LENGTH_SHORT).show();
                            }
                        });
                    } else {
                        aksi_transaksi(encrypt(model.getMst_deposit_kode(), Key.key));
                    }
                } else {
                    Toast.makeText(mContext, "Channel sedang gangguan", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return mListData.size();
    }

    public static class Holder extends RecyclerView.ViewHolder {

        CardView btn_deposit;
        TextView txt_mst_deposit_nama;
        TextView txt_mst_deposit_total;
        TextView txt_mst_deposit_keterangan;
        LinearLayout linear_notasi;
        TextView txt_mst_deposit_notasi;
        ImageView img_mst_deposit_icon;

        public Holder(View itemView) {
            super(itemView);
            btn_deposit = itemView.findViewById(R.id.btn_deposit);
            txt_mst_deposit_nama = itemView.findViewById(R.id.txt_mst_deposit_nama);
            txt_mst_deposit_total = itemView.findViewById(R.id.txt_mst_deposit_total);
            txt_mst_deposit_keterangan = itemView.findViewById(R.id.txt_mst_deposit_keterangan);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_mst_deposit_notasi = itemView.findViewById(R.id.txt_mst_deposit_notasi);
            img_mst_deposit_icon = itemView.findViewById(R.id.img_mst_deposit_icon);
        }
    }

    //AKSI
    private void aksi_transaksi(String v_mst_deposit_kode) {
        try {
            //GENERATE TOKEN BAREAR
            final String str_token_bearer = Bearer.generateToken();

            //LOADING
            alert_loading();

            //USER
            final String v_mst_user_kode = encrypt(str_mst_user_kode, Key.key);
            final String v_mst_user_nama_lengkap = encrypt(str_mst_user_nama_lengkap, Key.key);
            final String v_mst_user_nomor_hp = encrypt(str_mst_user_nomor_hp, Key.key);
            final String v_mst_user_email = encrypt(str_mst_user_email, Key.key);
            final String v_mst_user_zona_waktu = encrypt(str_mst_user_zona_waktu, Key.key);

            //DEPOSIT
            final String v_trx_deposit_jumlah = encrypt(str_trx_deposit_jumlah, Key.key);

            StringRequest stringRequest = new StringRequest(Request.Method.POST, Server.api_deposit_activity_transaksi,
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

                                //TRANSAKSI BERHASIL
                                if (status.equals("11")) {
                                    jsonObjectData = new JSONObject(data);
                                    String token = decrypt(jsonObjectData.getString("token"), Key.keytoken);
                                    String value = decrypt(jsonObjectData.getString("value"), token);
                                    jsonObjectData = new JSONObject(value);

                                    JSONArray jsonArray = jsonObjectData.getJSONArray("transaksi");
                                    for (int i = 0; i < jsonArray.length(); i++) {
                                        JSONObject object = jsonArray.getJSONObject(i);
                                        String mtrx_deposit_kode = decrypt(object.getString("trx_deposit_kode").trim(), Key.key);
                                        String mtrx_deposit_tripay_reference = decrypt(object.getString("trx_deposit_tripay_reference").trim(), Key.key);
                                        try {
                                            Intent intent = new Intent(mContext, DepositRincianActivity.class);
                                            intent.putExtra("trx_deposit_kode", mtrx_deposit_kode);
                                            intent.putExtra("trx_deposit_tripay_reference", mtrx_deposit_tripay_reference);
                                            if (Build.VERSION.SDK_INT > 23) {
                                                mContext.startActivity(intent);
                                                ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                                                ((Activity) mContext).finish();
                                            } else {
                                                mContext.startActivity(intent);
                                                ((Activity) mContext).finish();
                                            }
                                        } catch (Exception e) {
                                            e.printStackTrace();
                                            FirebaseCrashlytics.getInstance().recordException(e);
                                        }
                                    }

                                    alertLoading.dismiss();

                                }

                                //TRANSAKSI GAGAL
                                if (status.equals("22")) {
                                    alertLoading.dismiss();
                                    dialog_error(status, pesan);
                                }

                                //TRANSAKSI GAGAL
                                if (status.equals("33")) {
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
                    //USER
                    params.put("mst_user_kode", v_mst_user_kode);
                    params.put("mst_user_nama_lengkap", v_mst_user_nama_lengkap);
                    params.put("mst_user_nomor_hp", v_mst_user_nomor_hp);
                    params.put("mst_user_email", v_mst_user_email);
                    params.put("mst_user_zona_waktu", v_mst_user_zona_waktu);

                    //DEPOSIT
                    params.put("trx_deposit_jumlah", v_trx_deposit_jumlah);
                    params.put("mst_deposit_kode", v_mst_deposit_kode);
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
