package com.wakafcorner.pro.DompetDigital.LinkajaActivity.LinkajaRiwayatActivity;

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
import com.wakafcorner.pro.DompetDigital.LinkajaActivity.LinkajaDetailActivity;
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.Utility.Server;
import com.squareup.picasso.Picasso;

import java.util.List;

public class LinkajaRiwayatAdapter extends RecyclerView.Adapter<LinkajaRiwayatAdapter.Holder> {

    private List<LinkajaRiwayatModel> mListData;
    private Context mContext;


    public LinkajaRiwayatAdapter(List<LinkajaRiwayatModel> mListData, Context mContext) {
        this.mListData = mListData;
        this.mContext = mContext;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_riwayat_linkaja, parent, false);

        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final LinkajaRiwayatModel model = mListData.get(position);

        Picasso.get().load(Server.api_gambar_riwayat + model.getTrx_linkaja_icon())
                .fit()
                .placeholder(R.drawable.cirlce_abu)
                .into(holder.img_trx_linkaja_icon);

        holder.txt_trx_linkaja_status.setText(model.getTrx_linkaja_status());
        holder.txt_trx_linkaja_nama.setText(model.getTrx_linkaja_nama());
        holder.txt_trx_linkaja_total.setText("Rp " + model.getTrx_linkaja_total());
        holder.txt_trx_linkaja_nomor.setText(model.getTrx_linkaja_nomor());
        holder.txt_trx_linkaja_tanggal.setText(model.getTrx_linkaja_tanggal());

        if (model.getTrx_linkaja_notasi().length() > 0) {
            holder.linear_notasi.setVisibility(View.VISIBLE);
            holder.txt_trx_linkaja_notasi.setText(model.getTrx_linkaja_notasi());
        } else {
            holder.linear_notasi.setVisibility(View.GONE);
            holder.txt_trx_linkaja_notasi.setText(model.getTrx_linkaja_notasi());
        }

        holder.btn_riwayat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {
                    Intent in = new Intent(mContext, LinkajaDetailActivity.class);
                    in.putExtra("trx_linkaja_kode", model.getTrx_linkaja_kode());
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
        ImageView img_trx_linkaja_icon;
        TextView txt_trx_linkaja_status;
        TextView txt_trx_linkaja_nama;
        TextView txt_trx_linkaja_total;
        TextView txt_trx_linkaja_nomor;
        TextView txt_trx_linkaja_tanggal;
        LinearLayout linear_notasi;
        TextView txt_trx_linkaja_notasi;

        public Holder(View itemView) {
            super(itemView);
            btn_riwayat = itemView.findViewById(R.id.btn_riwayat);
            img_trx_linkaja_icon = itemView.findViewById(R.id.img_trx_linkaja_icon);
            txt_trx_linkaja_status = itemView.findViewById(R.id.txt_trx_linkaja_status);
            txt_trx_linkaja_nama = itemView.findViewById(R.id.txt_trx_linkaja_nama);
            txt_trx_linkaja_total = itemView.findViewById(R.id.txt_trx_linkaja_total);
            txt_trx_linkaja_nomor = itemView.findViewById(R.id.txt_trx_linkaja_nomor);
            txt_trx_linkaja_tanggal = itemView.findViewById(R.id.txt_trx_linkaja_tanggal);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_trx_linkaja_notasi = itemView.findViewById(R.id.txt_trx_linkaja_notasi);
        }
    }

}
