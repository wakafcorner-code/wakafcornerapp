package com.wakafcorner.pro.TransferActivity.TransferRiwayatActivity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.TransferActivity.TransferDetailActivity;
import com.wakafcorner.pro.Utility.Server;
import com.squareup.picasso.Picasso;

import java.util.List;

public class TransferRiwayatAdapter extends RecyclerView.Adapter<TransferRiwayatAdapter.Holder> {

    private List<TransferRiwayatModel> mListData;
    private Context mContext;


    public TransferRiwayatAdapter(List<TransferRiwayatModel> mListData, Context mContext) {
        this.mListData = mListData;
        this.mContext = mContext;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_riwayat_transfer, parent, false);

        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final TransferRiwayatModel model = mListData.get(position);

        Picasso.get().load(Server.api_gambar_riwayat + model.getTrx_transfer_icon())
                .fit()
                .placeholder(R.drawable.cirlce_abu)
                .into(holder.img_trx_transfer_icon);

        holder.txt_trx_transfer_status.setText(model.getTrx_transfer_status());
        holder.txt_trx_transfer_tujuan_nama.setText(model.getTrx_transfer_tujuan_nama());
        holder.txt_trx_transfer_total.setText("Rp " + model.getTrx_transfer_total());
        holder.txt_trx_transfer_tujuan_nomor.setText(model.getTrx_transfer_tujuan_nomor());
        holder.txt_trx_transfer_tanggal.setText(model.getTrx_transfer_tanggal());


        holder.btn_riwayat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {
                    Intent in = new Intent(mContext, TransferDetailActivity.class);
                    in.putExtra("trx_transfer_kode", model.getTrx_transfer_kode());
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
        ImageView img_trx_transfer_icon;
        TextView txt_trx_transfer_status;
        TextView txt_trx_transfer_tujuan_nama;
        TextView txt_trx_transfer_total;
        TextView txt_trx_transfer_tujuan_nomor;
        TextView txt_trx_transfer_tanggal;

        public Holder(View itemView) {
            super(itemView);
            btn_riwayat = itemView.findViewById(R.id.btn_riwayat);
            img_trx_transfer_icon = itemView.findViewById(R.id.img_trx_transfer_icon);
            txt_trx_transfer_status = itemView.findViewById(R.id.txt_trx_transfer_status);
            txt_trx_transfer_tujuan_nama = itemView.findViewById(R.id.txt_trx_transfer_tujuan_nama);
            txt_trx_transfer_total = itemView.findViewById(R.id.txt_trx_transfer_total);
            txt_trx_transfer_tujuan_nomor = itemView.findViewById(R.id.txt_trx_transfer_tujuan_nomor);
            txt_trx_transfer_tanggal = itemView.findViewById(R.id.txt_trx_transfer_tanggal);
        }
    }

}
