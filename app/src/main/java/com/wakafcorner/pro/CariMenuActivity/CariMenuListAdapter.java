package com.wakafcorner.pro.CariMenuActivity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.wakafcorner.pro.BuildConfig;
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.Utility.Server;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.List;

public class CariMenuListAdapter extends RecyclerView.Adapter<CariMenuListAdapter.Holder> {

    private List<CariMenuListModel> mListData;
    private Context mContext;


    public CariMenuListAdapter(List<CariMenuListModel> mListData, Context mContext) {
        this.mListData = mListData;
        this.mContext = mContext;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_cari_menu, parent, false);

        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final CariMenuListModel model = mListData.get(position);

        Picasso.get().load(Server.api_gambar_menu + model.getMst_menu_icon())
                .fit()
                .placeholder(R.drawable.cirlce_abu)
                .into(holder.img_mst_menu_icon);

        holder.txt_mst_menu_nama.setText(model.getMst_menu_nama());

        if (model.getMst_menu_status().equals("1")) {
            holder.view_menu.setVisibility(View.VISIBLE);
            holder.txt_mst_menu_nama.setTextColor(mContext.getResources().getColor(R.color.gray));
        } else {
            holder.view_menu.setVisibility(View.GONE);
            holder.txt_mst_menu_nama.setTextColor(mContext.getResources().getColor(R.color.hitam));
        }

        holder.btn_menu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (model.getMst_menu_status().equals("1") || model.getMst_menu_status().equals("2")) {
                    dialog_keterangan(model.getMst_menu_keterangan());
                } else {
                    if (model.getMst_menu_tipe().equals("Activity")) {
                        try {
                            Intent in = new Intent(mContext, Class.forName(BuildConfig.APPLICATION_ID + "." + model.getMst_menu_link()));
                            in.putExtra("mst_menu_id", model.getMst_menu_id());
                            in.putExtra("mst_menu_kode", model.getMst_menu_kode());
                            in.putExtra("mst_menu_grup", model.getMst_menu_grup());
                            in.putExtra("mst_menu_nama", model.getMst_menu_nama());
                            in.putExtra("mst_menu_tipe", model.getMst_menu_tipe());
                            in.putExtra("mst_menu_link", model.getMst_menu_link());
                            in.putExtra("mst_menu_icon", model.getMst_menu_icon());
                            in.putExtra("mst_menu_urutan", model.getMst_menu_urutan());
                            in.putExtra("mst_menu_notasi", model.getMst_menu_notasi());
                            in.putExtra("mst_menu_keterangan", model.getMst_menu_keterangan());
                            in.putExtra("mst_menu_status", model.getMst_menu_status());
                            mContext.startActivity(in);
                            ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        } catch (Exception e) {
                            e.printStackTrace();
                            FirebaseCrashlytics.getInstance().recordException(e);
                        }

                    } else if (model.getMst_menu_tipe().equals("Webview")) {
                        try {
                            CustomTabsIntent.Builder builder = new CustomTabsIntent.Builder();
                            CustomTabsIntent customTabsIntent = builder.build();
                            customTabsIntent.launchUrl(mContext, Uri.parse(model.getMst_menu_link()));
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

        LinearLayout btn_menu;
        ImageView img_mst_menu_icon;
        View view_menu;
        TextView txt_mst_menu_nama;

        public Holder(View itemView) {
            super(itemView);
            btn_menu = itemView.findViewById(R.id.btn_menu);
            img_mst_menu_icon = itemView.findViewById(R.id.img_mst_menu_icon);
            view_menu = itemView.findViewById(R.id.view_menu);
            txt_mst_menu_nama = itemView.findViewById(R.id.txt_mst_menu_nama);
        }
    }

    //CARI
    public void updateList(List<CariMenuListModel> list) {
        mListData = list;
        notifyDataSetChanged();
    }

    public Filter getFilter() {
        return filter;
    }

    private Filter filter = new Filter() {
        @Override
        protected FilterResults performFiltering(CharSequence constraint) {
            List<CariMenuListModel> filteredList = new ArrayList<>();
            if (constraint == null || constraint.length() == 0) {
                filteredList.addAll(mListData);
            } else {
                String filterPattern = constraint.toString().toLowerCase().trim();
                for (CariMenuListModel cariMenuListModel : mListData) {
                    if (cariMenuListModel.getMst_menu_nama().toLowerCase().contains(filterPattern.toLowerCase())) {
                        filteredList.add(cariMenuListModel);
                    }
                }
            }
            FilterResults results = new FilterResults();
            results.values = filteredList;
            return results;
        }

        @Override
        protected void publishResults(CharSequence constraint, FilterResults results) {
            mListData.addAll((List<CariMenuListModel>) results.values);
            notifyDataSetChanged();
        }
    };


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
