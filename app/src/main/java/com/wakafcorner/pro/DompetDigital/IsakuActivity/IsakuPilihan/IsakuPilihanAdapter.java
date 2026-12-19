package com.wakafcorner.pro.DompetDigital.IsakuActivity.IsakuPilihan;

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
import com.wakafcorner.pro.DompetDigital.IsakuActivity.IsakuRincianActivity;
import com.wakafcorner.pro.R;

import java.util.List;

public class IsakuPilihanAdapter extends RecyclerView.Adapter<IsakuPilihanAdapter.Holder> {

    private List<IsakuPilihanModel> mListData;
    private Context mContext;
    String str_nomor;

    public IsakuPilihanAdapter(List<IsakuPilihanModel> mListData, Context mContext, String str_nomor) {
        this.mListData = mListData;
        this.mContext = mContext;
        this.str_nomor = str_nomor;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_pilihan_isaku, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final IsakuPilihanModel model = mListData.get(position);


        holder.txt_mst_isaku_nama.setText(model.getMst_isaku_nama());
        holder.txt_mst_isaku_total.setText("Rp " + model.getMst_isaku_total());

        if (model.getMst_isaku_keterangan().length() > 0) {
            holder.txt_mst_isaku_keterangan.setVisibility(View.VISIBLE);
            holder.txt_mst_isaku_keterangan.setText(model.getMst_isaku_keterangan());
        } else {
            holder.txt_mst_isaku_keterangan.setVisibility(View.GONE);
            holder.txt_mst_isaku_keterangan.setText(model.getMst_isaku_keterangan());
        }

        holder.txt_mst_isaku_poin.setText(model.getMst_isaku_poin() + " Poin");

        //STATUS TIDAK AKTIF
        if (model.getMst_isaku_status().equals("1")) {
            holder.btn_isaku.setCardBackgroundColor(mContext.getResources().getColor(R.color.gray));
            holder.linear_notasi.setVisibility(View.GONE);
        } else {
            //STATUS AKTIF
            holder.btn_isaku.setCardBackgroundColor(mContext.getResources().getColor(R.color.putih));

            //CEK NOTASI JIKA STATUS AKTIF
            if (model.getMst_isaku_notasi().length() > 0) {
                holder.linear_notasi.setVisibility(View.VISIBLE);
                holder.txt_mst_isaku_notasi.setText(model.getMst_isaku_notasi());
            } else {
                holder.linear_notasi.setVisibility(View.GONE);
                holder.txt_mst_isaku_notasi.setText(model.getMst_isaku_notasi());
            }
        }

        holder.btn_isaku.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getMst_isaku_status().equals("0")) {
                    try {
                        Intent in = new Intent(mContext, IsakuRincianActivity.class);
                        in.putExtra("mst_isaku_kode", model.getMst_isaku_kode());
                        in.putExtra("trx_isaku_nomor", str_nomor);
                        in.putExtra("trx_isaku_nama", model.getMst_isaku_nama());
                        in.putExtra("trx_isaku_keterangan", model.getMst_isaku_keterangan());
                        in.putExtra("trx_isaku_notasi", model.getMst_isaku_notasi());
                        in.putExtra("trx_isaku_poin", model.getMst_isaku_poin());
                        in.putExtra("trx_isaku_harga", model.getMst_isaku_harga());
                        in.putExtra("trx_isaku_admin", model.getMst_isaku_admin());
                        in.putExtra("trx_isaku_total", model.getMst_isaku_total());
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

        CardView btn_isaku;
        TextView txt_mst_isaku_nama;
        TextView txt_mst_isaku_total;
        TextView txt_mst_isaku_keterangan;
        LinearLayout linear_notasi;
        TextView txt_mst_isaku_notasi;
        TextView txt_mst_isaku_poin;

        public Holder(View itemView) {
            super(itemView);
            btn_isaku = itemView.findViewById(R.id.btn_isaku);
            txt_mst_isaku_nama = itemView.findViewById(R.id.txt_mst_isaku_nama);
            txt_mst_isaku_total = itemView.findViewById(R.id.txt_mst_isaku_total);
            txt_mst_isaku_keterangan = itemView.findViewById(R.id.txt_mst_isaku_keterangan);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_mst_isaku_notasi = itemView.findViewById(R.id.txt_mst_isaku_notasi);
            txt_mst_isaku_poin = itemView.findViewById(R.id.txt_mst_isaku_poin);
        }
    }


}
