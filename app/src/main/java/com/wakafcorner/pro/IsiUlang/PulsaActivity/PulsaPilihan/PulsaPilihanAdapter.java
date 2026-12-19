package com.wakafcorner.pro.IsiUlang.PulsaActivity.PulsaPilihan;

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
import com.wakafcorner.pro.IsiUlang.PulsaActivity.PulsaRincianActivity;
import com.wakafcorner.pro.R;

import java.util.List;

public class PulsaPilihanAdapter extends RecyclerView.Adapter<PulsaPilihanAdapter.Holder> {

    private List<PulsaPilihanModel> mListData;
    private Context mContext;
    String str_nomor;

    public PulsaPilihanAdapter(List<PulsaPilihanModel> mListData, Context mContext, String str_nomor) {
        this.mListData = mListData;
        this.mContext = mContext;
        this.str_nomor = str_nomor;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_pilihan_pulsa, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final PulsaPilihanModel model = mListData.get(position);


        holder.txt_mst_pulsa_nama.setText(model.getMst_pulsa_nama());
        holder.txt_mst_pulsa_total.setText("Rp " + model.getMst_pulsa_total());

        if (model.getMst_pulsa_keterangan().length() > 0) {
            holder.txt_mst_pulsa_keterangan.setVisibility(View.VISIBLE);
            holder.txt_mst_pulsa_keterangan.setText(model.getMst_pulsa_keterangan());
        } else {
            holder.txt_mst_pulsa_keterangan.setVisibility(View.GONE);
            holder.txt_mst_pulsa_keterangan.setText(model.getMst_pulsa_keterangan());
        }

        holder.txt_mst_pulsa_poin.setText(model.getMst_pulsa_poin() + " Poin");

        //STATUS TIDAK AKTIF
        if (model.getMst_pulsa_status().equals("1")) {
            holder.btn_pulsa.setCardBackgroundColor(mContext.getResources().getColor(R.color.gray));
            holder.linear_notasi.setVisibility(View.GONE);
        } else {
            //STATUS AKTIF
            holder.btn_pulsa.setCardBackgroundColor(mContext.getResources().getColor(R.color.putih));

            //CEK NOTASI JIKA STATUS AKTIF
            if (model.getMst_pulsa_notasi().length() > 0) {
                holder.linear_notasi.setVisibility(View.VISIBLE);
                holder.txt_mst_pulsa_notasi.setText(model.getMst_pulsa_notasi());
            } else {
                holder.linear_notasi.setVisibility(View.GONE);
                holder.txt_mst_pulsa_notasi.setText(model.getMst_pulsa_notasi());
            }
        }

        holder.btn_pulsa.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getMst_pulsa_status().equals("0")) {
                    try {
                        Intent in = new Intent(mContext, PulsaRincianActivity.class);
                        in.putExtra("mst_pulsa_kode", model.getMst_pulsa_kode());
                        in.putExtra("trx_pulsa_operator", model.getMst_pulsa_operator());
                        in.putExtra("trx_pulsa_nomor", str_nomor);
                        in.putExtra("trx_pulsa_nama", model.getMst_pulsa_nama());
                        in.putExtra("trx_pulsa_keterangan", model.getMst_pulsa_keterangan());
                        in.putExtra("trx_pulsa_notasi", model.getMst_pulsa_notasi());
                        in.putExtra("trx_pulsa_poin", model.getMst_pulsa_poin());
                        in.putExtra("trx_pulsa_harga", model.getMst_pulsa_harga());
                        in.putExtra("trx_pulsa_admin", model.getMst_pulsa_admin());
                        in.putExtra("trx_pulsa_total", model.getMst_pulsa_total());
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

        CardView btn_pulsa;
        TextView txt_mst_pulsa_nama;
        TextView txt_mst_pulsa_total;
        TextView txt_mst_pulsa_keterangan;
        LinearLayout linear_notasi;
        TextView txt_mst_pulsa_notasi;
        TextView txt_mst_pulsa_poin;

        public Holder(View itemView) {
            super(itemView);
            btn_pulsa = itemView.findViewById(R.id.btn_pulsa);
            txt_mst_pulsa_nama = itemView.findViewById(R.id.txt_mst_pulsa_nama);
            txt_mst_pulsa_total = itemView.findViewById(R.id.txt_mst_pulsa_total);
            txt_mst_pulsa_keterangan = itemView.findViewById(R.id.txt_mst_pulsa_keterangan);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_mst_pulsa_notasi = itemView.findViewById(R.id.txt_mst_pulsa_notasi);
            txt_mst_pulsa_poin = itemView.findViewById(R.id.txt_mst_pulsa_poin);
        }
    }


}
