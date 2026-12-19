package com.wakafcorner.pro.Voucher.VidioActivity.VidioPilihan;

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
import com.wakafcorner.pro.Voucher.VidioActivity.VidioRincianActivity;
import com.wakafcorner.pro.R;

import java.util.List;

public class VidioPilihanAdapter extends RecyclerView.Adapter<VidioPilihanAdapter.Holder> {

    private List<VidioPilihanModel> mListData;
    private Context mContext;
    String str_nomor;

    public VidioPilihanAdapter(List<VidioPilihanModel> mListData, Context mContext, String str_nomor) {
        this.mListData = mListData;
        this.mContext = mContext;
        this.str_nomor = str_nomor;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_pilihan_vidio, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final VidioPilihanModel model = mListData.get(position);


        holder.txt_mst_vidio_nama.setText(model.getMst_vidio_nama());
        holder.txt_mst_vidio_total.setText("Rp " + model.getMst_vidio_total());

        if (model.getMst_vidio_keterangan().length() > 0) {
            holder.txt_mst_vidio_keterangan.setVisibility(View.VISIBLE);
            holder.txt_mst_vidio_keterangan.setText(model.getMst_vidio_keterangan());
        } else {
            holder.txt_mst_vidio_keterangan.setVisibility(View.GONE);
            holder.txt_mst_vidio_keterangan.setText(model.getMst_vidio_keterangan());
        }

        holder.txt_mst_vidio_poin.setText(model.getMst_vidio_poin() + " Poin");

        //STATUS TIDAK AKTIF
        if (model.getMst_vidio_status().equals("1")) {
            holder.btn_vidio.setCardBackgroundColor(mContext.getResources().getColor(R.color.gray));
            holder.linear_notasi.setVisibility(View.GONE);
        } else {
            //STATUS AKTIF
            holder.btn_vidio.setCardBackgroundColor(mContext.getResources().getColor(R.color.putih));

            //CEK NOTASI JIKA STATUS AKTIF
            if (model.getMst_vidio_notasi().length() > 0) {
                holder.linear_notasi.setVisibility(View.VISIBLE);
                holder.txt_mst_vidio_notasi.setText(model.getMst_vidio_notasi());
            } else {
                holder.linear_notasi.setVisibility(View.GONE);
                holder.txt_mst_vidio_notasi.setText(model.getMst_vidio_notasi());
            }
        }

        holder.btn_vidio.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getMst_vidio_status().equals("0")) {
                    try {
                        Intent in = new Intent(mContext, VidioRincianActivity.class);
                        in.putExtra("mst_vidio_kode", model.getMst_vidio_kode());
                        in.putExtra("trx_vidio_nomor", str_nomor);
                        in.putExtra("trx_vidio_nama", model.getMst_vidio_nama());
                        in.putExtra("trx_vidio_keterangan", model.getMst_vidio_keterangan());
                        in.putExtra("trx_vidio_notasi", model.getMst_vidio_notasi());
                        in.putExtra("trx_vidio_poin", model.getMst_vidio_poin());
                        in.putExtra("trx_vidio_harga", model.getMst_vidio_harga());
                        in.putExtra("trx_vidio_admin", model.getMst_vidio_admin());
                        in.putExtra("trx_vidio_total", model.getMst_vidio_total());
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

        CardView btn_vidio;
        TextView txt_mst_vidio_nama;
        TextView txt_mst_vidio_total;
        TextView txt_mst_vidio_keterangan;
        LinearLayout linear_notasi;
        TextView txt_mst_vidio_notasi;
        TextView txt_mst_vidio_poin;

        public Holder(View itemView) {
            super(itemView);
            btn_vidio = itemView.findViewById(R.id.btn_vidio);
            txt_mst_vidio_nama = itemView.findViewById(R.id.txt_mst_vidio_nama);
            txt_mst_vidio_total = itemView.findViewById(R.id.txt_mst_vidio_total);
            txt_mst_vidio_keterangan = itemView.findViewById(R.id.txt_mst_vidio_keterangan);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_mst_vidio_notasi = itemView.findViewById(R.id.txt_mst_vidio_notasi);
            txt_mst_vidio_poin = itemView.findViewById(R.id.txt_mst_vidio_poin);
        }
    }


}
