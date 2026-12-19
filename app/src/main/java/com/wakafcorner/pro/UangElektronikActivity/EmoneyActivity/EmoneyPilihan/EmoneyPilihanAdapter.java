package com.wakafcorner.pro.UangElektronikActivity.EmoneyActivity.EmoneyPilihan;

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
import com.wakafcorner.pro.UangElektronikActivity.EmoneyActivity.EmoneyRincianActivity;
import com.wakafcorner.pro.R;

import java.util.List;

public class EmoneyPilihanAdapter extends RecyclerView.Adapter<EmoneyPilihanAdapter.Holder> {

    private List<EmoneyPilihanModel> mListData;
    private Context mContext;
    String str_nomor;

    public EmoneyPilihanAdapter(List<EmoneyPilihanModel> mListData, Context mContext, String str_nomor) {
        this.mListData = mListData;
        this.mContext = mContext;
        this.str_nomor = str_nomor;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_pilihan_emoney, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final EmoneyPilihanModel model = mListData.get(position);


        holder.txt_mst_emoney_nama.setText(model.getMst_emoney_nama());
        holder.txt_mst_emoney_total.setText("Rp " + model.getMst_emoney_total());

        if (model.getMst_emoney_keterangan().length() > 0) {
            holder.txt_mst_emoney_keterangan.setVisibility(View.VISIBLE);
            holder.txt_mst_emoney_keterangan.setText(model.getMst_emoney_keterangan());
        } else {
            holder.txt_mst_emoney_keterangan.setVisibility(View.GONE);
            holder.txt_mst_emoney_keterangan.setText(model.getMst_emoney_keterangan());
        }

        holder.txt_mst_emoney_poin.setText(model.getMst_emoney_poin() + " Poin");

        //STATUS TIDAK AKTIF
        if (model.getMst_emoney_status().equals("1")) {
            holder.btn_emoney.setCardBackgroundColor(mContext.getResources().getColor(R.color.gray));
            holder.linear_notasi.setVisibility(View.GONE);
        } else {
            //STATUS AKTIF
            holder.btn_emoney.setCardBackgroundColor(mContext.getResources().getColor(R.color.putih));

            //CEK NOTASI JIKA STATUS AKTIF
            if (model.getMst_emoney_notasi().length() > 0) {
                holder.linear_notasi.setVisibility(View.VISIBLE);
                holder.txt_mst_emoney_notasi.setText(model.getMst_emoney_notasi());
            } else {
                holder.linear_notasi.setVisibility(View.GONE);
                holder.txt_mst_emoney_notasi.setText(model.getMst_emoney_notasi());
            }
        }

        holder.btn_emoney.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getMst_emoney_status().equals("0")) {
                    try {
                        Intent in = new Intent(mContext, EmoneyRincianActivity.class);
                        in.putExtra("mst_emoney_kode", model.getMst_emoney_kode());
                        in.putExtra("trx_emoney_nomor", str_nomor);
                        in.putExtra("trx_emoney_nama", model.getMst_emoney_nama());
                        in.putExtra("trx_emoney_keterangan", model.getMst_emoney_keterangan());
                        in.putExtra("trx_emoney_notasi", model.getMst_emoney_notasi());
                        in.putExtra("trx_emoney_poin", model.getMst_emoney_poin());
                        in.putExtra("trx_emoney_harga", model.getMst_emoney_harga());
                        in.putExtra("trx_emoney_admin", model.getMst_emoney_admin());
                        in.putExtra("trx_emoney_total", model.getMst_emoney_total());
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

        CardView btn_emoney;
        TextView txt_mst_emoney_nama;
        TextView txt_mst_emoney_total;
        TextView txt_mst_emoney_keterangan;
        LinearLayout linear_notasi;
        TextView txt_mst_emoney_notasi;
        TextView txt_mst_emoney_poin;

        public Holder(View itemView) {
            super(itemView);
            btn_emoney = itemView.findViewById(R.id.btn_emoney);
            txt_mst_emoney_nama = itemView.findViewById(R.id.txt_mst_emoney_nama);
            txt_mst_emoney_total = itemView.findViewById(R.id.txt_mst_emoney_total);
            txt_mst_emoney_keterangan = itemView.findViewById(R.id.txt_mst_emoney_keterangan);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_mst_emoney_notasi = itemView.findViewById(R.id.txt_mst_emoney_notasi);
            txt_mst_emoney_poin = itemView.findViewById(R.id.txt_mst_emoney_poin);
        }
    }


}
