package com.wakafcorner.pro.IsiUlang.PulsaTransferActivity.PulsaTransferPilihan;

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
import com.wakafcorner.pro.IsiUlang.PulsaTransferActivity.PulsaTransferRincianActivity;
import com.wakafcorner.pro.R;

import java.util.List;

public class PulsaTransferPilihanAdapter extends RecyclerView.Adapter<PulsaTransferPilihanAdapter.Holder> {

    private List<PulsaTransferPilihanModel> mListData;
    private Context mContext;
    String str_nomor;

    public PulsaTransferPilihanAdapter(List<PulsaTransferPilihanModel> mListData, Context mContext, String str_nomor) {
        this.mListData = mListData;
        this.mContext = mContext;
        this.str_nomor = str_nomor;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_pilihan_pulsa_transfer, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final PulsaTransferPilihanModel model = mListData.get(position);


        holder.txt_mst_pulsa_transfer_nama.setText(model.getMst_pulsa_transfer_nama());
        holder.txt_mst_pulsa_transfer_total.setText("Rp " + model.getMst_pulsa_transfer_total());

        if (model.getMst_pulsa_transfer_keterangan().length() > 0) {
            holder.txt_mst_pulsa_transfer_keterangan.setVisibility(View.VISIBLE);
            holder.txt_mst_pulsa_transfer_keterangan.setText(model.getMst_pulsa_transfer_keterangan());
        } else {
            holder.txt_mst_pulsa_transfer_keterangan.setVisibility(View.GONE);
            holder.txt_mst_pulsa_transfer_keterangan.setText(model.getMst_pulsa_transfer_keterangan());
        }

        holder.txt_mst_pulsa_transfer_poin.setText(model.getMst_pulsa_transfer_poin() + " Poin");

        //STATUS TIDAK AKTIF
        if (model.getMst_pulsa_transfer_status().equals("1")) {
            holder.btn_pulsa_transfer.setCardBackgroundColor(mContext.getResources().getColor(R.color.gray));
            holder.linear_notasi.setVisibility(View.GONE);
        } else {
            //STATUS AKTIF
            holder.btn_pulsa_transfer.setCardBackgroundColor(mContext.getResources().getColor(R.color.putih));

            //CEK NOTASI JIKA STATUS AKTIF
            if (model.getMst_pulsa_transfer_notasi().length() > 0) {
                holder.linear_notasi.setVisibility(View.VISIBLE);
                holder.txt_mst_pulsa_transfer_notasi.setText(model.getMst_pulsa_transfer_notasi());
            } else {
                holder.linear_notasi.setVisibility(View.GONE);
                holder.txt_mst_pulsa_transfer_notasi.setText(model.getMst_pulsa_transfer_notasi());
            }
        }

        holder.btn_pulsa_transfer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getMst_pulsa_transfer_status().equals("0")) {
                    try {
                        Intent in = new Intent(mContext, PulsaTransferRincianActivity.class);
                        in.putExtra("mst_pulsa_transfer_kode", model.getMst_pulsa_transfer_kode());
                        in.putExtra("trx_pulsa_transfer_operator", model.getMst_pulsa_transfer_operator());
                        in.putExtra("trx_pulsa_transfer_nomor", str_nomor);
                        in.putExtra("trx_pulsa_transfer_nama", model.getMst_pulsa_transfer_nama());
                        in.putExtra("trx_pulsa_transfer_keterangan", model.getMst_pulsa_transfer_keterangan());
                        in.putExtra("trx_pulsa_transfer_notasi", model.getMst_pulsa_transfer_notasi());
                        in.putExtra("trx_pulsa_transfer_poin", model.getMst_pulsa_transfer_poin());
                        in.putExtra("trx_pulsa_transfer_harga", model.getMst_pulsa_transfer_harga());
                        in.putExtra("trx_pulsa_transfer_admin", model.getMst_pulsa_transfer_admin());
                        in.putExtra("trx_pulsa_transfer_total", model.getMst_pulsa_transfer_total());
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

        CardView btn_pulsa_transfer;
        TextView txt_mst_pulsa_transfer_nama;
        TextView txt_mst_pulsa_transfer_total;
        TextView txt_mst_pulsa_transfer_keterangan;
        LinearLayout linear_notasi;
        TextView txt_mst_pulsa_transfer_notasi;
        TextView txt_mst_pulsa_transfer_poin;

        public Holder(View itemView) {
            super(itemView);
            btn_pulsa_transfer = itemView.findViewById(R.id.btn_pulsa_transfer);
            txt_mst_pulsa_transfer_nama = itemView.findViewById(R.id.txt_mst_pulsa_transfer_nama);
            txt_mst_pulsa_transfer_total = itemView.findViewById(R.id.txt_mst_pulsa_transfer_total);
            txt_mst_pulsa_transfer_keterangan = itemView.findViewById(R.id.txt_mst_pulsa_transfer_keterangan);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_mst_pulsa_transfer_notasi = itemView.findViewById(R.id.txt_mst_pulsa_transfer_notasi);
            txt_mst_pulsa_transfer_poin = itemView.findViewById(R.id.txt_mst_pulsa_transfer_poin);
        }
    }


}
