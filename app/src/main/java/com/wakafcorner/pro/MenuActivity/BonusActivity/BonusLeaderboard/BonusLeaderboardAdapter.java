package com.wakafcorner.pro.MenuActivity.BonusActivity.BonusLeaderboard;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.wakafcorner.pro.R;

import java.util.List;

public class BonusLeaderboardAdapter extends RecyclerView.Adapter<BonusLeaderboardAdapter.Holder> {

    private List<BonusLeaderboardModel> mListData;
    private Context mContext;

    public BonusLeaderboardAdapter(List<BonusLeaderboardModel> mListData, Context mContext) {
        this.mListData = mListData;
        this.mContext = mContext;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_bonus_leaderbord, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final BonusLeaderboardModel model = mListData.get(position);

        holder.txt_nomor.setText(model.getNomor());
        holder.txt_mst_user_nama_lengkap.setText(model.getMst_user_nama_lengkap());
        holder.txt_mst_user_email.setText(model.getMst_user_email());
        holder.txt_mst_user_nomor_hp.setText(model.getMst_user_nomor_hp());
        holder.txt_mst_poin_jumlah.setText(model.getMst_poin_jumlah() +  "\nPoin");
    }

    @Override
    public int getItemCount() {
        return mListData.size();
    }

    public static class Holder extends RecyclerView.ViewHolder {

        TextView txt_nomor;
        TextView txt_mst_user_nama_lengkap;
        TextView txt_mst_user_nomor_hp;
        TextView txt_mst_user_email;
        TextView txt_mst_poin_jumlah;

        public Holder(View itemView) {
            super(itemView);
            txt_nomor = itemView.findViewById(R.id.txt_nomor);
            txt_mst_user_nama_lengkap = itemView.findViewById(R.id.txt_mst_user_nama_lengkap);
            txt_mst_user_nomor_hp = itemView.findViewById(R.id.txt_mst_user_nomor_hp);
            txt_mst_user_email = itemView.findViewById(R.id.txt_mst_user_email);
            txt_mst_poin_jumlah = itemView.findViewById(R.id.txt_mst_poin_jumlah);
        }
    }




}
