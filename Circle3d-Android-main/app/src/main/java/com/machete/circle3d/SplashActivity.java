package com.machete.circle3d;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.VideoView;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.request.target.ImageViewTarget;
import com.bumptech.glide.request.transition.Transition;

@SuppressLint("CustomSplashScreen")
public class SplashActivity extends AppCompatActivity {

    private static final long SPLASH_DELAY = 8000; // 3 seconds


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        VideoView videoView = findViewById(R.id.videoView);

        // Specify the path to the video in the raw directory
        String videoPath = "android.resource://" + getPackageName() + "/" + R.raw.splash_video;

        Uri videoUri = Uri.parse(videoPath);
        videoView.setVideoURI(videoUri);

        videoView.setOnCompletionListener(mp -> {
//             Handle what to do when the video ends, e.g., start the main activity
             Intent intent = new Intent(SplashActivity.this, MainActivity.class);
             startActivity(intent);
             finish();
        });

        videoView.start();



//        ImageView gifImageView = (ImageView) findViewById(R.id.splash_image);
//
//        Glide.with(this)
//                .asGif()
//                .load(R.drawable.app_icon_gif)
//                .into(new ImageViewTarget<GifDrawable>(gifImageView) {
//                    @Override
//                    protected void setResource(GifDrawable resource) {
//                        gifImageView.setImageDrawable(resource);
//                    }
//
//                    @Override
//                    public void onResourceReady(GifDrawable resource, Transition<? super GifDrawable> transition) {
//                        super.onResourceReady(resource, transition);
//                        resource.start();
//                    }
//                });

//        new Handler().postDelayed(new Runnable() {
//            @Override
//            public void run() {
//                Intent intent = new Intent(SplashActivity.this, MainActivity.class);
//                startActivity(intent);
//                finish();
//            }
//        }, SPLASH_DELAY);
    }
}
