package com.wakafcorner.pro.DompetDigital.ShopeepayActivity.ShopeepayPilihan;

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
import com.wakafcorner.pro.DompetDigital.ShopeepayActivity.ShopeepayRincianActivity;
import com.wakafcorner.pro.R;

import java.util.List;

public class ShopeepayPilihanAdapter extends RecyclerView.Adapter<ShopeepayPilihanAdapter.Holder> {

    private List<ShopeepayPilihanModel> mListData;
    private Context mContext;
    String str_nomor;

    public ShopeepayPilihanAdapter(List<ShopeepayPilihanModel> mListData, Context mContext, String str_nomor) {
        this.mListData = mListData;
        this.mContext = mContext;
        this.str_nomor = str_nomor;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_pilihan_shopeepay, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final ShopeepayPilihanModel model = mListData.get(position);


        holder.txt_mst_shopeepay_nama.setText(model.getMst_shopeepay_nama());
        holder.txt_mst_shopeepay_total.setText("Rp " + model.getMst_shopeepay_total());

        if (model.getMst_shopeepay_keterangan().length() > 0) {
            holder.txt_mst_shopeepay_keterangan.setVisibility(View.VISIBLE);
            holder.txt_mst_shopeepay_keterangan.setText(model.getMst_shopeepay_keterangan());
        } else {
            holder.txt_mst_shopeepay_keterangan.setVisibility(View.GONE);
            holder.txt_mst_shopeepay_keterangan.setText(model.getMst_shopeepay_keterangan());
        }

        holder.txt_mst_shopeepay_poin.setText(model.getMst_shopeepay_poin() + " Poin");

        //STATUS TIDAK AKTIF
        if (model.getMst_shopeepay_status().equals("1")) {
            holder.btn_shopeepay.setCardBackgroundColor(mContext.getResources().getColor(R.color.gray));
            holder.linear_notasi.setVisibility(View.GONE);
        } else {
            //STATUS AKTIF
            holder.btn_shopeepay.setCardBackgroundColor(mContext.getResources().getColor(R.color.putih));

            //CEK NOTASI JIKA STATUS AKTIF
            if (model.getMst_shopeepay_notasi().length() > 0) {
                holder.linear_notasi.setVisibility(View.VISIBLE);
                holder.txt_mst_shopeepay_notasi.setText(model.getMst_shopeepay_notasi());
            } else {
                holder.linear_notasi.setVisibility(View.GONE);
                holder.txt_mst_shopeepay_notasi.setText(model.getMst_shopeepay_notasi());
            }
        }

        holder.btn_shopeepay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getMst_shopeepay_status().equals("0")) {
                    try {
                        Intent in = new Intent(mContext, ShopeepayRincianActivity.class);
                        in.putExtra("mst_shopeepay_kode", model.getMst_shopeepay_kode());
                        in.putExtra("trx_shopeepay_nomor", str_nomor);
                        in.putExtra("trx_shopeepay_nama", model.getMst_shopeepay_nama());
                        in.putExtra("trx_shopeepay_keterangan", model.getMst_shopeepay_keterangan());
                        in.putExtra("trx_shopeepay_notasi", model.getMst_shopeepay_notasi());
                        in.putExtra("trx_shopeepay_poin", model.getMst_shopeepay_poin());
                        in.putExtra("trx_shopeepay_harga", model.getMst_shopeepay_harga());
                        in.putExtra("trx_shopeepay_admin", model.getMst_shopeepay_admin());
                        in.putExtra("trx_shopeepay_total", model.getMst_shopeepay_total());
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

        CardView btn_shopeepay;
        TextView txt_mst_shopeepay_nama;
        TextView txt_mst_shopeepay_total;
        TextView txt_mst_shopeepay_keterangan;
        LinearLayout linear_notasi;
        TextView txt_mst_shopeepay_notasi;
        TextView txt_mst_shopeepay_poin;

        public Holder(View itemView) {
            super(itemView);
            btn_shopeepay = itemView.findViewById(R.id.btn_shopeepay);
            txt_mst_shopeepay_nama = itemView.findViewById(R.id.txt_mst_shopeepay_nama);
            txt_mst_shopeepay_total = itemView.findViewById(R.id.txt_mst_shopeepay_total);
            txt_mst_shopeepay_keterangan = itemView.findViewById(R.id.txt_mst_shopeepay_keterangan);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_mst_shopeepay_notasi = itemView.findViewById(R.id.txt_mst_shopeepay_notasi);
            txt_mst_shopeepay_poin = itemView.findViewById(R.id.txt_mst_shopeepay_poin);
        }
    }


}
