package com.wakafcorner.pro.DompetDigital.MaximActivity.MaximPilihan;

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
import com.wakafcorner.pro.DompetDigital.MaximActivity.MaximRincianActivity;
import com.wakafcorner.pro.R;

import java.util.List;

public class MaximPilihanAdapter extends RecyclerView.Adapter<MaximPilihanAdapter.Holder> {

    private List<MaximPilihanModel> mListData;
    private Context mContext;
    String str_nomor;

    public MaximPilihanAdapter(List<MaximPilihanModel> mListData, Context mContext, String str_nomor) {
        this.mListData = mListData;
        this.mContext = mContext;
        this.str_nomor = str_nomor;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_pilihan_maxim, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final MaximPilihanModel model = mListData.get(position);


        holder.txt_mst_maxim_nama.setText(model.getMst_maxim_nama());
        holder.txt_mst_maxim_total.setText("Rp " + model.getMst_maxim_total());

        if (model.getMst_maxim_keterangan().length() > 0) {
            holder.txt_mst_maxim_keterangan.setVisibility(View.VISIBLE);
            holder.txt_mst_maxim_keterangan.setText(model.getMst_maxim_keterangan());
        } else {
            holder.txt_mst_maxim_keterangan.setVisibility(View.GONE);
            holder.txt_mst_maxim_keterangan.setText(model.getMst_maxim_keterangan());
        }

        holder.txt_mst_maxim_poin.setText(model.getMst_maxim_poin() + " Poin");

        //STATUS TIDAK AKTIF
        if (model.getMst_maxim_status().equals("1")) {
            holder.btn_maxim.setCardBackgroundColor(mContext.getResources().getColor(R.color.gray));
            holder.linear_notasi.setVisibility(View.GONE);
        } else {
            //STATUS AKTIF
            holder.btn_maxim.setCardBackgroundColor(mContext.getResources().getColor(R.color.putih));

            //CEK NOTASI JIKA STATUS AKTIF
            if (model.getMst_maxim_notasi().length() > 0) {
                holder.linear_notasi.setVisibility(View.VISIBLE);
                holder.txt_mst_maxim_notasi.setText(model.getMst_maxim_notasi());
            } else {
                holder.linear_notasi.setVisibility(View.GONE);
                holder.txt_mst_maxim_notasi.setText(model.getMst_maxim_notasi());
            }
        }

        holder.btn_maxim.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getMst_maxim_status().equals("0")) {
                    try {
                        Intent in = new Intent(mContext, MaximRincianActivity.class);
                        in.putExtra("mst_maxim_kode", model.getMst_maxim_kode());
                        in.putExtra("trx_maxim_nomor", str_nomor);
                        in.putExtra("trx_maxim_nama", model.getMst_maxim_nama());
                        in.putExtra("trx_maxim_keterangan", model.getMst_maxim_keterangan());
                        in.putExtra("trx_maxim_notasi", model.getMst_maxim_notasi());
                        in.putExtra("trx_maxim_poin", model.getMst_maxim_poin());
                        in.putExtra("trx_maxim_harga", model.getMst_maxim_harga());
                        in.putExtra("trx_maxim_admin", model.getMst_maxim_admin());
                        in.putExtra("trx_maxim_total", model.getMst_maxim_total());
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

        CardView btn_maxim;
        TextView txt_mst_maxim_nama;
        TextView txt_mst_maxim_total;
        TextView txt_mst_maxim_keterangan;
        LinearLayout linear_notasi;
        TextView txt_mst_maxim_notasi;
        TextView txt_mst_maxim_poin;

        public Holder(View itemView) {
            super(itemView);
            btn_maxim = itemView.findViewById(R.id.btn_maxim);
            txt_mst_maxim_nama = itemView.findViewById(R.id.txt_mst_maxim_nama);
            txt_mst_maxim_total = itemView.findViewById(R.id.txt_mst_maxim_total);
            txt_mst_maxim_keterangan = itemView.findViewById(R.id.txt_mst_maxim_keterangan);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_mst_maxim_notasi = itemView.findViewById(R.id.txt_mst_maxim_notasi);
            txt_mst_maxim_poin = itemView.findViewById(R.id.txt_mst_maxim_poin);
        }
    }


}
