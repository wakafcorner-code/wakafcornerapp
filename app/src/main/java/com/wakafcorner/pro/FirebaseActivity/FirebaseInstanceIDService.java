package com.wakafcorner.pro.FirebaseActivity;

import android.util.Log;


public class FirebaseInstanceIDService extends FirebaseMessagingService {
    private static final String TAG = "MyFirebaseIIDService";

    @Override
    public void onNewToken(String token) {
        Log.d(TAG, "Refreshed token: " + token);
        storeToken(token);
    }

    private void storeToken(String token) {

    }
}
