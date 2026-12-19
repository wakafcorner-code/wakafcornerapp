package com.wakafcorner.pro.Voucher.TixidActivity.TixidPilihan;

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
import com.wakafcorner.pro.Voucher.TixidActivity.TixidRincianActivity;
import com.wakafcorner.pro.R;

import java.util.List;

public class TixidPilihanAdapter extends RecyclerView.Adapter<TixidPilihanAdapter.Holder> {

    private List<TixidPilihanModel> mListData;
    private Context mContext;
    String str_nomor;

    public TixidPilihanAdapter(List<TixidPilihanModel> mListData, Context mContext, String str_nomor) {
        this.mListData = mListData;
        this.mContext = mContext;
        this.str_nomor = str_nomor;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_pilihan_tixid, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final TixidPilihanModel model = mListData.get(position);


        holder.txt_mst_tixid_nama.setText(model.getMst_tixid_nama());
        holder.txt_mst_tixid_total.setText("Rp " + model.getMst_tixid_total());

        if (model.getMst_tixid_keterangan().length() > 0) {
            holder.txt_mst_tixid_keterangan.setVisibility(View.VISIBLE);
            holder.txt_mst_tixid_keterangan.setText(model.getMst_tixid_keterangan());
        } else {
            holder.txt_mst_tixid_keterangan.setVisibility(View.GONE);
            holder.txt_mst_tixid_keterangan.setText(model.getMst_tixid_keterangan());
        }

        holder.txt_mst_tixid_poin.setText(model.getMst_tixid_poin() + " Poin");

        //STATUS TIDAK AKTIF
        if (model.getMst_tixid_status().equals("1")) {
            holder.btn_tixid.setCardBackgroundColor(mContext.getResources().getColor(R.color.gray));
            holder.linear_notasi.setVisibility(View.GONE);
        } else {
            //STATUS AKTIF
            holder.btn_tixid.setCardBackgroundColor(mContext.getResources().getColor(R.color.putih));

            //CEK NOTASI JIKA STATUS AKTIF
            if (model.getMst_tixid_notasi().length() > 0) {
                holder.linear_notasi.setVisibility(View.VISIBLE);
                holder.txt_mst_tixid_notasi.setText(model.getMst_tixid_notasi());
            } else {
                holder.linear_notasi.setVisibility(View.GONE);
                holder.txt_mst_tixid_notasi.setText(model.getMst_tixid_notasi());
            }
        }

        holder.btn_tixid.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getMst_tixid_status().equals("0")) {
                    try {
                        Intent in = new Intent(mContext, TixidRincianActivity.class);
                        in.putExtra("mst_tixid_kode", model.getMst_tixid_kode());
                        in.putExtra("trx_tixid_nomor", str_nomor);
                        in.putExtra("trx_tixid_nama", model.getMst_tixid_nama());
                        in.putExtra("trx_tixid_keterangan", model.getMst_tixid_keterangan());
                        in.putExtra("trx_tixid_notasi", model.getMst_tixid_notasi());
                        in.putExtra("trx_tixid_poin", model.getMst_tixid_poin());
                        in.putExtra("trx_tixid_harga", model.getMst_tixid_harga());
                        in.putExtra("trx_tixid_admin", model.getMst_tixid_admin());
                        in.putExtra("trx_tixid_total", model.getMst_tixid_total());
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

        CardView btn_tixid;
        TextView txt_mst_tixid_nama;
        TextView txt_mst_tixid_total;
        TextView txt_mst_tixid_keterangan;
        LinearLayout linear_notasi;
        TextView txt_mst_tixid_notasi;
        TextView txt_mst_tixid_poin;

        public Holder(View itemView) {
            super(itemView);
            btn_tixid = itemView.findViewById(R.id.btn_tixid);
            txt_mst_tixid_nama = itemView.findViewById(R.id.txt_mst_tixid_nama);
            txt_mst_tixid_total = itemView.findViewById(R.id.txt_mst_tixid_total);
            txt_mst_tixid_keterangan = itemView.findViewById(R.id.txt_mst_tixid_keterangan);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_mst_tixid_notasi = itemView.findViewById(R.id.txt_mst_tixid_notasi);
            txt_mst_tixid_poin = itemView.findViewById(R.id.txt_mst_tixid_poin);
        }
    }


}
