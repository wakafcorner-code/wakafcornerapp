package com.wakafcorner.pro.MenuActivity.HomeActivity.BannerSection;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.RecyclerView;

import com.wakafcorner.pro.R;

import java.util.List;

public class BannerKategoriAdapter extends RecyclerView.Adapter<BannerKategoriAdapter.Holder>{

    private List<BannerKategoriModel> mListData;
    private Context mContext;
    private int selectedItem;

    public BannerKategoriAdapter(List<BannerKategoriModel> mListData, Context context) {
        this.mListData = mListData;
        this.mContext = context;
        selectedItem = 0;
    }

    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_banner_kategori, parent,  false);

        return new Holder(view);
    }



    int selectedPosition = -1;

    @SuppressLint("RecyclerView")
    @Override
    public void onBindViewHolder(final Holder holder,  final int position) {
        final BannerKategoriModel model = mListData.get(position);

        try {
            holder.card_banner.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    holder.linear_banner.setBackgroundResource(R.drawable.border_banner_selected);
                    holder.txt_mst_banner_kategori.setTextColor(mContext.getResources().getColor(R.color.putih));
                    selectedPosition = position;
                    selectedItem = selectedPosition;
                    notifyDataSetChanged();

                    Intent intent = new Intent("broadcast_banner");
                    intent.putExtra("mst_banner_kategori", model.getMst_banner_kategori());
                    LocalBroadcastManager.getInstance(mContext).sendBroadcast(intent);
                }
            });

            if (selectedPosition == position) {
                holder.linear_banner.setBackgroundResource(R.drawable.border_banner_selected);
                holder.txt_mst_banner_kategori.setTextColor(mContext.getResources().getColor(R.color.putih));
            } else {
                holder.linear_banner.setBackgroundResource(R.drawable.border_banner_unselected);
                holder.txt_mst_banner_kategori.setTextColor(mContext.getResources().getColor(R.color.hitam));
            }

            holder.txt_mst_banner_kategori.setText(model.getMst_banner_kategori());

            if (selectedItem == position) {
                holder.linear_banner.setBackgroundResource(R.drawable.border_banner_selected);
                holder.txt_mst_banner_kategori.setTextColor(mContext.getResources().getColor(R.color.putih));
                Intent intent = new Intent("broadcast_banner");
                intent.putExtra("mst_banner_kategori", model.getMst_banner_kategori());
                LocalBroadcastManager.getInstance(mContext).sendBroadcast(intent);
            }
        }catch (Exception e){
            e.printStackTrace();
        }


    }

    @Override
    public int getItemCount() {
        return mListData.size();
    }

    public static class Holder extends RecyclerView.ViewHolder {

        public CardView card_banner;
        public LinearLayout linear_banner;
        public TextView txt_mst_banner_kategori;

        public Holder(View itemView) {
            super(itemView);

            card_banner = itemView.findViewById(R.id.card_banner);
            linear_banner = itemView.findViewById(R.id.linear_banner);
            txt_mst_banner_kategori = itemView.findViewById(R.id.txt_mst_banner_kategori);
        }
    }
}
