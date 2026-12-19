package com.wakafcorner.pro.TransferActivity.TransferBank.BankPilihan;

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
import android.widget.Filter;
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
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.TransferActivity.TransferBank.TransferBankRincianActivity;
import com.wakafcorner.pro.Utility.Bearer;
import com.wakafcorner.pro.Utility.Key;
import com.wakafcorner.pro.Utility.Server;
import com.wakafcorner.pro.Utility.Session;
import com.squareup.picasso.Picasso;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BankPilihanAdapter extends RecyclerView.Adapter<BankPilihanAdapter.Holder> {

    private List<BankPilihanModel> mListData;
    private Context mContext;
    String str_trx_bank_transfer_jumlah;
    String str_trx_bank_transfer_nomor_rekening;
    String str_trx_bank_transfer_keterangan;

    public BankPilihanAdapter(List<BankPilihanModel> mListData, Context mContext, String str_trx_bank_transfer_jumlah, String str_trx_bank_transfer_nomor_rekening, String str_trx_bank_transfer_keterangan) {
        this.mListData = mListData;
        this.mContext = mContext;
        this.str_trx_bank_transfer_jumlah = str_trx_bank_transfer_jumlah;
        this.str_trx_bank_transfer_nomor_rekening = str_trx_bank_transfer_nomor_rekening;
        this.str_trx_bank_transfer_keterangan = str_trx_bank_transfer_keterangan;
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
        View view = inflater.inflate(R.layout.list_item_pilihan_bank, parent, false);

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
        final BankPilihanModel model = mListData.get(position);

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

        Picasso.get().load(Server.api_gambar_bank + model.getMst_bank_transfer_icon())
                .fit()
                .into(holder.img_mst_bank_transfer_icon);

        holder.txt_mst_bank_transfer_nama.setText(model.getMst_bank_transfer_nama());
        holder.txt_mst_bank_transfer_total.setText("Rp " + model.getMst_bank_transfer_total());

        if (model.getMst_bank_transfer_keterangan().length() > 0) {
            holder.txt_mst_bank_transfer_keterangan.setVisibility(View.VISIBLE);
            holder.txt_mst_bank_transfer_keterangan.setText(model.getMst_bank_transfer_keterangan());
        } else {
            holder.txt_mst_bank_transfer_keterangan.setVisibility(View.GONE);
            holder.txt_mst_bank_transfer_keterangan.setText(model.getMst_bank_transfer_keterangan());
        }


        //STATUS TIDAK AKTIF
        if (model.getMst_bank_transfer_status().equals("1")) {
            holder.btn_bank_transfer.setCardBackgroundColor(mContext.getResources().getColor(R.color.gray));
            holder.linear_notasi.setVisibility(View.GONE);
        } else {
            //STATUS AKTIF
            holder.btn_bank_transfer.setCardBackgroundColor(mContext.getResources().getColor(R.color.putih));

            //CEK NOTASI JIKA STATUS AKTIF
            if (model.getMst_bank_transfer_notasi().length() > 0) {
                holder.linear_notasi.setVisibility(View.GONE);
                holder.txt_mst_bank_transfer_notasi.setText(model.getMst_bank_transfer_notasi());
            } else {
                holder.linear_notasi.setVisibility(View.GONE);
                holder.txt_mst_bank_transfer_notasi.setText(model.getMst_bank_transfer_notasi());
            }
        }

        holder.btn_bank_transfer.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                if (model.getMst_bank_transfer_status().equals("0") && !str_trx_bank_transfer_nomor_rekening.isEmpty()) {
                    if (str_trx_bank_transfer_keterangan.isEmpty()){
                        str_trx_bank_transfer_keterangan = "-";
                    }

                    aksi_transaksi(encrypt(model.getMst_bank_transfer_kode(), Key.key), encrypt(model.getMst_bank_transfer_nama(), Key.key), encrypt(model.getMst_bank_transfer_admin(), Key.key), encrypt(model.getMst_bank_transfer_total(), Key.key), encrypt(model.getMst_bank_transfer_jenis(), Key.key));
                } else if (!model.getMst_bank_transfer_status().equals("0")) {
                    Toast.makeText(mContext, "Bank sedang gangguan", Toast.LENGTH_SHORT).show();
                } else if (str_trx_bank_transfer_nomor_rekening.isEmpty()) {
                    Toast.makeText(mContext, "Nomor rekening tidak boleh kosong", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(mContext, "Tidak diketahui hubungi cs:)", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return mListData.size();
    }

    public static class Holder extends RecyclerView.ViewHolder {

        CardView btn_bank_transfer;
        TextView txt_mst_bank_transfer_nama;
        TextView txt_mst_bank_transfer_total;
        TextView txt_mst_bank_transfer_keterangan;
        LinearLayout linear_notasi;
        TextView txt_mst_bank_transfer_notasi;
        ImageView img_mst_bank_transfer_icon;

        public Holder(View itemView) {
            super(itemView);
            btn_bank_transfer = itemView.findViewById(R.id.btn_bank_transfer);
            txt_mst_bank_transfer_nama = itemView.findViewById(R.id.txt_mst_bank_transfer_nama);
            txt_mst_bank_transfer_total = itemView.findViewById(R.id.txt_mst_bank_transfer_total);
            txt_mst_bank_transfer_keterangan = itemView.findViewById(R.id.txt_mst_bank_transfer_keterangan);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_mst_bank_transfer_notasi = itemView.findViewById(R.id.txt_mst_bank_transfer_notasi);
            img_mst_bank_transfer_icon = itemView.findViewById(R.id.img_mst_bank_transfer_icon);
        }
    }

    //AKSI
    private void aksi_transaksi(String v_mst_bank_transfer_kode, String v_mst_bank_transfer_nama, String v_mst_bank_transfer_admin, String v_mst_bank_transfer_total, String v_mst_bank_transfer_jenis) {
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

            //TRANSFER
            final String v_trx_bank_transfer_jumlah = encrypt(str_trx_bank_transfer_jumlah, Key.key);
            final String v_trx_bank_transfer_nomor_rekening = encrypt(str_trx_bank_transfer_nomor_rekening, Key.key);
            final String v_trx_bank_transfer_keterangan = encrypt(str_trx_bank_transfer_keterangan, Key.key);

            StringRequest stringRequest = new StringRequest(Request.Method.POST, Server.api_transfer_bank_activity_rincian,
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

                                    JSONArray jsonArray = jsonObjectData.getJSONArray("rincian_transfer");
                                    for (int i = 0; i < jsonArray.length(); i++) {
                                        JSONObject object = jsonArray.getJSONObject(i);
                                        String mmst_bank_transfer_kode = decrypt(object.getString("mst_bank_transfer_kode").trim(), Key.key);
                                        String mmst_bank_transfer_jenis = decrypt(object.getString("mst_bank_transfer_jenis").trim(), Key.key);
                                        String mmst_bank_transfer_kode_trx = decrypt(object.getString("mst_bank_transfer_kode_trx").trim(), Key.key);
                                        String mmst_bank_transfer_nomor_rekening = decrypt(object.getString("mst_bank_transfer_nomor_rekening").trim(), Key.key);
                                        String mmst_bank_transfer_pelanggan_nama = decrypt(object.getString("mst_bank_transfer_pelanggan_nama").trim(), Key.key);
                                        String mmst_bank_transfer_keterangan = decrypt(object.getString("mst_bank_transfer_keterangan").trim(), Key.key);
                                        String mmst_bank_transfer_nama = decrypt(object.getString("mst_bank_transfer_nama").trim(), Key.key);
                                        String mmst_bank_transfer_admin = decrypt(object.getString("mst_bank_transfer_admin").trim(), Key.key);
                                        String mmst_bank_transfer_jumlah = decrypt(object.getString("mst_bank_transfer_jumlah").trim(), Key.key);
                                        String mmst_bank_transfer_total = decrypt(object.getString("mst_bank_transfer_total").trim(), Key.key);
                                        try {
                                            Intent intent = new Intent(mContext, TransferBankRincianActivity.class);
                                            intent.putExtra("trx_bank_transfer_kode", mmst_bank_transfer_kode);
                                            intent.putExtra("trx_bank_transfer_jenis", mmst_bank_transfer_jenis);
                                            intent.putExtra("trx_bank_transfer_kode_trx", mmst_bank_transfer_kode_trx);
                                            intent.putExtra("trx_bank_transfer_nomor_rekening", mmst_bank_transfer_nomor_rekening);
                                            intent.putExtra("trx_bank_transfer_pelanggan_nama", mmst_bank_transfer_pelanggan_nama);
                                            intent.putExtra("trx_bank_transfer_keterangan", mmst_bank_transfer_keterangan);
                                            intent.putExtra("trx_bank_transfer_nama", mmst_bank_transfer_nama);
                                            intent.putExtra("trx_bank_transfer_admin", mmst_bank_transfer_admin);
                                            intent.putExtra("trx_bank_transfer_jumlah", mmst_bank_transfer_jumlah);
                                            intent.putExtra("trx_bank_transfer_total", mmst_bank_transfer_total);
                                            if (Build.VERSION.SDK_INT > 23) {
                                                mContext.startActivity(intent);
                                                ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                                            } else {
                                                mContext.startActivity(intent);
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
                    //TRANSFER
                    params.put("mst_bank_transfer_jenis", v_mst_bank_transfer_jenis);
                    params.put("mst_bank_transfer_kode", v_mst_bank_transfer_kode);
                    params.put("mst_bank_transfer_nomor_rekening", v_trx_bank_transfer_nomor_rekening);
                    params.put("mst_bank_transfer_keterangan", v_trx_bank_transfer_keterangan);
                    params.put("mst_bank_transfer_nama", v_mst_bank_transfer_nama);
                    params.put("mst_bank_transfer_admin", v_mst_bank_transfer_admin);
                    params.put("mst_bank_transfer_jumlah", v_trx_bank_transfer_jumlah);
                    params.put("mst_bank_transfer_total", v_mst_bank_transfer_total);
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

    //CARI
    public void updateList(List<BankPilihanModel> list) {
        mListData = list;
        notifyDataSetChanged();
    }

    public Filter getFilter() {
        return filter;
    }

    private Filter filter = new Filter() {
        @Override
        protected FilterResults performFiltering(CharSequence constraint) {
            List<BankPilihanModel> filteredList = new ArrayList<>();
            if (constraint == null || constraint.length() == 0) {
                filteredList.addAll(mListData);
            } else {
                String filterPattern = constraint.toString().toLowerCase().trim();
                for (BankPilihanModel bankPilihanModel : mListData) {
                    if (bankPilihanModel.getMst_bank_transfer_nama().toLowerCase().contains(filterPattern.toLowerCase())) {
                        filteredList.add(bankPilihanModel);
                    }
                }
            }
            FilterResults results = new FilterResults();
            results.values = filteredList;
            return results;
        }

        @Override
        protected void publishResults(CharSequence constraint, FilterResults results) {
            mListData.addAll((List<BankPilihanModel>) results.values);
            notifyDataSetChanged();
        }
    };

}
