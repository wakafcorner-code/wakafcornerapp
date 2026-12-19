package com.wakafcorner.pro.BayarTagihan.HpActivity.HpKategoriActivity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.wakafcorner.pro.BayarTagihan.HpActivity.HpMasukkanActivity;
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.Utility.Server;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.List;

public class HpKategoriAdapter extends RecyclerView.Adapter<HpKategoriAdapter.Holder> {

    private List<HpKategoriModel> mListData;
    private Context mContext;

    public HpKategoriAdapter(List<HpKategoriModel> mListData, Context mContext) {
        this.mListData = mListData;
        this.mContext = mContext;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_kategori_hp, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final HpKategoriModel model = mListData.get(position);
        Picasso.get().load(Server.api_gambar_kategori + model.getKtg_hp_icon())
                .fit()
                .placeholder(R.drawable.cirlce_abu)
                .into(holder.img_ktg_hp_icon);

        holder.txt_ktg_hp_nama.setText(model.getKtg_hp_nama());

        if (model.getKtg_hp_status().equals("1")) {
            holder.view_kategori.setVisibility(View.VISIBLE);
            holder.txt_ktg_hp_nama.setTextColor(mContext.getResources().getColor(R.color.gray));
        } else {
            holder.view_kategori.setVisibility(View.GONE);
            holder.txt_ktg_hp_nama.setTextColor(mContext.getResources().getColor(R.color.hitam));
        }

        holder.btn_kategori.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (model.getKtg_hp_status().equals("1") || model.getKtg_hp_status().equals("2")) {
                    dialog_keterangan(model.getKtg_hp_keterangan());
                } else {
                    try {
                        Intent in = new Intent(mContext, HpMasukkanActivity.class);
                        in.putExtra("trx_hp_kategori_kode", model.getKtg_hp_kode());
                        in.putExtra("trx_hp_kategori_nama", model.getKtg_hp_nama());
                        in.putExtra("mst_menu_nama", model.getKtg_hp_nama());
                        in.putExtra("mst_menu_notasi", model.getKtg_hp_notasi());
                        in.putExtra("mst_menu_keterangan", model.getKtg_hp_keterangan());
                        mContext.startActivity(in);
                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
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

        CardView btn_kategori;
        View view_kategori;
        ImageView img_ktg_hp_icon;
        TextView txt_ktg_hp_nama;

        public Holder(View itemView) {
            super(itemView);
            btn_kategori = itemView.findViewById(R.id.btn_kategori);
            view_kategori = itemView.findViewById(R.id.view_kategori);
            img_ktg_hp_icon = itemView.findViewById(R.id.img_ktg_hp_icon);
            txt_ktg_hp_nama = itemView.findViewById(R.id.txt_ktg_hp_nama);
        }
    }

    //CARI
    public void updateList(List<HpKategoriModel> list) {
        mListData = list;
        notifyDataSetChanged();
    }

    public Filter getFilter() {
        return filter;
    }

    private Filter filter = new Filter() {
        @Override
        protected FilterResults performFiltering(CharSequence constraint) {
            List<HpKategoriModel> filteredList = new ArrayList<>();
            if (constraint == null || constraint.length() == 0) {
                filteredList.addAll(mListData);
            } else {
                String filterPattern = constraint.toString().toLowerCase().trim();
                for (HpKategoriModel hpKategoriModel : mListData) {
                    if (hpKategoriModel.getKtg_hp_nama().toLowerCase().contains(filterPattern.toLowerCase())) {
                        filteredList.add(hpKategoriModel);
                    }
                }
            }
            FilterResults results = new FilterResults();
            results.values = filteredList;
            return results;
        }

        @Override
        protected void publishResults(CharSequence constraint, FilterResults results) {
            mListData.addAll((List<HpKategoriModel>) results.values);
            notifyDataSetChanged();
        }
    };


    //BOTTOMSHEET DIALOG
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
