package com.wakafcorner.pro.Utility;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;

import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.wakafcorner.pro.AwalActivity.AwalActivity;
import com.wakafcorner.pro.R;

import java.util.HashMap;


public class Session {
    SharedPreferences sharedPreferences;
    public SharedPreferences.Editor editor;

    public Context context;
    int PRIVATE_MODE = 0;

    private static final String PREF_NAME = "LOGIN";
    private static final String LOGIN = "IS_LOGIN";

    public static final String MST_USER_KODE = "MST_USER_KODE";
    public static final String MST_USER_NAMA_LENGKAP = "MST_USER_NAMA_LENGKAP";
    public static final String MST_USER_NOMOR_HP = "MST_USER_NOMOR_HP";
    public static final String MST_USER_EMAIL = "MST_USER_EMAIL";
    public static final String MST_USER_TIPE = "MST_USER_TIPE";
    public static final String MST_USER_REFERAL_KODE = "MST_USER_REFERAL_KODE";
    public static final String MST_USER_REFERAL_BONUS = "MST_USER_REFERAL_BONUS";
    public static final String MST_USER_TOKEN = "MST_USER_TOKEN";
    public static final String MST_USER_ZONA_WAKTU = "MST_USER_ZONA_WAKTU";
    public static final String MST_USER_STATUS = "MST_USER_STATUS";

    public static final String CSRF_KONTERIN_TOKEN = "CSRF_KONTERIN_TOKEN";

    public Session(Context context) {
        this.context = context;
        sharedPreferences = context.getSharedPreferences(PREF_NAME, PRIVATE_MODE);
        editor = sharedPreferences.edit();
    }

    public void createSession(String mst_user_kode,
                              String mst_user_nama_lengkap,
                              String mst_user_nomor_hp,
                              String mst_user_email,
                              String mst_user_tipe,
                              String mst_user_referal_kode,
                              String mst_user_referal_bonus,
                              String mst_user_token,
                              String mst_user_zona_waktu,
                              String mst_user_status) {
        editor.putBoolean(LOGIN, true);
        editor.putString(MST_USER_KODE, mst_user_kode);
        editor.putString(MST_USER_NAMA_LENGKAP, mst_user_nama_lengkap);
        editor.putString(MST_USER_NOMOR_HP, mst_user_nomor_hp);
        editor.putString(MST_USER_EMAIL, mst_user_email);
        editor.putString(MST_USER_TIPE, mst_user_tipe);
        editor.putString(MST_USER_REFERAL_KODE, mst_user_referal_kode);
        editor.putString(MST_USER_REFERAL_BONUS, mst_user_referal_bonus);
        editor.putString(MST_USER_TOKEN, mst_user_token);
        editor.putString(MST_USER_ZONA_WAKTU, mst_user_zona_waktu);
        editor.putString(MST_USER_STATUS, mst_user_status);
        editor.apply();
    }

    public HashMap<String, String> getUserDetail() {
        HashMap<String, String> user = new HashMap<>();
        try {
            user.put(MST_USER_KODE, sharedPreferences.getString(MST_USER_KODE, null));
            user.put(MST_USER_NAMA_LENGKAP, sharedPreferences.getString(MST_USER_NAMA_LENGKAP, null));
            user.put(MST_USER_NOMOR_HP, sharedPreferences.getString(MST_USER_NOMOR_HP, null));
            user.put(MST_USER_EMAIL, sharedPreferences.getString(MST_USER_EMAIL, null));
            user.put(MST_USER_TIPE, sharedPreferences.getString(MST_USER_TIPE, null));
            user.put(MST_USER_REFERAL_KODE, sharedPreferences.getString(MST_USER_REFERAL_KODE, null));
            user.put(MST_USER_REFERAL_BONUS, sharedPreferences.getString(MST_USER_REFERAL_BONUS, null));
            user.put(MST_USER_TOKEN, sharedPreferences.getString(MST_USER_TOKEN, null));
            user.put(MST_USER_ZONA_WAKTU, sharedPreferences.getString(MST_USER_ZONA_WAKTU, null));
            user.put(MST_USER_STATUS, sharedPreferences.getString(MST_USER_STATUS, null));
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
            keluar();
        }
        return user;
    }

    public boolean sudahLogin() {
        return sharedPreferences.getBoolean(LOGIN, false);
    }

    public void checkLogin() {
        if (!this.sudahLogin()) {
            try {
                editor.clear();
                editor.commit();

                Intent intent = new Intent(context, AwalActivity.class);
                if (Build.VERSION.SDK_INT > 23) {
                    intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                    context.startActivity(intent);
                    ((Activity) context).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    ((Activity) context).finish();
                } else {
                    intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                    context.startActivity(intent);
                    ((Activity) context).finish();
                }
            } catch (Exception e) {
                e.printStackTrace();
                FirebaseCrashlytics.getInstance().recordException(e);
            }
        }
    }

    public void keluar() {
        editor.clear();
        editor.commit();

        try {
            Intent intent = new Intent(context, AwalActivity.class);
            if (Build.VERSION.SDK_INT > 23) {
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                context.startActivity(intent);
                ((Activity) context).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                ((Activity) context).finish();
            } else {
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                context.startActivity(intent);
                ((Activity) context).finish();
            }
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }
    }
}
