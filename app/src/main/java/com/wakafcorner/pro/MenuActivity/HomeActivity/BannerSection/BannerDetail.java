package com.wakafcorner.pro.MenuActivity.HomeActivity.BannerSection;


import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.Target;
import com.wakafcorner.pro.R;
import com.wakafcorner.pro.Utility.Server;
import com.wakafcorner.pro.Utility.URLImageParser;

public class BannerDetail extends AppCompatActivity {


    //STRING
    String str_mst_banner_kode;
    String str_mst_banner_tipe;
    String str_mst_banner_video;
    String str_mst_banner_gambar;
    String str_mst_banner_judul;
    String str_mst_banner_isi;
    String str_mst_banner_link;
    String str_mst_banner_status;

    //VARIABLE
    LinearLayout linear_background;
    LinearLayout linear_toolbar;
    LinearLayout linear_tutup;

    //VARIABLE
    YouTubePlayerView youTubePlayerView;
    ImageView img_mst_banner_gambar;
    LinearLayout linear_youtube;
    TextView txt_mst_banner_judul;
    TextView txt_mst_banner_isi;
    CardView btn_link;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_banner_detail);

        try {
            //NEW TOOLBAR
            WindowCompat.setDecorFitsSystemWindows(getWindow(), false);

            EdgeToEdge.enable(this);

            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.linear_background), (v, insets) -> {
                Insets sysBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(
                        sysBars.left,
                        sysBars.top,
                        sysBars.right,
                        sysBars.bottom
                );
                return insets;
            });

            WindowInsetsControllerCompat insetsController =
                    new WindowInsetsControllerCompat(getWindow(), getWindow().getDecorView());
            insetsController.setAppearanceLightStatusBars(false);

            //NAVBAR NEW
            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.activity_root), (v, insets) -> {
                Insets sysBars = insets.getInsets(WindowInsetsCompat.Type.navigationBars());
                v.setPadding(
                        sysBars.left,
                        sysBars.top,
                        sysBars.right,
                        sysBars.bottom
                );
                return insets;
            });

        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }

        //VARIABLE
        linear_background = findViewById(R.id.linear_background);
        linear_toolbar = findViewById(R.id.linear_toolbar);
        linear_tutup = findViewById(R.id.linear_tutup);

        //STATUSBAR
        try {
            if (Build.VERSION.SDK_INT >= 21) {
                @SuppressLint("InternalInsetResource")
                int resourceId = getResources().getIdentifier("status_bar_height", "dimen", "android");
                if (resourceId > 0) {
                    int result = getResources().getDimensionPixelSize(resourceId);

                    //ATUR MARGIN STATUS BAR
                    FrameLayout.LayoutParams statusparams = new FrameLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.MATCH_PARENT
                    );
                    statusparams.setMargins(0, result, 0, 0);
                    linear_toolbar.setLayoutParams(statusparams);

                    //ATUR MARGIN BACKGROUND
                    int height = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 130, getResources().getDisplayMetrics());
                    FrameLayout.LayoutParams backgroundparams = new FrameLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            result + height
                    );
                    linear_background.setLayoutParams(backgroundparams);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }

        try {
            img_mst_banner_gambar = findViewById(R.id.img_mst_banner_gambar);
            linear_youtube = findViewById(R.id.linear_youtube);
            txt_mst_banner_judul = findViewById(R.id.txt_mst_banner_judul);
            txt_mst_banner_isi = findViewById(R.id.txt_mst_banner_isi);
            btn_link = findViewById(R.id.btn_link);

            //GET STRING
            str_mst_banner_kode = getIntent().getStringExtra("mst_banner_kode");
            str_mst_banner_tipe = getIntent().getStringExtra("mst_banner_tipe");
            str_mst_banner_video = getIntent().getStringExtra("mst_banner_video");
            str_mst_banner_gambar = getIntent().getStringExtra("mst_banner_gambar");
            str_mst_banner_judul = getIntent().getStringExtra("mst_banner_judul");
            str_mst_banner_isi = getIntent().getStringExtra("mst_banner_isi");
            str_mst_banner_link = getIntent().getStringExtra("mst_banner_link");
            str_mst_banner_status = getIntent().getStringExtra("mst_banner_status");

            //SET VARIABLE
            if (str_mst_banner_tipe.equals("Gambar")) {
                img_mst_banner_gambar.setVisibility(View.VISIBLE);
                linear_youtube.setVisibility(View.GONE);

                Picasso.get()
                        .load(Server.api_gambar_banner + str_mst_banner_gambar)
                        .into(new Target() {
                            @Override
                            public void onBitmapLoaded(Bitmap bitmap, Picasso.LoadedFrom from) {
                                // MENAMPILKAN GAMBAR
                                img_mst_banner_gambar.setImageBitmap(bitmap);

                                int width = bitmap.getWidth();
                                int height = bitmap.getHeight();
                                // Log.d("Gambar", "Lebar: " + width + ", Tinggi: " + height);
                            }

                            @Override
                            public void onBitmapFailed(Exception e, Drawable errorDrawable) {
                                // Log.e("Gambar", "Gagal memuat gambar: " + e.getMessage());
                            }

                            @Override
                            public void onPrepareLoad(Drawable placeHolderDrawable) {
                                // AKSI PLACEHOLDER
                            }
                        });
            } else {
                YouTubePlayerView youTubePlayerView = findViewById(R.id.youtube_player_view);
                getLifecycle().addObserver(youTubePlayerView);
                youTubePlayerView.addYouTubePlayerListener(new AbstractYouTubePlayerListener() {
                    @Override
                    public void onReady(@NonNull YouTubePlayer youTubePlayer) {
                        youTubePlayer.loadVideo(str_mst_banner_video, 0);
                    }
                });
            }


            txt_mst_banner_judul.setText(str_mst_banner_judul);
            try {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                    txt_mst_banner_isi.setText(
                            Html.fromHtml(
                                    str_mst_banner_isi,
                                    Html.FROM_HTML_MODE_LEGACY,
                                    new URLImageParser(
                                            txt_mst_banner_isi,
                                            this
                                    ), null));
                } else {
                    txt_mst_banner_isi.setText(
                            Html.fromHtml(
                                    str_mst_banner_isi,
                                    new URLImageParser(
                                            txt_mst_banner_isi,
                                            this
                                    ), null));
                }
            } catch (Exception e) {
                e.printStackTrace();
                FirebaseCrashlytics.getInstance().recordException(e);
            }

            if (str_mst_banner_link.length() > 2) {
                btn_link.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        try {
                            CustomTabsIntent.Builder builder = new CustomTabsIntent.Builder();
                            CustomTabsIntent customTabsIntent = builder.build();
                            customTabsIntent.launchUrl(BannerDetail.this, Uri.parse(str_mst_banner_link));
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                });
            } else {
                btn_link.setVisibility(View.GONE);
            }

            linear_tutup.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    onBackPressed();
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @SuppressLint("GestureBackNavigation")
    @Override
    public void onBackPressed() {
        super.onBackPressed();
        try {
            if (Build.VERSION.SDK_INT > 23) {
                overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
                finish();
            } else {
                finish();
            }
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseCrashlytics.getInstance().recordException(e);
        }
    }
}