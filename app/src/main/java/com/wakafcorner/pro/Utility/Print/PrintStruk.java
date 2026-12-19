package com.wakafcorner.pro.Utility.Print;

import android.content.Context;
import android.content.SharedPreferences;

import com.wakafcorner.pro.R;

public class PrintStruk {
    private static final String PREF_NAME = "InvoiceConfig";
    private static final String KEY_HEADER = "HEADER";
    private static final String KEY_FOOTER = "FOOTER";

    // Method untuk menyimpan header dan footer ke SharedPreferences
    public static void saveHeaderFooter(Context context, String header, String footer) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(KEY_HEADER, header);
        editor.putString(KEY_FOOTER, footer);
        editor.apply();
    }

    // Method untuk mengambil header dan footer dari SharedPreferences
    public static String[] loadHeaderFooter(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        String header = sharedPreferences.getString(KEY_HEADER, context.getString(R.string.app_name));
        String footer = sharedPreferences.getString(KEY_FOOTER, context.getString(R.string.print_footer));
        return new String[]{header, footer};
    }
}
