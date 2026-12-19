package com.wakafcorner.pro.SaldoDriver.GrabDriverActivity.GrabDriverPilihan;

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
import com.wakafcorner.pro.SaldoDriver.GrabDriverActivity.GrabDriverRincianActivity;
import com.wakafcorner.pro.R;

import java.util.List;

public class GrabDriverPilihanAdapter extends RecyclerView.Adapter<GrabDriverPilihanAdapter.Holder> {

    private List<GrabDriverPilihanModel> mListData;
    private Context mContext;
    String str_nomor;

    public GrabDriverPilihanAdapter(List<GrabDriverPilihanModel> mListData, Context mContext, String str_nomor) {
        this.mListData = mListData;
        this.mContext = mContext;
        this.str_nomor = str_nomor;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_pilihan_grab_driver, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final GrabDriverPilihanModel model = mListData.get(position);


        holder.txt_mst_grab_driver_nama.setText(model.getMst_grab_driver_nama());
        holder.txt_mst_grab_driver_total.setText("Rp " + model.getMst_grab_driver_total());

        if (model.getMst_grab_driver_keterangan().length() > 0) {
            holder.txt_mst_grab_driver_keterangan.setVisibility(View.VISIBLE);
            holder.txt_mst_grab_driver_keterangan.setText(model.getMst_grab_driver_keterangan());
        } else {
            holder.txt_mst_grab_driver_keterangan.setVisibility(View.GONE);
            holder.txt_mst_grab_driver_keterangan.setText(model.getMst_grab_driver_keterangan());
        }

        holder.txt_mst_grab_driver_poin.setText(model.getMst_grab_driver_poin() + " Poin");

        //STATUS TIDAK AKTIF
        if (model.getMst_grab_driver_status().equals("1")) {
            holder.btn_grab_driver.setCardBackgroundColor(mContext.getResources().getColor(R.color.gray));
            holder.linear_notasi.setVisibility(View.GONE);
        } else {
            //STATUS AKTIF
            holder.btn_grab_driver.setCardBackgroundColor(mContext.getResources().getColor(R.color.putih));

            //CEK NOTASI JIKA STATUS AKTIF
            if (model.getMst_grab_driver_notasi().length() > 0) {
                holder.linear_notasi.setVisibility(View.VISIBLE);
                holder.txt_mst_grab_driver_notasi.setText(model.getMst_grab_driver_notasi());
            } else {
                holder.linear_notasi.setVisibility(View.GONE);
                holder.txt_mst_grab_driver_notasi.setText(model.getMst_grab_driver_notasi());
            }
        }

        holder.btn_grab_driver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getMst_grab_driver_status().equals("0")) {
                    try {
                        Intent in = new Intent(mContext, GrabDriverRincianActivity.class);
                        in.putExtra("mst_grab_driver_kode", model.getMst_grab_driver_kode());
                        in.putExtra("trx_grab_driver_nomor", str_nomor);
                        in.putExtra("trx_grab_driver_nama", model.getMst_grab_driver_nama());
                        in.putExtra("trx_grab_driver_keterangan", model.getMst_grab_driver_keterangan());
                        in.putExtra("trx_grab_driver_notasi", model.getMst_grab_driver_notasi());
                        in.putExtra("trx_grab_driver_poin", model.getMst_grab_driver_poin());
                        in.putExtra("trx_grab_driver_harga", model.getMst_grab_driver_harga());
                        in.putExtra("trx_grab_driver_admin", model.getMst_grab_driver_admin());
                        in.putExtra("trx_grab_driver_total", model.getMst_grab_driver_total());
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

        CardView btn_grab_driver;
        TextView txt_mst_grab_driver_nama;
        TextView txt_mst_grab_driver_total;
        TextView txt_mst_grab_driver_keterangan;
        LinearLayout linear_notasi;
        TextView txt_mst_grab_driver_notasi;
        TextView txt_mst_grab_driver_poin;

        public Holder(View itemView) {
            super(itemView);
            btn_grab_driver = itemView.findViewById(R.id.btn_grab_driver);
            txt_mst_grab_driver_nama = itemView.findViewById(R.id.txt_mst_grab_driver_nama);
            txt_mst_grab_driver_total = itemView.findViewById(R.id.txt_mst_grab_driver_total);
            txt_mst_grab_driver_keterangan = itemView.findViewById(R.id.txt_mst_grab_driver_keterangan);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_mst_grab_driver_notasi = itemView.findViewById(R.id.txt_mst_grab_driver_notasi);
            txt_mst_grab_driver_poin = itemView.findViewById(R.id.txt_mst_grab_driver_poin);
        }
    }


}
