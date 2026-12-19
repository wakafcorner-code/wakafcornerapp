package com.wakafcorner.pro.Voucher.SmartfrenActivity.SmartfrenPilihan;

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
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.Voucher.SmartfrenActivity.SmartfrenRincianActivity;

import java.util.List;

public class SmartfrenPilihanAdapter extends RecyclerView.Adapter<SmartfrenPilihanAdapter.Holder> {

    private List<SmartfrenPilihanModel> mListData;
    private Context mContext;
    String str_nomor;

    public SmartfrenPilihanAdapter(List<SmartfrenPilihanModel> mListData, Context mContext, String str_nomor) {
        this.mListData = mListData;
        this.mContext = mContext;
        this.str_nomor = str_nomor;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_pilihan_smartfren, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final SmartfrenPilihanModel model = mListData.get(position);


        holder.txt_mst_voucher_smartfren_nama.setText(model.getMst_voucher_smartfren_nama());
        holder.txt_mst_voucher_smartfren_total.setText("Rp " + model.getMst_voucher_smartfren_total());

        if (model.getMst_voucher_smartfren_keterangan().length() > 0) {
            holder.txt_mst_voucher_smartfren_keterangan.setVisibility(View.VISIBLE);
            holder.txt_mst_voucher_smartfren_keterangan.setText(model.getMst_voucher_smartfren_keterangan());
        } else {
            holder.txt_mst_voucher_smartfren_keterangan.setVisibility(View.GONE);
            holder.txt_mst_voucher_smartfren_keterangan.setText(model.getMst_voucher_smartfren_keterangan());
        }

        holder.txt_mst_voucher_smartfren_poin.setText(model.getMst_voucher_smartfren_poin() + " Poin");

        //STATUS TIDAK AKTIF
        if (model.getMst_voucher_smartfren_status().equals("1")) {
            holder.btn_voucher_smartfren.setCardBackgroundColor(mContext.getResources().getColor(R.color.gray));
            holder.linear_notasi.setVisibility(View.GONE);
        } else {
            //STATUS AKTIF
            holder.btn_voucher_smartfren.setCardBackgroundColor(mContext.getResources().getColor(R.color.putih));

            //CEK NOTASI JIKA STATUS AKTIF
            if (model.getMst_voucher_smartfren_notasi().length() > 0) {
                holder.linear_notasi.setVisibility(View.VISIBLE);
                holder.txt_mst_voucher_smartfren_notasi.setText(model.getMst_voucher_smartfren_notasi());
            } else {
                holder.linear_notasi.setVisibility(View.GONE);
                holder.txt_mst_voucher_smartfren_notasi.setText(model.getMst_voucher_smartfren_notasi());
            }
        }

        holder.btn_voucher_smartfren.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getMst_voucher_smartfren_status().equals("0")) {
                    try {
                        Intent in = new Intent(mContext, SmartfrenRincianActivity.class);
                        in.putExtra("mst_voucher_smartfren_kode", model.getMst_voucher_smartfren_kode());
                        in.putExtra("trx_voucher_smartfren_kategori", model.getMst_voucher_smartfren_kategori());
                        in.putExtra("trx_voucher_smartfren_nomor", str_nomor);
                        in.putExtra("trx_voucher_smartfren_nama", model.getMst_voucher_smartfren_nama());
                        in.putExtra("trx_voucher_smartfren_keterangan", model.getMst_voucher_smartfren_keterangan());
                        in.putExtra("trx_voucher_smartfren_notasi", model.getMst_voucher_smartfren_notasi());
                        in.putExtra("trx_voucher_smartfren_poin", model.getMst_voucher_smartfren_poin());
                        in.putExtra("trx_voucher_smartfren_harga", model.getMst_voucher_smartfren_harga());
                        in.putExtra("trx_voucher_smartfren_admin", model.getMst_voucher_smartfren_admin());
                        in.putExtra("trx_voucher_smartfren_total", model.getMst_voucher_smartfren_total());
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

        CardView btn_voucher_smartfren;
        TextView txt_mst_voucher_smartfren_nama;
        TextView txt_mst_voucher_smartfren_total;
        TextView txt_mst_voucher_smartfren_keterangan;
        LinearLayout linear_notasi;
        TextView txt_mst_voucher_smartfren_notasi;
        TextView txt_mst_voucher_smartfren_poin;

        public Holder(View itemView) {
            super(itemView);
            btn_voucher_smartfren = itemView.findViewById(R.id.btn_voucher_smartfren);
            txt_mst_voucher_smartfren_nama = itemView.findViewById(R.id.txt_mst_voucher_smartfren_nama);
            txt_mst_voucher_smartfren_total = itemView.findViewById(R.id.txt_mst_voucher_smartfren_total);
            txt_mst_voucher_smartfren_keterangan = itemView.findViewById(R.id.txt_mst_voucher_smartfren_keterangan);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_mst_voucher_smartfren_notasi = itemView.findViewById(R.id.txt_mst_voucher_smartfren_notasi);
            txt_mst_voucher_smartfren_poin = itemView.findViewById(R.id.txt_mst_voucher_smartfren_poin);
        }
    }


}
