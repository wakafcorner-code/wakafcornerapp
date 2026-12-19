package com.wakafcorner.pro.MenuActivity.InboxActivity;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Html;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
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
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.Utility.Server;
import com.wakafcorner.pro.Utility.URLImageParser;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.Target;

import java.util.List;

public class InboxAdapter extends RecyclerView.Adapter<InboxAdapter.Holder> {

    private List<InboxModel> mListData;
    private Context mContext;

    public InboxAdapter(List<InboxModel> mListData, Context mContext) {
        this.mListData = mListData;
        this.mContext = mContext;
    }


    @Override
    public Holder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        View view = inflater.inflate(R.layout.list_item_inbox, parent, false);


        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(final Holder holder, int position) {
        final InboxModel model = mListData.get(position);

        if (model.getMst_inbox_jenis().equals("Gambar")) {
            holder.btn_mst_inbox_gambar.setVisibility(View.VISIBLE);

            Picasso.get()
                    .load(Server.api_gambar_inbox + model.getMst_inbox_gambar())
                    .into(new Target() {
                        @Override
                        public void onBitmapLoaded(Bitmap bitmap, Picasso.LoadedFrom from) {
                            // MENAMPILKAN GAMBAR
                            holder.img_mst_inbox_gambar.setImageBitmap(bitmap);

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
        } else {
            holder.btn_mst_inbox_gambar.setVisibility(View.GONE);
        }
        holder.txt_mst_inbox_judul.setText(model.getMst_inbox_judul());
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                holder.txt_mst_inbox_isi.setText(
                        Html.fromHtml(
                                model.getMst_inbox_isi(),
                                Html.FROM_HTML_MODE_LEGACY,
                                new URLImageParser(
                                        holder.txt_mst_inbox_isi,
                                        mContext
                                ), null));
            } else {
                holder.txt_mst_inbox_isi.setText(
                        Html.fromHtml(
                                model.getMst_inbox_isi(),
                                new URLImageParser(
                                        holder.txt_mst_inbox_isi,
                                        mContext
                                ), null));
            }
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }

        holder.btn_inbox.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog_detail(model.getMst_inbox_jenis(), model.getMst_inbox_gambar(), model.getMst_inbox_judul(), model.getMst_inbox_isi());
            }
        });
    }

    @Override
    public int getItemCount() {
        return mListData.size();
    }

    public static class Holder extends RecyclerView.ViewHolder {

        CardView btn_inbox;
        CardView btn_mst_inbox_gambar;
        ImageView img_mst_inbox_gambar;
        TextView txt_mst_inbox_judul;
        TextView txt_mst_inbox_isi;

        public Holder(View itemView) {
            super(itemView);
            btn_inbox = itemView.findViewById(R.id.btn_inbox);
            btn_mst_inbox_gambar = itemView.findViewById(R.id.btn_mst_inbox_gambar);
            img_mst_inbox_gambar = itemView.findViewById(R.id.img_mst_inbox_gambar);
            txt_mst_inbox_judul = itemView.findViewById(R.id.txt_mst_inbox_judul);
            txt_mst_inbox_isi = itemView.findViewById(R.id.txt_mst_inbox_isi);
        }
    }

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


    private void setupFullHeight(BottomSheetDialog bottomSheetDialog) {
        FrameLayout bottomSheet = bottomSheetDialog.findViewById(R.id.design_bottom_sheet);
        BottomSheetBehavior behavior = BottomSheetBehavior.from(bottomSheet);
        ViewGroup.LayoutParams layoutParams = bottomSheet.getLayoutParams();

        int windowHeight = getWindowHeight();
        if (layoutParams != null) {
            layoutParams.height = windowHeight;
        }
        bottomSheet.setLayoutParams(layoutParams);
        behavior.setState(BottomSheetBehavior.STATE_EXPANDED);
    }

    private int getWindowHeight() {
        // Calculate window height for fullscreen use
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((Activity) mContext).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }


    public void dialog_detail(String mst_inbox_jenis, String mst_inbox_gambar, String mst_inbox_judul, String mst_inbox_isi) {
        try {
            bottomSheetView = ((Activity) mContext).getLayoutInflater().inflate(R.layout.activity_inbox_detail, null);
            bottomSheetDialog = new BottomSheetDialog(mContext);
            bottomSheetDialog.setContentView(bottomSheetView);
            bottomSheetBehavior = BottomSheetBehavior.from((View) bottomSheetView.getParent());
            bottomSheetBehavior.setBottomSheetCallback(bottomSheetCallback);

            LinearLayout linear_tutup = bottomSheetView.findViewById(R.id.linear_tutup);
            CardView btn_mst_inbox_gambar = bottomSheetView.findViewById(R.id.btn_mst_inbox_gambar);
            ImageView img_mst_inbox_gambar = bottomSheetView.findViewById(R.id.img_mst_inbox_gambar);
            TextView txt_mst_inbox_judul = bottomSheetView.findViewById(R.id.txt_mst_inbox_judul);
            TextView txt_mst_inbox_isi = bottomSheetView.findViewById(R.id.txt_mst_inbox_isi);

            if (mst_inbox_jenis.equals("Gambar")) {
                btn_mst_inbox_gambar.setVisibility(View.VISIBLE);

                Picasso.get()
                        .load(Server.api_gambar_inbox + mst_inbox_gambar)
                        .into(new Target() {
                            @Override
                            public void onBitmapLoaded(Bitmap bitmap, Picasso.LoadedFrom from) {
                                // MENAMPILKAN GAMBAR
                                img_mst_inbox_gambar.setImageBitmap(bitmap);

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
            } else {
                btn_mst_inbox_gambar.setVisibility(View.GONE);
            }
            txt_mst_inbox_judul.setText(mst_inbox_judul);
            try {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                    txt_mst_inbox_isi.setText(
                            Html.fromHtml(
                                    mst_inbox_isi,
                                    Html.FROM_HTML_MODE_LEGACY,
                                    new URLImageParser(
                                            txt_mst_inbox_isi,
                                            mContext
                                    ), null));
                } else {
                    txt_mst_inbox_isi.setText(
                            Html.fromHtml(
                                    mst_inbox_isi,
                                    new URLImageParser(
                                            txt_mst_inbox_isi,
                                            mContext
                                    ), null));
                }
            } catch (Exception e) {
                e.printStackTrace();
                FirebaseCrashlytics.getInstance().recordException(e);
            }

            linear_tutup.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    bottomSheetDialog.dismiss();
                }
            });

            bottomSheetDialog.setCancelable(true);
            setupFullHeight(bottomSheetDialog);
            bottomSheetDialog.show();
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }
    }


}
