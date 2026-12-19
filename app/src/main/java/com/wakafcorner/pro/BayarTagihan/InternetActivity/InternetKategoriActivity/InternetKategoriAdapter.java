package com.wakafcorner.pro.BayarTagihan.InternetActivity.InternetKategoriActivity;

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
import com.wakafcorner.pro.BayarTagihan.InternetActivity.InternetMasukkanActivity;
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.Utility.Server;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.List;

public class InternetKategoriAdapter extends RecyclerView.Adapter<InternetKategoriAdapter.Holder> {

    private List<InternetKategoriModel> mListData;
    private Context mContext;

    public InternetKategoriAdapter(List<InternetKategoriModel> mListData, Context mContext) {
        this.mListData = mListData;
        this.mContext = mContext;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_kategori_internet, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final InternetKategoriModel model = mListData.get(position);
        Picasso.get().load(Server.api_gambar_kategori + model.getKtg_internet_icon())
                .fit()
                .placeholder(R.drawable.cirlce_abu)
                .into(holder.img_ktg_internet_icon);

        holder.txt_ktg_internet_nama.setText(model.getKtg_internet_nama());

        if (model.getKtg_internet_status().equals("1")) {
            holder.view_kategori.setVisibility(View.VISIBLE);
            holder.txt_ktg_internet_nama.setTextColor(mContext.getResources().getColor(R.color.gray));
        } else {
            holder.view_kategori.setVisibility(View.GONE);
            holder.txt_ktg_internet_nama.setTextColor(mContext.getResources().getColor(R.color.hitam));
        }

        holder.btn_kategori.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (model.getKtg_internet_status().equals("1") || model.getKtg_internet_status().equals("2")) {
                    dialog_keterangan(model.getKtg_internet_keterangan());
                } else {
                    try {
                        Intent in = new Intent(mContext, InternetMasukkanActivity.class);
                        in.putExtra("trx_internet_kategori_kode", model.getKtg_internet_kode());
                        in.putExtra("trx_internet_kategori_nama", model.getKtg_internet_nama());
                        in.putExtra("mst_menu_nama", model.getKtg_internet_nama());
                        in.putExtra("mst_menu_notasi", model.getKtg_internet_notasi());
                        in.putExtra("mst_menu_keterangan", model.getKtg_internet_keterangan());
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
        ImageView img_ktg_internet_icon;
        TextView txt_ktg_internet_nama;

        public Holder(View itemView) {
            super(itemView);
            btn_kategori = itemView.findViewById(R.id.btn_kategori);
            view_kategori = itemView.findViewById(R.id.view_kategori);
            img_ktg_internet_icon = itemView.findViewById(R.id.img_ktg_internet_icon);
            txt_ktg_internet_nama = itemView.findViewById(R.id.txt_ktg_internet_nama);
        }
    }

    //CARI
    public void updateList(List<InternetKategoriModel> list) {
        mListData = list;
        notifyDataSetChanged();
    }

    public Filter getFilter() {
        return filter;
    }

    private Filter filter = new Filter() {
        @Override
        protected FilterResults performFiltering(CharSequence constraint) {
            List<InternetKategoriModel> filteredList = new ArrayList<>();
            if (constraint == null || constraint.length() == 0) {
                filteredList.addAll(mListData);
            } else {
                String filterPattern = constraint.toString().toLowerCase().trim();
                for (InternetKategoriModel internetKategoriModel : mListData) {
                    if (internetKategoriModel.getKtg_internet_nama().toLowerCase().contains(filterPattern.toLowerCase())) {
                        filteredList.add(internetKategoriModel);
                    }
                }
            }
            FilterResults results = new FilterResults();
            results.values = filteredList;
            return results;
        }

        @Override
        protected void publishResults(CharSequence constraint, FilterResults results) {
            mListData.addAll((List<InternetKategoriModel>) results.values);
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
