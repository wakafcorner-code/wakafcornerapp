package com.wakafcorner.pro.Voucher.VidioActivity.VidioRiwayatActivity;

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
import com.wakafcorner.pro.Voucher.IndomaretActivity.IndomaretDetailActivity;
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.Utility.Server;
import com.squareup.picasso.Picasso;

import java.util.List;

public class VidioRiwayatAdapter extends RecyclerView.Adapter<VidioRiwayatAdapter.Holder> {

    private List<VidioRiwayatModel> mListData;
    private Context mContext;


    public VidioRiwayatAdapter(List<VidioRiwayatModel> mListData, Context mContext) {
        this.mListData = mListData;
        this.mContext = mContext;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_riwayat_vidio, parent, false);

        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final VidioRiwayatModel model = mListData.get(position);

        Picasso.get().load(Server.api_gambar_riwayat + model.getTrx_vidio_icon())
                .fit()
                .placeholder(R.drawable.cirlce_abu)
                .into(holder.img_trx_vidio_icon);

        holder.txt_trx_vidio_status.setText(model.getTrx_vidio_status());
        holder.txt_trx_vidio_nama.setText(model.getTrx_vidio_nama());
        holder.txt_trx_vidio_total.setText("Rp " + model.getTrx_vidio_total());
        holder.txt_trx_vidio_nomor.setText(model.getTrx_vidio_nomor());
        holder.txt_trx_vidio_tanggal.setText(model.getTrx_vidio_tanggal());

        if (model.getTrx_vidio_notasi().length() > 0) {
            holder.linear_notasi.setVisibility(View.VISIBLE);
            holder.txt_trx_vidio_notasi.setText(model.getTrx_vidio_notasi());
        } else {
            holder.linear_notasi.setVisibility(View.GONE);
            holder.txt_trx_vidio_notasi.setText(model.getTrx_vidio_notasi());
        }

        holder.btn_riwayat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {
                    Intent in = new Intent(mContext, IndomaretDetailActivity.class);
                    in.putExtra("trx_vidio_kode", model.getTrx_vidio_kode());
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
        ImageView img_trx_vidio_icon;
        TextView txt_trx_vidio_status;
        TextView txt_trx_vidio_nama;
        TextView txt_trx_vidio_total;
        TextView txt_trx_vidio_nomor;
        TextView txt_trx_vidio_tanggal;
        LinearLayout linear_notasi;
        TextView txt_trx_vidio_notasi;

        public Holder(View itemView) {
            super(itemView);
            btn_riwayat = itemView.findViewById(R.id.btn_riwayat);
            img_trx_vidio_icon = itemView.findViewById(R.id.img_trx_vidio_icon);
            txt_trx_vidio_status = itemView.findViewById(R.id.txt_trx_vidio_status);
            txt_trx_vidio_nama = itemView.findViewById(R.id.txt_trx_vidio_nama);
            txt_trx_vidio_total = itemView.findViewById(R.id.txt_trx_vidio_total);
            txt_trx_vidio_nomor = itemView.findViewById(R.id.txt_trx_vidio_nomor);
            txt_trx_vidio_tanggal = itemView.findViewById(R.id.txt_trx_vidio_tanggal);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_trx_vidio_notasi = itemView.findViewById(R.id.txt_trx_vidio_notasi);
        }
    }

}
