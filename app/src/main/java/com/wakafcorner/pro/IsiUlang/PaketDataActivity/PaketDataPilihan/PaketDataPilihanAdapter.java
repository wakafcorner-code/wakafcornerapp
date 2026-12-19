package com.wakafcorner.pro.IsiUlang.PaketDataActivity.PaketDataPilihan;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.wakafcorner.pro.IsiUlang.PaketDataActivity.PaketDataRincianActivity;
import com.wakafcorner.pro.R;

import java.util.ArrayList;
import java.util.List;

public class PaketDataPilihanAdapter extends RecyclerView.Adapter<PaketDataPilihanAdapter.Holder> {

    private List<PaketDataPilihanModel> mListData;
    private Context mContext;
    String str_nomor;

    public PaketDataPilihanAdapter(List<PaketDataPilihanModel> mListData, Context mContext, String str_nomor) {
        this.mListData = mListData;
        this.mContext = mContext;
        this.str_nomor = str_nomor;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_pilihan_paket_data, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final PaketDataPilihanModel model = mListData.get(position);


        holder.txt_mst_paket_data_nama.setText(model.getMst_paket_data_nama());
        holder.txt_mst_paket_data_total.setText("Rp " + model.getMst_paket_data_total());

        if (model.getMst_paket_data_keterangan().length() > 0) {
            holder.txt_mst_paket_data_keterangan.setVisibility(View.VISIBLE);
            holder.txt_mst_paket_data_keterangan.setText(model.getMst_paket_data_keterangan());
        } else {
            holder.txt_mst_paket_data_keterangan.setVisibility(View.GONE);
            holder.txt_mst_paket_data_keterangan.setText(model.getMst_paket_data_keterangan());
        }

        holder.txt_mst_paket_data_poin.setText(model.getMst_paket_data_poin() + " Poin");

        //STATUS TIDAK AKTIF
        if (model.getMst_paket_data_status().equals("1")) {
            holder.btn_paket_data.setCardBackgroundColor(mContext.getResources().getColor(R.color.gray));
            holder.linear_notasi.setVisibility(View.GONE);
        } else {
            //STATUS AKTIF
            holder.btn_paket_data.setCardBackgroundColor(mContext.getResources().getColor(R.color.putih));

            //CEK NOTASI JIKA STATUS AKTIF
            if (model.getMst_paket_data_notasi().length() > 0) {
                holder.linear_notasi.setVisibility(View.VISIBLE);
                holder.txt_mst_paket_data_notasi.setText(model.getMst_paket_data_notasi());
            } else {
                holder.linear_notasi.setVisibility(View.GONE);
                holder.txt_mst_paket_data_notasi.setText(model.getMst_paket_data_notasi());
            }
        }

        holder.btn_paket_data.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getMst_paket_data_status().equals("0")) {
                    try {
                        Intent in = new Intent(mContext, PaketDataRincianActivity.class);
                        in.putExtra("mst_paket_data_kode", model.getMst_paket_data_kode());
                        in.putExtra("trx_paket_data_operator", model.getMst_paket_data_operator());
                        in.putExtra("trx_paket_data_nomor", str_nomor);
                        in.putExtra("trx_paket_data_nama", model.getMst_paket_data_nama());
                        in.putExtra("trx_paket_data_keterangan", model.getMst_paket_data_keterangan());
                        in.putExtra("trx_paket_data_notasi", model.getMst_paket_data_notasi());
                        in.putExtra("trx_paket_data_poin", model.getMst_paket_data_poin());
                        in.putExtra("trx_paket_data_harga", model.getMst_paket_data_harga());
                        in.putExtra("trx_paket_data_admin", model.getMst_paket_data_admin());
                        in.putExtra("trx_paket_data_total", model.getMst_paket_data_total());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                } else {
                    Toast.makeText(mContext, "Produk sedang gangguan", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return mListData.size();
    }

    public static class Holder extends RecyclerView.ViewHolder {

        CardView btn_paket_data;
        TextView txt_mst_paket_data_nama;
        TextView txt_mst_paket_data_total;
        TextView txt_mst_paket_data_keterangan;
        LinearLayout linear_notasi;
        TextView txt_mst_paket_data_notasi;
        TextView txt_mst_paket_data_poin;

        public Holder(View itemView) {
            super(itemView);
            btn_paket_data = itemView.findViewById(R.id.btn_paket_data);
            txt_mst_paket_data_nama = itemView.findViewById(R.id.txt_mst_paket_data_nama);
            txt_mst_paket_data_total = itemView.findViewById(R.id.txt_mst_paket_data_total);
            txt_mst_paket_data_keterangan = itemView.findViewById(R.id.txt_mst_paket_data_keterangan);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_mst_paket_data_notasi = itemView.findViewById(R.id.txt_mst_paket_data_notasi);
            txt_mst_paket_data_poin = itemView.findViewById(R.id.txt_mst_paket_data_poin);
        }
    }

    //CARI
    public void updateList(List<PaketDataPilihanModel> list) {
        mListData = list;
        notifyDataSetChanged();
    }

    public Filter getFilter() {
        return filter;
    }

    private Filter filter = new Filter() {
        @Override
        protected FilterResults performFiltering(CharSequence constraint) {
            List<PaketDataPilihanModel> filteredList = new ArrayList<>();
            if (constraint == null || constraint.length() == 0) {
                filteredList.addAll(mListData);
            } else {
                String filterPattern = constraint.toString().toLowerCase().trim();
                for (PaketDataPilihanModel paketDataPilihanModel : mListData) {
                    if (paketDataPilihanModel.getMst_paket_data_nama().toLowerCase().contains(filterPattern.toLowerCase())) {
                        filteredList.add(paketDataPilihanModel);
                    }
                }
            }
            FilterResults results = new FilterResults();
            results.values = filteredList;
            return results;
        }

        @Override
        protected void publishResults(CharSequence constraint, FilterResults results) {
            mListData.addAll((List<PaketDataPilihanModel>) results.values);
            notifyDataSetChanged();
        }
    };


}
