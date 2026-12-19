package com.wakafcorner.pro.Voucher.AxisActivity.AxisPilihan;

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
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.Voucher.AxisActivity.AxisRincianActivity;

import java.util.List;

public class AxisPilihanAdapter extends RecyclerView.Adapter<AxisPilihanAdapter.Holder> {

    private List<AxisPilihanModel> mListData;
    private Context mContext;
    String str_nomor;

    public AxisPilihanAdapter(List<AxisPilihanModel> mListData, Context mContext, String str_nomor) {
        this.mListData = mListData;
        this.mContext = mContext;
        this.str_nomor = str_nomor;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_pilihan_axis, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final AxisPilihanModel model = mListData.get(position);


        holder.txt_mst_voucher_axis_nama.setText(model.getMst_voucher_axis_nama());
        holder.txt_mst_voucher_axis_total.setText("Rp " + model.getMst_voucher_axis_total());

        if (model.getMst_voucher_axis_keterangan().length() > 0) {
            holder.txt_mst_voucher_axis_keterangan.setVisibility(View.VISIBLE);
            holder.txt_mst_voucher_axis_keterangan.setText(model.getMst_voucher_axis_keterangan());
        } else {
            holder.txt_mst_voucher_axis_keterangan.setVisibility(View.GONE);
            holder.txt_mst_voucher_axis_keterangan.setText(model.getMst_voucher_axis_keterangan());
        }

        holder.txt_mst_voucher_axis_poin.setText(model.getMst_voucher_axis_poin() + " Poin");

        //STATUS TIDAK AKTIF
        if (model.getMst_voucher_axis_status().equals("1")) {
            holder.btn_voucher_axis.setCardBackgroundColor(mContext.getResources().getColor(R.color.gray));
            holder.linear_notasi.setVisibility(View.GONE);
        } else {
            //STATUS AKTIF
            holder.btn_voucher_axis.setCardBackgroundColor(mContext.getResources().getColor(R.color.putih));

            //CEK NOTASI JIKA STATUS AKTIF
            if (model.getMst_voucher_axis_notasi().length() > 0) {
                holder.linear_notasi.setVisibility(View.VISIBLE);
                holder.txt_mst_voucher_axis_notasi.setText(model.getMst_voucher_axis_notasi());
            } else {
                holder.linear_notasi.setVisibility(View.GONE);
                holder.txt_mst_voucher_axis_notasi.setText(model.getMst_voucher_axis_notasi());
            }
        }

        holder.btn_voucher_axis.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getMst_voucher_axis_status().equals("0")) {
                    try {
                        Intent in = new Intent(mContext, AxisRincianActivity.class);
                        in.putExtra("mst_voucher_axis_kode", model.getMst_voucher_axis_kode());
                        in.putExtra("trx_voucher_axis_kategori", model.getMst_voucher_axis_kategori());
                        in.putExtra("trx_voucher_axis_nomor", str_nomor);
                        in.putExtra("trx_voucher_axis_nama", model.getMst_voucher_axis_nama());
                        in.putExtra("trx_voucher_axis_keterangan", model.getMst_voucher_axis_keterangan());
                        in.putExtra("trx_voucher_axis_notasi", model.getMst_voucher_axis_notasi());
                        in.putExtra("trx_voucher_axis_poin", model.getMst_voucher_axis_poin());
                        in.putExtra("trx_voucher_axis_harga", model.getMst_voucher_axis_harga());
                        in.putExtra("trx_voucher_axis_admin", model.getMst_voucher_axis_admin());
                        in.putExtra("trx_voucher_axis_total", model.getMst_voucher_axis_total());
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

        CardView btn_voucher_axis;
        TextView txt_mst_voucher_axis_nama;
        TextView txt_mst_voucher_axis_total;
        TextView txt_mst_voucher_axis_keterangan;
        LinearLayout linear_notasi;
        TextView txt_mst_voucher_axis_notasi;
        TextView txt_mst_voucher_axis_poin;

        public Holder(View itemView) {
            super(itemView);
            btn_voucher_axis = itemView.findViewById(R.id.btn_voucher_axis);
            txt_mst_voucher_axis_nama = itemView.findViewById(R.id.txt_mst_voucher_axis_nama);
            txt_mst_voucher_axis_total = itemView.findViewById(R.id.txt_mst_voucher_axis_total);
            txt_mst_voucher_axis_keterangan = itemView.findViewById(R.id.txt_mst_voucher_axis_keterangan);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_mst_voucher_axis_notasi = itemView.findViewById(R.id.txt_mst_voucher_axis_notasi);
            txt_mst_voucher_axis_poin = itemView.findViewById(R.id.txt_mst_voucher_axis_poin);
        }
    }


}
