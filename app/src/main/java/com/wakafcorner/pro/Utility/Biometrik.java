package com.wakafcorner.pro.Utility;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;

import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.wakafcorner.pro.MainActivity.MainActivity;
import com.wakafcorner.pro.R;

import java.util.HashMap;

public class Biometrik {
    SharedPreferences sharedPreferences;
    public SharedPreferences.Editor editor;

    public Context context;
    int PRIVATE_MODE = 0;

    private static final String PREF_NAME = "BIOMETRIK";
    private static final String IS_BIOMETRIK = "IS_BIOMETRIK";

    public static final String MST_USER_KODE = "MST_USER_KODE";
    public static final String MST_USER_EMAIL = "MST_USER_EMAIL";
    public static final String MST_USER_TOKEN = "MST_USER_TOKEN";

    public Biometrik(Context context) {
        this.context = context;
        sharedPreferences = context.getSharedPreferences(PREF_NAME, PRIVATE_MODE);
        editor = sharedPreferences.edit();
    }

    public void createBiometric(String mst_user_kode,
                                String mst_user_email,
                                String mst_user_token) {
        editor.putBoolean(IS_BIOMETRIK, false);
        editor.putBoolean("IS_SEMI_LOGIN", true);
        editor.putString(MST_USER_KODE, mst_user_kode);
        editor.putString(MST_USER_EMAIL, mst_user_email);
        editor.putString(MST_USER_TOKEN, mst_user_token);
        editor.apply();
    }

    public HashMap<String, String> getBiometricDetail() {
        HashMap<String, String> user = new HashMap<>();
        try {
            user.put(MST_USER_KODE, sharedPreferences.getString(MST_USER_KODE, null));
            user.put(MST_USER_EMAIL, sharedPreferences.getString(MST_USER_EMAIL, null));
            user.put(MST_USER_TOKEN, sharedPreferences.getString(MST_USER_TOKEN, null));
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
            keluar_biometrik();
        }
        return user;
    }

    public boolean sudahLogin() {
        return sharedPreferences.getBoolean("IS_SEMI_LOGIN", false);
    }

    public void checkLogin() {
        if (!this.sudahLogin()) {
            try {
                editor.clear();
                editor.commit();

                Intent intent = new Intent(context, MainActivity.class);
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

    public void keluar_biometrik() {
        editor.clear();
        editor.commit();
    }
}
