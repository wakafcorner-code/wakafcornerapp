package com.wakafcorner.pro.MenuActivity.BonusActivity.BonusPilihan;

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
import com.wakafcorner.pro.MenuActivity.BonusActivity.BonusRincianActivity;
import com.wakafcorner.pro.R;

import java.util.List;

public class BonusPilihanAdapter extends RecyclerView.Adapter<BonusPilihanAdapter.Holder> {

    private List<BonusPilihanModel> mListData;
    private Context mContext;
    String str_mst_user_tipe;

    public BonusPilihanAdapter(List<BonusPilihanModel> mListData, Context mContext, String str_mst_user_tipe) {
        this.mListData = mListData;
        this.mContext = mContext;
        this.str_mst_user_tipe = str_mst_user_tipe;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_bonus_pilihan, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final BonusPilihanModel model = mListData.get(position);


        holder.txt_mst_bonus_poin.setText(model.getMst_bonus_poin());
        if (str_mst_user_tipe.equals(model.getMst_bonus_nama())) {
            holder.txt_mst_bonus_total.setText("Bonus saat ini");
            holder.linear_total.setBackgroundResource(R.drawable.rounded_bonus_kuning);
        } else {
            holder.txt_mst_bonus_total.setText("Rp " + model.getMst_bonus_total());
            holder.linear_total.setBackgroundResource(R.drawable.rounded_bonus_biru_gelap);
        }
        holder.txt_mst_bonus_nama.setText(model.getMst_bonus_nama());


        holder.btn_bonus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getMst_bonus_status().equals("0")) {
                    if (!str_mst_user_tipe.equals(model.getMst_bonus_nama())) {
                        try {
                            Intent in = new Intent(mContext, BonusRincianActivity.class);
                            in.putExtra("mst_bonus_nama", model.getMst_bonus_nama());
                            in.putExtra("mst_bonus_poin", model.getMst_bonus_poin());
                            in.putExtra("mst_bonus_admin", model.getMst_bonus_admin());
                            in.putExtra("mst_bonus_harga", model.getMst_bonus_harga());
                            in.putExtra("mst_bonus_total", model.getMst_bonus_total());
                            in.putExtra("mst_bonus_keterangan", model.getMst_bonus_keterangan());
                            in.putExtra("mst_bonus_notasi", model.getMst_bonus_notasi());
                            mContext.startActivity(in);
                            ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        } catch (Exception e) {
                            e.printStackTrace();
                            FirebaseCrashlytics.getInstance().recordException(e);
                        }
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

        CardView btn_bonus;
        TextView txt_mst_bonus_poin;
        LinearLayout linear_total;
        TextView txt_mst_bonus_total;
        TextView txt_mst_bonus_nama;

        public Holder(View itemView) {
            super(itemView);
            btn_bonus = itemView.findViewById(R.id.btn_bonus);
            txt_mst_bonus_poin = itemView.findViewById(R.id.txt_mst_bonus_poin);
            linear_total = itemView.findViewById(R.id.linear_total);
            txt_mst_bonus_total = itemView.findViewById(R.id.txt_mst_bonus_total);
            txt_mst_bonus_nama = itemView.findViewById(R.id.txt_mst_bonus_nama);
        }
    }


}
