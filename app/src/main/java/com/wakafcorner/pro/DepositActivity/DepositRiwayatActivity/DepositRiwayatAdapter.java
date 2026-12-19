package com.wakafcorner.pro.DepositActivity.DepositRiwayatActivity;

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
import com.wakafcorner.pro.DepositActivity.DepositDetailActivity;
import com.wakafcorner.pro.DepositActivity.DepositRincianActivity;
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.Utility.Server;
import com.squareup.picasso.Picasso;

import java.util.List;

public class DepositRiwayatAdapter extends RecyclerView.Adapter<DepositRiwayatAdapter.Holder> {

    private List<DepositRiwayatModel> mListData;
    private Context mContext;


    public DepositRiwayatAdapter(List<DepositRiwayatModel> mListData, Context mContext) {
        this.mListData = mListData;
        this.mContext = mContext;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_riwayat_deposit, parent, false);

        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final DepositRiwayatModel model = mListData.get(position);

        Picasso.get().load(Server.api_gambar_riwayat + model.getTrx_deposit_icon())
                .fit()
                .placeholder(R.drawable.cirlce_abu)
                .into(holder.img_trx_deposit_icon);

        holder.txt_trx_deposit_jumlah.setText("Rp " + model.getTrx_deposit_jumlah());
        if (model.getTrx_deposit_channel().length() > 0) {
            holder.txt_trx_deposit_channel.setText(model.getTrx_deposit_channel());
        } else {
            holder.txt_trx_deposit_channel.setText("-");
        }
        holder.txt_trx_deposit_kode.setText(model.getTrx_deposit_kode());
        holder.txt_trx_deposit_status.setText(model.getTrx_deposit_status());
        holder.txt_trx_deposit_tanggal.setText(model.getTrx_deposit_tanggal());
        if (model.getTrx_deposit_notasi().length() > 0) {
            if (model.getTrx_deposit_rc().equals("0")) {
                holder.linear_notasi.setVisibility(View.VISIBLE);
                holder.txt_trx_deposit_notasi.setText(model.getTrx_deposit_notasi());
            } else {
                holder.linear_notasi.setVisibility(View.GONE);
                holder.txt_trx_deposit_notasi.setText(model.getTrx_deposit_notasi());
            }
        } else {
            holder.linear_notasi.setVisibility(View.GONE);
            holder.txt_trx_deposit_notasi.setText(model.getTrx_deposit_notasi());
        }

        holder.btn_riwayat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (model.getTrx_deposit_rc().equals("0")) {
                    try {
                        Intent in = new Intent(mContext, DepositRincianActivity.class);
                        in.putExtra("trx_deposit_kode", model.getTrx_deposit_kode());
                        in.putExtra("trx_deposit_tripay_reference", model.getTrx_deposit_tripay_reference());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                } else {
                    try {
                        Intent in = new Intent(mContext, DepositDetailActivity.class);
                        in.putExtra("trx_deposit_kode", model.getTrx_deposit_kode());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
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
        TextView txt_trx_deposit_jumlah;
        TextView txt_trx_deposit_channel;
        TextView txt_trx_deposit_kode;
        TextView txt_trx_deposit_tanggal;
        ImageView img_trx_deposit_icon;
        TextView txt_trx_deposit_status;
        LinearLayout linear_notasi;
        TextView txt_trx_deposit_notasi;

        public Holder(View itemView) {
            super(itemView);
            btn_riwayat = itemView.findViewById(R.id.btn_riwayat);
            txt_trx_deposit_jumlah = itemView.findViewById(R.id.txt_trx_deposit_jumlah);
            txt_trx_deposit_channel = itemView.findViewById(R.id.txt_trx_deposit_channel);
            txt_trx_deposit_kode = itemView.findViewById(R.id.txt_trx_deposit_kode);
            txt_trx_deposit_tanggal = itemView.findViewById(R.id.txt_trx_deposit_tanggal);
            img_trx_deposit_icon = itemView.findViewById(R.id.img_trx_deposit_icon);
            txt_trx_deposit_status = itemView.findViewById(R.id.txt_trx_deposit_status);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_trx_deposit_notasi = itemView.findViewById(R.id.txt_trx_deposit_notasi);
        }
    }

}
