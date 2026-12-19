package com.wakafcorner.pro.DompetDigital.DokuActivity.DokuPilihan;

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
import com.wakafcorner.pro.DompetDigital.DokuActivity.DokuRincianActivity;
import com.wakafcorner.pro.R;

import java.util.List;

public class DokuPilihanAdapter extends RecyclerView.Adapter<DokuPilihanAdapter.Holder> {

    private List<DokuPilihanModel> mListData;
    private Context mContext;
    String str_nomor;

    public DokuPilihanAdapter(List<DokuPilihanModel> mListData, Context mContext, String str_nomor) {
        this.mListData = mListData;
        this.mContext = mContext;
        this.str_nomor = str_nomor;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_pilihan_doku, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final DokuPilihanModel model = mListData.get(position);


        holder.txt_mst_doku_nama.setText(model.getMst_doku_nama());
        holder.txt_mst_doku_total.setText("Rp " + model.getMst_doku_total());

        if (model.getMst_doku_keterangan().length() > 0) {
            holder.txt_mst_doku_keterangan.setVisibility(View.VISIBLE);
            holder.txt_mst_doku_keterangan.setText(model.getMst_doku_keterangan());
        } else {
            holder.txt_mst_doku_keterangan.setVisibility(View.GONE);
            holder.txt_mst_doku_keterangan.setText(model.getMst_doku_keterangan());
        }

        holder.txt_mst_doku_poin.setText(model.getMst_doku_poin() + " Poin");

        //STATUS TIDAK AKTIF
        if (model.getMst_doku_status().equals("1")) {
            holder.btn_doku.setCardBackgroundColor(mContext.getResources().getColor(R.color.gray));
            holder.linear_notasi.setVisibility(View.GONE);
        } else {
            //STATUS AKTIF
            holder.btn_doku.setCardBackgroundColor(mContext.getResources().getColor(R.color.putih));

            //CEK NOTASI JIKA STATUS AKTIF
            if (model.getMst_doku_notasi().length() > 0) {
                holder.linear_notasi.setVisibility(View.VISIBLE);
                holder.txt_mst_doku_notasi.setText(model.getMst_doku_notasi());
            } else {
                holder.linear_notasi.setVisibility(View.GONE);
                holder.txt_mst_doku_notasi.setText(model.getMst_doku_notasi());
            }
        }

        holder.btn_doku.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getMst_doku_status().equals("0")) {
                    try {
                        Intent in = new Intent(mContext, DokuRincianActivity.class);
                        in.putExtra("mst_doku_kode", model.getMst_doku_kode());
                        in.putExtra("trx_doku_nomor", str_nomor);
                        in.putExtra("trx_doku_nama", model.getMst_doku_nama());
                        in.putExtra("trx_doku_keterangan", model.getMst_doku_keterangan());
                        in.putExtra("trx_doku_notasi", model.getMst_doku_notasi());
                        in.putExtra("trx_doku_poin", model.getMst_doku_poin());
                        in.putExtra("trx_doku_harga", model.getMst_doku_harga());
                        in.putExtra("trx_doku_admin", model.getMst_doku_admin());
                        in.putExtra("trx_doku_total", model.getMst_doku_total());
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

        CardView btn_doku;
        TextView txt_mst_doku_nama;
        TextView txt_mst_doku_total;
        TextView txt_mst_doku_keterangan;
        LinearLayout linear_notasi;
        TextView txt_mst_doku_notasi;
        TextView txt_mst_doku_poin;

        public Holder(View itemView) {
            super(itemView);
            btn_doku = itemView.findViewById(R.id.btn_doku);
            txt_mst_doku_nama = itemView.findViewById(R.id.txt_mst_doku_nama);
            txt_mst_doku_total = itemView.findViewById(R.id.txt_mst_doku_total);
            txt_mst_doku_keterangan = itemView.findViewById(R.id.txt_mst_doku_keterangan);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_mst_doku_notasi = itemView.findViewById(R.id.txt_mst_doku_notasi);
            txt_mst_doku_poin = itemView.findViewById(R.id.txt_mst_doku_poin);
        }
    }


}
