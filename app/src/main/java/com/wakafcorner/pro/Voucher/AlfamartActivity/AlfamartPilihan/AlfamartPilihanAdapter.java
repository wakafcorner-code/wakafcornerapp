package com.wakafcorner.pro.Voucher.AlfamartActivity.AlfamartPilihan;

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
import com.wakafcorner.pro.Voucher.AlfamartActivity.AlfamartRincianActivity;
import com.wakafcorner.pro.R;

import java.util.List;

public class AlfamartPilihanAdapter extends RecyclerView.Adapter<AlfamartPilihanAdapter.Holder> {

    private List<AlfamartPilihanModel> mListData;
    private Context mContext;
    String str_nomor;

    public AlfamartPilihanAdapter(List<AlfamartPilihanModel> mListData, Context mContext, String str_nomor) {
        this.mListData = mListData;
        this.mContext = mContext;
        this.str_nomor = str_nomor;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_pilihan_alfamart, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final AlfamartPilihanModel model = mListData.get(position);


        holder.txt_mst_alfamart_nama.setText(model.getMst_alfamart_nama());
        holder.txt_mst_alfamart_total.setText("Rp " + model.getMst_alfamart_total());

        if (model.getMst_alfamart_keterangan().length() > 0) {
            holder.txt_mst_alfamart_keterangan.setVisibility(View.VISIBLE);
            holder.txt_mst_alfamart_keterangan.setText(model.getMst_alfamart_keterangan());
        } else {
            holder.txt_mst_alfamart_keterangan.setVisibility(View.GONE);
            holder.txt_mst_alfamart_keterangan.setText(model.getMst_alfamart_keterangan());
        }

        holder.txt_mst_alfamart_poin.setText(model.getMst_alfamart_poin() + " Poin");

        //STATUS TIDAK AKTIF
        if (model.getMst_alfamart_status().equals("1")) {
            holder.btn_alfamart.setCardBackgroundColor(mContext.getResources().getColor(R.color.gray));
            holder.linear_notasi.setVisibility(View.GONE);
        } else {
            //STATUS AKTIF
            holder.btn_alfamart.setCardBackgroundColor(mContext.getResources().getColor(R.color.putih));

            //CEK NOTASI JIKA STATUS AKTIF
            if (model.getMst_alfamart_notasi().length() > 0) {
                holder.linear_notasi.setVisibility(View.VISIBLE);
                holder.txt_mst_alfamart_notasi.setText(model.getMst_alfamart_notasi());
            } else {
                holder.linear_notasi.setVisibility(View.GONE);
                holder.txt_mst_alfamart_notasi.setText(model.getMst_alfamart_notasi());
            }
        }

        holder.btn_alfamart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getMst_alfamart_status().equals("0")) {
                    try {
                        Intent in = new Intent(mContext, AlfamartRincianActivity.class);
                        in.putExtra("mst_alfamart_kode", model.getMst_alfamart_kode());
                        in.putExtra("trx_alfamart_nomor", str_nomor);
                        in.putExtra("trx_alfamart_nama", model.getMst_alfamart_nama());
                        in.putExtra("trx_alfamart_keterangan", model.getMst_alfamart_keterangan());
                        in.putExtra("trx_alfamart_notasi", model.getMst_alfamart_notasi());
                        in.putExtra("trx_alfamart_poin", model.getMst_alfamart_poin());
                        in.putExtra("trx_alfamart_harga", model.getMst_alfamart_harga());
                        in.putExtra("trx_alfamart_admin", model.getMst_alfamart_admin());
                        in.putExtra("trx_alfamart_total", model.getMst_alfamart_total());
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

        CardView btn_alfamart;
        TextView txt_mst_alfamart_nama;
        TextView txt_mst_alfamart_total;
        TextView txt_mst_alfamart_keterangan;
        LinearLayout linear_notasi;
        TextView txt_mst_alfamart_notasi;
        TextView txt_mst_alfamart_poin;

        public Holder(View itemView) {
            super(itemView);
            btn_alfamart = itemView.findViewById(R.id.btn_alfamart);
            txt_mst_alfamart_nama = itemView.findViewById(R.id.txt_mst_alfamart_nama);
            txt_mst_alfamart_total = itemView.findViewById(R.id.txt_mst_alfamart_total);
            txt_mst_alfamart_keterangan = itemView.findViewById(R.id.txt_mst_alfamart_keterangan);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_mst_alfamart_notasi = itemView.findViewById(R.id.txt_mst_alfamart_notasi);
            txt_mst_alfamart_poin = itemView.findViewById(R.id.txt_mst_alfamart_poin);
        }
    }


}
