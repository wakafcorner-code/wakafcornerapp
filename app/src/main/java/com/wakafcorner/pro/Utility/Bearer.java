package com.wakafcorner.pro.Utility;

import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public class Bearer {

    private static final long TOKEN_TTL = 60 * 1000;

    public static String generateToken() {
        TimeZone tz = TimeZone.getTimeZone("Asia/Jakarta");
        long currentTimeUtc = System.currentTimeMillis();
        int offset = tz.getOffset(currentTimeUtc);
        long currentTime = currentTimeUtc + offset;
        long expiryTime = currentTime + TOKEN_TTL;

        String dataToHash = Key.key + getCurrentDateTimeWithoutSeconds();
        String token = hashHmac("HmacSHA256", dataToHash, Key.key);

        return token + ":" + expiryTime;
    }

    public static String getCurrentDateTimeWithoutSeconds() {
        TimeZone tz = TimeZone.getTimeZone("Asia/Jakarta");
        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault());
        simpleDateFormat.setTimeZone(tz);
        return simpleDateFormat.format(calendar.getTime());
    }

    private static String hashHmac(String algorithm, String data, String key) {
        try {
            Mac mac = Mac.getInstance(algorithm);
            SecretKeySpec secretKeySpec = new SecretKeySpec(key.getBytes(), algorithm);
            mac.init(secretKeySpec);

            byte[] rawHmac = mac.doFinal(data.getBytes());

            StringBuilder hexString = new StringBuilder();
            for (byte b : rawHmac) {
                String hex = Integer.toHexString(0xFF & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }

            return hexString.toString();
        } catch (NoSuchAlgorithmException | java.security.InvalidKeyException e) {
            e.printStackTrace();
        }
        return "";
    }
}