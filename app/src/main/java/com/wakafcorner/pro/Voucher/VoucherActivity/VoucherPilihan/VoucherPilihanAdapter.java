package com.wakafcorner.pro.Voucher.VoucherActivity.VoucherPilihan;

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
import com.wakafcorner.pro.Voucher.VoucherActivity.VoucherRincianActivity;

import java.util.List;

public class VoucherPilihanAdapter extends RecyclerView.Adapter<VoucherPilihanAdapter.Holder> {

    private List<VoucherPilihanModel> mListData;
    private Context mContext;
    String str_nomor;

    public VoucherPilihanAdapter(List<VoucherPilihanModel> mListData, Context mContext, String str_nomor) {
        this.mListData = mListData;
        this.mContext = mContext;
        this.str_nomor = str_nomor;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_pilihan_voucher, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final VoucherPilihanModel model = mListData.get(position);


        holder.txt_mst_voucher_lainnya_nama.setText(model.getMst_voucher_lainnya_nama());
        holder.txt_mst_voucher_lainnya_total.setText("Rp " + model.getMst_voucher_lainnya_total());

        if (model.getMst_voucher_lainnya_keterangan().length() > 0) {
            holder.txt_mst_voucher_lainnya_keterangan.setVisibility(View.VISIBLE);
            holder.txt_mst_voucher_lainnya_keterangan.setText(model.getMst_voucher_lainnya_keterangan());
        } else {
            holder.txt_mst_voucher_lainnya_keterangan.setVisibility(View.GONE);
            holder.txt_mst_voucher_lainnya_keterangan.setText(model.getMst_voucher_lainnya_keterangan());
        }

        holder.txt_mst_voucher_lainnya_poin.setText(model.getMst_voucher_lainnya_poin() + " Poin");

        //STATUS TIDAK AKTIF
        if (model.getMst_voucher_lainnya_status().equals("1")) {
            holder.btn_voucher_lainnya.setCardBackgroundColor(mContext.getResources().getColor(R.color.gray));
            holder.linear_notasi.setVisibility(View.GONE);
        } else {
            //STATUS AKTIF
            holder.btn_voucher_lainnya.setCardBackgroundColor(mContext.getResources().getColor(R.color.putih));

            //CEK NOTASI JIKA STATUS AKTIF
            if (model.getMst_voucher_lainnya_notasi().length() > 0) {
                holder.linear_notasi.setVisibility(View.VISIBLE);
                holder.txt_mst_voucher_lainnya_notasi.setText(model.getMst_voucher_lainnya_notasi());
            } else {
                holder.linear_notasi.setVisibility(View.GONE);
                holder.txt_mst_voucher_lainnya_notasi.setText(model.getMst_voucher_lainnya_notasi());
            }
        }

        holder.btn_voucher_lainnya.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getMst_voucher_lainnya_status().equals("0")) {
                    try {
                        Intent in = new Intent(mContext, VoucherRincianActivity.class);
                        in.putExtra("mst_voucher_lainnya_kode", model.getMst_voucher_lainnya_kode());
                        in.putExtra("trx_voucher_lainnya_kategori", model.getMst_voucher_lainnya_kategori());
                        in.putExtra("trx_voucher_lainnya_nomor", str_nomor);
                        in.putExtra("trx_voucher_lainnya_nama", model.getMst_voucher_lainnya_nama());
                        in.putExtra("trx_voucher_lainnya_keterangan", model.getMst_voucher_lainnya_keterangan());
                        in.putExtra("trx_voucher_lainnya_notasi", model.getMst_voucher_lainnya_notasi());
                        in.putExtra("trx_voucher_lainnya_poin", model.getMst_voucher_lainnya_poin());
                        in.putExtra("trx_voucher_lainnya_harga", model.getMst_voucher_lainnya_harga());
                        in.putExtra("trx_voucher_lainnya_admin", model.getMst_voucher_lainnya_admin());
                        in.putExtra("trx_voucher_lainnya_total", model.getMst_voucher_lainnya_total());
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

        CardView btn_voucher_lainnya;
        TextView txt_mst_voucher_lainnya_nama;
        TextView txt_mst_voucher_lainnya_total;
        TextView txt_mst_voucher_lainnya_keterangan;
        LinearLayout linear_notasi;
        TextView txt_mst_voucher_lainnya_notasi;
        TextView txt_mst_voucher_lainnya_poin;

        public Holder(View itemView) {
            super(itemView);
            btn_voucher_lainnya = itemView.findViewById(R.id.btn_voucher_lainnya);
            txt_mst_voucher_lainnya_nama = itemView.findViewById(R.id.txt_mst_voucher_lainnya_nama);
            txt_mst_voucher_lainnya_total = itemView.findViewById(R.id.txt_mst_voucher_lainnya_total);
            txt_mst_voucher_lainnya_keterangan = itemView.findViewById(R.id.txt_mst_voucher_lainnya_keterangan);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_mst_voucher_lainnya_notasi = itemView.findViewById(R.id.txt_mst_voucher_lainnya_notasi);
            txt_mst_voucher_lainnya_poin = itemView.findViewById(R.id.txt_mst_voucher_lainnya_poin);
        }
    }


}
