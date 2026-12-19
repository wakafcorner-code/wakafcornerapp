package com.wakafcorner.pro.IsiUlang.MasaAktifActivity.MasaAktifPilihan;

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
import com.wakafcorner.pro.IsiUlang.MasaAktifActivity.MasaAktifRincianActivity;
import com.wakafcorner.pro.R;

import java.util.List;

public class MasaAktifPilihanAdapter extends RecyclerView.Adapter<MasaAktifPilihanAdapter.Holder> {

    private List<MasaAktifPilihanModel> mListData;
    private Context mContext;
    String str_nomor;

    public MasaAktifPilihanAdapter(List<MasaAktifPilihanModel> mListData, Context mContext, String str_nomor) {
        this.mListData = mListData;
        this.mContext = mContext;
        this.str_nomor = str_nomor;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_pilihan_masa_aktif, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final MasaAktifPilihanModel model = mListData.get(position);


        holder.txt_mst_masa_aktif_nama.setText(model.getMst_masa_aktif_nama());
        holder.txt_mst_masa_aktif_total.setText("Rp " + model.getMst_masa_aktif_total());

        if (model.getMst_masa_aktif_keterangan().length() > 0) {
            holder.txt_mst_masa_aktif_keterangan.setVisibility(View.VISIBLE);
            holder.txt_mst_masa_aktif_keterangan.setText(model.getMst_masa_aktif_keterangan());
        } else {
            holder.txt_mst_masa_aktif_keterangan.setVisibility(View.GONE);
            holder.txt_mst_masa_aktif_keterangan.setText(model.getMst_masa_aktif_keterangan());
        }

        holder.txt_mst_masa_aktif_poin.setText(model.getMst_masa_aktif_poin() + " Poin");

        //STATUS TIDAK AKTIF
        if (model.getMst_masa_aktif_status().equals("1")) {
            holder.btn_masa_aktif.setCardBackgroundColor(mContext.getResources().getColor(R.color.gray));
            holder.linear_notasi.setVisibility(View.GONE);
        } else {
            //STATUS AKTIF
            holder.btn_masa_aktif.setCardBackgroundColor(mContext.getResources().getColor(R.color.putih));

            //CEK NOTASI JIKA STATUS AKTIF
            if (model.getMst_masa_aktif_notasi().length() > 0) {
                holder.linear_notasi.setVisibility(View.VISIBLE);
                holder.txt_mst_masa_aktif_notasi.setText(model.getMst_masa_aktif_notasi());
            } else {
                holder.linear_notasi.setVisibility(View.GONE);
                holder.txt_mst_masa_aktif_notasi.setText(model.getMst_masa_aktif_notasi());
            }
        }

        holder.btn_masa_aktif.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getMst_masa_aktif_status().equals("0")) {
                    try {
                        Intent in = new Intent(mContext, MasaAktifRincianActivity.class);
                        in.putExtra("mst_masa_aktif_kode", model.getMst_masa_aktif_kode());
                        in.putExtra("trx_masa_aktif_operator", model.getMst_masa_aktif_operator());
                        in.putExtra("trx_masa_aktif_nomor", str_nomor);
                        in.putExtra("trx_masa_aktif_nama", model.getMst_masa_aktif_nama());
                        in.putExtra("trx_masa_aktif_keterangan", model.getMst_masa_aktif_keterangan());
                        in.putExtra("trx_masa_aktif_notasi", model.getMst_masa_aktif_notasi());
                        in.putExtra("trx_masa_aktif_poin", model.getMst_masa_aktif_poin());
                        in.putExtra("trx_masa_aktif_harga", model.getMst_masa_aktif_harga());
                        in.putExtra("trx_masa_aktif_admin", model.getMst_masa_aktif_admin());
                        in.putExtra("trx_masa_aktif_total", model.getMst_masa_aktif_total());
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

        CardView btn_masa_aktif;
        TextView txt_mst_masa_aktif_nama;
        TextView txt_mst_masa_aktif_total;
        TextView txt_mst_masa_aktif_keterangan;
        LinearLayout linear_notasi;
        TextView txt_mst_masa_aktif_notasi;
        TextView txt_mst_masa_aktif_poin;

        public Holder(View itemView) {
            super(itemView);
            btn_masa_aktif = itemView.findViewById(R.id.btn_masa_aktif);
            txt_mst_masa_aktif_nama = itemView.findViewById(R.id.txt_mst_masa_aktif_nama);
            txt_mst_masa_aktif_total = itemView.findViewById(R.id.txt_mst_masa_aktif_total);
            txt_mst_masa_aktif_keterangan = itemView.findViewById(R.id.txt_mst_masa_aktif_keterangan);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_mst_masa_aktif_notasi = itemView.findViewById(R.id.txt_mst_masa_aktif_notasi);
            txt_mst_masa_aktif_poin = itemView.findViewById(R.id.txt_mst_masa_aktif_poin);
        }
    }


}
