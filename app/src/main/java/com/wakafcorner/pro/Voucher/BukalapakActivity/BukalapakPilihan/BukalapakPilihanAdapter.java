package com.wakafcorner.pro.Voucher.BukalapakActivity.BukalapakPilihan;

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
import com.wakafcorner.pro.Voucher.BukalapakActivity.BukalapakRincianActivity;
import com.wakafcorner.pro.R;

import java.util.List;

public class BukalapakPilihanAdapter extends RecyclerView.Adapter<BukalapakPilihanAdapter.Holder> {

    private List<BukalapakPilihanModel> mListData;
    private Context mContext;
    String str_nomor;

    public BukalapakPilihanAdapter(List<BukalapakPilihanModel> mListData, Context mContext, String str_nomor) {
        this.mListData = mListData;
        this.mContext = mContext;
        this.str_nomor = str_nomor;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_pilihan_bukalapak, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final BukalapakPilihanModel model = mListData.get(position);


        holder.txt_mst_bukalapak_nama.setText(model.getMst_bukalapak_nama());
        holder.txt_mst_bukalapak_total.setText("Rp " + model.getMst_bukalapak_total());

        if (model.getMst_bukalapak_keterangan().length() > 0) {
            holder.txt_mst_bukalapak_keterangan.setVisibility(View.VISIBLE);
            holder.txt_mst_bukalapak_keterangan.setText(model.getMst_bukalapak_keterangan());
        } else {
            holder.txt_mst_bukalapak_keterangan.setVisibility(View.GONE);
            holder.txt_mst_bukalapak_keterangan.setText(model.getMst_bukalapak_keterangan());
        }

        holder.txt_mst_bukalapak_poin.setText(model.getMst_bukalapak_poin() + " Poin");

        //STATUS TIDAK AKTIF
        if (model.getMst_bukalapak_status().equals("1")) {
            holder.btn_bukalapak.setCardBackgroundColor(mContext.getResources().getColor(R.color.gray));
            holder.linear_notasi.setVisibility(View.GONE);
        } else {
            //STATUS AKTIF
            holder.btn_bukalapak.setCardBackgroundColor(mContext.getResources().getColor(R.color.putih));

            //CEK NOTASI JIKA STATUS AKTIF
            if (model.getMst_bukalapak_notasi().length() > 0) {
                holder.linear_notasi.setVisibility(View.VISIBLE);
                holder.txt_mst_bukalapak_notasi.setText(model.getMst_bukalapak_notasi());
            } else {
                holder.linear_notasi.setVisibility(View.GONE);
                holder.txt_mst_bukalapak_notasi.setText(model.getMst_bukalapak_notasi());
            }
        }

        holder.btn_bukalapak.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getMst_bukalapak_status().equals("0")) {
                    try {
                        Intent in = new Intent(mContext, BukalapakRincianActivity.class);
                        in.putExtra("mst_bukalapak_kode", model.getMst_bukalapak_kode());
                        in.putExtra("trx_bukalapak_nomor", str_nomor);
                        in.putExtra("trx_bukalapak_nama", model.getMst_bukalapak_nama());
                        in.putExtra("trx_bukalapak_keterangan", model.getMst_bukalapak_keterangan());
                        in.putExtra("trx_bukalapak_notasi", model.getMst_bukalapak_notasi());
                        in.putExtra("trx_bukalapak_poin", model.getMst_bukalapak_poin());
                        in.putExtra("trx_bukalapak_harga", model.getMst_bukalapak_harga());
                        in.putExtra("trx_bukalapak_admin", model.getMst_bukalapak_admin());
                        in.putExtra("trx_bukalapak_total", model.getMst_bukalapak_total());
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

        CardView btn_bukalapak;
        TextView txt_mst_bukalapak_nama;
        TextView txt_mst_bukalapak_total;
        TextView txt_mst_bukalapak_keterangan;
        LinearLayout linear_notasi;
        TextView txt_mst_bukalapak_notasi;
        TextView txt_mst_bukalapak_poin;

        public Holder(View itemView) {
            super(itemView);
            btn_bukalapak = itemView.findViewById(R.id.btn_bukalapak);
            txt_mst_bukalapak_nama = itemView.findViewById(R.id.txt_mst_bukalapak_nama);
            txt_mst_bukalapak_total = itemView.findViewById(R.id.txt_mst_bukalapak_total);
            txt_mst_bukalapak_keterangan = itemView.findViewById(R.id.txt_mst_bukalapak_keterangan);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_mst_bukalapak_notasi = itemView.findViewById(R.id.txt_mst_bukalapak_notasi);
            txt_mst_bukalapak_poin = itemView.findViewById(R.id.txt_mst_bukalapak_poin);
        }
    }


}
