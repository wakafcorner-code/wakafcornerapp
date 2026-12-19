package com.wakafcorner.pro.Voucher.BukalapakActivity.BukalapakRiwayatActivity;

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
import com.wakafcorner.pro.Voucher.BukalapakActivity.BukalapakDetailActivity;
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.Utility.Server;
import com.squareup.picasso.Picasso;

import java.util.List;

public class BukalapakRiwayatAdapter extends RecyclerView.Adapter<BukalapakRiwayatAdapter.Holder> {

    private List<BukalapakRiwayatModel> mListData;
    private Context mContext;


    public BukalapakRiwayatAdapter(List<BukalapakRiwayatModel> mListData, Context mContext) {
        this.mListData = mListData;
        this.mContext = mContext;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_riwayat_bukalapak, parent, false);

        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final BukalapakRiwayatModel model = mListData.get(position);

        Picasso.get().load(Server.api_gambar_riwayat + model.getTrx_bukalapak_icon())
                .fit()
                .placeholder(R.drawable.cirlce_abu)
                .into(holder.img_trx_bukalapak_icon);

        holder.txt_trx_bukalapak_status.setText(model.getTrx_bukalapak_status());
        holder.txt_trx_bukalapak_nama.setText(model.getTrx_bukalapak_nama());
        holder.txt_trx_bukalapak_total.setText("Rp " + model.getTrx_bukalapak_total());
        holder.txt_trx_bukalapak_nomor.setText(model.getTrx_bukalapak_nomor());
        holder.txt_trx_bukalapak_tanggal.setText(model.getTrx_bukalapak_tanggal());

        if (model.getTrx_bukalapak_notasi().length() > 0) {
            holder.linear_notasi.setVisibility(View.VISIBLE);
            holder.txt_trx_bukalapak_notasi.setText(model.getTrx_bukalapak_notasi());
        } else {
            holder.linear_notasi.setVisibility(View.GONE);
            holder.txt_trx_bukalapak_notasi.setText(model.getTrx_bukalapak_notasi());
        }

        holder.btn_riwayat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {
                    Intent in = new Intent(mContext, BukalapakDetailActivity.class);
                    in.putExtra("trx_bukalapak_kode", model.getTrx_bukalapak_kode());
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
        ImageView img_trx_bukalapak_icon;
        TextView txt_trx_bukalapak_status;
        TextView txt_trx_bukalapak_nama;
        TextView txt_trx_bukalapak_total;
        TextView txt_trx_bukalapak_nomor;
        TextView txt_trx_bukalapak_tanggal;
        LinearLayout linear_notasi;
        TextView txt_trx_bukalapak_notasi;

        public Holder(View itemView) {
            super(itemView);
            btn_riwayat = itemView.findViewById(R.id.btn_riwayat);
            img_trx_bukalapak_icon = itemView.findViewById(R.id.img_trx_bukalapak_icon);
            txt_trx_bukalapak_status = itemView.findViewById(R.id.txt_trx_bukalapak_status);
            txt_trx_bukalapak_nama = itemView.findViewById(R.id.txt_trx_bukalapak_nama);
            txt_trx_bukalapak_total = itemView.findViewById(R.id.txt_trx_bukalapak_total);
            txt_trx_bukalapak_nomor = itemView.findViewById(R.id.txt_trx_bukalapak_nomor);
            txt_trx_bukalapak_tanggal = itemView.findViewById(R.id.txt_trx_bukalapak_tanggal);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_trx_bukalapak_notasi = itemView.findViewById(R.id.txt_trx_bukalapak_notasi);
        }
    }

}
