package com.wakafcorner.pro.Voucher.SpotifyActivity.SpotifyPilihan;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.wakafcorner.pro.Voucher.SpotifyActivity.SpotifyRincianActivity;
import com.wakafcorner.pro.R;

import java.util.List;

public class SpotifyPilihanAdapter extends RecyclerView.Adapter<SpotifyPilihanAdapter.Holder> {

    private List<SpotifyPilihanModel> mListData;
    private Context mContext;
    String str_nomor;

    public SpotifyPilihanAdapter(List<SpotifyPilihanModel> mListData, Context mContext, String str_nomor) {
        this.mListData = mListData;
        this.mContext = mContext;
        this.str_nomor = str_nomor;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_pilihan_spotify, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final SpotifyPilihanModel model = mListData.get(position);


        holder.txt_mst_spotify_nama.setText(model.getMst_spotify_nama());
        holder.txt_mst_spotify_total.setText("Rp " + model.getMst_spotify_total());

        if (model.getMst_spotify_keterangan().length() > 0) {
            holder.txt_mst_spotify_keterangan.setVisibility(View.VISIBLE);
            holder.txt_mst_spotify_keterangan.setText(model.getMst_spotify_keterangan());
        } else {
            holder.txt_mst_spotify_keterangan.setVisibility(View.GONE);
            holder.txt_mst_spotify_keterangan.setText(model.getMst_spotify_keterangan());
        }

        holder.txt_mst_spotify_poin.setText(model.getMst_spotify_poin() + " Poin");

        //STATUS TIDAK AKTIF
        if (model.getMst_spotify_status().equals("1")) {
            holder.btn_spotify.setCardBackgroundColor(mContext.getResources().getColor(R.color.gray));
            holder.linear_notasi.setVisibility(View.GONE);
        } else {
            //STATUS AKTIF
            holder.btn_spotify.setCardBackgroundColor(mContext.getResources().getColor(R.color.putih));

            //CEK NOTASI JIKA STATUS AKTIF
            if (model.getMst_spotify_notasi().length() > 0) {
                holder.linear_notasi.setVisibility(View.VISIBLE);
                holder.txt_mst_spotify_notasi.setText(model.getMst_spotify_notasi());
            } else {
                holder.linear_notasi.setVisibility(View.GONE);
                holder.txt_mst_spotify_notasi.setText(model.getMst_spotify_notasi());
            }
        }

        holder.btn_spotify.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getMst_spotify_status().equals("0")) {
                    try {
                        Intent in = new Intent(mContext, SpotifyRincianActivity.class);
                        in.putExtra("mst_spotify_kode", model.getMst_spotify_kode());
                        in.putExtra("trx_spotify_nomor", str_nomor);
                        in.putExtra("trx_spotify_nama", model.getMst_spotify_nama());
                        in.putExtra("trx_spotify_keterangan", model.getMst_spotify_keterangan());
                        in.putExtra("trx_spotify_notasi", model.getMst_spotify_notasi());
                        in.putExtra("trx_spotify_poin", model.getMst_spotify_poin());
                        in.putExtra("trx_spotify_harga", model.getMst_spotify_harga());
                        in.putExtra("trx_spotify_admin", model.getMst_spotify_admin());
                        in.putExtra("trx_spotify_total", model.getMst_spotify_total());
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

        CardView btn_spotify;
        TextView txt_mst_spotify_nama;
        TextView txt_mst_spotify_total;
        TextView txt_mst_spotify_keterangan;
        LinearLayout linear_notasi;
        TextView txt_mst_spotify_notasi;
        TextView txt_mst_spotify_poin;

        public Holder(View itemView) {
            super(itemView);
            btn_spotify = itemView.findViewById(R.id.btn_spotify);
            txt_mst_spotify_nama = itemView.findViewById(R.id.txt_mst_spotify_nama);
            txt_mst_spotify_total = itemView.findViewById(R.id.txt_mst_spotify_total);
            txt_mst_spotify_keterangan = itemView.findViewById(R.id.txt_mst_spotify_keterangan);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_mst_spotify_notasi = itemView.findViewById(R.id.txt_mst_spotify_notasi);
            txt_mst_spotify_poin = itemView.findViewById(R.id.txt_mst_spotify_poin);
        }
    }


}
