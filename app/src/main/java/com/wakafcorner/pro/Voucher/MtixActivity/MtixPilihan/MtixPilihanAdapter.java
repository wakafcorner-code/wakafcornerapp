package com.wakafcorner.pro.Voucher.MtixActivity.MtixPilihan;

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
import com.wakafcorner.pro.Voucher.MtixActivity.MtixRincianActivity;
import com.wakafcorner.pro.R;

import java.util.List;

public class MtixPilihanAdapter extends RecyclerView.Adapter<MtixPilihanAdapter.Holder> {

    private List<MtixPilihanModel> mListData;
    private Context mContext;
    String str_nomor;

    public MtixPilihanAdapter(List<MtixPilihanModel> mListData, Context mContext, String str_nomor) {
        this.mListData = mListData;
        this.mContext = mContext;
        this.str_nomor = str_nomor;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_pilihan_mtix, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final MtixPilihanModel model = mListData.get(position);


        holder.txt_mst_mtix_nama.setText(model.getMst_mtix_nama());
        holder.txt_mst_mtix_total.setText("Rp " + model.getMst_mtix_total());

        if (model.getMst_mtix_keterangan().length() > 0) {
            holder.txt_mst_mtix_keterangan.setVisibility(View.VISIBLE);
            holder.txt_mst_mtix_keterangan.setText(model.getMst_mtix_keterangan());
        } else {
            holder.txt_mst_mtix_keterangan.setVisibility(View.GONE);
            holder.txt_mst_mtix_keterangan.setText(model.getMst_mtix_keterangan());
        }

        holder.txt_mst_mtix_poin.setText(model.getMst_mtix_poin() + " Poin");

        //STATUS TIDAK AKTIF
        if (model.getMst_mtix_status().equals("1")) {
            holder.btn_mtix.setCardBackgroundColor(mContext.getResources().getColor(R.color.gray));
            holder.linear_notasi.setVisibility(View.GONE);
        } else {
            //STATUS AKTIF
            holder.btn_mtix.setCardBackgroundColor(mContext.getResources().getColor(R.color.putih));

            //CEK NOTASI JIKA STATUS AKTIF
            if (model.getMst_mtix_notasi().length() > 0) {
                holder.linear_notasi.setVisibility(View.VISIBLE);
                holder.txt_mst_mtix_notasi.setText(model.getMst_mtix_notasi());
            } else {
                holder.linear_notasi.setVisibility(View.GONE);
                holder.txt_mst_mtix_notasi.setText(model.getMst_mtix_notasi());
            }
        }

        holder.btn_mtix.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getMst_mtix_status().equals("0")) {
                    try {
                        Intent in = new Intent(mContext, MtixRincianActivity.class);
                        in.putExtra("mst_mtix_kode", model.getMst_mtix_kode());
                        in.putExtra("trx_mtix_nomor", str_nomor);
                        in.putExtra("trx_mtix_nama", model.getMst_mtix_nama());
                        in.putExtra("trx_mtix_keterangan", model.getMst_mtix_keterangan());
                        in.putExtra("trx_mtix_notasi", model.getMst_mtix_notasi());
                        in.putExtra("trx_mtix_poin", model.getMst_mtix_poin());
                        in.putExtra("trx_mtix_harga", model.getMst_mtix_harga());
                        in.putExtra("trx_mtix_admin", model.getMst_mtix_admin());
                        in.putExtra("trx_mtix_total", model.getMst_mtix_total());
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

        CardView btn_mtix;
        TextView txt_mst_mtix_nama;
        TextView txt_mst_mtix_total;
        TextView txt_mst_mtix_keterangan;
        LinearLayout linear_notasi;
        TextView txt_mst_mtix_notasi;
        TextView txt_mst_mtix_poin;

        public Holder(View itemView) {
            super(itemView);
            btn_mtix = itemView.findViewById(R.id.btn_mtix);
            txt_mst_mtix_nama = itemView.findViewById(R.id.txt_mst_mtix_nama);
            txt_mst_mtix_total = itemView.findViewById(R.id.txt_mst_mtix_total);
            txt_mst_mtix_keterangan = itemView.findViewById(R.id.txt_mst_mtix_keterangan);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_mst_mtix_notasi = itemView.findViewById(R.id.txt_mst_mtix_notasi);
            txt_mst_mtix_poin = itemView.findViewById(R.id.txt_mst_mtix_poin);
        }
    }


}
