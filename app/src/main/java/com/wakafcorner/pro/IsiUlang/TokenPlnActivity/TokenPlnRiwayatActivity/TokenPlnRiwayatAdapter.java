package com.wakafcorner.pro.IsiUlang.TokenPlnActivity.TokenPlnRiwayatActivity;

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
import com.wakafcorner.pro.IsiUlang.TokenPlnActivity.TokenPlnDetailActivity;
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.Utility.Server;
import com.squareup.picasso.Picasso;

import java.util.List;

public class TokenPlnRiwayatAdapter extends RecyclerView.Adapter<TokenPlnRiwayatAdapter.Holder> {

    private List<TokenPlnRiwayatModel> mListData;
    private Context mContext;


    public TokenPlnRiwayatAdapter(List<TokenPlnRiwayatModel> mListData, Context mContext) {
        this.mListData = mListData;
        this.mContext = mContext;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_riwayat_token_pln, parent, false);

        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final TokenPlnRiwayatModel model = mListData.get(position);

        Picasso.get().load(Server.api_gambar_riwayat + model.getTrx_token_pln_icon())
                .fit()
                .placeholder(R.drawable.cirlce_abu)
                .into(holder.img_trx_token_pln_icon);

        holder.txt_trx_token_pln_status.setText(model.getTrx_token_pln_status());
        holder.txt_trx_token_pln_nama.setText(model.getTrx_token_pln_nama());
        holder.txt_trx_token_pln_total.setText("Rp " + model.getTrx_token_pln_total());
        holder.txt_trx_token_pln_pelanggan_nomor.setText(model.getTrx_token_pln_pelanggan_nomor());
        holder.txt_trx_token_pln_tanggal.setText(model.getTrx_token_pln_tanggal());

        if (model.getTrx_token_pln_notasi().length() > 0) {
            holder.linear_notasi.setVisibility(View.VISIBLE);
            holder.txt_trx_token_pln_notasi.setText(model.getTrx_token_pln_notasi());
        } else {
            holder.linear_notasi.setVisibility(View.GONE);
            holder.txt_trx_token_pln_notasi.setText(model.getTrx_token_pln_notasi());
        }

        holder.btn_riwayat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {
                    Intent in = new Intent(mContext, TokenPlnDetailActivity.class);
                    in.putExtra("trx_token_pln_kode", model.getTrx_token_pln_kode());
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
        ImageView img_trx_token_pln_icon;
        TextView txt_trx_token_pln_status;
        TextView txt_trx_token_pln_nama;
        TextView txt_trx_token_pln_total;
        TextView txt_trx_token_pln_pelanggan_nomor;
        TextView txt_trx_token_pln_tanggal;
        LinearLayout linear_notasi;
        TextView txt_trx_token_pln_notasi;

        public Holder(View itemView) {
            super(itemView);
            btn_riwayat = itemView.findViewById(R.id.btn_riwayat);
            img_trx_token_pln_icon = itemView.findViewById(R.id.img_trx_token_pln_icon);
            txt_trx_token_pln_status = itemView.findViewById(R.id.txt_trx_token_pln_status);
            txt_trx_token_pln_nama = itemView.findViewById(R.id.txt_trx_token_pln_nama);
            txt_trx_token_pln_total = itemView.findViewById(R.id.txt_trx_token_pln_total);
            txt_trx_token_pln_pelanggan_nomor = itemView.findViewById(R.id.txt_trx_token_pln_pelanggan_nomor);
            txt_trx_token_pln_tanggal = itemView.findViewById(R.id.txt_trx_token_pln_tanggal);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_trx_token_pln_notasi = itemView.findViewById(R.id.txt_trx_token_pln_notasi);
        }
    }

}
