package com.wakafcorner.pro.Utility.PinTransaksi;

import static com.wakafcorner.pro.Utility.Hash.encrypt;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.cardview.widget.CardView;

import com.android.volley.AuthFailureError;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.wakafcorner.pro.PinTransaksi.PinTransaksiBuatActivity;
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.Utility.Bearer;
import com.wakafcorner.pro.Utility.Key;
import com.wakafcorner.pro.Utility.Server;
import com.wakafcorner.pro.Utility.Session;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class PinTransaksiCek {

    public interface Callback {
        void onResult(boolean isActive);
        void onError(String errorMessage);
    }

    public static void cek_pin_transaksi(Context context, String mst_user_kode, String mst_user_token, Callback callback) {

        // GENERATE TOKEN
        final String str_token_bearer = Bearer.generateToken();
        final String v_mst_user_kode = encrypt(mst_user_kode, Key.key);

        AlertDialog alertLoading = new AlertDialog.Builder(context).create();
        LayoutInflater inflater = ((Activity) context).getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.alert_loading, null);
        alertLoading.setView(dialogView);
        ColorDrawable back = new ColorDrawable(Color.TRANSPARENT);
        InsetDrawable inset = new InsetDrawable(back, 0);
        alertLoading.getWindow().setBackgroundDrawable(inset);
        alertLoading.setCancelable(false);

        //TAMPILKAN ALERT LOADING
        alertLoading.show();

        // REQUEST
        StringRequest stringRequest = new StringRequest(Request.Method.POST, Server.api_pin_activity_cek, response -> {
            try {
                JSONObject jsonObjectResponse = new JSONObject(response);
                String status = jsonObjectResponse.getString("status");
                String pesan = jsonObjectResponse.getString("pesan");

                //PIN AKTIF
                if (status.equals("001")) {
                    if (callback != null) {
                        callback.onResult(true);
                        alertLoading.dismiss();
                    }
                }

                //PIN MATI
                if (status.equals("002")) {
                    if (callback != null) {
                        callback.onResult(false);
                        alertLoading.dismiss();
                        dialog_setup_pin(context, status, pesan);
                    }
                }

                //GAGAL TERHUBUNG
                if (status.equals("33")) {
                    if (callback != null) {
                        callback.onError("");
                        alertLoading.dismiss();
                        dialog_error(context, status, pesan);
                    }
                }

                //TOKEN INVALID
                if (status.equals("400")) {
                    if (callback != null) {
                        callback.onError("");
                        alertLoading.dismiss();
                        dialog_loginulang(context, status, pesan);
                    }
                }

                //PARAMETER TOKEN INVALID
                if (status.equals("004")) {
                    if (callback != null) {
                        callback.onError("");
                        alertLoading.dismiss();
                        dialog_error(context, status, pesan);
                    }
                }

            } catch (JSONException e) {
                e.printStackTrace();
                FirebaseCrashlytics.getInstance().recordException(e);
                callback.onError("Parsing error: " + e.getMessage());
                alertLoading.dismiss();
                dialog_koneksiterputus(context);
            }

            }, error -> {
            error.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(error);
            callback.onError("Network error: " + error.getMessage());
            alertLoading.dismiss();
            dialog_koneksiterputus(context);
        }) {
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                Map<String, String> headers = new HashMap<>();
                headers.put("Authorization", "Bearer " + str_token_bearer);
                headers.put("api-key", mst_user_token);
                return headers;
            }

            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("mst_user_kode", v_mst_user_kode);
                return params;
            }
        };

        stringRequest.setRetryPolicy(new DefaultRetryPolicy(
                0,
                DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                DefaultRetryPolicy.DEFAULT_BACKOFF_MULT
        ));

        // ADD REQUEST TO QUEUE
        RequestQueue requestQueue = Volley.newRequestQueue(context);
        requestQueue.add(stringRequest);
    }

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

    private static void dialog_setup_pin(Context context, String status, String pesan) {
        try {
            if (bottomSheetDialog != null) {
                bottomSheetDialog.dismiss();
            }

            bottomSheetView = LayoutInflater.from(context).inflate(R.layout.info_tombol_dua, null);
            bottomSheetDialog = new BottomSheetDialog(context);
            bottomSheetDialog.setContentView(bottomSheetView);
            bottomSheetBehavior = BottomSheetBehavior.from((View) bottomSheetView.getParent());
            bottomSheetBehavior.setBottomSheetCallback(bottomSheetCallback);

            TextView txt_infojudul = bottomSheetView.findViewById(R.id.txt_infojudul);
            TextView txt_infojuduldetail = bottomSheetView.findViewById(R.id.txt_infojuduldetail);

            //KANAN
            CardView btn_infokanan = bottomSheetView.findViewById(R.id.btn_infokanan);
            TextView txt_infokanan = bottomSheetView.findViewById(R.id.txt_infokanan);
            txt_infokanan.setText("Atur PIN");

            //KIRI
            CardView btn_infokiri = bottomSheetView.findViewById(R.id.btn_infokiri);
            TextView txt_infokiri = bottomSheetView.findViewById(R.id.txt_infokiri);
            txt_infokiri.setText("Tutup");

            txt_infojudul.setText("Ops kamu belum memiliki PIN transaksi!");
            txt_infojuduldetail.setText(status + " " + pesan);

            btn_infokanan.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    bottomSheetDialog.dismiss();
                    try {
                        Intent intent = new Intent(context, PinTransaksiBuatActivity.class);
                        if (Build.VERSION.SDK_INT > 23) {
                            context.startActivity(intent);
                            ((Activity) context).overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
                            ((Activity) context).finish();
                        } else {
                            context.startActivity(intent);
                            ((Activity) context).finish();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }
            });

            btn_infokiri.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    bottomSheetDialog.dismiss();
                    ((Activity) context).finish();
                }
            });

            bottomSheetDialog.setCancelable(false);
            bottomSheetDialog.show();
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }
    }

    private static void dialog_koneksiterputus(Context context) {
        try {
            if (bottomSheetDialog != null) {
                bottomSheetDialog.dismiss();
            }

            bottomSheetView = LayoutInflater.from(context).inflate(R.layout.info_tombol_satu, null);
            bottomSheetDialog = new BottomSheetDialog(context);
            bottomSheetDialog.setContentView(bottomSheetView);
            bottomSheetBehavior = BottomSheetBehavior.from((View) bottomSheetView.getParent());
            bottomSheetBehavior.setBottomSheetCallback(bottomSheetCallback);

            TextView txt_infojudul = bottomSheetView.findViewById(R.id.txt_infojudul);
            TextView txt_infojuduldetail = bottomSheetView.findViewById(R.id.txt_infojuduldetail);
            CardView btn_infokanan = bottomSheetView.findViewById(R.id.btn_infokanan);
            TextView txt_infokanan = bottomSheetView.findViewById(R.id.txt_infokanan);

            txt_infojudul.setText("Ada kesalahan!");
            txt_infojuduldetail.setText("Gagal terhubung ke server kami, silahkan coba beberapa saat lagi atau hubungi customer service");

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

    private static void dialog_loginulang(Context context, String status, String pesan) {
        try {
            if (bottomSheetDialog != null) {
                bottomSheetDialog.dismiss();
            }

            bottomSheetView = LayoutInflater.from(context).inflate(R.layout.info_tombol_dua, null);
            bottomSheetDialog = new BottomSheetDialog(context);
            bottomSheetDialog.setContentView(bottomSheetView);
            bottomSheetBehavior = BottomSheetBehavior.from((View) bottomSheetView.getParent());
            bottomSheetBehavior.setBottomSheetCallback(bottomSheetCallback);

            TextView txt_infojudul = bottomSheetView.findViewById(R.id.txt_infojudul);
            TextView txt_infojuduldetail = bottomSheetView.findViewById(R.id.txt_infojuduldetail);

            //KANAN
            CardView btn_infokanan = bottomSheetView.findViewById(R.id.btn_infokanan);
            TextView txt_infokanan = bottomSheetView.findViewById(R.id.txt_infokanan);
            txt_infokanan.setText("Tutup");

            //KIRI
            CardView btn_infokiri = bottomSheetView.findViewById(R.id.btn_infokiri);
            TextView txt_infokiri = bottomSheetView.findViewById(R.id.txt_infokiri);
            txt_infokiri.setText("Login Ulang");

            txt_infojudul.setText("Ada kesalahan!");
            txt_infojuduldetail.setText(status + " " + pesan);

            Session session;

            session = new Session(context);

            btn_infokanan.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    bottomSheetDialog.dismiss();
                    session.keluar();
                }
            });

            btn_infokiri.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    bottomSheetDialog.dismiss();
                    session.keluar();
                }
            });

            bottomSheetDialog.setCancelable(false);
            bottomSheetDialog.show();
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }
    }

    private static void dialog_error(Context context, String status, String pesan) {
        try {
            if (bottomSheetDialog != null) {
                bottomSheetDialog.dismiss();
            }

            bottomSheetView = LayoutInflater.from(context).inflate(R.layout.info_tombol_satu, null);
            bottomSheetDialog = new BottomSheetDialog(context);
            bottomSheetDialog.setContentView(bottomSheetView);
            bottomSheetBehavior = BottomSheetBehavior.from((View) bottomSheetView.getParent());
            bottomSheetBehavior.setBottomSheetCallback(bottomSheetCallback);

            TextView txt_infojudul = bottomSheetView.findViewById(R.id.txt_infojudul);
            TextView txt_infojuduldetail = bottomSheetView.findViewById(R.id.txt_infojuduldetail);
            CardView btn_infokanan = bottomSheetView.findViewById(R.id.btn_infokanan);
            TextView txt_infokanan = bottomSheetView.findViewById(R.id.txt_infokanan);

            txt_infojudul.setText("Informasi");
            txt_infojuduldetail.setText(status + " " + pesan);

            txt_infokanan.setText("Tutup");

            btn_infokanan.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    bottomSheetDialog.dismiss();
                }
            });

            bottomSheetDialog.setCancelable(false);
            bottomSheetDialog.show();
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }
    }
}
