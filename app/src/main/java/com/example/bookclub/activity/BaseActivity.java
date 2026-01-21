package com.example.bookclub.activity;

import androidx.appcompat.app.AppCompatActivity;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;

import com.example.bookclub.R;
import com.google.android.material.snackbar.Snackbar;
import com.google.firebase.auth.FirebaseAuth;

public class BaseActivity extends AppCompatActivity {

    private Boolean doubleBackToExitPressedOnce = false;
    private ProgressDialog progressDialog ;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_base);



    }

    public final void showProgressDialog(String text){

        progressDialog = new ProgressDialog(this);// context name as
        progressDialog.setTitle(text);
        progressDialog.show();
    }

    final String getCurrentUserId(){

        return FirebaseAuth.getInstance().getCurrentUser().getUid();
    }

    final void doubleBackToExit(){
        if (doubleBackToExitPressedOnce){
            super.onBackPressed();   // second click will exit
            //return;
        }
        this.doubleBackToExitPressedOnce = true; // if user clicks back once
        Toast.makeText(this,getResources().getString(R.string.please_click_back_again_to_exit), Toast.LENGTH_SHORT).show();

        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
            @Override
            public void run() {
                doubleBackToExitPressedOnce = false;
            }
        },2000); // if the user press the back button twice within 2 seconds the app will exit.
    }

    public final void hideProgressDialog(){
        progressDialog = new ProgressDialog(this);// context name as
        progressDialog.dismiss();
    }


   /* final void showProgressBar(){
        findViewById(R.id.progress_bar_sign_up_rtd).setVisibility(View.VISIBLE);
    }

     final void hideProgressBar(){

        findViewById(R.id.progress_bar_sign_up_rtd).setVisibility(View.GONE);
    }*/


    final void showToast(Context context, String text){

        Toast.makeText(context, text, Toast.LENGTH_LONG).show();
    }


    final void showErrorSnackBar(String text){

        //View view = findViewById(R.id.register_auth_linear_layout);

        Snackbar snackbar = Snackbar
                .make(
                        this.findViewById(android.R.id.content),
                        text,
                        Snackbar.LENGTH_LONG).setBackgroundTint(getResources().getColor(R.color.red_error));
        snackbar.show();
    }
}