package com.example.bookclub.activity;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;

import com.example.bookclub.R;
import com.example.bookclub.databinding.ActivityRealTimeDatabaseSignInBinding;
import com.example.bookclub.firebase.RealTimeDataBaseClass;
import com.example.bookclub.models.User;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;

import java.util.Objects;

public class RealTimeDatabaseSignInActivity extends BaseActivity {

    private static final String TAG = "RealTimeDatabaseSignIn";

    private FirebaseAuth mAuth;

    ActivityRealTimeDatabaseSignInBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRealTimeDatabaseSignInBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        mAuth = FirebaseAuth.getInstance();

        setUpActionBar();

        binding.btnSignInRtd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                signInRegisteredUser();
            }

        });

        binding.tvRegisterRtd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(RealTimeDatabaseSignInActivity.this, RealTimeDataBaseSignUpActivity.class));
            }
        });

    }

    public void signInSuccess(User user){

        hideProgressDialog();

        //binding.progressBarLoginAuth.setVisibility(View.GONE);
        startActivity(new Intent(RealTimeDatabaseSignInActivity.this, RealTimeDataBaseHomeActivity.class));
        finish();

    }


    private boolean validateSignIn(String strEmail, String strPassword){

        if (TextUtils.isEmpty(strEmail) && TextUtils.isEmpty(strPassword)){
            showErrorSnackBar("Please Enter your Email & Password");

        }else if(TextUtils.isEmpty(strEmail)){
            showErrorSnackBar("Please Enter your Email");

        }else if (TextUtils.isEmpty(strPassword)){
            showErrorSnackBar("Please Enter your Password");
        }else {
            return true;
        }

        return false;
    }



    public void signInRegisteredUser() {

        String strEmail = Objects.requireNonNull(binding.etSignInEmailRtd.getText()).toString().trim();
        String strPassword = Objects.requireNonNull(binding.etSignInPasswordRtd.getText()).toString().trim();

        if (validateSignIn(strEmail,strPassword)){

            //binding.progressBarLoginAuth.setVisibility(View.VISIBLE);
            showProgressDialog(getResources().getString(R.string.please_wait));
            mAuth.signInWithEmailAndPassword(strEmail, strPassword)
                    .addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                        @Override
                        public void onComplete(@NonNull Task<AuthResult> task) {
                            hideProgressDialog();
                            //  binding.progressBarLoginAuth.setVisibility(View.GONE);
                            if (task.isSuccessful()) {

                                // signInRegisteredUser();
                                new RealTimeDataBaseClass().loadSignedUpUserData(RealTimeDatabaseSignInActivity.this);
                                //  startActivity(new Intent(RealTimeDatabaseSignInActivity.this, RealTimeDataBaseHomeActivity.class));
                                //  finish();

                            } else {
                                // If sign in fails, display a message to the user.
                                Log.e(TAG, "signInWithEmail:failure",task.getException());

                                showErrorSnackBar("Please check your username and password");
                            }
                        }
                    });


        }
        //  }

    }


    private void setUpActionBar() {

        setSupportActionBar(binding.toolbarSignInActivity);

        ActionBar actionBar = getSupportActionBar();

        if (actionBar != null){

            actionBar.setDisplayHomeAsUpEnabled(true); // shows the default black arrow (action bar icon)
            actionBar.setHomeAsUpIndicator(R.drawable.ic_arrow_back_24); // we are setting a manual white arrow icon for action bar
        }

        binding.toolbarSignInActivity.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                onBackPressed();
            }
        });

    }


}