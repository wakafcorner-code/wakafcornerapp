package com.wakafcorner.pro.IsiUlang.PaketSmsActivity.PaketSmsPilihan;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.wakafcorner.pro.IsiUlang.PaketSmsActivity.PaketSmsRincianActivity;
import com.wakafcorner.pro.R;

import java.util.List;

public class PaketSmsPilihanAdapter extends RecyclerView.Adapter<PaketSmsPilihanAdapter.Holder> {

    private List<PaketSmsPilihanModel> mListData;
    private Context mContext;
    String str_nomor;

    public PaketSmsPilihanAdapter(List<PaketSmsPilihanModel> mListData, Context mContext, String str_nomor) {
        this.mListData = mListData;
        this.mContext = mContext;
        this.str_nomor = str_nomor;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_pilihan_paket_sms, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final PaketSmsPilihanModel model = mListData.get(position);


        holder.txt_mst_paket_sms_nama.setText(model.getMst_paket_sms_nama());
        holder.txt_mst_paket_sms_total.setText("Rp " + model.getMst_paket_sms_total());

        if (model.getMst_paket_sms_keterangan().length() > 0) {
            holder.txt_mst_paket_sms_keterangan.setVisibility(View.VISIBLE);
            holder.txt_mst_paket_sms_keterangan.setText(model.getMst_paket_sms_keterangan());
        } else {
            holder.txt_mst_paket_sms_keterangan.setVisibility(View.GONE);
            holder.txt_mst_paket_sms_keterangan.setText(model.getMst_paket_sms_keterangan());
        }

        holder.txt_mst_paket_sms_poin.setText(model.getMst_paket_sms_poin() + " Poin");

        //STATUS TIDAK AKTIF
        if (model.getMst_paket_sms_status().equals("1")) {
            holder.btn_paket_sms.setCardBackgroundColor(mContext.getResources().getColor(R.color.gray));
            holder.linear_notasi.setVisibility(View.GONE);
        } else {
            //STATUS AKTIF
            holder.btn_paket_sms.setCardBackgroundColor(mContext.getResources().getColor(R.color.putih));

            //CEK NOTASI JIKA STATUS AKTIF
            if (model.getMst_paket_sms_notasi().length() > 0) {
                holder.linear_notasi.setVisibility(View.VISIBLE);
                holder.txt_mst_paket_sms_notasi.setText(model.getMst_paket_sms_notasi());
            } else {
                holder.linear_notasi.setVisibility(View.GONE);
                holder.txt_mst_paket_sms_notasi.setText(model.getMst_paket_sms_notasi());
            }
        }

        holder.btn_paket_sms.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getMst_paket_sms_status().equals("0")) {
                    try {
                        Intent in = new Intent(mContext, PaketSmsRincianActivity.class);
                        in.putExtra("mst_paket_sms_kode", model.getMst_paket_sms_kode());
                        in.putExtra("trx_paket_sms_operator", model.getMst_paket_sms_operator());
                        in.putExtra("trx_paket_sms_nomor", str_nomor);
                        in.putExtra("trx_paket_sms_nama", model.getMst_paket_sms_nama());
                        in.putExtra("trx_paket_sms_keterangan", model.getMst_paket_sms_keterangan());
                        in.putExtra("trx_paket_sms_notasi", model.getMst_paket_sms_notasi());
                        in.putExtra("trx_paket_sms_poin", model.getMst_paket_sms_poin());
                        in.putExtra("trx_paket_sms_harga", model.getMst_paket_sms_harga());
                        in.putExtra("trx_paket_sms_admin", model.getMst_paket_sms_admin());
                        in.putExtra("trx_paket_sms_total", model.getMst_paket_sms_total());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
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

        CardView btn_paket_sms;
        TextView txt_mst_paket_sms_nama;
        TextView txt_mst_paket_sms_total;
        TextView txt_mst_paket_sms_keterangan;
        LinearLayout linear_notasi;
        TextView txt_mst_paket_sms_notasi;
        TextView txt_mst_paket_sms_poin;

        public Holder(View itemView) {
            super(itemView);
            btn_paket_sms = itemView.findViewById(R.id.btn_paket_sms);
            txt_mst_paket_sms_nama = itemView.findViewById(R.id.txt_mst_paket_sms_nama);
            txt_mst_paket_sms_total = itemView.findViewById(R.id.txt_mst_paket_sms_total);
            txt_mst_paket_sms_keterangan = itemView.findViewById(R.id.txt_mst_paket_sms_keterangan);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_mst_paket_sms_notasi = itemView.findViewById(R.id.txt_mst_paket_sms_notasi);
            txt_mst_paket_sms_poin = itemView.findViewById(R.id.txt_mst_paket_sms_poin);
        }
    }


}
