package com.wakafcorner.pro.Voucher.IndomaretActivity.IndomaretPilihan;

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
import com.wakafcorner.pro.Voucher.IndomaretActivity.IndomaretRincianActivity;
import com.wakafcorner.pro.R;

import java.util.List;

public class IndomaretPilihanAdapter extends RecyclerView.Adapter<IndomaretPilihanAdapter.Holder> {

    private List<IndomaretPilihanModel> mListData;
    private Context mContext;
    String str_nomor;

    public IndomaretPilihanAdapter(List<IndomaretPilihanModel> mListData, Context mContext, String str_nomor) {
        this.mListData = mListData;
        this.mContext = mContext;
        this.str_nomor = str_nomor;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_pilihan_indomaret, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final IndomaretPilihanModel model = mListData.get(position);


        holder.txt_mst_indomaret_nama.setText(model.getMst_indomaret_nama());
        holder.txt_mst_indomaret_total.setText("Rp " + model.getMst_indomaret_total());

        if (model.getMst_indomaret_keterangan().length() > 0) {
            holder.txt_mst_indomaret_keterangan.setVisibility(View.VISIBLE);
            holder.txt_mst_indomaret_keterangan.setText(model.getMst_indomaret_keterangan());
        } else {
            holder.txt_mst_indomaret_keterangan.setVisibility(View.GONE);
            holder.txt_mst_indomaret_keterangan.setText(model.getMst_indomaret_keterangan());
        }

        holder.txt_mst_indomaret_poin.setText(model.getMst_indomaret_poin() + " Poin");

        //STATUS TIDAK AKTIF
        if (model.getMst_indomaret_status().equals("1")) {
            holder.btn_indomaret.setCardBackgroundColor(mContext.getResources().getColor(R.color.gray));
            holder.linear_notasi.setVisibility(View.GONE);
        } else {
            //STATUS AKTIF
            holder.btn_indomaret.setCardBackgroundColor(mContext.getResources().getColor(R.color.putih));

            //CEK NOTASI JIKA STATUS AKTIF
            if (model.getMst_indomaret_notasi().length() > 0) {
                holder.linear_notasi.setVisibility(View.VISIBLE);
                holder.txt_mst_indomaret_notasi.setText(model.getMst_indomaret_notasi());
            } else {
                holder.linear_notasi.setVisibility(View.GONE);
                holder.txt_mst_indomaret_notasi.setText(model.getMst_indomaret_notasi());
            }
        }

        holder.btn_indomaret.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getMst_indomaret_status().equals("0")) {
                    try {
                        Intent in = new Intent(mContext, IndomaretRincianActivity.class);
                        in.putExtra("mst_indomaret_kode", model.getMst_indomaret_kode());
                        in.putExtra("trx_indomaret_nomor", str_nomor);
                        in.putExtra("trx_indomaret_nama", model.getMst_indomaret_nama());
                        in.putExtra("trx_indomaret_keterangan", model.getMst_indomaret_keterangan());
                        in.putExtra("trx_indomaret_notasi", model.getMst_indomaret_notasi());
                        in.putExtra("trx_indomaret_poin", model.getMst_indomaret_poin());
                        in.putExtra("trx_indomaret_harga", model.getMst_indomaret_harga());
                        in.putExtra("trx_indomaret_admin", model.getMst_indomaret_admin());
                        in.putExtra("trx_indomaret_total", model.getMst_indomaret_total());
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

        CardView btn_indomaret;
        TextView txt_mst_indomaret_nama;
        TextView txt_mst_indomaret_total;
        TextView txt_mst_indomaret_keterangan;
        LinearLayout linear_notasi;
        TextView txt_mst_indomaret_notasi;
        TextView txt_mst_indomaret_poin;

        public Holder(View itemView) {
            super(itemView);
            btn_indomaret = itemView.findViewById(R.id.btn_indomaret);
            txt_mst_indomaret_nama = itemView.findViewById(R.id.txt_mst_indomaret_nama);
            txt_mst_indomaret_total = itemView.findViewById(R.id.txt_mst_indomaret_total);
            txt_mst_indomaret_keterangan = itemView.findViewById(R.id.txt_mst_indomaret_keterangan);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_mst_indomaret_notasi = itemView.findViewById(R.id.txt_mst_indomaret_notasi);
            txt_mst_indomaret_poin = itemView.findViewById(R.id.txt_mst_indomaret_poin);
        }
    }


}
