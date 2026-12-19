package com.wakafcorner.pro.BayarTagihan.GasActivity.GasRiwayatActivity;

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
import com.wakafcorner.pro.BayarTagihan.GasActivity.GasDetailActivity;
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.Utility.Server;
import com.squareup.picasso.Picasso;

import java.util.List;

public class GasRiwayatAdapter extends RecyclerView.Adapter<GasRiwayatAdapter.Holder> {

    private List<GasRiwayatModel> mListData;
    private Context mContext;


    public GasRiwayatAdapter(List<GasRiwayatModel> mListData, Context mContext) {
        this.mListData = mListData;
        this.mContext = mContext;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_riwayat_gas, parent, false);

        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final GasRiwayatModel model = mListData.get(position);

        Picasso.get().load(Server.api_gambar_riwayat + model.getTrx_gas_icon())
                .fit()
                .placeholder(R.drawable.cirlce_abu)
                .into(holder.img_trx_gas_icon);

        holder.txt_trx_gas_status.setText(model.getTrx_gas_status());
        holder.txt_trx_gas_nama.setText(model.getTrx_gas_nama());
        holder.txt_trx_gas_total.setText("Rp " + model.getTrx_gas_total());
        holder.txt_trx_gas_nomor.setText(model.getTrx_gas_nomor());
        holder.txt_trx_gas_tanggal.setText(model.getTrx_gas_tanggal());

        if (model.getTrx_gas_notasi().length() > 0) {
            holder.linear_notasi.setVisibility(View.VISIBLE);
            holder.txt_trx_gas_notasi.setText(model.getTrx_gas_notasi());
        } else {
            holder.linear_notasi.setVisibility(View.GONE);
            holder.txt_trx_gas_notasi.setText(model.getTrx_gas_notasi());
        }

        holder.btn_riwayat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {
                    Intent in = new Intent(mContext, GasDetailActivity.class);
                    in.putExtra("trx_gas_kode", model.getTrx_gas_kode());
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
        ImageView img_trx_gas_icon;
        TextView txt_trx_gas_status;
        TextView txt_trx_gas_nama;
        TextView txt_trx_gas_total;
        TextView txt_trx_gas_nomor;
        TextView txt_trx_gas_tanggal;
        LinearLayout linear_notasi;
        TextView txt_trx_gas_notasi;

        public Holder(View itemView) {
            super(itemView);
            btn_riwayat = itemView.findViewById(R.id.btn_riwayat);
            img_trx_gas_icon = itemView.findViewById(R.id.img_trx_gas_icon);
            txt_trx_gas_status = itemView.findViewById(R.id.txt_trx_gas_status);
            txt_trx_gas_nama = itemView.findViewById(R.id.txt_trx_gas_nama);
            txt_trx_gas_total = itemView.findViewById(R.id.txt_trx_gas_total);
            txt_trx_gas_nomor = itemView.findViewById(R.id.txt_trx_gas_nomor);
            txt_trx_gas_tanggal = itemView.findViewById(R.id.txt_trx_gas_tanggal);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_trx_gas_notasi = itemView.findViewById(R.id.txt_trx_gas_notasi);
        }
    }

}
