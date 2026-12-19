package com.wakafcorner.pro.SplashActivity;


import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.wakafcorner.pro.MainActivity.MainActivity;
import com.wakafcorner.pro.R;

public class SplashActivity extends AppCompatActivity {

    Animation animation;
    ImageView img_icon;

    @SuppressLint("HardwareIds")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        img_icon = findViewById(R.id.img_icon);

        try {
            img_icon = findViewById(R.id.img_icon); // Declare an imageView to show the animation.
            animation = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.fade_in); // Create the animation.
            animation.setAnimationListener(new Animation.AnimationListener() {
                @Override
                public void onAnimationStart(Animation animation) {

                }

                @Override
                public void onAnimationEnd(Animation animation) {
                    try {
                        Intent intent = new Intent(SplashActivity.this, MainActivity.class);
                        if (Build.VERSION.SDK_INT > 23) {
                            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                            startActivity(intent);
                            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                            finish();
                        } else {
                            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                            startActivity(intent);
                            finish();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        FirebaseCrashlytics.getInstance().recordException(e);
                    }
                }

                @Override
                public void onAnimationRepeat(Animation animation) {
                }
            });
            img_icon.startAnimation(animation);
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }

    }
}