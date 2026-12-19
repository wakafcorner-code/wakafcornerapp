package com.wakafcorner.pro.MenuActivity.ProdukActivity;

import android.content.Context;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.wakafcorner.pro.MenuActivity.ProdukActivity.ProdukDetailActivity.ProdukDetailActivity;
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.Utility.Server;
import com.squareup.picasso.Picasso;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class ProdukListAdapter extends RecyclerView.Adapter<ProdukListAdapter.Holder> {

    private List<ProdukListModel> mListData;
    private Context mContext;


    public ProdukListAdapter(List<ProdukListModel> mListData, Context mContext) {
        this.mListData = mListData;
        this.mContext = mContext;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_produk, parent, false);

        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final ProdukListModel model = mListData.get(position);

        Picasso.get().load(Server.api_gambar_produk + model.getMst_produk_foto())
                .fit()
                .placeholder(R.drawable.rect_abu)
                .into(holder.img_mst_produk_foto);

        holder.txt_mst_produk_nama.setText(model.getMst_produk_nama());
        holder.txt_mst_produk_satuan.setText(model.getMst_produk_satuan());

        //DISKON
        Locale localeID = new Locale("in", "ID");
        DecimalFormat decimalFormat = (DecimalFormat) NumberFormat.getCurrencyInstance(localeID);
        decimalFormat.setMaximumFractionDigits(0);
        DecimalFormatSymbols symbols = decimalFormat.getDecimalFormatSymbols();
        symbols.setCurrencySymbol("");
        decimalFormat.setDecimalFormatSymbols(symbols);

        Double dbl_mst_produk_harga = Double.parseDouble(model.getMst_produk_harga().replace(".", ""));
        Double dbl_mst_produk_diskon = Double.parseDouble(model.getMst_produk_diskon().replace(".", ""));
        Double dbl_mst_produk_total = dbl_mst_produk_harga - dbl_mst_produk_diskon;
        String str_mst_produk_diskon = decimalFormat.format(dbl_mst_produk_total);

        if (dbl_mst_produk_diskon > 0) {
            holder.txt_mst_produk_harga.setText(model.getMst_produk_harga());
            holder.txt_mst_produk_harga.setPaintFlags(holder.txt_mst_produk_harga.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
            holder.txt_mst_produk_diskon.setVisibility(View.VISIBLE);
            holder.txt_mst_produk_diskon.setText(str_mst_produk_diskon);
        } else {
            holder.txt_mst_produk_harga.setText(model.getMst_produk_harga());
            holder.txt_mst_produk_diskon.setVisibility(View.GONE);
        }

        holder.btn_produk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {
                    ProdukDetailActivity bottomSheetFragment = new ProdukDetailActivity();
                    Bundle args = new Bundle();
                    args.putString("mst_produk_kode", model.getMst_produk_kode());
                    args.putString("mst_produk_kategori_kode", model.getMst_produk_kategori_kode());
                    args.putString("mst_produk_nama", model.getMst_produk_nama());
                    args.putString("mst_produk_satuan", model.getMst_produk_satuan());
                    args.putString("mst_produk_harga", model.getMst_produk_harga());
                    args.putString("mst_produk_diskon", model.getMst_produk_diskon());
                    args.putString("mst_produk_deskripsi", model.getMst_produk_deskripsi());
                    args.putString("mst_produk_foto", model.getMst_produk_foto());
                    args.putString("mst_produk_nama_penjual", model.getMst_produk_nama_penjual());
                    args.putString("mst_produk_nohp_penjual", model.getMst_produk_nohp_penjual());
                    args.putString("mst_produk_rekomendasi", model.getMst_produk_rekomendasi());
                    args.putString("mst_produk_status", model.getMst_produk_status());
                    bottomSheetFragment.setArguments(args);
                    bottomSheetFragment.show(((FragmentActivity) mContext).getSupportFragmentManager(), bottomSheetFragment.getArguments().toString());
                } catch (Exception e) {
                    e.printStackTrace();
                    FirebaseCrashlytics.getInstance().recordException(e);
                }
            }
        });


    }

    @Override
    public int getItemCount() {
        return mListData.size();
    }

    public static class Holder extends RecyclerView.ViewHolder {

        CardView btn_produk;
        ImageView img_mst_produk_foto;
        TextView txt_mst_produk_nama;
        TextView txt_mst_produk_satuan;
        TextView txt_mst_produk_harga;
        TextView txt_mst_produk_diskon;

        public Holder(View itemView) {
            super(itemView);
            btn_produk = itemView.findViewById(R.id.btn_produk);
            img_mst_produk_foto = itemView.findViewById(R.id.img_mst_produk_foto);
            txt_mst_produk_nama = itemView.findViewById(R.id.txt_mst_produk_nama);
            txt_mst_produk_satuan = itemView.findViewById(R.id.txt_mst_produk_satuan);
            txt_mst_produk_harga = itemView.findViewById(R.id.txt_mst_produk_harga);
            txt_mst_produk_diskon = itemView.findViewById(R.id.txt_mst_produk_diskon);
        }
    }


}
