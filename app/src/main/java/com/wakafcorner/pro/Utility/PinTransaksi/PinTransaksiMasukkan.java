package com.wakafcorner.pro.Utility.PinTransaksi;

import static com.wakafcorner.pro.Utility.Hash.decrypt;
import static com.wakafcorner.pro.Utility.Hash.encrypt;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.InsetDrawable;
import android.net.Uri;
import android.os.Build;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.biometric.BiometricManager;
import androidx.biometric.BiometricPrompt;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;

import com.android.volley.AuthFailureError;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.wakafcorner.pro.EmailVerifikasiActivity.OtpVerifikaisiActivity;
import com.wakafcorner.pro.PinTransaksi.PinTransaksiLupaActivity;
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.Utility.Bearer;
import com.wakafcorner.pro.Utility.Key;
import com.wakafcorner.pro.Utility.Server;
import com.wakafcorner.pro.Utility.Session;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;


public class PinTransaksiMasukkan {

    private static ArrayList<String> pinInput = new ArrayList<>();
    private static PinDialogCallback callback;

    //SESSION CHECK LOGIN

    public interface PinDialogCallback {
        void onResult(boolean isCorrect);

        void onError(String errorMessage);

        void onDialogDismissed();
    }

    public static void aksi_dialog_pin_transaksi(Context context, View anchorView, String mst_user_kode, String mst_user_token, PinDialogCallback callback) {

        SharedPreferences sharedPreferences;

        // SIMPAN CALLBACK DAN USER DATA
        PinTransaksiMasukkan.callback = callback;

        final String str_mst_user_kode = mst_user_kode;
        final String str_mst_user_token = mst_user_token;

        // INFLATE LAYOUT DIALOG
        LayoutInflater inflater = LayoutInflater.from(context);
        View dialogView = inflater.inflate(R.layout.activity_pin_transaksi_masukkan, null);

        // BUAT POP UP WINDOW
        final PopupWindow popupWindow = new PopupWindow(dialogView,
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT,
                true);

        // INISIALISASI TOMBOL ANGKA DAN BACKSPACE PADA DIALOG
        int[] buttonIds = {
                R.id.btn_0, R.id.btn_1, R.id.btn_2, R.id.btn_3,
                R.id.btn_4, R.id.btn_5, R.id.btn_6, R.id.btn_7,
                R.id.btn_8, R.id.btn_9
        };

        for (int id : buttonIds) {
            Button button = dialogView.findViewById(id);
            button.setOnClickListener(v -> aksi_add_digit(context, button.getText().toString(), dialogView, popupWindow, str_mst_user_kode, str_mst_user_token));
        }

        Button btn_aksi_hapus = dialogView.findViewById(R.id.btn_aksi_hapus);
        ImageView img_aksi_biometrik = dialogView.findViewById(R.id.img_aksi_biometrik);
        TextView txt_lupa_pin = dialogView.findViewById(R.id.txt_lupa_pin);

        txt_lupa_pin.setOnClickListener(v -> {
            try {
                Activity activity = (Activity) context;
                Intent intent = new Intent(context, PinTransaksiLupaActivity.class);
                if (Build.VERSION.SDK_INT > 23) {

                    if (popupWindow.isShowing()) {
                        popupWindow.dismiss();
                    }

                    activity.startActivity(intent);
                    activity.overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
                    activity.finish();
                } else {
                    popupWindow.dismiss();

                    activity.startActivity(intent);
                    activity.finish();
                }
            } catch (Exception e) {
                e.printStackTrace();
                FirebaseCrashlytics.getInstance().recordException(e);
            }
        });

        img_aksi_biometrik.setOnClickListener(v -> {
            try {
                BiometricManager biometricManager = BiometricManager.from(context);
                switch (biometricManager.canAuthenticate(BiometricManager.Authenticators.BIOMETRIC_STRONG)) {
                    case BiometricManager.BIOMETRIC_SUCCESS:
                        // AKSI VERIFIKASI
                        aksi_autentikasi_user(context, popupWindow, str_mst_user_kode, str_mst_user_token);
                        break;
                    case BiometricManager.BIOMETRIC_ERROR_NO_HARDWARE:
                        Toast.makeText(context, "Sensor biometrik tidak ditemukan :(", Toast.LENGTH_SHORT).show();
                        break;
                    case BiometricManager.BIOMETRIC_ERROR_NONE_ENROLLED:
                        Toast.makeText(context, "Belum ada biometrik terdaftar :(", Toast.LENGTH_SHORT).show();
                        break;
                    default:
                        Toast.makeText(context, "Biometrik tidak didukung :(", Toast.LENGTH_SHORT).show();
                        break;
                }
            } catch (Exception e) {
                e.printStackTrace();
                FirebaseCrashlytics.getInstance().recordException(e);
            }
        });

        btn_aksi_hapus.setOnClickListener(v -> {
            aksi_hapus_digit(dialogView);
        });

        try {
            sharedPreferences = context.getSharedPreferences("BIOMETRIK", Context.MODE_PRIVATE);
            boolean isBiometricEnabled = sharedPreferences.getBoolean("IS_BIOMETRIK", false);

            if (isBiometricEnabled) {
                img_aksi_biometrik.setVisibility(View.VISIBLE);
                //Log.d("Status biometrik", "Aktif");
            } else {
                img_aksi_biometrik.setVisibility(View.GONE);
                //Log.d("Status biometrik", "Mati");
            }
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }

        popupWindow.setOnDismissListener(() -> {
            if (callback != null) {
                callback.onDialogDismissed();
            }
        });


        popupWindow.setAnimationStyle(R.style.PopupAnimation);

        // TAMPILKAN DIALOG
        popupWindow.setOutsideTouchable(false);
        popupWindow.setTouchable(true);
        popupWindow.setFocusable(true);
        popupWindow.showAtLocation(anchorView, Gravity.CENTER, 0, 0);
    }

    private static void aksi_autentikasi_user(Context context, PopupWindow popupWindow, String mst_user_kode, String mst_user_token) {

        Executor executor = ContextCompat.getMainExecutor(context);

        BiometricPrompt biometricPrompt = new BiometricPrompt((FragmentActivity) context, executor, new BiometricPrompt.AuthenticationCallback() {
            @Override
            public void onAuthenticationError(int errorCode, @NonNull CharSequence errString) {
                super.onAuthenticationError(errorCode, errString);
            }

            @Override
            public void onAuthenticationSucceeded(@NonNull BiometricPrompt.AuthenticationResult result) {
                super.onAuthenticationSucceeded(result);
                aksi_verifikasi_pin(context, popupWindow, mst_user_kode, mst_user_token, "biometrik");
            }

            @Override
            public void onAuthenticationFailed() {
                super.onAuthenticationFailed();
                //Toast.makeText(requireContext(), "Autentikasi gagal", Toast.LENGTH_SHORT).show();
            }
        });

        BiometricPrompt.PromptInfo promptInfo = new BiometricPrompt.PromptInfo.Builder()
                .setTitle("Verifikasi Biometrik " + context.getString(R.string.app_name))
                .setSubtitle("")
                .setNegativeButtonText("Batal")
                .build();

        biometricPrompt.authenticate(promptInfo);
    }

    private static void aksi_add_digit(Context context, String digit, View dialogView, PopupWindow popupWindow, String mst_user_kode, String mst_user_token) {
        if (pinInput.size() < 6) {
            pinInput.add(digit);
            aksi_update_dot(dialogView);

            // JIKA PIN SUDAH LENGKAP, VERIFIKASI PIN
            if (pinInput.size() == 6) {
                aksi_verifikasi_pin(context, popupWindow, mst_user_kode, mst_user_token, "pin");
            }
        }
    }

    private static void aksi_hapus_digit(View dialogView) {
        if (!pinInput.isEmpty()) {
            pinInput.remove(pinInput.size() - 1);
            aksi_update_dot(dialogView);
        }
    }

    private static void aksi_update_dot(View dialogView) {
        int size = pinInput.size();

        // PERBARUI STATE DOT
        View dot1 = dialogView.findViewById(R.id.dot1);
        View dot2 = dialogView.findViewById(R.id.dot2);
        View dot3 = dialogView.findViewById(R.id.dot3);
        View dot4 = dialogView.findViewById(R.id.dot4);
        View dot5 = dialogView.findViewById(R.id.dot5);
        View dot6 = dialogView.findViewById(R.id.dot6);


        dot1.setBackgroundResource(size >= 1 ? R.drawable.dot_filled : R.drawable.dot_empty);
        dot2.setBackgroundResource(size >= 2 ? R.drawable.dot_filled : R.drawable.dot_empty);
        dot3.setBackgroundResource(size >= 3 ? R.drawable.dot_filled : R.drawable.dot_empty);
        dot4.setBackgroundResource(size >= 4 ? R.drawable.dot_filled : R.drawable.dot_empty);
        dot5.setBackgroundResource(size >= 5 ? R.drawable.dot_filled : R.drawable.dot_empty);
        dot6.setBackgroundResource(size >= 6 ? R.drawable.dot_filled : R.drawable.dot_empty);
    }

    private static void aksi_verifikasi_pin(Context context, PopupWindow popupWindow, String mst_user_kode, String mst_user_token, String mst_user_autentikasi_tipe) {
        StringBuilder pin = new StringBuilder();
        for (String digit : pinInput) {
            pin.append(digit);
        }

        AlertDialog alertLoading = new AlertDialog.Builder(context).create();
        LayoutInflater inflater = ((Activity) context).getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.alert_loading, null);
        alertLoading.setView(dialogView);
        ColorDrawable back = new ColorDrawable(Color.TRANSPARENT);
        InsetDrawable inset = new InsetDrawable(back, 0);
        alertLoading.getWindow().setBackgroundDrawable(inset);
        alertLoading.setCancelable(false);

        final String v_mst_user_kode = encrypt(mst_user_kode, Key.key);
        final String v_mst_user_pin = encrypt(pin.toString(), Key.key);
        final String v_mst_user_autentikasi_tipe = encrypt(mst_user_autentikasi_tipe, Key.key);

        // TOKEN BEARER
        final String str_token_bearer = Bearer.generateToken();

        //TAMPILKAN ALERT LOADING
        alertLoading.show();

        StringRequest stringRequest = new StringRequest(Request.Method.POST, Server.api_pin_activity_verifikasi_transaksi, response -> {
            try {
                JSONObject jsonObjectResponse = null;
                JSONObject jsonObjectData = null;

                jsonObjectResponse = new JSONObject(response);
                String status = jsonObjectResponse.getString("status");
                String pesan = jsonObjectResponse.getString("pesan");
                String data = jsonObjectResponse.getString("data");

                if (status.equals("010")) {
                    jsonObjectData = new JSONObject(data);
                    String token = decrypt(jsonObjectData.getString("token"), Key.keytoken);
                    String value = decrypt(jsonObjectData.getString("value"), token);
                    jsonObjectData = new JSONObject(value);

                    JSONArray jsonArray = jsonObjectData.getJSONArray("update");
                    for (int i = 0; i < jsonArray.length(); i++) {
                        JSONObject object = jsonArray.getJSONObject(i);
                        String mmst_update_tipe = decrypt(object.getString("mst_update_tipe").trim(), Key.key);
                        String mmst_update_judul = decrypt(object.getString("mst_update_judul").trim(), Key.key);
                        String mmst_update_isi = decrypt(object.getString("mst_update_isi").trim(), Key.key);

                        if (mmst_update_tipe.equals("Maintenance")) {
                            callback.onError("");
                            pinInput.clear();
                            aksi_update_dot(popupWindow.getContentView());
                            alertLoading.dismiss();
                            dialog_maintenance(context, mmst_update_judul, mmst_update_isi);
                        }
                    }
                }

                //PIN BENAR (atau status 008 bypass verifikasi email)
                if (status.equals("001") || status.equals("008")) {
                    if (callback != null) {
                        callback.onResult(true);
                        pinInput.clear();
                        popupWindow.dismiss();
                        alertLoading.dismiss();
                    }
                }

                //PIN SALAH
                if (status.equals("002")) {
                    if (callback != null) {
                        callback.onResult(false);
                        pinInput.clear();
                        aksi_update_dot(popupWindow.getContentView());
                        alertLoading.dismiss();
                        dialog_pin_salah(context, status, pesan);
                    }
                }

                //AKUN PENDING
                if (status.equals("005")) {
                    if (callback != null) {
                        callback.onError("");
                        pinInput.clear();
                        aksi_update_dot(popupWindow.getContentView());
                        alertLoading.dismiss();
                        dialog_chat(context, status, pesan);
                    }
                }

                //AKUN BLOKIR
                if (status.equals("006")) {
                    if (callback != null) {
                        callback.onError("");
                        pinInput.clear();
                        aksi_update_dot(popupWindow.getContentView());
                        alertLoading.dismiss();
                        dialog_chat(context, status, pesan);
                    }
                }

                //AKUN BELUM TERVERIFIKASI (Bypass/Nonaktifkan dialog verifikasi OTP email)
                // if (status.equals("008")) {
                //     if (callback != null) {
                //         callback.onError("");
                //         pinInput.clear();
                //         aksi_update_dot(popupWindow.getContentView());
                //         alertLoading.dismiss();
                //         dialog_verifikasi_email(context, status, pesan);
                //     }
                // }

                //GAGAL TERHUBUNG
                if (status.equals("33")) {
                    if (callback != null) {
                        callback.onError("");
                        pinInput.clear();
                        aksi_update_dot(popupWindow.getContentView());
                        alertLoading.dismiss();
                        dialog_error(context, status, pesan);
                    }
                }

                //TOKEN INVALID
                if (status.equals("400")) {
                    if (callback != null) {
                        callback.onError("");
                        pinInput.clear();
                        aksi_update_dot(popupWindow.getContentView());
                        alertLoading.dismiss();
                        dialog_loginulang(context, status, pesan);
                    }
                }

                //PARAMETER TOKEN INVALID
                if (status.equals("004")) {
                    if (callback != null) {
                        callback.onError("");
                        pinInput.clear();
                        aksi_update_dot(popupWindow.getContentView());
                        alertLoading.dismiss();
                        dialog_error(context, status, pesan);
                    }
                }
            } catch (JSONException e) {
                e.printStackTrace();
                callback.onError("Parsing error: " + e.getMessage());
                pinInput.clear();
                aksi_update_dot(popupWindow.getContentView());
                FirebaseCrashlytics.getInstance().recordException(e);
                alertLoading.dismiss();
                dialog_koneksiterputus(context);
            }

        }, error -> {
            error.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(error);
            callback.onError("Network error: " + error.getMessage());
            pinInput.clear();
            aksi_update_dot(popupWindow.getContentView());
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
                params.put("mst_user_pin", v_mst_user_pin);
                params.put("mst_user_autentikasi_tipe", v_mst_user_autentikasi_tipe);
                return params;
            }
        };

        stringRequest.setRetryPolicy(new DefaultRetryPolicy(
                5000,
                DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                DefaultRetryPolicy.DEFAULT_BACKOFF_MULT
        ));

        Volley.newRequestQueue(context).add(stringRequest);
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

    private static void dialog_maintenance(Context context, String judul, String isi) {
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

            txt_infojudul.setText(judul);
            txt_infojuduldetail.setText(isi);

            txt_infokanan.setText("Tutup");

            btn_infokanan.setOnClickListener(new View.OnClickListener() {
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

    private static void dialog_pin_salah(Context context, String status, String pesan) {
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

            txt_infojudul.setText("Yahh PIN-nya salah!");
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

    private static void dialog_chat(Context context, String status, String pesan) {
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
            txt_infokiri.setText("Chat");

            txt_infojudul.setText("Ada kesalahan!");
            txt_infojuduldetail.setText(status + " " + pesan);

            btn_infokanan.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    bottomSheetDialog.dismiss();
                    ((Activity) context).finish();
                }
            });

            btn_infokiri.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        bottomSheetDialog.dismiss();
                        String text = "";
                        String toNumber = context.getString(R.string.whatsapp);
                        Intent intent = new Intent(Intent.ACTION_VIEW);
                        intent.setData(Uri.parse("http://api.whatsapp.com/send?phone=" + toNumber + "&text=" + text));
                        context.startActivity(intent);
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }
            });

            bottomSheetDialog.setCancelable(false);
            bottomSheetDialog.show();
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }
    }

    private static void dialog_verifikasi_email(Context context, String status, String pesan) {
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
            txt_infokanan.setText("Verifikai Email");

            //KIRI
            CardView btn_infokiri = bottomSheetView.findViewById(R.id.btn_infokiri);
            TextView txt_infokiri = bottomSheetView.findViewById(R.id.txt_infokiri);
            txt_infokiri.setText("Tutup");

            txt_infojudul.setText("Biar makin aman🔒");
            txt_infojuduldetail.setText(status + " " + pesan);

            btn_infokanan.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    bottomSheetDialog.dismiss();
                    try {
                        Intent intent = new Intent(context, OtpVerifikaisiActivity.class);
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

