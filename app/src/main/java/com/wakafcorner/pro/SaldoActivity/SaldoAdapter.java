package com.wakafcorner.pro.SaldoActivity;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.wakafcorner.pro.R;

import java.util.List;

public class SaldoAdapter extends RecyclerView.Adapter<SaldoAdapter.Holder> {
    private List<SaldoModel> mListData;
    private Context mContext;

    public SaldoAdapter(List<SaldoModel> mListData, Context mContext) {
        this.mListData = mListData;
        this.mContext = mContext;
    }


    @NonNull
    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_saldo, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final SaldoModel model = mListData.get(position);

        holder.txt_trx_mutasi_tipe.setText(model.getTrx_mutasi_tipe());
        holder.txt_trx_mutasi_keterangan.setText(model.getTrx_mutasi_keterangan());
        holder.txt_trx_mutasi_tanggal.setText(model.getTrx_mutasi_tanggal());
        holder.txt_trx_mutasi_harga.setText(model.getTrx_mutasi_harga());
        holder.txt_trx_mutasi_saldo.setText("Saldo: " + model.getTrx_mutasi_saldo());

        // WARNA HARGA
        if (model.getTrx_mutasi_tipe().equalsIgnoreCase("Debit")) {
            holder.txt_trx_mutasi_harga.setTextColor(mContext.getResources().getColor(android.R.color.holo_red_dark));
        } else if (model.getTrx_mutasi_tipe().equalsIgnoreCase("Kredit")) {
            holder.txt_trx_mutasi_harga.setTextColor(mContext.getResources().getColor(android.R.color.holo_green_dark));
        } else {
            holder.txt_trx_mutasi_harga.setTextColor(mContext.getResources().getColor(android.R.color.black));
        }
    }

    @Override
    public int getItemCount() {
        return mListData.size();
    }

    public static class Holder extends RecyclerView.ViewHolder {

        TextView txt_trx_mutasi_tipe;
        TextView txt_trx_mutasi_keterangan;
        TextView txt_trx_mutasi_tanggal;
        TextView txt_trx_mutasi_harga;
        TextView txt_trx_mutasi_saldo;

        public Holder(View itemView) {
            super(itemView);
            txt_trx_mutasi_tipe = itemView.findViewById(R.id.txt_trx_mutasi_tipe);
            txt_trx_mutasi_keterangan = itemView.findViewById(R.id.txt_trx_mutasi_keterangan);
            txt_trx_mutasi_tanggal = itemView.findViewById(R.id.txt_trx_mutasi_tanggal);
            txt_trx_mutasi_harga = itemView.findViewById(R.id.txt_trx_mutasi_harga);
            txt_trx_mutasi_saldo = itemView.findViewById(R.id.txt_trx_mutasi_saldo);
        }
    }
}
