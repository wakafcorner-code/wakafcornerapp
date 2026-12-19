package com.wakafcorner.pro.SaldoDriver.ShopeeDriverActivity.ShopeeDriverRiwayatActivity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.wakafcorner.pro.SaldoDriver.ShopeeDriverActivity.ShopeeDriverDetailActivity;
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.Utility.Server;
import com.squareup.picasso.Picasso;

import java.util.List;

public class ShopeeDriverRiwayatAdapter extends RecyclerView.Adapter<ShopeeDriverRiwayatAdapter.Holder> {

    private List<ShopeeDriverRiwayatModel> mListData;
    private Context mContext;


    public ShopeeDriverRiwayatAdapter(List<ShopeeDriverRiwayatModel> mListData, Context mContext) {
        this.mListData = mListData;
        this.mContext = mContext;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_riwayat_shopee_driver, parent, false);

        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final ShopeeDriverRiwayatModel model = mListData.get(position);

        Picasso.get().load(Server.api_gambar_riwayat + model.getTrx_shopee_driver_icon())
                .fit()
                .placeholder(R.drawable.cirlce_abu)
                .into(holder.img_trx_shopee_driver_icon);

        holder.txt_trx_shopee_driver_status.setText(model.getTrx_shopee_driver_status());
        holder.txt_trx_shopee_driver_nama.setText(model.getTrx_shopee_driver_nama());
        holder.txt_trx_shopee_driver_total.setText("Rp " + model.getTrx_shopee_driver_total());
        holder.txt_trx_shopee_driver_nomor.setText(model.getTrx_shopee_driver_nomor());
        holder.txt_trx_shopee_driver_tanggal.setText(model.getTrx_shopee_driver_tanggal());

        if (model.getTrx_shopee_driver_notasi().length() > 0) {
            holder.linear_notasi.setVisibility(View.VISIBLE);
            holder.txt_trx_shopee_driver_notasi.setText(model.getTrx_shopee_driver_notasi());
        } else {
            holder.linear_notasi.setVisibility(View.GONE);
            holder.txt_trx_shopee_driver_notasi.setText(model.getTrx_shopee_driver_notasi());
        }

        holder.btn_riwayat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {
                    Intent in = new Intent(mContext, ShopeeDriverDetailActivity.class);
                    in.putExtra("trx_shopee_driver_kode", model.getTrx_shopee_driver_kode());
                    mContext.startActivity(in);
                    ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                } catch (Exception e) {
                    e.printStackTrace();
                    FirebaseCrashlytics.getInstance().recordException(e);
                }
            }
        });


    }

    @Override
    public int getItemCount() {
        return mListData.size();
    }

    public static class Holder extends RecyclerView.ViewHolder {

        CardView btn_riwayat;
        ImageView img_trx_shopee_driver_icon;
        TextView txt_trx_shopee_driver_status;
        TextView txt_trx_shopee_driver_nama;
        TextView txt_trx_shopee_driver_total;
        TextView txt_trx_shopee_driver_nomor;
        TextView txt_trx_shopee_driver_tanggal;
        LinearLayout linear_notasi;
        TextView txt_trx_shopee_driver_notasi;

        public Holder(View itemView) {
            super(itemView);
            btn_riwayat = itemView.findViewById(R.id.btn_riwayat);
            img_trx_shopee_driver_icon = itemView.findViewById(R.id.img_trx_shopee_driver_icon);
            txt_trx_shopee_driver_status = itemView.findViewById(R.id.txt_trx_shopee_driver_status);
            txt_trx_shopee_driver_nama = itemView.findViewById(R.id.txt_trx_shopee_driver_nama);
            txt_trx_shopee_driver_total = itemView.findViewById(R.id.txt_trx_shopee_driver_total);
            txt_trx_shopee_driver_nomor = itemView.findViewById(R.id.txt_trx_shopee_driver_nomor);
            txt_trx_shopee_driver_tanggal = itemView.findViewById(R.id.txt_trx_shopee_driver_tanggal);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_trx_shopee_driver_notasi = itemView.findViewById(R.id.txt_trx_shopee_driver_notasi);
        }
    }

}
