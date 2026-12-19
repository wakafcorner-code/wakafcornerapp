package com.wakafcorner.pro.PoinActivity;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.wakafcorner.pro.R;

import java.util.List;

public class PoinAdapter extends RecyclerView.Adapter<PoinAdapter.Holder> {

    private List<PoinModel> mListData;
    private Context mContext;

    public PoinAdapter(List<PoinModel> mListData, Context mContext) {
        this.mListData = mListData;
        this.mContext = mContext;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_poin, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final PoinModel model = mListData.get(position);

        holder.txt_trx_poin_nama.setText(model.getTrx_poin_nama());
        holder.txt_trx_poin_keterangan.setText(model.getTrx_poin_keterangan());
        holder.txt_trx_poin_tanggal.setText(model.getTrx_poin_tanggal());
        holder.txt_trx_poin_jumlah.setText(model.getTrx_poin_jumlah() +  "\nPoin");
    }

    @Override
    public int getItemCount() {
        return mListData.size();
    }

    public static class Holder extends RecyclerView.ViewHolder {

        TextView txt_trx_poin_nama;
        TextView txt_trx_poin_keterangan;
        TextView txt_trx_poin_tanggal;
        TextView txt_trx_poin_jumlah;

        public Holder(View itemView) {
            super(itemView);
            txt_trx_poin_nama = itemView.findViewById(R.id.txt_trx_poin_nama);
            txt_trx_poin_keterangan = itemView.findViewById(R.id.txt_trx_poin_keterangan);
            txt_trx_poin_tanggal = itemView.findViewById(R.id.txt_trx_poin_tanggal);
            txt_trx_poin_jumlah = itemView.findViewById(R.id.txt_trx_poin_jumlah);
        }
    }




}
