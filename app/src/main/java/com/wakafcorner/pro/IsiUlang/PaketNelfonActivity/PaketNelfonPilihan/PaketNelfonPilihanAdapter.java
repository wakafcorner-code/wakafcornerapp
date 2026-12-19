package com.wakafcorner.pro.IsiUlang.PaketNelfonActivity.PaketNelfonPilihan;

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
import com.wakafcorner.pro.IsiUlang.PaketNelfonActivity.PaketNelfonRincianActivity;
import com.wakafcorner.pro.R;

import java.util.List;

public class PaketNelfonPilihanAdapter extends RecyclerView.Adapter<PaketNelfonPilihanAdapter.Holder> {

    private List<PaketNelfonPilihanModel> mListData;
    private Context mContext;
    String str_nomor;

    public PaketNelfonPilihanAdapter(List<PaketNelfonPilihanModel> mListData, Context mContext, String str_nomor) {
        this.mListData = mListData;
        this.mContext = mContext;
        this.str_nomor = str_nomor;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_pilihan_paket_nelfon, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final PaketNelfonPilihanModel model = mListData.get(position);


        holder.txt_mst_paket_nelfon_nama.setText(model.getMst_paket_nelfon_nama());
        holder.txt_mst_paket_nelfon_total.setText("Rp " + model.getMst_paket_nelfon_total());

        if (model.getMst_paket_nelfon_keterangan().length() > 0) {
            holder.txt_mst_paket_nelfon_keterangan.setVisibility(View.VISIBLE);
            holder.txt_mst_paket_nelfon_keterangan.setText(model.getMst_paket_nelfon_keterangan());
        } else {
            holder.txt_mst_paket_nelfon_keterangan.setVisibility(View.GONE);
            holder.txt_mst_paket_nelfon_keterangan.setText(model.getMst_paket_nelfon_keterangan());
        }

        holder.txt_mst_paket_nelfon_poin.setText(model.getMst_paket_nelfon_poin() + " Poin");

        //STATUS TIDAK AKTIF
        if (model.getMst_paket_nelfon_status().equals("1")) {
            holder.btn_paket_nelfon.setCardBackgroundColor(mContext.getResources().getColor(R.color.gray));
            holder.linear_notasi.setVisibility(View.GONE);
        } else {
            //STATUS AKTIF
            holder.btn_paket_nelfon.setCardBackgroundColor(mContext.getResources().getColor(R.color.putih));

            //CEK NOTASI JIKA STATUS AKTIF
            if (model.getMst_paket_nelfon_notasi().length() > 0) {
                holder.linear_notasi.setVisibility(View.VISIBLE);
                holder.txt_mst_paket_nelfon_notasi.setText(model.getMst_paket_nelfon_notasi());
            } else {
                holder.linear_notasi.setVisibility(View.GONE);
                holder.txt_mst_paket_nelfon_notasi.setText(model.getMst_paket_nelfon_notasi());
            }
        }

        holder.btn_paket_nelfon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getMst_paket_nelfon_status().equals("0")) {
                    try {
                        Intent in = new Intent(mContext, PaketNelfonRincianActivity.class);
                        in.putExtra("mst_paket_nelfon_kode", model.getMst_paket_nelfon_kode());
                        in.putExtra("trx_paket_nelfon_operator", model.getMst_paket_nelfon_operator());
                        in.putExtra("trx_paket_nelfon_nomor", str_nomor);
                        in.putExtra("trx_paket_nelfon_nama", model.getMst_paket_nelfon_nama());
                        in.putExtra("trx_paket_nelfon_keterangan", model.getMst_paket_nelfon_keterangan());
                        in.putExtra("trx_paket_nelfon_notasi", model.getMst_paket_nelfon_notasi());
                        in.putExtra("trx_paket_nelfon_poin", model.getMst_paket_nelfon_poin());
                        in.putExtra("trx_paket_nelfon_harga", model.getMst_paket_nelfon_harga());
                        in.putExtra("trx_paket_nelfon_admin", model.getMst_paket_nelfon_admin());
                        in.putExtra("trx_paket_nelfon_total", model.getMst_paket_nelfon_total());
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

        CardView btn_paket_nelfon;
        TextView txt_mst_paket_nelfon_nama;
        TextView txt_mst_paket_nelfon_total;
        TextView txt_mst_paket_nelfon_keterangan;
        LinearLayout linear_notasi;
        TextView txt_mst_paket_nelfon_notasi;
        TextView txt_mst_paket_nelfon_poin;

        public Holder(View itemView) {
            super(itemView);
            btn_paket_nelfon = itemView.findViewById(R.id.btn_paket_nelfon);
            txt_mst_paket_nelfon_nama = itemView.findViewById(R.id.txt_mst_paket_nelfon_nama);
            txt_mst_paket_nelfon_total = itemView.findViewById(R.id.txt_mst_paket_nelfon_total);
            txt_mst_paket_nelfon_keterangan = itemView.findViewById(R.id.txt_mst_paket_nelfon_keterangan);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_mst_paket_nelfon_notasi = itemView.findViewById(R.id.txt_mst_paket_nelfon_notasi);
            txt_mst_paket_nelfon_poin = itemView.findViewById(R.id.txt_mst_paket_nelfon_poin);
        }
    }


}
