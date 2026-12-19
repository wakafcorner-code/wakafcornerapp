package com.wakafcorner.pro.UangElektronikActivity.TapcashActivity.TapcashPilihan;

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
import com.wakafcorner.pro.UangElektronikActivity.TapcashActivity.TapcashRincianActivity;
import com.wakafcorner.pro.R;

import java.util.List;

public class TapcashPilihanAdapter extends RecyclerView.Adapter<TapcashPilihanAdapter.Holder> {

    private List<TapcashPilihanModel> mListData;
    private Context mContext;
    String str_nomor;

    public TapcashPilihanAdapter(List<TapcashPilihanModel> mListData, Context mContext, String str_nomor) {
        this.mListData = mListData;
        this.mContext = mContext;
        this.str_nomor = str_nomor;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_pilihan_tapcash, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final TapcashPilihanModel model = mListData.get(position);


        holder.txt_mst_tapcash_nama.setText(model.getMst_tapcash_nama());
        holder.txt_mst_tapcash_total.setText("Rp " + model.getMst_tapcash_total());

        if (model.getMst_tapcash_keterangan().length() > 0) {
            holder.txt_mst_tapcash_keterangan.setVisibility(View.VISIBLE);
            holder.txt_mst_tapcash_keterangan.setText(model.getMst_tapcash_keterangan());
        } else {
            holder.txt_mst_tapcash_keterangan.setVisibility(View.GONE);
            holder.txt_mst_tapcash_keterangan.setText(model.getMst_tapcash_keterangan());
        }

        holder.txt_mst_tapcash_poin.setText(model.getMst_tapcash_poin() + " Poin");

        //STATUS TIDAK AKTIF
        if (model.getMst_tapcash_status().equals("1")) {
            holder.btn_tapcash.setCardBackgroundColor(mContext.getResources().getColor(R.color.gray));
            holder.linear_notasi.setVisibility(View.GONE);
        } else {
            //STATUS AKTIF
            holder.btn_tapcash.setCardBackgroundColor(mContext.getResources().getColor(R.color.putih));

            //CEK NOTASI JIKA STATUS AKTIF
            if (model.getMst_tapcash_notasi().length() > 0) {
                holder.linear_notasi.setVisibility(View.VISIBLE);
                holder.txt_mst_tapcash_notasi.setText(model.getMst_tapcash_notasi());
            } else {
                holder.linear_notasi.setVisibility(View.GONE);
                holder.txt_mst_tapcash_notasi.setText(model.getMst_tapcash_notasi());
            }
        }

        holder.btn_tapcash.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getMst_tapcash_status().equals("0")) {
                    try {
                        Intent in = new Intent(mContext, TapcashRincianActivity.class);
                        in.putExtra("mst_tapcash_kode", model.getMst_tapcash_kode());
                        in.putExtra("trx_tapcash_nomor", str_nomor);
                        in.putExtra("trx_tapcash_nama", model.getMst_tapcash_nama());
                        in.putExtra("trx_tapcash_keterangan", model.getMst_tapcash_keterangan());
                        in.putExtra("trx_tapcash_notasi", model.getMst_tapcash_notasi());
                        in.putExtra("trx_tapcash_poin", model.getMst_tapcash_poin());
                        in.putExtra("trx_tapcash_harga", model.getMst_tapcash_harga());
                        in.putExtra("trx_tapcash_admin", model.getMst_tapcash_admin());
                        in.putExtra("trx_tapcash_total", model.getMst_tapcash_total());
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

        CardView btn_tapcash;
        TextView txt_mst_tapcash_nama;
        TextView txt_mst_tapcash_total;
        TextView txt_mst_tapcash_keterangan;
        LinearLayout linear_notasi;
        TextView txt_mst_tapcash_notasi;
        TextView txt_mst_tapcash_poin;

        public Holder(View itemView) {
            super(itemView);
            btn_tapcash = itemView.findViewById(R.id.btn_tapcash);
            txt_mst_tapcash_nama = itemView.findViewById(R.id.txt_mst_tapcash_nama);
            txt_mst_tapcash_total = itemView.findViewById(R.id.txt_mst_tapcash_total);
            txt_mst_tapcash_keterangan = itemView.findViewById(R.id.txt_mst_tapcash_keterangan);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_mst_tapcash_notasi = itemView.findViewById(R.id.txt_mst_tapcash_notasi);
            txt_mst_tapcash_poin = itemView.findViewById(R.id.txt_mst_tapcash_poin);
        }
    }


}
