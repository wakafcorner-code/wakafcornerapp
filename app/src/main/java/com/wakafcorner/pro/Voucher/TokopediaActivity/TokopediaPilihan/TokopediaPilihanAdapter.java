package com.wakafcorner.pro.Voucher.TokopediaActivity.TokopediaPilihan;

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
import com.wakafcorner.pro.Voucher.TokopediaActivity.TokopediaRincianActivity;
import com.wakafcorner.pro.R;

import java.util.List;

public class TokopediaPilihanAdapter extends RecyclerView.Adapter<TokopediaPilihanAdapter.Holder> {

    private List<TokopediaPilihanModel> mListData;
    private Context mContext;
    String str_nomor;

    public TokopediaPilihanAdapter(List<TokopediaPilihanModel> mListData, Context mContext, String str_nomor) {
        this.mListData = mListData;
        this.mContext = mContext;
        this.str_nomor = str_nomor;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_pilihan_tokopedia, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final TokopediaPilihanModel model = mListData.get(position);


        holder.txt_mst_tokopedia_nama.setText(model.getMst_tokopedia_nama());
        holder.txt_mst_tokopedia_total.setText("Rp " + model.getMst_tokopedia_total());

        if (model.getMst_tokopedia_keterangan().length() > 0) {
            holder.txt_mst_tokopedia_keterangan.setVisibility(View.VISIBLE);
            holder.txt_mst_tokopedia_keterangan.setText(model.getMst_tokopedia_keterangan());
        } else {
            holder.txt_mst_tokopedia_keterangan.setVisibility(View.GONE);
            holder.txt_mst_tokopedia_keterangan.setText(model.getMst_tokopedia_keterangan());
        }

        holder.txt_mst_tokopedia_poin.setText(model.getMst_tokopedia_poin() + " Poin");

        //STATUS TIDAK AKTIF
        if (model.getMst_tokopedia_status().equals("1")) {
            holder.btn_tokopedia.setCardBackgroundColor(mContext.getResources().getColor(R.color.gray));
            holder.linear_notasi.setVisibility(View.GONE);
        } else {
            //STATUS AKTIF
            holder.btn_tokopedia.setCardBackgroundColor(mContext.getResources().getColor(R.color.putih));

            //CEK NOTASI JIKA STATUS AKTIF
            if (model.getMst_tokopedia_notasi().length() > 0) {
                holder.linear_notasi.setVisibility(View.VISIBLE);
                holder.txt_mst_tokopedia_notasi.setText(model.getMst_tokopedia_notasi());
            } else {
                holder.linear_notasi.setVisibility(View.GONE);
                holder.txt_mst_tokopedia_notasi.setText(model.getMst_tokopedia_notasi());
            }
        }

        holder.btn_tokopedia.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getMst_tokopedia_status().equals("0")) {
                    try {
                        Intent in = new Intent(mContext, TokopediaRincianActivity.class);
                        in.putExtra("mst_tokopedia_kode", model.getMst_tokopedia_kode());
                        in.putExtra("trx_tokopedia_nomor", str_nomor);
                        in.putExtra("trx_tokopedia_nama", model.getMst_tokopedia_nama());
                        in.putExtra("trx_tokopedia_keterangan", model.getMst_tokopedia_keterangan());
                        in.putExtra("trx_tokopedia_notasi", model.getMst_tokopedia_notasi());
                        in.putExtra("trx_tokopedia_poin", model.getMst_tokopedia_poin());
                        in.putExtra("trx_tokopedia_harga", model.getMst_tokopedia_harga());
                        in.putExtra("trx_tokopedia_admin", model.getMst_tokopedia_admin());
                        in.putExtra("trx_tokopedia_total", model.getMst_tokopedia_total());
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

        CardView btn_tokopedia;
        TextView txt_mst_tokopedia_nama;
        TextView txt_mst_tokopedia_total;
        TextView txt_mst_tokopedia_keterangan;
        LinearLayout linear_notasi;
        TextView txt_mst_tokopedia_notasi;
        TextView txt_mst_tokopedia_poin;

        public Holder(View itemView) {
            super(itemView);
            btn_tokopedia = itemView.findViewById(R.id.btn_tokopedia);
            txt_mst_tokopedia_nama = itemView.findViewById(R.id.txt_mst_tokopedia_nama);
            txt_mst_tokopedia_total = itemView.findViewById(R.id.txt_mst_tokopedia_total);
            txt_mst_tokopedia_keterangan = itemView.findViewById(R.id.txt_mst_tokopedia_keterangan);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_mst_tokopedia_notasi = itemView.findViewById(R.id.txt_mst_tokopedia_notasi);
            txt_mst_tokopedia_poin = itemView.findViewById(R.id.txt_mst_tokopedia_poin);
        }
    }


}
