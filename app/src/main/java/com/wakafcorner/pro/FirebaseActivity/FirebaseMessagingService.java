package com.wakafcorner.pro.FirebaseActivity;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.media.AudioAttributes;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;

import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationCompat;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;

import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.messaging.RemoteMessage;
import com.wakafcorner.pro.R;

import java.util.Map;

public class FirebaseMessagingService extends com.google.firebase.messaging.FirebaseMessagingService {

    @Override
    public void onMessageReceived(RemoteMessage remoteMessage) {

        if (!remoteMessage.getData().isEmpty()) {
            //Log.d(TAG, "NOTIFICATION :" + remoteMessage.getData());
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                showNotification(remoteMessage);
            }
        }

        if (remoteMessage.getNotification() != null) {

        }

    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    private void showNotification(RemoteMessage remoteMessage) {
        Map<String, String> data = remoteMessage.getData();
        String title = data.get("title");
        String pesan = data.get("body");
        String click_action = data.get("click_action");

        long[] v = {500, 1000, 2000, 500, 2000, 500, 2000, 500};

        //SALDO
        try {
            try {
                Intent bonspay = new Intent("broadcast_saldo");
                LocalBroadcastManager.getInstance(getApplicationContext()).sendBroadcast(bonspay);
            } catch (Exception e) {
                e.printStackTrace();
                FirebaseCrashlytics.getInstance().recordException(e);
            }
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }

        //DEPOSIT
        try {
            Intent bonspay = new Intent("broadcast_deposit");
            LocalBroadcastManager.getInstance(getApplicationContext()).sendBroadcast(bonspay);
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }

        //NOTIFIKASI
        try {
            Intent intent = new Intent(click_action);
            intent.putExtra("", "");
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            PendingIntent pendingIntent = PendingIntent.getActivity(this, 0, intent, PendingIntent.FLAG_IMMUTABLE);

            Uri soundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION);
            NotificationManager mNotificationManager = (NotificationManager) getApplicationContext().getSystemService(Context.NOTIFICATION_SERVICE);

            //For API 26+ you need to put some additional code like below:
            NotificationChannel mChannel;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                mChannel = new NotificationChannel("WAKAFCORNER", "WAKAFCORNER", NotificationManager.IMPORTANCE_HIGH);
                mChannel.setLightColor(Color.GRAY);
                mChannel.enableLights(true);
                mChannel.enableVibration(true);
                mChannel.setDescription("WAKAFCORNER");
                AudioAttributes audioAttributes = new AudioAttributes.Builder()
                        .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                        .setUsage(AudioAttributes.USAGE_NOTIFICATION)
                        .build();
                mChannel.setSound(soundUri, audioAttributes);

                if (mNotificationManager != null) {
                    mNotificationManager.createNotificationChannel(mChannel);
                }
            }

            NotificationCompat.Builder status = new NotificationCompat.Builder(getApplicationContext(), "WAKAFCORNER");
            status.setAutoCancel(true)
                    .setWhen(System.currentTimeMillis())
                    .setSmallIcon(R.drawable.ic_notification)
                    //.setOnlyAlertOnce(true)
                    .setContentTitle(title)
                    .setContentText(pesan)
                    .setVibrate(v)
                    .setStyle(new NotificationCompat.BigTextStyle().bigText(pesan))
                    .setDefaults(Notification.DEFAULT_LIGHTS)
                    .setLargeIcon(BitmapFactory.decodeResource(getResources(), R.drawable.ic_notification))
                    .setSound(soundUri)
                    .setContentIntent(pendingIntent);

            mNotificationManager.notify(1, status.build());
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }

    }

}
