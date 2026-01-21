package com.example.bookclub.activity;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;

import com.example.bookclub.R;
import com.example.bookclub.databinding.ActivitySplashBinding;
import com.example.bookclub.firebase.RealTimeDataBaseClass;

public class SplashActivity extends AppCompatActivity {

    static final int TIME_LIMIT = 2000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        new Handler().postDelayed(()  -> {
            Intent intent = new Intent(SplashActivity.this,RealTimeDataBaseGetStartedActivity.class);
            startActivity(intent);
            finish();
        },TIME_LIMIT);

    }
}
