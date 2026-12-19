package com.wakafcorner.pro.DompetDigital.OvoActivity.OvoPilihan;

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
import com.wakafcorner.pro.DompetDigital.OvoActivity.OvoRincianActivity;
import com.wakafcorner.pro.R;

import java.util.List;

public class OvoPilihanAdapter extends RecyclerView.Adapter<OvoPilihanAdapter.Holder> {

    private List<OvoPilihanModel> mListData;
    private Context mContext;
    String str_nomor;

    public OvoPilihanAdapter(List<OvoPilihanModel> mListData, Context mContext, String str_nomor) {
        this.mListData = mListData;
        this.mContext = mContext;
        this.str_nomor = str_nomor;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_pilihan_ovo, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final OvoPilihanModel model = mListData.get(position);


        holder.txt_mst_ovo_nama.setText(model.getMst_ovo_nama());
        holder.txt_mst_ovo_total.setText("Rp " + model.getMst_ovo_total());

        if (model.getMst_ovo_keterangan().length() > 0) {
            holder.txt_mst_ovo_keterangan.setVisibility(View.VISIBLE);
            holder.txt_mst_ovo_keterangan.setText(model.getMst_ovo_keterangan());
        } else {
            holder.txt_mst_ovo_keterangan.setVisibility(View.GONE);
            holder.txt_mst_ovo_keterangan.setText(model.getMst_ovo_keterangan());
        }

        holder.txt_mst_ovo_poin.setText(model.getMst_ovo_poin() + " Poin");

        //STATUS TIDAK AKTIF
        if (model.getMst_ovo_status().equals("1")) {
            holder.btn_ovo.setCardBackgroundColor(mContext.getResources().getColor(R.color.gray));
            holder.linear_notasi.setVisibility(View.GONE);
        } else {
            //STATUS AKTIF
            holder.btn_ovo.setCardBackgroundColor(mContext.getResources().getColor(R.color.putih));

            //CEK NOTASI JIKA STATUS AKTIF
            if (model.getMst_ovo_notasi().length() > 0) {
                holder.linear_notasi.setVisibility(View.VISIBLE);
                holder.txt_mst_ovo_notasi.setText(model.getMst_ovo_notasi());
            } else {
                holder.linear_notasi.setVisibility(View.GONE);
                holder.txt_mst_ovo_notasi.setText(model.getMst_ovo_notasi());
            }
        }

        holder.btn_ovo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getMst_ovo_status().equals("0")) {
                    try {
                        Intent in = new Intent(mContext, OvoRincianActivity.class);
                        in.putExtra("mst_ovo_kode", model.getMst_ovo_kode());
                        in.putExtra("trx_ovo_nomor", str_nomor);
                        in.putExtra("trx_ovo_nama", model.getMst_ovo_nama());
                        in.putExtra("trx_ovo_keterangan", model.getMst_ovo_keterangan());
                        in.putExtra("trx_ovo_notasi", model.getMst_ovo_notasi());
                        in.putExtra("trx_ovo_poin", model.getMst_ovo_poin());
                        in.putExtra("trx_ovo_harga", model.getMst_ovo_harga());
                        in.putExtra("trx_ovo_admin", model.getMst_ovo_admin());
                        in.putExtra("trx_ovo_total", model.getMst_ovo_total());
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

        CardView btn_ovo;
        TextView txt_mst_ovo_nama;
        TextView txt_mst_ovo_total;
        TextView txt_mst_ovo_keterangan;
        LinearLayout linear_notasi;
        TextView txt_mst_ovo_notasi;
        TextView txt_mst_ovo_poin;

        public Holder(View itemView) {
            super(itemView);
            btn_ovo = itemView.findViewById(R.id.btn_ovo);
            txt_mst_ovo_nama = itemView.findViewById(R.id.txt_mst_ovo_nama);
            txt_mst_ovo_total = itemView.findViewById(R.id.txt_mst_ovo_total);
            txt_mst_ovo_keterangan = itemView.findViewById(R.id.txt_mst_ovo_keterangan);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_mst_ovo_notasi = itemView.findViewById(R.id.txt_mst_ovo_notasi);
            txt_mst_ovo_poin = itemView.findViewById(R.id.txt_mst_ovo_poin);
        }
    }


}
