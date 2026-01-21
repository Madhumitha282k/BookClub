package com.example.bookclub.activity;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.example.bookclub.R;
import com.example.bookclub.databinding.ActivityRealTimeDataBaseGetStartedBinding;
import com.example.bookclub.models.User;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class RealTimeDataBaseGetStartedActivity extends AppCompatActivity {

    FirebaseAuth firebaseAuth;

    ActivityRealTimeDataBaseGetStartedBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRealTimeDataBaseGetStartedBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        firebaseAuth = FirebaseAuth.getInstance();

        // Hides Both ActionBar and StatusBAr
        //  getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,WindowManager.LayoutParams.FLAG_FULLSCREEN);


        binding.btnGetStartedSignIn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                startActivity(new Intent(RealTimeDataBaseGetStartedActivity.this,RealTimeDatabaseSignInActivity.class));
            }
        });


        binding.btnGetStartedSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                startActivity(new Intent(RealTimeDataBaseGetStartedActivity.this,RealTimeDataBaseSignUpActivity.class));

            }
        });


    }



    /* @Override
    protected void onStart() {
        super.onStart();

        if (mAuth.getCurrentUser() != null){

        }

        FirebaseUser firebaseUser = FirebaseAuth.getInstance().getCurrentUser();
        if (firebaseUser != null){

            Intent intent = new Intent(RealTimeDataBaseGetStartedActivity.this,RealTimeDataBaseHomeActivity.class);
            startActivity(intent);
            finish();
        }
    }*/

    @Override
    protected void onStart() {
        super.onStart();
        if(firebaseAuth.getCurrentUser() != null) {
            Intent intent = new Intent(this, RealTimeDataBaseHomeActivity.class);
            startActivity(intent);
            finish();
        }
    }
}