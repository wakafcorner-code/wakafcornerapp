package com.wakafcorner.pro.MenuActivity.HomeActivity.BannerSection;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.Utility.Server;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.Target;

import java.util.List;

public class BannerListAdapter extends RecyclerView.Adapter<BannerListAdapter.Holder> {

    private List<BannerListModel> mListData;
    private ViewPager2 viewPager;
    private Context mContext;


    public BannerListAdapter(List<BannerListModel> mListData, Context mContext, ViewPager2 viewPager) {
        this.mListData = mListData;
        this.mContext = mContext;
        this.viewPager = viewPager;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_banner, parent, false);

        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final BannerListModel model = mListData.get(position);

        Picasso.get()
                .load(Server.api_gambar_banner + model.getMst_banner_gambar())
                .into(new Target() {
                    @Override
                    public void onBitmapLoaded(Bitmap bitmap, Picasso.LoadedFrom from) {
                        // MENAMPILKAN GAMBAR
                        holder.img_mst_banner_gambar.setImageBitmap(bitmap);

                        int width = bitmap.getWidth();
                        int height = bitmap.getHeight();
                        // Log.d("Gambar", "Lebar: " + width + ", Tinggi: " + height);
                    }

                    @Override
                    public void onBitmapFailed(Exception e, Drawable errorDrawable) {
                        // Log.e("Gambar", "Gagal memuat gambar: " + e.getMessage());
                    }

                    @Override
                    public void onPrepareLoad(Drawable placeHolderDrawable) {
                        // AKSI PLACEHOLDER
                    }
                });

        if(model.getMst_banner_tipe().equals("Video")){
            holder.img_play.setVisibility(View.VISIBLE);
        }else{
            holder.img_play.setVisibility(View.GONE);
        }

        holder.btn_banner.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {
                    Intent in = new Intent(mContext, BannerDetail.class);
                    in.putExtra("mst_banner_kode", model.getMst_banner_kode());
                    in.putExtra("mst_banner_tipe", model.getMst_banner_tipe());
                    in.putExtra("mst_banner_video", model.getMst_banner_video());
                    in.putExtra("mst_banner_gambar", model.getMst_banner_gambar());
                    in.putExtra("mst_banner_judul", model.getMst_banner_judul());
                    in.putExtra("mst_banner_isi", model.getMst_banner_isi());
                    in.putExtra("mst_banner_link", model.getMst_banner_link());
                    in.putExtra("mst_banner_status", model.getMst_banner_status());
                    mContext.startActivity(in);
                    ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                } catch (Exception e) {
                    e.printStackTrace();
                    FirebaseCrashlytics.getInstance().recordException(e);
                }
            }
        });

        if (position == mListData.size() - 2) {
            viewPager.post(runnable);
        }

    }

    @Override
    public int getItemCount() {
        return mListData.size();
    }

    public static class Holder extends RecyclerView.ViewHolder {

        CardView btn_banner;
        ImageView img_mst_banner_gambar;
        ImageView img_play;

        public Holder(View itemView) {
            super(itemView);
            btn_banner = itemView.findViewById(R.id.btn_banner);
            img_mst_banner_gambar = itemView.findViewById(R.id.img_mst_banner_gambar);
            img_play = itemView.findViewById(R.id.img_play);
        }
    }

    private Runnable runnable = new Runnable() {
        @Override
        public void run() {
            mListData.addAll(mListData);
            notifyDataSetChanged();
        }
    };

}
