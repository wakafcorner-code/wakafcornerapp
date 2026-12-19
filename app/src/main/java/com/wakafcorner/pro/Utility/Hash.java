package com.wakafcorner.pro.Utility;


import android.util.Base64;

import com.google.firebase.crashlytics.FirebaseCrashlytics;

import java.nio.charset.StandardCharsets;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class Hash {


    public static String encrypt(String data, String key) {
        try {
            byte[] crypted = null;
            try {
                IvParameterSpec iv = new IvParameterSpec(key.getBytes(StandardCharsets.UTF_8));
                SecretKeySpec secretKeySpec = new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), "AES");
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                cipher.init(Cipher.ENCRYPT_MODE, secretKeySpec, iv);
                crypted = cipher.doFinal(data.getBytes());
            } catch (Exception e) {
                e.printStackTrace();
                FirebaseCrashlytics.getInstance().recordException(e);
            }
            return new String(Base64.encode(crypted, Base64.DEFAULT));
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return null;
    }


    public static String decrypt(String data, String key) {
        try {
            byte[] output = null;
            try {
                IvParameterSpec iv = new IvParameterSpec(key.getBytes(StandardCharsets.UTF_8));
                SecretKeySpec secretKeySpec = new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), "AES");
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                cipher.init(Cipher.DECRYPT_MODE, secretKeySpec, iv);
                output = cipher.doFinal(Base64.decode(data, Base64.DEFAULT));
            } catch (Exception e) {
                e.printStackTrace();
                FirebaseCrashlytics.getInstance().recordException(e);
            }
            return new String(output);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    }

}
