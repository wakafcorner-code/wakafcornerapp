package com.wakafcorner.pro.Voucher.UnipinActivity.UnipinPilihan;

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
import com.wakafcorner.pro.Voucher.UnipinActivity.UnipinRincianActivity;
import com.wakafcorner.pro.R;

import java.util.List;

public class UnipinPilihanAdapter extends RecyclerView.Adapter<UnipinPilihanAdapter.Holder> {

    private List<UnipinPilihanModel> mListData;
    private Context mContext;
    String str_nomor;

    public UnipinPilihanAdapter(List<UnipinPilihanModel> mListData, Context mContext, String str_nomor) {
        this.mListData = mListData;
        this.mContext = mContext;
        this.str_nomor = str_nomor;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_pilihan_unipin, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final UnipinPilihanModel model = mListData.get(position);


        holder.txt_mst_unipin_nama.setText(model.getMst_unipin_nama());
        holder.txt_mst_unipin_total.setText("Rp " + model.getMst_unipin_total());

        if (model.getMst_unipin_keterangan().length() > 0) {
            holder.txt_mst_unipin_keterangan.setVisibility(View.VISIBLE);
            holder.txt_mst_unipin_keterangan.setText(model.getMst_unipin_keterangan());
        } else {
            holder.txt_mst_unipin_keterangan.setVisibility(View.GONE);
            holder.txt_mst_unipin_keterangan.setText(model.getMst_unipin_keterangan());
        }

        holder.txt_mst_unipin_poin.setText(model.getMst_unipin_poin() + " Poin");

        //STATUS TIDAK AKTIF
        if (model.getMst_unipin_status().equals("1")) {
            holder.btn_unipin.setCardBackgroundColor(mContext.getResources().getColor(R.color.gray));
            holder.linear_notasi.setVisibility(View.GONE);
        } else {
            //STATUS AKTIF
            holder.btn_unipin.setCardBackgroundColor(mContext.getResources().getColor(R.color.putih));

            //CEK NOTASI JIKA STATUS AKTIF
            if (model.getMst_unipin_notasi().length() > 0) {
                holder.linear_notasi.setVisibility(View.VISIBLE);
                holder.txt_mst_unipin_notasi.setText(model.getMst_unipin_notasi());
            } else {
                holder.linear_notasi.setVisibility(View.GONE);
                holder.txt_mst_unipin_notasi.setText(model.getMst_unipin_notasi());
            }
        }

        holder.btn_unipin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getMst_unipin_status().equals("0")) {
                    try {
                        Intent in = new Intent(mContext, UnipinRincianActivity.class);
                        in.putExtra("mst_unipin_kode", model.getMst_unipin_kode());
                        in.putExtra("trx_unipin_nomor", str_nomor);
                        in.putExtra("trx_unipin_nama", model.getMst_unipin_nama());
                        in.putExtra("trx_unipin_keterangan", model.getMst_unipin_keterangan());
                        in.putExtra("trx_unipin_notasi", model.getMst_unipin_notasi());
                        in.putExtra("trx_unipin_poin", model.getMst_unipin_poin());
                        in.putExtra("trx_unipin_harga", model.getMst_unipin_harga());
                        in.putExtra("trx_unipin_admin", model.getMst_unipin_admin());
                        in.putExtra("trx_unipin_total", model.getMst_unipin_total());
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

        CardView btn_unipin;
        TextView txt_mst_unipin_nama;
        TextView txt_mst_unipin_total;
        TextView txt_mst_unipin_keterangan;
        LinearLayout linear_notasi;
        TextView txt_mst_unipin_notasi;
        TextView txt_mst_unipin_poin;

        public Holder(View itemView) {
            super(itemView);
            btn_unipin = itemView.findViewById(R.id.btn_unipin);
            txt_mst_unipin_nama = itemView.findViewById(R.id.txt_mst_unipin_nama);
            txt_mst_unipin_total = itemView.findViewById(R.id.txt_mst_unipin_total);
            txt_mst_unipin_keterangan = itemView.findViewById(R.id.txt_mst_unipin_keterangan);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_mst_unipin_notasi = itemView.findViewById(R.id.txt_mst_unipin_notasi);
            txt_mst_unipin_poin = itemView.findViewById(R.id.txt_mst_unipin_poin);
        }
    }


}
