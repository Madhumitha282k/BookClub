package com.example.bookclub.activity;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;


import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.Patterns;
import android.view.View;


import com.example.bookclub.R;
import com.example.bookclub.databinding.ActivityRealTimeDataBaseSignUpBinding;
import com.example.bookclub.firebase.RealTimeDataBaseClass;
import com.example.bookclub.models.User;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;

import java.util.Objects;

public class RealTimeDataBaseSignUpActivity extends BaseActivity {

    private static final String TAG = "RealTimeDatabaseSignUp";

    // FirebaseDatabase firebaseDatabase;
    //  DatabaseReference databaseReference;
    private FirebaseAuth mAuth; // declaration

    ActivityRealTimeDataBaseSignUpBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRealTimeDataBaseSignUpBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());


        mAuth = FirebaseAuth.getInstance(); // Initialization

        // creates a node as Users in rtd and stores the user details one by one
        // Here we are referring the FirebaseDatabase Instance directly in a single line
        //   databaseReference = FirebaseDatabase.getInstance().getReference("Users");

        setUpActionBar();

        binding.btnSignUpRtd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                signUpUser();

            }
        });
    }

    public void userSignUpSuccess(){

        showToast(this,"You have successfully Signed Up");

        hideProgressDialog();

        FirebaseAuth.getInstance().signOut();
        finish();

    }



    /* This below method is not a void its a boolean type so it will return either true or false.
     This type of boolean method can be used to check the condition on other methods.*/
    private boolean validateSignUp(String strFullName, String strUserName, String strEmail, String strPassword, String strMobNumber){

        //Long longValue = null;

        if (TextUtils.isEmpty(strFullName) && TextUtils.isEmpty(strUserName)
                && TextUtils.isEmpty(strEmail) && TextUtils.isEmpty(strPassword)
                && TextUtils.isEmpty(strMobNumber)) {
            binding.etSignUpFullNameRtd.setError("Please Enter Full Name");
            binding.etSignUpUserNameRtd.setError("Please Enter Username ");
            binding.etSignUpEmailRtd.setError("Please Enter Email");
            binding.etSignUpPasswordRtd.setError("Please Enter Password");
            binding.etSignUpMobNumRtd.setError("Please Enter Mobile Number");

        }else if (TextUtils.isEmpty(strFullName)){
            binding.etSignUpFullNameRtd.setError("Please Enter Full Name");

        }else if (TextUtils.isEmpty(strUserName)){
            binding.etSignUpUserNameRtd.setError("Please Enter Username ");

        }else if (TextUtils.isEmpty(strEmail)){
            binding.etSignUpEmailRtd.setError("Please Enter Email");

        }else if (!TextUtils.isEmpty(strEmail) && !Patterns.EMAIL_ADDRESS.matcher(strEmail).matches()){
            binding.etSignUpEmailRtd.setError("Enter valid Email");

        }else if (TextUtils.isEmpty(strPassword)) {
            binding.etSignUpPasswordRtd.setError("Please Enter Password");

        }else if (TextUtils.isEmpty(strMobNumber)){
            binding.etSignUpMobNumRtd.setError("Please Enter Mobile Number");

        }else {
            return true;
        }
        return false;
    }


    public void signUpUser(){


        String strFullName = Objects.requireNonNull(binding.etSignUpFullNameRtd.getText()).toString();
        String strUserName = Objects.requireNonNull(binding.etSignUpUserNameRtd.getText()).toString().trim();
        String strEmail    = Objects.requireNonNull(binding.etSignUpEmailRtd.getText()).toString().trim();
        String strPassword = Objects.requireNonNull(binding.etSignUpPasswordRtd.getText()).toString().trim();
        String strMobNum   = Objects.requireNonNull(binding.etSignUpMobNumRtd.getText()).toString().trim();

        if(validateSignUp(strFullName,strUserName,strEmail,strPassword,strMobNum)){

            //  showProgressBar();
            showProgressDialog(getResources().getString(R.string.please_wait));

            /*   we are directly getting the instance and creatingUserWithEmail*/

            mAuth.createUserWithEmailAndPassword(strEmail,strPassword)
                    .addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {

                        @Override
                        public void onComplete(@NonNull Task<AuthResult> task) {

                            // hideProgressDialog();
                            //hideProgressBar();

                            if (task.isSuccessful()) {

                              /*  FirebaseUser firebaseUser = Objects.requireNonNull(task.getResult()).getUser();
                                assert firebaseUser != null;
                                String registeredEmail = firebaseUser.getEmail();*/

                                User user = new User(strFullName,strUserName,strEmail,strMobNum);

                                new RealTimeDataBaseClass().registerUser(RealTimeDataBaseSignUpActivity.this,user);
                                Intent intent = new Intent(RealTimeDataBaseSignUpActivity.this, RealTimeDataBaseHomeActivity.class);
                                startActivity(intent);


                               /* FirebaseUser firebaseUser = task.getResult().getUser();
                                String registeredEmail = firebaseUser.getEmail();
                                showToast(RealTimeDataBaseSignUpActivity.this,
                                        strFullName+" You have Successfully registered email"+ registeredEmail);

                                FirebaseAuth.getInstance().signOut();
                                finish();*/

                               /* User userInformation = new User(
                                        strFullName,
                                        strUserName,
                                        strEmail,
                                        strMobNum

                                );*/


                               /* FirebaseDatabase.getInstance().getReference("Users")
                                        .child(Objects.requireNonNull(FirebaseAuth.getInstance().getCurrentUser()).getUid())
                                        .setValue(userInformation)
                                        .addOnCompleteListener(new OnCompleteListener<Void>() {
                                            @Override
                                            public void onComplete(@NonNull Task<Void> task) {

                                                Log.i(TAG, "User Registered");

                                                showToast(RealTimeDataBaseSignUpActivity.this,"User Registered");

                                                finish(); // clearing this(current) activity or (history) from stack of activities
                                                startActivity(new Intent(RealTimeDataBaseSignUpActivity.this, RealTimeDatabaseSignInActivity.class));

                                            }
                                        });*/
                            } else {
                                // If sign up   fails, display a message to the user.
                                Log.w(TAG, "failure", task.getException());

                                showToast(RealTimeDataBaseSignUpActivity.this,"Authentication failed");


                            }
                        }
                    });
        }


    }






    private void setUpActionBar() {

        setSupportActionBar(binding.toolbarSignUpActivity);

        // Get a support ActionBar corresponding to this toolbar
        ActionBar actionBar = getSupportActionBar();


        if (actionBar!=null){

            // Enable the Up button
            actionBar.setDisplayHomeAsUpEnabled(true);
            actionBar.setHomeAsUpIndicator(R.drawable.ic_arrow_back_24);
        }
        binding.toolbarSignUpActivity.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

    }

}