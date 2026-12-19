package com.wakafcorner.pro.Utility;


import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.wakafcorner.pro.R;

public class Kendala {

    //BOTTOMSHEET DIALOG
    static BottomSheetDialog bottomSheetDialog;
    static BottomSheetBehavior bottomSheetBehavior;
    static View bottomSheetView;

    static BottomSheetBehavior.BottomSheetCallback bottomSheetCallback =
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

    public static void dialog_kendala(Context context, String kode_transaksi, String nomor, String nama, String status) {
        try {
            bottomSheetView = ((Activity) context).getLayoutInflater().inflate(R.layout.info_kendala, null);
            bottomSheetDialog = new BottomSheetDialog(context);
            bottomSheetDialog.setContentView(bottomSheetView);
            bottomSheetBehavior = BottomSheetBehavior.from((View) bottomSheetView.getParent());
            bottomSheetBehavior.setBottomSheetCallback(bottomSheetCallback);

            TextView txt_infojudul = bottomSheetView.findViewById(R.id.txt_infojudul);
            TextView txt_infojuduldetail = bottomSheetView.findViewById(R.id.txt_infojuduldetail);
            CardView btn_infokanan = bottomSheetView.findViewById(R.id.btn_infokanan);
            TextView txt_infokanan = bottomSheetView.findViewById(R.id.txt_infokanan);

            CardView btn_whatsapp = bottomSheetView.findViewById(R.id.btn_whatsapp);
            CardView btn_telegram = bottomSheetView.findViewById(R.id.btn_telegram);
            CardView btn_email = bottomSheetView.findViewById(R.id.btn_email);

            txt_infojudul.setText("Ada Kendala?");
            txt_infojuduldetail.setText("Laporkan kendala kamu ke customer service pesaku, kami akan bantu kamu dengan sepenuh hati.");

            btn_whatsapp.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String toNumber = context.getString(R.string.whatsapp);
                    Intent intent = new Intent(Intent.ACTION_VIEW);
                    intent.setData(Uri.parse("http://api.whatsapp.com/send?phone=" + toNumber + "&text=*Kendala* \n" +
                            kode_transaksi + "\n" +
                            nomor + "\n" +
                            nama + "\n" +
                            status + "\n"));
                    ((Activity) context).startActivity(intent);
                }
            });

            btn_telegram.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        Intent intent = new Intent(Intent.ACTION_VIEW);
                        intent.setData(Uri.parse(context.getString(R.string.telegram)));
                        ((Activity) context).startActivity(intent);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                        Toast.makeText(context, "Tidak bisa membuka telegram!", Toast.LENGTH_SHORT).show();
                    }
                }
            });

            btn_email.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        String url = "mailto:" + context.getString(R.string.email) + "?subject=Pesaku - Bantuan" + "&body=Kendala\n" +
                                kode_transaksi + "\n" +
                                nomor + "\n" +
                                nama + "\n" +
                                status + "\n";
                        Uri uri = Uri.parse(url);
                        Intent intent = new Intent(Intent.ACTION_SENDTO, uri);
                        ((Activity) context).startActivity(Intent.createChooser(intent, "Send Email"));
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                        Toast.makeText(context, "Tidak bisa mengirim email!", Toast.LENGTH_SHORT).show();
                    }
                }
            });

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
