package com.wakafcorner.pro.DompetDigital.SakukuActivity.SakukuPilihan;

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
import com.wakafcorner.pro.DompetDigital.SakukuActivity.SakukuRincianActivity;
import com.wakafcorner.pro.R;

import java.util.List;

public class SakukuPilihanAdapter extends RecyclerView.Adapter<SakukuPilihanAdapter.Holder> {

    private List<SakukuPilihanModel> mListData;
    private Context mContext;
    String str_nomor;

    public SakukuPilihanAdapter(List<SakukuPilihanModel> mListData, Context mContext, String str_nomor) {
        this.mListData = mListData;
        this.mContext = mContext;
        this.str_nomor = str_nomor;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_pilihan_sakuku, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final SakukuPilihanModel model = mListData.get(position);


        holder.txt_mst_sakuku_nama.setText(model.getMst_sakuku_nama());
        holder.txt_mst_sakuku_total.setText("Rp " + model.getMst_sakuku_total());

        if (model.getMst_sakuku_keterangan().length() > 0) {
            holder.txt_mst_sakuku_keterangan.setVisibility(View.VISIBLE);
            holder.txt_mst_sakuku_keterangan.setText(model.getMst_sakuku_keterangan());
        } else {
            holder.txt_mst_sakuku_keterangan.setVisibility(View.GONE);
            holder.txt_mst_sakuku_keterangan.setText(model.getMst_sakuku_keterangan());
        }

        holder.txt_mst_sakuku_poin.setText(model.getMst_sakuku_poin() + " Poin");

        //STATUS TIDAK AKTIF
        if (model.getMst_sakuku_status().equals("1")) {
            holder.btn_sakuku.setCardBackgroundColor(mContext.getResources().getColor(R.color.gray));
            holder.linear_notasi.setVisibility(View.GONE);
        } else {
            //STATUS AKTIF
            holder.btn_sakuku.setCardBackgroundColor(mContext.getResources().getColor(R.color.putih));

            //CEK NOTASI JIKA STATUS AKTIF
            if (model.getMst_sakuku_notasi().length() > 0) {
                holder.linear_notasi.setVisibility(View.VISIBLE);
                holder.txt_mst_sakuku_notasi.setText(model.getMst_sakuku_notasi());
            } else {
                holder.linear_notasi.setVisibility(View.GONE);
                holder.txt_mst_sakuku_notasi.setText(model.getMst_sakuku_notasi());
            }
        }

        holder.btn_sakuku.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getMst_sakuku_status().equals("0")) {
                    try {
                        Intent in = new Intent(mContext, SakukuRincianActivity.class);
                        in.putExtra("mst_sakuku_kode", model.getMst_sakuku_kode());
                        in.putExtra("trx_sakuku_nomor", str_nomor);
                        in.putExtra("trx_sakuku_nama", model.getMst_sakuku_nama());
                        in.putExtra("trx_sakuku_keterangan", model.getMst_sakuku_keterangan());
                        in.putExtra("trx_sakuku_notasi", model.getMst_sakuku_notasi());
                        in.putExtra("trx_sakuku_poin", model.getMst_sakuku_poin());
                        in.putExtra("trx_sakuku_harga", model.getMst_sakuku_harga());
                        in.putExtra("trx_sakuku_admin", model.getMst_sakuku_admin());
                        in.putExtra("trx_sakuku_total", model.getMst_sakuku_total());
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

        CardView btn_sakuku;
        TextView txt_mst_sakuku_nama;
        TextView txt_mst_sakuku_total;
        TextView txt_mst_sakuku_keterangan;
        LinearLayout linear_notasi;
        TextView txt_mst_sakuku_notasi;
        TextView txt_mst_sakuku_poin;

        public Holder(View itemView) {
            super(itemView);
            btn_sakuku = itemView.findViewById(R.id.btn_sakuku);
            txt_mst_sakuku_nama = itemView.findViewById(R.id.txt_mst_sakuku_nama);
            txt_mst_sakuku_total = itemView.findViewById(R.id.txt_mst_sakuku_total);
            txt_mst_sakuku_keterangan = itemView.findViewById(R.id.txt_mst_sakuku_keterangan);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_mst_sakuku_notasi = itemView.findViewById(R.id.txt_mst_sakuku_notasi);
            txt_mst_sakuku_poin = itemView.findViewById(R.id.txt_mst_sakuku_poin);
        }
    }


}
