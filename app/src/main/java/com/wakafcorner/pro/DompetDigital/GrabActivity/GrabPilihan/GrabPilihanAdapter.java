package com.wakafcorner.pro.DompetDigital.GrabActivity.GrabPilihan;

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
import com.wakafcorner.pro.DompetDigital.GrabActivity.GrabRincianActivity;
import com.wakafcorner.pro.R;

import java.util.List;

public class GrabPilihanAdapter extends RecyclerView.Adapter<GrabPilihanAdapter.Holder> {

    private List<GrabPilihanModel> mListData;
    private Context mContext;
    String str_nomor;

    public GrabPilihanAdapter(List<GrabPilihanModel> mListData, Context mContext, String str_nomor) {
        this.mListData = mListData;
        this.mContext = mContext;
        this.str_nomor = str_nomor;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_pilihan_grab, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final GrabPilihanModel model = mListData.get(position);


        holder.txt_mst_grab_nama.setText(model.getMst_grab_nama());
        holder.txt_mst_grab_total.setText("Rp " + model.getMst_grab_total());

        if (model.getMst_grab_keterangan().length() > 0) {
            holder.txt_mst_grab_keterangan.setVisibility(View.VISIBLE);
            holder.txt_mst_grab_keterangan.setText(model.getMst_grab_keterangan());
        } else {
            holder.txt_mst_grab_keterangan.setVisibility(View.GONE);
            holder.txt_mst_grab_keterangan.setText(model.getMst_grab_keterangan());
        }

        holder.txt_mst_grab_poin.setText(model.getMst_grab_poin() + " Poin");

        //STATUS TIDAK AKTIF
        if (model.getMst_grab_status().equals("1")) {
            holder.btn_grab.setCardBackgroundColor(mContext.getResources().getColor(R.color.gray));
            holder.linear_notasi.setVisibility(View.GONE);
        } else {
            //STATUS AKTIF
            holder.btn_grab.setCardBackgroundColor(mContext.getResources().getColor(R.color.putih));

            //CEK NOTASI JIKA STATUS AKTIF
            if (model.getMst_grab_notasi().length() > 0) {
                holder.linear_notasi.setVisibility(View.VISIBLE);
                holder.txt_mst_grab_notasi.setText(model.getMst_grab_notasi());
            } else {
                holder.linear_notasi.setVisibility(View.GONE);
                holder.txt_mst_grab_notasi.setText(model.getMst_grab_notasi());
            }
        }

        holder.btn_grab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getMst_grab_status().equals("0")) {
                    try {
                        Intent in = new Intent(mContext, GrabRincianActivity.class);
                        in.putExtra("mst_grab_kode", model.getMst_grab_kode());
                        in.putExtra("trx_grab_nomor", str_nomor);
                        in.putExtra("trx_grab_nama", model.getMst_grab_nama());
                        in.putExtra("trx_grab_keterangan", model.getMst_grab_keterangan());
                        in.putExtra("trx_grab_notasi", model.getMst_grab_notasi());
                        in.putExtra("trx_grab_poin", model.getMst_grab_poin());
                        in.putExtra("trx_grab_harga", model.getMst_grab_harga());
                        in.putExtra("trx_grab_admin", model.getMst_grab_admin());
                        in.putExtra("trx_grab_total", model.getMst_grab_total());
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

        CardView btn_grab;
        TextView txt_mst_grab_nama;
        TextView txt_mst_grab_total;
        TextView txt_mst_grab_keterangan;
        LinearLayout linear_notasi;
        TextView txt_mst_grab_notasi;
        TextView txt_mst_grab_poin;

        public Holder(View itemView) {
            super(itemView);
            btn_grab = itemView.findViewById(R.id.btn_grab);
            txt_mst_grab_nama = itemView.findViewById(R.id.txt_mst_grab_nama);
            txt_mst_grab_total = itemView.findViewById(R.id.txt_mst_grab_total);
            txt_mst_grab_keterangan = itemView.findViewById(R.id.txt_mst_grab_keterangan);
            linear_notasi = itemView.findViewById(R.id.linear_notasi);
            txt_mst_grab_notasi = itemView.findViewById(R.id.txt_mst_grab_notasi);
            txt_mst_grab_poin = itemView.findViewById(R.id.txt_mst_grab_poin);
        }
    }


}
