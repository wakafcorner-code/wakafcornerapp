package com.wakafcorner.pro.DompetDigital.DanaActivity.DanaPilihan;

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
import com.wakafcorner.pro.DompetDigital.DanaActivity.DanaRincianActivity;
import com.wakafcorner.pro.R;

import java.util.List;

public class DanaPilihanAdapter extends RecyclerView.Adapter<DanaPilihanAdapter.Holder> {

    private List<DanaPilihanModel> mListData;
    private Context mContext;
    String str_nomor;

    public DanaPilihanAdapter(List<DanaPilihanModel> mListData, Context mContext, String str_nomor) {
        this.mListData = mListData;
        this.mContext = mContext;
        this.str_nomor = str_nomor;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_pilihan_dana, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final DanaPilihanModel model = mListData.get(position);


        holder.txt_mst_dana_nama.setText(model.getMst_dana_nama());
        holder.txt_mst_dana_total.setText("Rp " + model.getMst_dana_total());

        if (model.getMst_dana_keterangan().length() > 0) {
            holder.txt_mst_dana_keterangan.setVisibility(View.VISIBLE);
            holder.txt_mst_dana_keterangan.setText(model.getMst_dana_keterangan());
        } else {
            holder.txt_mst_dana_keterangan.setVisibility(View.GONE);
            holder.txt_mst_dana_keterangan.setText(model.getMst_dana_keterangan());
        }

        holder.txt_mst_dana_poin.setText(model.getMst_dana_poin() + " Poin");

        //STATUS TIDAK AKTIF
        if (model.getMst_dana_status().equals("1")) {
            holder.btn_dana.setCardBackgroundColor(mContext.getResources().getColor(R.color.gray));
            holder.linear_notasi.setVisibility(View.GONE);
        } else {
            //STATUS AKTIF
            holder.btn_dana.setCardBackgroundColor(mContext.getResources().getColor(R.color.putih));

            //CEK NOTASI JIKA STATUS AKTIF
            if (model.getMst_dana_notasi().length() > 0) {
                holder.linear_notasi.setVisibility(View.VISIBLE);
                holder.txt_mst_dana_notasi.setText(model.getMst_dana_notasi());
            } else {
                holder.linear_notasi.setVisibility(View.GONE);
                holder.txt_mst_dana_notasi.setText(model.getMst_dana_notasi());
            }
        }

        holder.btn_dana.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getMst_dana_status().equals("0")) {
                    try {
                        Intent in = new Intent(mContext, DanaRincianActivity.class);
                        in.putExtra("mst_dana_kode", model.getMst_dana_kode());
                        in.putExtra("trx_dana_nomor", str_nomor);
                        in.putExtra("trx_dana_nama", model.getMst_dana_nama());
                        in.putExtra("trx_dana_keterangan", model.getMst_dana_keterangan());
                        in.putExtra("trx_dana_notasi", model.getMst_dana_notasi());
                        in.putExtra("trx_dana_poin", model.getMst_dana_poin());
                        in.putExtra("trx_dana_harga", model.getMst_dana_harga());
                        in.putExtra("trx_dana_admin", model.getMst_dana_admin());
                        in.putExtra("trx_dana_total", model.getMst_dana_total());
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

        CardView btn_dana;
        TextView txt_mst_dana_nama;
        TextView txt_mst_dana_total;
        TextView txt_mst_dana_keterangan;
        LinearLayout linear_notasi;
        TextView txt_mst_dana_notasi;
        TextView txt_mst_dana_poin;

        public Holder(View itemView) {
            super(itemView);
            btn_dana = itemView.findViewById(R.id.btn_dana);
            txt_mst_dana_nama = itemView.findViewById(R.id.txt_mst_dana_nama);
            txt_mst_dana_total = itemView.findViewById(R.id.txt_mst_dana_total);
            txt_mst_dana_keterangan = itemView.findViewById(R.id.txt_mst_dana_keterangan);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_mst_dana_notasi = itemView.findViewById(R.id.txt_mst_dana_notasi);
            txt_mst_dana_poin = itemView.findViewById(R.id.txt_mst_dana_poin);
        }
    }


}
