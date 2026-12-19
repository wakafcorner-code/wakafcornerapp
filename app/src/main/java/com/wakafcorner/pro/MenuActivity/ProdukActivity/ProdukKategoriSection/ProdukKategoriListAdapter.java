package com.wakafcorner.pro.MenuActivity.ProdukActivity.ProdukKategoriSection;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.wakafcorner.pro.MenuActivity.ProdukActivity.ProdukKategoriActivity.ProdukKategoriActivity;
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.Utility.Server;
import com.squareup.picasso.Picasso;

import java.util.List;

public class ProdukKategoriListAdapter extends RecyclerView.Adapter<ProdukKategoriListAdapter.Holder> {

    private List<ProdukKategoriListModel> mListData;
    private Context mContext;


    public ProdukKategoriListAdapter(List<ProdukKategoriListModel> mListData, Context mContext) {
        this.mListData = mListData;
        this.mContext = mContext;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_produk_kategori, parent, false);

        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final ProdukKategoriListModel model = mListData.get(position);

        Picasso.get().load(Server.api_gambar_kategori + model.getKtg_produk_icon())
                .fit()
                .placeholder(R.drawable.cirlce_abu)
                .into(holder.img_ktg_produk_icon);

        holder.txt_ktg_produk_nama.setText(model.getKtg_produk_nama());

        if (model.getKtg_produk_status().equals("1")) {
            holder.view_kategori.setVisibility(View.VISIBLE);
            holder.txt_ktg_produk_nama.setTextColor(mContext.getResources().getColor(R.color.gray));
        } else {
            holder.view_kategori.setVisibility(View.GONE);
            holder.txt_ktg_produk_nama.setTextColor(mContext.getResources().getColor(R.color.hitam));
        }

        holder.btn_kategori.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (model.getKtg_produk_status().equals("1") || model.getKtg_produk_status().equals("2")) {
                    dialog_keterangan(model.getKtg_produk_keterangan());
                } else {
                    try {
                        Intent intent = new Intent(mContext, ProdukKategoriActivity.class);
                        intent.putExtra("ktg_produk_kode", model.getKtg_produk_kode());
                        intent.putExtra("ktg_produk_nama", model.getKtg_produk_nama());
                        intent.putExtra("ktg_produk_keterangan", model.getKtg_produk_keterangan());
                        if (Build.VERSION.SDK_INT > 23) {
                            mContext.startActivity(intent);
                            ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        } else {
                            mContext.startActivity(intent);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }


            }
        });


    }

    @Override
    public int getItemCount() {
        return mListData.size();
    }

    public static class Holder extends RecyclerView.ViewHolder {

        LinearLayout btn_kategori;
        ImageView img_ktg_produk_icon;
        View view_kategori;
        TextView txt_ktg_produk_nama;

        public Holder(View itemView) {
            super(itemView);
            btn_kategori = itemView.findViewById(R.id.btn_kategori);
            img_ktg_produk_icon = itemView.findViewById(R.id.img_ktg_produk_icon);
            view_kategori = itemView.findViewById(R.id.view_kategori);
            txt_ktg_produk_nama = itemView.findViewById(R.id.txt_ktg_produk_nama);
        }
    }


    //
    BottomSheetDialog bottomSheetDialog;
    BottomSheetBehavior bottomSheetBehavior;
    View bottomSheetView;

    BottomSheetBehavior.BottomSheetCallback bottomSheetCallback =
            new BottomSheetBehavior.BottomSheetCallback() {
                @Override
                public void onStateChanged(@NonNull View bottomSheet, int newState) {
                    switch (newState) {
                        case BottomSheetBehavior.STATE_COLLAPSED:

                            break;
                        case BottomSheetBehavior.STATE_DRAGGING:

                            break;
                        case BottomSheetBehavior.STATE_EXPANDED:

                            break;
                        case BottomSheetBehavior.STATE_HIDDEN:
                            bottomSheetDialog.dismiss();
                            break;
                        case BottomSheetBehavior.STATE_SETTLING:

                            break;
                        default:

                    }
                }

                @Override
                public void onSlide(@NonNull View bottomSheet, float slideOffset) {

                }
            };


    public void dialog_keterangan(String mst_menu_keterangan) {
        //
        try {
            bottomSheetView = ((Activity) mContext).getLayoutInflater().inflate(R.layout.info_tombol_satu, null);
            bottomSheetDialog = new BottomSheetDialog(mContext);
            bottomSheetDialog.setContentView(bottomSheetView);
            bottomSheetBehavior = BottomSheetBehavior.from((View) bottomSheetView.getParent());
            bottomSheetBehavior.setBottomSheetCallback(bottomSheetCallback);

            bottomSheetDialog.dismiss();

            TextView txt_infojudul = bottomSheetView.findViewById(R.id.txt_infojudul);
            TextView txt_infojuduldetail = bottomSheetView.findViewById(R.id.txt_infojuduldetail);
            CardView btn_infokanan = bottomSheetView.findViewById(R.id.btn_infokanan);
            TextView txt_infokanan = bottomSheetView.findViewById(R.id.txt_infokanan);

            txt_infojudul.setText("Infomasi!");
            txt_infojuduldetail.setText(mst_menu_keterangan);
            txt_infokanan.setText("Tutup");

            btn_infokanan.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    bottomSheetDialog.dismiss();
                }
            });

            bottomSheetDialog.setCancelable(true);
            bottomSheetDialog.show();
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }

    }


}
