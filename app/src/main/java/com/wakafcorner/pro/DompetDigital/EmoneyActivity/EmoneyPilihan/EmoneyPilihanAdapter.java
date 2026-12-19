package com.wakafcorner.pro.DompetDigital.EmoneyActivity.EmoneyPilihan;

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
import com.wakafcorner.pro.DompetDigital.EmoneyActivity.EmoneyRincianActivity;
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.Utility.Bearer;
import com.wakafcorner.pro.Utility.Key;
import com.wakafcorner.pro.Utility.Server;
import com.wakafcorner.pro.Utility.Session;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EmoneyPilihanAdapter extends RecyclerView.Adapter<EmoneyPilihanAdapter.Holder> {

    private List<EmoneyPilihanModel> mListData;
    private Context mContext;
    String str_nomor;
    String str_nominal;

    public EmoneyPilihanAdapter(List<EmoneyPilihanModel> mListData, Context mContext, String str_nomor, String str_nominal) {
        this.mListData = mListData;
        this.mContext = mContext;
        this.str_nomor = str_nomor;
        this.str_nominal = str_nominal;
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
        View view = inflater.inflate(R.layout.list_item_pilihan_emoney_lainnya, parent, false);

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
            str_mst_user_nomor_hp = decrypt(user.get(session.MST_USER_NOMOR_HP), Key.key);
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
        final EmoneyPilihanModel model = mListData.get(position);


        holder.txt_mst_emoney_lainnya_nama.setText(model.getMst_emoney_lainnya_nama());
        if (model.getMst_emoney_lainnya_kategori().equals("Top Up Bebas Nominal")) {
            holder.txt_mst_emoney_lainnya_total.setText("Rp " + model.getMst_emoney_lainnya_harga());
        } else {
            holder.txt_mst_emoney_lainnya_total.setText("Rp " + model.getMst_emoney_lainnya_total());
        }

        if (model.getMst_emoney_lainnya_keterangan().length() > 0) {
            holder.txt_mst_emoney_lainnya_keterangan.setVisibility(View.VISIBLE);
            holder.txt_mst_emoney_lainnya_keterangan.setText(model.getMst_emoney_lainnya_keterangan());
        } else {
            holder.txt_mst_emoney_lainnya_keterangan.setVisibility(View.GONE);
            holder.txt_mst_emoney_lainnya_keterangan.setText(model.getMst_emoney_lainnya_keterangan());
        }

        holder.txt_mst_emoney_lainnya_poin.setText(model.getMst_emoney_lainnya_poin() + " Poin");

        //STATUS TIDAK AKTIF
        if (model.getMst_emoney_lainnya_status().equals("1")) {
            holder.btn_emoney_lainnya.setCardBackgroundColor(mContext.getResources().getColor(R.color.gray));
            holder.linear_notasi.setVisibility(View.GONE);
        } else {
            //STATUS AKTIF
            holder.btn_emoney_lainnya.setCardBackgroundColor(mContext.getResources().getColor(R.color.putih));

            //CEK NOTASI JIKA STATUS AKTIF
            if (model.getMst_emoney_lainnya_notasi().length() > 0) {
                holder.linear_notasi.setVisibility(View.VISIBLE);
                holder.txt_mst_emoney_lainnya_notasi.setText(model.getMst_emoney_lainnya_notasi());
            } else {
                holder.linear_notasi.setVisibility(View.GONE);
                holder.txt_mst_emoney_lainnya_notasi.setText(model.getMst_emoney_lainnya_notasi());
            }
        }

        holder.btn_emoney_lainnya.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getMst_emoney_lainnya_status().equals("0")) {
                    if (model.getMst_emoney_lainnya_kategori().equals("Top Up Bebas Nominal")) {
                        String str_trx_nominal = str_nominal.replace(".", "");

                        if (str_nominal.isEmpty()) {
                            Toast.makeText(mContext, "Nominal tidak boleh kosong", Toast.LENGTH_SHORT).show();
                        } else if (str_nomor.isEmpty()) {
                            Toast.makeText(mContext, "Nomor tidak boleh kosong", Toast.LENGTH_SHORT).show();
                        } else {
                            if (Double.parseDouble(str_trx_nominal) < 10000) {
                                Toast.makeText(mContext, "Minimal Rp.10.000", Toast.LENGTH_SHORT).show();
                            } else if (Double.parseDouble(str_trx_nominal) > 1000000) {
                                Toast.makeText(mContext, "Maksimal Rp.1.000.000", Toast.LENGTH_SHORT).show();
                            }  else {
                                try {
                                    aksi_pelanggan(model, encrypt(model.getMst_emoney_lainnya_kode(), Key.key), encrypt(str_nomor, Key.key), encrypt(str_nominal, Key.key), encrypt(model.getMst_emoney_lainnya_admin(), Key.key));
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    FirebaseCrashlytics.getInstance().recordException(e);
                                }
                            }
                        }
                    } else {
                        try {
                            Intent in = new Intent(mContext, EmoneyRincianActivity.class);
                            in.putExtra("mst_emoney_lainnya_kode", model.getMst_emoney_lainnya_kode());
                            in.putExtra("trx_emoney_lainnya_kategori", model.getMst_emoney_lainnya_kategori());
                            in.putExtra("trx_emoney_lainnya_nomor", str_nomor);
                            in.putExtra("trx_emoney_lainnya_nama", model.getMst_emoney_lainnya_nama());
                            in.putExtra("trx_emoney_lainnya_pelanggan_nama", "0");
                            in.putExtra("trx_emoney_lainnya_keterangan", model.getMst_emoney_lainnya_keterangan());
                            in.putExtra("trx_emoney_lainnya_notasi", model.getMst_emoney_lainnya_notasi());
                            in.putExtra("trx_emoney_lainnya_poin", model.getMst_emoney_lainnya_poin());
                            in.putExtra("trx_emoney_lainnya_harga", model.getMst_emoney_lainnya_harga());
                            in.putExtra("trx_emoney_lainnya_admin", model.getMst_emoney_lainnya_admin());
                            in.putExtra("trx_emoney_lainnya_total", model.getMst_emoney_lainnya_total());
                            mContext.startActivity(in);
                            ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        } catch (Exception e) {
                            e.printStackTrace();
                            FirebaseCrashlytics.getInstance().recordException(e);
                        }
                    }
                } else {
                    Toast.makeText(mContext, "Produk sedang gangguan", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return mListData.size();
    }

    public static class Holder extends RecyclerView.ViewHolder {

        CardView btn_emoney_lainnya;
        TextView txt_mst_emoney_lainnya_nama;
        TextView txt_mst_emoney_lainnya_total;
        TextView txt_mst_emoney_lainnya_keterangan;
        LinearLayout linear_notasi;
        TextView txt_mst_emoney_lainnya_notasi;
        TextView txt_mst_emoney_lainnya_poin;

        public Holder(View itemView) {
            super(itemView);
            btn_emoney_lainnya = itemView.findViewById(R.id.btn_emoney_lainnya);
            txt_mst_emoney_lainnya_nama = itemView.findViewById(R.id.txt_mst_emoney_lainnya_nama);
            txt_mst_emoney_lainnya_total = itemView.findViewById(R.id.txt_mst_emoney_lainnya_total);
            txt_mst_emoney_lainnya_keterangan = itemView.findViewById(R.id.txt_mst_emoney_lainnya_keterangan);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_mst_emoney_lainnya_notasi = itemView.findViewById(R.id.txt_mst_emoney_lainnya_notasi);
            txt_mst_emoney_lainnya_poin = itemView.findViewById(R.id.txt_mst_emoney_lainnya_poin);
        }
    }

    //AKSI
    private void aksi_pelanggan(EmoneyPilihanModel model, String v_mst_emoney_lainnya_kode, String v_mst_emoney_lainnya_nomor, String v_trx_emoney_lainnya_nominal, String v_trx_emoney_lainnya_admin) {
        try {
            //GENERATE TOKEN BAREAR
            final String str_token_bearer = Bearer.generateToken();

            //LOADING
            alert_loading();

            StringRequest stringRequest = new StringRequest(Request.Method.POST, Server.api_emoney_lainnya_activity_pelanggan,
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
                                if (status.equals("001")) {
                                    jsonObjectData = new JSONObject(data);
                                    String token = decrypt(jsonObjectData.getString("token"), Key.keytoken);
                                    String value = decrypt(jsonObjectData.getString("value"), token);
                                    jsonObjectData = new JSONObject(value);

                                    JSONArray jsonArray = jsonObjectData.getJSONArray("pelanggan");
                                    for (int i = 0; i < jsonArray.length(); i++) {
                                        JSONObject object = jsonArray.getJSONObject(i);
                                        String mmst_emoney_lainnya_pelanggan_nama = decrypt(object.getString("mst_emoney_lainnya_pelanggan_nama").trim(), Key.key);
                                        String mmst_emoney_lainnya_total = decrypt(object.getString("mst_emoney_lainnya_total").trim(), Key.key);

                                        try {
                                            Intent intent = new Intent(mContext, EmoneyRincianActivity.class);
                                            intent.putExtra("mst_emoney_lainnya_kode", model.getMst_emoney_lainnya_kode());
                                            intent.putExtra("trx_emoney_lainnya_kategori", model.getMst_emoney_lainnya_kategori());
                                            intent.putExtra("trx_emoney_lainnya_nomor", str_nomor);
                                            intent.putExtra("trx_emoney_lainnya_nama", model.getMst_emoney_lainnya_nama());
                                            intent.putExtra("trx_emoney_lainnya_pelanggan_nama", mmst_emoney_lainnya_pelanggan_nama);
                                            intent.putExtra("trx_emoney_lainnya_keterangan", model.getMst_emoney_lainnya_keterangan());
                                            intent.putExtra("trx_emoney_lainnya_notasi", model.getMst_emoney_lainnya_notasi());
                                            intent.putExtra("trx_emoney_lainnya_poin", model.getMst_emoney_lainnya_poin());
                                            intent.putExtra("trx_emoney_lainnya_harga", str_nominal);
                                            intent.putExtra("trx_emoney_lainnya_admin", model.getMst_emoney_lainnya_admin());
                                            intent.putExtra("trx_emoney_lainnya_total", mmst_emoney_lainnya_total);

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

                    //EMONEY
                    params.put("mst_emoney_lainnya_kode", v_mst_emoney_lainnya_kode);
                    params.put("mst_emoney_lainnya_nomor", v_mst_emoney_lainnya_nomor);
                    params.put("mst_emoney_lainnya_nominal", v_trx_emoney_lainnya_nominal);
                    params.put("mst_emoney_lainnya_admin", v_trx_emoney_lainnya_admin);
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
