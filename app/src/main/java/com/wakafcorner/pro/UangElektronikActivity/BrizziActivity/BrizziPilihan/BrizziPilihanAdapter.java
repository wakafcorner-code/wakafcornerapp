package com.wakafcorner.pro.UangElektronikActivity.BrizziActivity.BrizziPilihan;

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
import com.wakafcorner.pro.UangElektronikActivity.BrizziActivity.BrizziRincianActivity;
import com.wakafcorner.pro.R;

import java.util.List;

public class BrizziPilihanAdapter extends RecyclerView.Adapter<BrizziPilihanAdapter.Holder> {

    private List<BrizziPilihanModel> mListData;
    private Context mContext;
    String str_nomor;

    public BrizziPilihanAdapter(List<BrizziPilihanModel> mListData, Context mContext, String str_nomor) {
        this.mListData = mListData;
        this.mContext = mContext;
        this.str_nomor = str_nomor;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_pilihan_brizzi, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final BrizziPilihanModel model = mListData.get(position);


        holder.txt_mst_brizzi_nama.setText(model.getMst_brizzi_nama());
        holder.txt_mst_brizzi_total.setText("Rp " + model.getMst_brizzi_total());

        if (model.getMst_brizzi_keterangan().length() > 0) {
            holder.txt_mst_brizzi_keterangan.setVisibility(View.VISIBLE);
            holder.txt_mst_brizzi_keterangan.setText(model.getMst_brizzi_keterangan());
        } else {
            holder.txt_mst_brizzi_keterangan.setVisibility(View.GONE);
            holder.txt_mst_brizzi_keterangan.setText(model.getMst_brizzi_keterangan());
        }

        holder.txt_mst_brizzi_poin.setText(model.getMst_brizzi_poin() + " Poin");

        //STATUS TIDAK AKTIF
        if (model.getMst_brizzi_status().equals("1")) {
            holder.btn_brizzi.setCardBackgroundColor(mContext.getResources().getColor(R.color.gray));
            holder.linear_notasi.setVisibility(View.GONE);
        } else {
            //STATUS AKTIF
            holder.btn_brizzi.setCardBackgroundColor(mContext.getResources().getColor(R.color.putih));

            //CEK NOTASI JIKA STATUS AKTIF
            if (model.getMst_brizzi_notasi().length() > 0) {
                holder.linear_notasi.setVisibility(View.VISIBLE);
                holder.txt_mst_brizzi_notasi.setText(model.getMst_brizzi_notasi());
            } else {
                holder.linear_notasi.setVisibility(View.GONE);
                holder.txt_mst_brizzi_notasi.setText(model.getMst_brizzi_notasi());
            }
        }

        holder.btn_brizzi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getMst_brizzi_status().equals("0")) {
                    try {
                        Intent in = new Intent(mContext, BrizziRincianActivity.class);
                        in.putExtra("mst_brizzi_kode", model.getMst_brizzi_kode());
                        in.putExtra("trx_brizzi_nomor", str_nomor);
                        in.putExtra("trx_brizzi_nama", model.getMst_brizzi_nama());
                        in.putExtra("trx_brizzi_keterangan", model.getMst_brizzi_keterangan());
                        in.putExtra("trx_brizzi_notasi", model.getMst_brizzi_notasi());
                        in.putExtra("trx_brizzi_poin", model.getMst_brizzi_poin());
                        in.putExtra("trx_brizzi_harga", model.getMst_brizzi_harga());
                        in.putExtra("trx_brizzi_admin", model.getMst_brizzi_admin());
                        in.putExtra("trx_brizzi_total", model.getMst_brizzi_total());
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

        CardView btn_brizzi;
        TextView txt_mst_brizzi_nama;
        TextView txt_mst_brizzi_total;
        TextView txt_mst_brizzi_keterangan;
        LinearLayout linear_notasi;
        TextView txt_mst_brizzi_notasi;
        TextView txt_mst_brizzi_poin;

        public Holder(View itemView) {
            super(itemView);
            btn_brizzi = itemView.findViewById(R.id.btn_brizzi);
            txt_mst_brizzi_nama = itemView.findViewById(R.id.txt_mst_brizzi_nama);
            txt_mst_brizzi_total = itemView.findViewById(R.id.txt_mst_brizzi_total);
            txt_mst_brizzi_keterangan = itemView.findViewById(R.id.txt_mst_brizzi_keterangan);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_mst_brizzi_notasi = itemView.findViewById(R.id.txt_mst_brizzi_notasi);
            txt_mst_brizzi_poin = itemView.findViewById(R.id.txt_mst_brizzi_poin);
        }
    }


}
