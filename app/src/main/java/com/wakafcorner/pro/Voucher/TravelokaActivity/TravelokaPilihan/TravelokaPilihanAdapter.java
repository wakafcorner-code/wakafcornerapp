package com.wakafcorner.pro.Voucher.TravelokaActivity.TravelokaPilihan;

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
import com.wakafcorner.pro.Voucher.TravelokaActivity.TravelokaRincianActivity;
import com.wakafcorner.pro.R;

import java.util.List;

public class TravelokaPilihanAdapter extends RecyclerView.Adapter<TravelokaPilihanAdapter.Holder> {

    private List<TravelokaPilihanModel> mListData;
    private Context mContext;
    String str_nomor;

    public TravelokaPilihanAdapter(List<TravelokaPilihanModel> mListData, Context mContext, String str_nomor) {
        this.mListData = mListData;
        this.mContext = mContext;
        this.str_nomor = str_nomor;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_pilihan_traveloka, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final TravelokaPilihanModel model = mListData.get(position);


        holder.txt_mst_traveloka_nama.setText(model.getMst_traveloka_nama());
        holder.txt_mst_traveloka_total.setText("Rp " + model.getMst_traveloka_total());

        if (model.getMst_traveloka_keterangan().length() > 0) {
            holder.txt_mst_traveloka_keterangan.setVisibility(View.VISIBLE);
            holder.txt_mst_traveloka_keterangan.setText(model.getMst_traveloka_keterangan());
        } else {
            holder.txt_mst_traveloka_keterangan.setVisibility(View.GONE);
            holder.txt_mst_traveloka_keterangan.setText(model.getMst_traveloka_keterangan());
        }

        holder.txt_mst_traveloka_poin.setText(model.getMst_traveloka_poin() + " Poin");

        //STATUS TIDAK AKTIF
        if (model.getMst_traveloka_status().equals("1")) {
            holder.btn_traveloka.setCardBackgroundColor(mContext.getResources().getColor(R.color.gray));
            holder.linear_notasi.setVisibility(View.GONE);
        } else {
            //STATUS AKTIF
            holder.btn_traveloka.setCardBackgroundColor(mContext.getResources().getColor(R.color.putih));

            //CEK NOTASI JIKA STATUS AKTIF
            if (model.getMst_traveloka_notasi().length() > 0) {
                holder.linear_notasi.setVisibility(View.VISIBLE);
                holder.txt_mst_traveloka_notasi.setText(model.getMst_traveloka_notasi());
            } else {
                holder.linear_notasi.setVisibility(View.GONE);
                holder.txt_mst_traveloka_notasi.setText(model.getMst_traveloka_notasi());
            }
        }

        holder.btn_traveloka.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getMst_traveloka_status().equals("0")) {
                    try {
                        Intent in = new Intent(mContext, TravelokaRincianActivity.class);
                        in.putExtra("mst_traveloka_kode", model.getMst_traveloka_kode());
                        in.putExtra("trx_traveloka_nomor", str_nomor);
                        in.putExtra("trx_traveloka_nama", model.getMst_traveloka_nama());
                        in.putExtra("trx_traveloka_keterangan", model.getMst_traveloka_keterangan());
                        in.putExtra("trx_traveloka_notasi", model.getMst_traveloka_notasi());
                        in.putExtra("trx_traveloka_poin", model.getMst_traveloka_poin());
                        in.putExtra("trx_traveloka_harga", model.getMst_traveloka_harga());
                        in.putExtra("trx_traveloka_admin", model.getMst_traveloka_admin());
                        in.putExtra("trx_traveloka_total", model.getMst_traveloka_total());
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

        CardView btn_traveloka;
        TextView txt_mst_traveloka_nama;
        TextView txt_mst_traveloka_total;
        TextView txt_mst_traveloka_keterangan;
        LinearLayout linear_notasi;
        TextView txt_mst_traveloka_notasi;
        TextView txt_mst_traveloka_poin;

        public Holder(View itemView) {
            super(itemView);
            btn_traveloka = itemView.findViewById(R.id.btn_traveloka);
            txt_mst_traveloka_nama = itemView.findViewById(R.id.txt_mst_traveloka_nama);
            txt_mst_traveloka_total = itemView.findViewById(R.id.txt_mst_traveloka_total);
            txt_mst_traveloka_keterangan = itemView.findViewById(R.id.txt_mst_traveloka_keterangan);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_mst_traveloka_notasi = itemView.findViewById(R.id.txt_mst_traveloka_notasi);
            txt_mst_traveloka_poin = itemView.findViewById(R.id.txt_mst_traveloka_poin);
        }
    }


}
