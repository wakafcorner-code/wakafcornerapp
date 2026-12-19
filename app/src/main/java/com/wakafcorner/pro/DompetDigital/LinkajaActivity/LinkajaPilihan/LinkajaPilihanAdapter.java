package com.wakafcorner.pro.DompetDigital.LinkajaActivity.LinkajaPilihan;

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
import com.wakafcorner.pro.DompetDigital.LinkajaActivity.LinkajaRincianActivity;
import com.wakafcorner.pro.R;

import java.util.List;

public class LinkajaPilihanAdapter extends RecyclerView.Adapter<LinkajaPilihanAdapter.Holder> {

    private List<LinkajaPilihanModel> mListData;
    private Context mContext;
    String str_nomor;

    public LinkajaPilihanAdapter(List<LinkajaPilihanModel> mListData, Context mContext, String str_nomor) {
        this.mListData = mListData;
        this.mContext = mContext;
        this.str_nomor = str_nomor;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_pilihan_linkaja, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final LinkajaPilihanModel model = mListData.get(position);


        holder.txt_mst_linkaja_nama.setText(model.getMst_linkaja_nama());
        holder.txt_mst_linkaja_total.setText("Rp " + model.getMst_linkaja_total());

        if (model.getMst_linkaja_keterangan().length() > 0) {
            holder.txt_mst_linkaja_keterangan.setVisibility(View.VISIBLE);
            holder.txt_mst_linkaja_keterangan.setText(model.getMst_linkaja_keterangan());
        } else {
            holder.txt_mst_linkaja_keterangan.setVisibility(View.GONE);
            holder.txt_mst_linkaja_keterangan.setText(model.getMst_linkaja_keterangan());
        }

        holder.txt_mst_linkaja_poin.setText(model.getMst_linkaja_poin() + " Poin");

        //STATUS TIDAK AKTIF
        if (model.getMst_linkaja_status().equals("1")) {
            holder.btn_linkaja.setCardBackgroundColor(mContext.getResources().getColor(R.color.gray));
            holder.linear_notasi.setVisibility(View.GONE);
        } else {
            //STATUS AKTIF
            holder.btn_linkaja.setCardBackgroundColor(mContext.getResources().getColor(R.color.putih));

            //CEK NOTASI JIKA STATUS AKTIF
            if (model.getMst_linkaja_notasi().length() > 0) {
                holder.linear_notasi.setVisibility(View.VISIBLE);
                holder.txt_mst_linkaja_notasi.setText(model.getMst_linkaja_notasi());
            } else {
                holder.linear_notasi.setVisibility(View.GONE);
                holder.txt_mst_linkaja_notasi.setText(model.getMst_linkaja_notasi());
            }
        }

        holder.btn_linkaja.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getMst_linkaja_status().equals("0")) {
                    try {
                        Intent in = new Intent(mContext, LinkajaRincianActivity.class);
                        in.putExtra("mst_linkaja_kode", model.getMst_linkaja_kode());
                        in.putExtra("trx_linkaja_nomor", str_nomor);
                        in.putExtra("trx_linkaja_nama", model.getMst_linkaja_nama());
                        in.putExtra("trx_linkaja_keterangan", model.getMst_linkaja_keterangan());
                        in.putExtra("trx_linkaja_notasi", model.getMst_linkaja_notasi());
                        in.putExtra("trx_linkaja_poin", model.getMst_linkaja_poin());
                        in.putExtra("trx_linkaja_harga", model.getMst_linkaja_harga());
                        in.putExtra("trx_linkaja_admin", model.getMst_linkaja_admin());
                        in.putExtra("trx_linkaja_total", model.getMst_linkaja_total());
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

        CardView btn_linkaja;
        TextView txt_mst_linkaja_nama;
        TextView txt_mst_linkaja_total;
        TextView txt_mst_linkaja_keterangan;
        LinearLayout linear_notasi;
        TextView txt_mst_linkaja_notasi;
        TextView txt_mst_linkaja_poin;

        public Holder(View itemView) {
            super(itemView);
            btn_linkaja = itemView.findViewById(R.id.btn_linkaja);
            txt_mst_linkaja_nama = itemView.findViewById(R.id.txt_mst_linkaja_nama);
            txt_mst_linkaja_total = itemView.findViewById(R.id.txt_mst_linkaja_total);
            txt_mst_linkaja_keterangan = itemView.findViewById(R.id.txt_mst_linkaja_keterangan);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_mst_linkaja_notasi = itemView.findViewById(R.id.txt_mst_linkaja_notasi);
            txt_mst_linkaja_poin = itemView.findViewById(R.id.txt_mst_linkaja_poin);
        }
    }


}
