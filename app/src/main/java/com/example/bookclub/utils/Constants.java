package com.example.bookclub.utils;

import android.content.Context;
import android.widget.Toast;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.bookclub.R;

public class Constants {

    public static final String USERS = "Users";

    public static final String IMAGE = "profilePicture";
    public static final String NAME = "fullName";
    public static final String MOBILE = "mobileNumber";

    public static final String BOARDS = "boards";

    public static final String POSTBOARDS = "postboards";



    public static void setUpCustomToolbar(AppCompatActivity activity) {
        Toolbar toolbar = activity.findViewById(R.id.toolbar_custom);
        activity.setSupportActionBar(toolbar);
        activity.setTitle("");

        ActionBar actionBar = activity.getSupportActionBar();

        if (actionBar != null) {
            actionBar.setDisplayHomeAsUpEnabled(true);

        }

        toolbar.setNavigationOnClickListener(v -> {
            activity.getOnBackPressedDispatcher().onBackPressed();
            activity.finish();
        });
    }

    public static void toast(Context context, String message){
        Toast.makeText(context,message, Toast.LENGTH_SHORT).show();
    }


}
