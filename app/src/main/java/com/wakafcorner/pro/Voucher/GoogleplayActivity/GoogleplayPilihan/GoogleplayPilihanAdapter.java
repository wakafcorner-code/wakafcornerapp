package com.wakafcorner.pro.Voucher.GoogleplayActivity.GoogleplayPilihan;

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
import com.wakafcorner.pro.Voucher.GoogleplayActivity.GoogleplayRincianActivity;
import com.wakafcorner.pro.R;

import java.util.List;

public class GoogleplayPilihanAdapter extends RecyclerView.Adapter<GoogleplayPilihanAdapter.Holder> {

    private List<GoogleplayPilihanModel> mListData;
    private Context mContext;
    String str_nomor;

    public GoogleplayPilihanAdapter(List<GoogleplayPilihanModel> mListData, Context mContext, String str_nomor) {
        this.mListData = mListData;
        this.mContext = mContext;
        this.str_nomor = str_nomor;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_pilihan_googleplay, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final GoogleplayPilihanModel model = mListData.get(position);


        holder.txt_mst_googleplay_nama.setText(model.getMst_googleplay_nama());
        holder.txt_mst_googleplay_total.setText("Rp " + model.getMst_googleplay_total());

        if (model.getMst_googleplay_keterangan().length() > 0) {
            holder.txt_mst_googleplay_keterangan.setVisibility(View.VISIBLE);
            holder.txt_mst_googleplay_keterangan.setText(model.getMst_googleplay_keterangan());
        } else {
            holder.txt_mst_googleplay_keterangan.setVisibility(View.GONE);
            holder.txt_mst_googleplay_keterangan.setText(model.getMst_googleplay_keterangan());
        }

        holder.txt_mst_googleplay_poin.setText(model.getMst_googleplay_poin() + " Poin");

        //STATUS TIDAK AKTIF
        if (model.getMst_googleplay_status().equals("1")) {
            holder.btn_googleplay.setCardBackgroundColor(mContext.getResources().getColor(R.color.gray));
            holder.linear_notasi.setVisibility(View.GONE);
        } else {
            //STATUS AKTIF
            holder.btn_googleplay.setCardBackgroundColor(mContext.getResources().getColor(R.color.putih));

            //CEK NOTASI JIKA STATUS AKTIF
            if (model.getMst_googleplay_notasi().length() > 0) {
                holder.linear_notasi.setVisibility(View.VISIBLE);
                holder.txt_mst_googleplay_notasi.setText(model.getMst_googleplay_notasi());
            } else {
                holder.linear_notasi.setVisibility(View.GONE);
                holder.txt_mst_googleplay_notasi.setText(model.getMst_googleplay_notasi());
            }
        }

        holder.btn_googleplay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getMst_googleplay_status().equals("0")) {
                    try {
                        Intent in = new Intent(mContext, GoogleplayRincianActivity.class);
                        in.putExtra("mst_googleplay_kode", model.getMst_googleplay_kode());
                        in.putExtra("trx_googleplay_nomor", str_nomor);
                        in.putExtra("trx_googleplay_nama", model.getMst_googleplay_nama());
                        in.putExtra("trx_googleplay_keterangan", model.getMst_googleplay_keterangan());
                        in.putExtra("trx_googleplay_notasi", model.getMst_googleplay_notasi());
                        in.putExtra("trx_googleplay_poin", model.getMst_googleplay_poin());
                        in.putExtra("trx_googleplay_harga", model.getMst_googleplay_harga());
                        in.putExtra("trx_googleplay_admin", model.getMst_googleplay_admin());
                        in.putExtra("trx_googleplay_total", model.getMst_googleplay_total());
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

        CardView btn_googleplay;
        TextView txt_mst_googleplay_nama;
        TextView txt_mst_googleplay_total;
        TextView txt_mst_googleplay_keterangan;
        LinearLayout linear_notasi;
        TextView txt_mst_googleplay_notasi;
        TextView txt_mst_googleplay_poin;

        public Holder(View itemView) {
            super(itemView);
            btn_googleplay = itemView.findViewById(R.id.btn_googleplay);
            txt_mst_googleplay_nama = itemView.findViewById(R.id.txt_mst_googleplay_nama);
            txt_mst_googleplay_total = itemView.findViewById(R.id.txt_mst_googleplay_total);
            txt_mst_googleplay_keterangan = itemView.findViewById(R.id.txt_mst_googleplay_keterangan);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_mst_googleplay_notasi = itemView.findViewById(R.id.txt_mst_googleplay_notasi);
            txt_mst_googleplay_poin = itemView.findViewById(R.id.txt_mst_googleplay_poin);
        }
    }


}
