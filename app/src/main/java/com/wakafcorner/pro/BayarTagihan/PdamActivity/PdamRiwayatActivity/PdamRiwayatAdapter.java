package com.wakafcorner.pro.BayarTagihan.PdamActivity.PdamRiwayatActivity;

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
import com.wakafcorner.pro.BayarTagihan.PdamActivity.PdamDetailActivity;
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.Utility.Server;
import com.squareup.picasso.Picasso;

import java.util.List;

public class PdamRiwayatAdapter extends RecyclerView.Adapter<PdamRiwayatAdapter.Holder> {

    private List<PdamRiwayatModel> mListData;
    private Context mContext;


    public PdamRiwayatAdapter(List<PdamRiwayatModel> mListData, Context mContext) {
        this.mListData = mListData;
        this.mContext = mContext;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_riwayat_pdam, parent, false);

        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final PdamRiwayatModel model = mListData.get(position);

        Picasso.get().load(Server.api_gambar_riwayat + model.getTrx_pdam_icon())
                .fit()
                .placeholder(R.drawable.cirlce_abu)
                .into(holder.img_trx_pdam_icon);

        holder.txt_trx_pdam_status.setText(model.getTrx_pdam_status());
        holder.txt_trx_pdam_nama.setText(model.getTrx_pdam_nama());
        holder.txt_trx_pdam_total.setText("Rp " + model.getTrx_pdam_total());
        holder.txt_trx_pdam_nomor.setText(model.getTrx_pdam_nomor());
        holder.txt_trx_pdam_tanggal.setText(model.getTrx_pdam_tanggal());

        if (model.getTrx_pdam_notasi().length() > 0) {
            holder.linear_notasi.setVisibility(View.VISIBLE);
            holder.txt_trx_pdam_notasi.setText(model.getTrx_pdam_notasi());
        } else {
            holder.linear_notasi.setVisibility(View.GONE);
            holder.txt_trx_pdam_notasi.setText(model.getTrx_pdam_notasi());
        }

        holder.btn_riwayat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {
                    Intent in = new Intent(mContext, PdamDetailActivity.class);
                    in.putExtra("trx_pdam_kode", model.getTrx_pdam_kode());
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
        ImageView img_trx_pdam_icon;
        TextView txt_trx_pdam_status;
        TextView txt_trx_pdam_nama;
        TextView txt_trx_pdam_total;
        TextView txt_trx_pdam_nomor;
        TextView txt_trx_pdam_tanggal;
        LinearLayout linear_notasi;
        TextView txt_trx_pdam_notasi;

        public Holder(View itemView) {
            super(itemView);
            btn_riwayat = itemView.findViewById(R.id.btn_riwayat);
            img_trx_pdam_icon = itemView.findViewById(R.id.img_trx_pdam_icon);
            txt_trx_pdam_status = itemView.findViewById(R.id.txt_trx_pdam_status);
            txt_trx_pdam_nama = itemView.findViewById(R.id.txt_trx_pdam_nama);
            txt_trx_pdam_total = itemView.findViewById(R.id.txt_trx_pdam_total);
            txt_trx_pdam_nomor = itemView.findViewById(R.id.txt_trx_pdam_nomor);
            txt_trx_pdam_tanggal = itemView.findViewById(R.id.txt_trx_pdam_tanggal);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_trx_pdam_notasi = itemView.findViewById(R.id.txt_trx_pdam_notasi);
        }
    }

}
