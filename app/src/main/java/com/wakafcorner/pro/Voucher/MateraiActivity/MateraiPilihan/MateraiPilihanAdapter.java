package com.wakafcorner.pro.Voucher.MateraiActivity.MateraiPilihan;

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
import com.wakafcorner.pro.Voucher.MateraiActivity.MateraiRincianActivity;
import com.wakafcorner.pro.R;

import java.util.List;

public class MateraiPilihanAdapter extends RecyclerView.Adapter<MateraiPilihanAdapter.Holder> {

    private List<MateraiPilihanModel> mListData;
    private Context mContext;
    String str_nomor;

    public MateraiPilihanAdapter(List<MateraiPilihanModel> mListData, Context mContext, String str_nomor) {
        this.mListData = mListData;
        this.mContext = mContext;
        this.str_nomor = str_nomor;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_pilihan_materai, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final MateraiPilihanModel model = mListData.get(position);


        holder.txt_mst_materai_nama.setText(model.getMst_materai_nama());
        holder.txt_mst_materai_total.setText("Rp " + model.getMst_materai_total());

        if (model.getMst_materai_keterangan().length() > 0) {
            holder.txt_mst_materai_keterangan.setVisibility(View.VISIBLE);
            holder.txt_mst_materai_keterangan.setText(model.getMst_materai_keterangan());
        } else {
            holder.txt_mst_materai_keterangan.setVisibility(View.GONE);
            holder.txt_mst_materai_keterangan.setText(model.getMst_materai_keterangan());
        }

        holder.txt_mst_materai_poin.setText(model.getMst_materai_poin() + " Poin");

        //STATUS TIDAK AKTIF
        if (model.getMst_materai_status().equals("1")) {
            holder.btn_materai.setCardBackgroundColor(mContext.getResources().getColor(R.color.gray));
            holder.linear_notasi.setVisibility(View.GONE);
        } else {
            //STATUS AKTIF
            holder.btn_materai.setCardBackgroundColor(mContext.getResources().getColor(R.color.putih));

            //CEK NOTASI JIKA STATUS AKTIF
            if (model.getMst_materai_notasi().length() > 0) {
                holder.linear_notasi.setVisibility(View.VISIBLE);
                holder.txt_mst_materai_notasi.setText(model.getMst_materai_notasi());
            } else {
                holder.linear_notasi.setVisibility(View.GONE);
                holder.txt_mst_materai_notasi.setText(model.getMst_materai_notasi());
            }
        }

        holder.btn_materai.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getMst_materai_status().equals("0")) {
                    try {
                        Intent in = new Intent(mContext, MateraiRincianActivity.class);
                        in.putExtra("mst_materai_kode", model.getMst_materai_kode());
                        in.putExtra("trx_materai_nomor", str_nomor);
                        in.putExtra("trx_materai_nama", model.getMst_materai_nama());
                        in.putExtra("trx_materai_keterangan", model.getMst_materai_keterangan());
                        in.putExtra("trx_materai_notasi", model.getMst_materai_notasi());
                        in.putExtra("trx_materai_poin", model.getMst_materai_poin());
                        in.putExtra("trx_materai_harga", model.getMst_materai_harga());
                        in.putExtra("trx_materai_admin", model.getMst_materai_admin());
                        in.putExtra("trx_materai_total", model.getMst_materai_total());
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

        CardView btn_materai;
        TextView txt_mst_materai_nama;
        TextView txt_mst_materai_total;
        TextView txt_mst_materai_keterangan;
        LinearLayout linear_notasi;
        TextView txt_mst_materai_notasi;
        TextView txt_mst_materai_poin;

        public Holder(View itemView) {
            super(itemView);
            btn_materai = itemView.findViewById(R.id.btn_materai);
            txt_mst_materai_nama = itemView.findViewById(R.id.txt_mst_materai_nama);
            txt_mst_materai_total = itemView.findViewById(R.id.txt_mst_materai_total);
            txt_mst_materai_keterangan = itemView.findViewById(R.id.txt_mst_materai_keterangan);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_mst_materai_notasi = itemView.findViewById(R.id.txt_mst_materai_notasi);
            txt_mst_materai_poin = itemView.findViewById(R.id.txt_mst_materai_poin);
        }
    }


}
