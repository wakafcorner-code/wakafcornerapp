package com.wakafcorner.pro.IsiUlang.PulsaActivity.PulsaRiwayatActivity;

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
import com.wakafcorner.pro.IsiUlang.PulsaActivity.PulsaDetailActivity;
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.Utility.Server;
import com.squareup.picasso.Picasso;

import java.util.List;

public class PulsaRiwayatAdapter extends RecyclerView.Adapter<PulsaRiwayatAdapter.Holder> {

    private List<PulsaRiwayatModel> mListData;
    private Context mContext;


    public PulsaRiwayatAdapter(List<PulsaRiwayatModel> mListData, Context mContext) {
        this.mListData = mListData;
        this.mContext = mContext;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_riwayat_pulsa, parent, false);

        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final PulsaRiwayatModel model = mListData.get(position);

        Picasso.get().load(Server.api_gambar_riwayat + model.getTrx_pulsa_icon())
                .fit()
                .placeholder(R.drawable.cirlce_abu)
                .into(holder.img_trx_pulsa_icon);

        holder.txt_trx_pulsa_status.setText(model.getTrx_pulsa_status());
        holder.txt_trx_pulsa_nama.setText(model.getTrx_pulsa_nama());
        holder.txt_trx_pulsa_total.setText("Rp " + model.getTrx_pulsa_total());
        holder.txt_trx_pulsa_nomor.setText(model.getTrx_pulsa_nomor());
        holder.txt_trx_pulsa_tanggal.setText(model.getTrx_pulsa_tanggal());

        if (model.getTrx_pulsa_notasi().length() > 0) {
            holder.linear_notasi.setVisibility(View.VISIBLE);
            holder.txt_trx_pulsa_notasi.setText(model.getTrx_pulsa_notasi());
        } else {
            holder.linear_notasi.setVisibility(View.GONE);
            holder.txt_trx_pulsa_notasi.setText(model.getTrx_pulsa_notasi());
        }

        holder.btn_riwayat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {
                    Intent in = new Intent(mContext, PulsaDetailActivity.class);
                    in.putExtra("trx_pulsa_kode", model.getTrx_pulsa_kode());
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
        ImageView img_trx_pulsa_icon;
        TextView txt_trx_pulsa_status;
        TextView txt_trx_pulsa_nama;
        TextView txt_trx_pulsa_total;
        TextView txt_trx_pulsa_nomor;
        TextView txt_trx_pulsa_tanggal;
        LinearLayout linear_notasi;
        TextView txt_trx_pulsa_notasi;

        public Holder(View itemView) {
            super(itemView);
            btn_riwayat = itemView.findViewById(R.id.btn_riwayat);
            img_trx_pulsa_icon = itemView.findViewById(R.id.img_trx_pulsa_icon);
            txt_trx_pulsa_status = itemView.findViewById(R.id.txt_trx_pulsa_status);
            txt_trx_pulsa_nama = itemView.findViewById(R.id.txt_trx_pulsa_nama);
            txt_trx_pulsa_total = itemView.findViewById(R.id.txt_trx_pulsa_total);
            txt_trx_pulsa_nomor = itemView.findViewById(R.id.txt_trx_pulsa_nomor);
            txt_trx_pulsa_tanggal = itemView.findViewById(R.id.txt_trx_pulsa_tanggal);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_trx_pulsa_notasi = itemView.findViewById(R.id.txt_trx_pulsa_notasi);
        }
    }

}
