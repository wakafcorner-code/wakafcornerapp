package com.wakafcorner.pro.Voucher.ByuActivity.ByuPilihan;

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
import com.wakafcorner.pro.Voucher.ByuActivity.ByuRincianActivity;

import java.util.List;

public class ByuPilihanAdapter extends RecyclerView.Adapter<ByuPilihanAdapter.Holder> {

    private List<ByuPilihanModel> mListData;
    private Context mContext;
    String str_nomor;

    public ByuPilihanAdapter(List<ByuPilihanModel> mListData, Context mContext, String str_nomor) {
        this.mListData = mListData;
        this.mContext = mContext;
        this.str_nomor = str_nomor;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_pilihan_byu, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final ByuPilihanModel model = mListData.get(position);


        holder.txt_mst_voucher_byu_nama.setText(model.getMst_voucher_byu_nama());
        holder.txt_mst_voucher_byu_total.setText("Rp " + model.getMst_voucher_byu_total());

        if (model.getMst_voucher_byu_keterangan().length() > 0) {
            holder.txt_mst_voucher_byu_keterangan.setVisibility(View.VISIBLE);
            holder.txt_mst_voucher_byu_keterangan.setText(model.getMst_voucher_byu_keterangan());
        } else {
            holder.txt_mst_voucher_byu_keterangan.setVisibility(View.GONE);
            holder.txt_mst_voucher_byu_keterangan.setText(model.getMst_voucher_byu_keterangan());
        }

        holder.txt_mst_voucher_byu_poin.setText(model.getMst_voucher_byu_poin() + " Poin");

        //STATUS TIDAK AKTIF
        if (model.getMst_voucher_byu_status().equals("1")) {
            holder.btn_voucher_byu.setCardBackgroundColor(mContext.getResources().getColor(R.color.gray));
            holder.linear_notasi.setVisibility(View.GONE);
        } else {
            //STATUS AKTIF
            holder.btn_voucher_byu.setCardBackgroundColor(mContext.getResources().getColor(R.color.putih));

            //CEK NOTASI JIKA STATUS AKTIF
            if (model.getMst_voucher_byu_notasi().length() > 0) {
                holder.linear_notasi.setVisibility(View.VISIBLE);
                holder.txt_mst_voucher_byu_notasi.setText(model.getMst_voucher_byu_notasi());
            } else {
                holder.linear_notasi.setVisibility(View.GONE);
                holder.txt_mst_voucher_byu_notasi.setText(model.getMst_voucher_byu_notasi());
            }
        }

        holder.btn_voucher_byu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getMst_voucher_byu_status().equals("0")) {
                    try {
                        Intent in = new Intent(mContext, ByuRincianActivity.class);
                        in.putExtra("mst_voucher_byu_kode", model.getMst_voucher_byu_kode());
                        in.putExtra("trx_voucher_byu_kategori", model.getMst_voucher_byu_kategori());
                        in.putExtra("trx_voucher_byu_nomor", str_nomor);
                        in.putExtra("trx_voucher_byu_nama", model.getMst_voucher_byu_nama());
                        in.putExtra("trx_voucher_byu_keterangan", model.getMst_voucher_byu_keterangan());
                        in.putExtra("trx_voucher_byu_notasi", model.getMst_voucher_byu_notasi());
                        in.putExtra("trx_voucher_byu_poin", model.getMst_voucher_byu_poin());
                        in.putExtra("trx_voucher_byu_harga", model.getMst_voucher_byu_harga());
                        in.putExtra("trx_voucher_byu_admin", model.getMst_voucher_byu_admin());
                        in.putExtra("trx_voucher_byu_total", model.getMst_voucher_byu_total());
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

        CardView btn_voucher_byu;
        TextView txt_mst_voucher_byu_nama;
        TextView txt_mst_voucher_byu_total;
        TextView txt_mst_voucher_byu_keterangan;
        LinearLayout linear_notasi;
        TextView txt_mst_voucher_byu_notasi;
        TextView txt_mst_voucher_byu_poin;

        public Holder(View itemView) {
            super(itemView);
            btn_voucher_byu = itemView.findViewById(R.id.btn_voucher_byu);
            txt_mst_voucher_byu_nama = itemView.findViewById(R.id.txt_mst_voucher_byu_nama);
            txt_mst_voucher_byu_total = itemView.findViewById(R.id.txt_mst_voucher_byu_total);
            txt_mst_voucher_byu_keterangan = itemView.findViewById(R.id.txt_mst_voucher_byu_keterangan);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_mst_voucher_byu_notasi = itemView.findViewById(R.id.txt_mst_voucher_byu_notasi);
            txt_mst_voucher_byu_poin = itemView.findViewById(R.id.txt_mst_voucher_byu_poin);
        }
    }


}
