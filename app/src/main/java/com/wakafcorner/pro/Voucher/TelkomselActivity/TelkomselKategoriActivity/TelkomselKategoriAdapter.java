package com.wakafcorner.pro.Voucher.TelkomselActivity.TelkomselKategoriActivity;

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
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.Utility.Server;
import com.wakafcorner.pro.Voucher.TelkomselActivity.TelkomselMasukkanActivity;
import com.wakafcorner.pro.Voucher.TelkomselActivity.TelkomselOmni.TelkomselOmniPilihan;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.List;

public class TelkomselKategoriAdapter extends RecyclerView.Adapter<TelkomselKategoriAdapter.Holder> {

    private List<TelkomselKategoriModel> mListData;
    private Context mContext;

    public TelkomselKategoriAdapter(List<TelkomselKategoriModel> mListData, Context mContext) {
        this.mListData = mListData;
        this.mContext = mContext;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_kategori_telkomsel, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final TelkomselKategoriModel model = mListData.get(position);
        Picasso.get().load(Server.api_gambar_kategori + model.getKtg_voucher_telkomsel_icon())
                .fit()
                .placeholder(R.drawable.cirlce_abu)
                .into(holder.img_ktg_voucher_telkomsel_icon);

        holder.txt_ktg_voucher_telkomsel_nama.setText(model.getKtg_voucher_telkomsel_nama());

        if (model.getKtg_voucher_telkomsel_status().equals("1")) {
            holder.view_kategori.setVisibility(View.VISIBLE);
            holder.txt_ktg_voucher_telkomsel_nama.setTextColor(mContext.getResources().getColor(R.color.gray));
        } else {
            holder.view_kategori.setVisibility(View.GONE);
            holder.txt_ktg_voucher_telkomsel_nama.setTextColor(mContext.getResources().getColor(R.color.hitam));
        }

        holder.btn_kategori.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (model.getKtg_voucher_telkomsel_status().equals("1") || model.getKtg_voucher_telkomsel_status().equals("2")) {
                    dialog_keterangan(model.getKtg_voucher_telkomsel_keterangan());
                } else {
                    if (model.getKtg_voucher_telkomsel_nama().equals("Telkomsel Omni Channel")) {
                        try {
                            Intent in = new Intent(mContext, TelkomselOmniPilihan.class);
                            in.putExtra("mst_menu_kode", model.getKtg_voucher_telkomsel_kode());
                            in.putExtra("mst_menu_nama", model.getKtg_voucher_telkomsel_nama());
                            in.putExtra("mst_menu_notasi", model.getKtg_voucher_telkomsel_notasi());
                            in.putExtra("mst_menu_keterangan", model.getKtg_voucher_telkomsel_keterangan());
                            mContext.startActivity(in);
                            ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        } catch (Exception e) {
                            e.printStackTrace();
                            FirebaseCrashlytics.getInstance().recordException(e);
                        }
                    } else {
                        try {
                            Intent in = new Intent(mContext, TelkomselMasukkanActivity.class);
                            in.putExtra("mst_menu_nama", model.getKtg_voucher_telkomsel_nama());
                            in.putExtra("mst_menu_notasi", model.getKtg_voucher_telkomsel_notasi());
                            in.putExtra("mst_menu_keterangan", model.getKtg_voucher_telkomsel_keterangan());
                            mContext.startActivity(in);
                            ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        } catch (Exception e) {
                            e.printStackTrace();
                            FirebaseCrashlytics.getInstance().recordException(e);
                        }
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
        ImageView img_ktg_voucher_telkomsel_icon;
        TextView txt_ktg_voucher_telkomsel_nama;

        public Holder(View itemView) {
            super(itemView);
            btn_kategori = itemView.findViewById(R.id.btn_kategori);
            view_kategori = itemView.findViewById(R.id.view_kategori);
            img_ktg_voucher_telkomsel_icon = itemView.findViewById(R.id.img_ktg_voucher_telkomsel_icon);
            txt_ktg_voucher_telkomsel_nama = itemView.findViewById(R.id.txt_ktg_voucher_telkomsel_nama);
        }
    }

    //CARI
    public void updateList(List<TelkomselKategoriModel> list) {
        mListData = list;
        notifyDataSetChanged();
    }

    public Filter getFilter() {
        return filter;
    }

    private Filter filter = new Filter() {
        @Override
        protected FilterResults performFiltering(CharSequence constraint) {
            List<TelkomselKategoriModel> filteredList = new ArrayList<>();
            if (constraint == null || constraint.length() == 0) {
                filteredList.addAll(mListData);
            } else {
                String filterPattern = constraint.toString().toLowerCase().trim();
                for (TelkomselKategoriModel telkomselKategoriModel : mListData) {
                    if (telkomselKategoriModel.getKtg_voucher_telkomsel_nama().toLowerCase().contains(filterPattern.toLowerCase())) {
                        filteredList.add(telkomselKategoriModel);
                    }
                }
            }
            FilterResults results = new FilterResults();
            results.values = filteredList;
            return results;
        }

        @Override
        protected void publishResults(CharSequence constraint, FilterResults results) {
            mListData.addAll((List<TelkomselKategoriModel>) results.values);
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
