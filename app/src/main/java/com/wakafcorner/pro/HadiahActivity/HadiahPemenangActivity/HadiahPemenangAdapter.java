package com.wakafcorner.pro.HadiahActivity.HadiahPemenangActivity;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.wakafcorner.pro.R;

import java.util.List;

public class HadiahPemenangAdapter extends RecyclerView.Adapter<HadiahPemenangAdapter.Holder> {

    private List<HadiahPemenangModel> mListData;
    private Context mContext;

    public HadiahPemenangAdapter(List<HadiahPemenangModel> mListData, Context mContext) {
        this.mListData = mListData;
        this.mContext = mContext;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_hadiah_pemenang, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final HadiahPemenangModel model = mListData.get(position);

        holder.txt_nomor.setText(model.getNomor());
        holder.txt_trx_hadiah_nama.setText(model.getTrx_hadiah_nama());
        holder.txt_mst_user_nama_lengkap.setText(model.getMst_user_nama_lengkap());
        holder.txt_mst_user_nomor_hp.setText(model.getMst_user_nomor_hp());
        holder.txt_trx_hadiah_harga.setText(model.getTrx_hadiah_harga() +  "\nPoin");
        holder.txt_trx_hadiah_tanggal.setText(model.getTrx_hadiah_tanggal());
    }

    @Override
    public int getItemCount() {
        return mListData.size();
    }

    public static class Holder extends RecyclerView.ViewHolder {

        TextView txt_nomor;
        TextView txt_mst_user_nama_lengkap;
        TextView txt_mst_user_nomor_hp;
        TextView txt_trx_hadiah_nama;
        TextView txt_trx_hadiah_tanggal;
        TextView txt_trx_hadiah_harga;

        public Holder(View itemView) {
            super(itemView);
            txt_nomor = itemView.findViewById(R.id.txt_nomor);
            txt_mst_user_nama_lengkap = itemView.findViewById(R.id.txt_mst_user_nama_lengkap);
            txt_mst_user_nomor_hp = itemView.findViewById(R.id.txt_mst_user_nomor_hp);
            txt_trx_hadiah_nama = itemView.findViewById(R.id.txt_trx_hadiah_nama);
            txt_trx_hadiah_tanggal = itemView.findViewById(R.id.txt_trx_hadiah_tanggal);
            txt_trx_hadiah_harga = itemView.findViewById(R.id.txt_trx_hadiah_harga);
        }
    }




}
