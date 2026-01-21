package com.example.bookclub.activity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.bookclub.R;
import com.example.bookclub.adapter.BoardsItemAdapter;
import com.example.bookclub.databinding.ActivityRealTimeDataBaseHomeBinding;
import com.example.bookclub.firebase.RealTimeDataBaseClass;
import com.example.bookclub.models.Postboard;
import com.example.bookclub.models.User;
import com.example.bookclub.utils.Constants;
import com.google.android.material.navigation.NavigationView;
import com.google.firebase.auth.FirebaseAuth;



import java.util.ArrayList;

public class RealTimeDataBaseHomeActivity extends BaseActivity implements NavigationView.OnNavigationItemSelectedListener {

    private static final String TAG = "RealTimeDataBaseHome";

    private String mUserName;
    BoardsItemAdapter adapter;
    ArrayList<Postboard> boardsList = new ArrayList<Postboard>();
    private OnAdapterClickListener onClickListener;
    ActivityRealTimeDataBaseHomeBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRealTimeDataBaseHomeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        setUpActionBar();

        binding.navView.setNavigationItemSelectedListener(this);

        // this line updates(gets) the navigation details while the user has signedIn or updates user details
        new RealTimeDataBaseClass().signInUserUpdateNavigationDetails(RealTimeDataBaseHomeActivity.this);
        //  new RealTimeDataBaseClass().getPostList(RealTimeDataBaseHomeActivity.this);

        findViewById(R.id.fab_create_board).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                Intent intent = new Intent(RealTimeDataBaseHomeActivity.this, CreateBoardActivity.class);

                intent.putExtra(Constants.NAME, mUserName);  // we are prepared for the name of user to pass it on CreateBoard

                activityHomeResultBoardLauncher.launch(intent);

            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        new RealTimeDataBaseClass().getPostList(RealTimeDataBaseHomeActivity.this);
    }

    public void updateNavigationUserDetails(User user) {
        // here we just passing the fullName of logged in user from the model class to mUserName
        mUserName = user.getFullName();

        Glide.with(this).load(user.getProfilePicture()).centerCrop().placeholder(R.drawable.ic_user_place_holder).into((ImageView) findViewById(R.id.nav_user_image));

        TextView tvUserName = findViewById(R.id.tv_username);
        tvUserName.setText(user.getFullName());

        showProgressDialog(getResources().getString(R.string.please_wait));
        new RealTimeDataBaseClass().getPostList(this);

    }

    public void populateBoardListToUI(ArrayList<Postboard> boardsLists) {
        boardsList.clear();
        boardsList.addAll(boardsLists);
        hideProgressDialog();

        if (!boardsList.isEmpty()) {

            RecyclerView recyclerViewBoardList;
            recyclerViewBoardList = findViewById(R.id.rv_boards_list_rv);
            recyclerViewBoardList.setVisibility(View.VISIBLE);

            findViewById(R.id.tv_no_boards_available).setVisibility(View.GONE); // invisible provides space in xml Gone totally hides the view

            // To display the Recycler view linearly
            recyclerViewBoardList.setLayoutManager(new LinearLayoutManager(this));
            recyclerViewBoardList.setHasFixedSize(true);

            // Connecting object of required Adapter class to
            // the Adapter class itself
            adapter = new BoardsItemAdapter(this, boardsList);

            // Connecting Adapter class with the Recycler view*/
            recyclerViewBoardList.setAdapter(adapter);

        } else {
            findViewById(R.id.rv_boards_list_rv).setVisibility(View.GONE);

            findViewById(R.id.tv_no_boards_available).setVisibility(View.VISIBLE);
        }

    }


    private void toggleDrawer() {
        if (binding.drawerLayout.isDrawerOpen(GravityCompat.START)) {
            binding.drawerLayout.closeDrawer(GravityCompat.START);
        } else {
            binding.drawerLayout.openDrawer(GravityCompat.START);
        }
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        if (binding.drawerLayout.isDrawerOpen(GravityCompat.START)) {
            binding.drawerLayout.closeDrawer(GravityCompat.START);
        } else {
            doubleBackToExit();
        }
    }


// Function to tell the app to start getting
// data from database on starting of the activity


// Function to tell the app to stop getting
// data from database on stopping of the activity


    private void setUpActionBar() {

        /* we can use viewBinding only to a single corresponding xml
          of an activity so we have to declare and initialize id if the source is on other activities */

        Toolbar toolbar = findViewById(R.id.toolbar_home_activity);
        setSupportActionBar(toolbar);

        toolbar.setNavigationIcon(R.drawable.ic_action_navigation_menu);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                toggleDrawer();
            }
        });
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {

        if (item.getItemId() == R.id.nav_my_profile) {

            /*  startActivity(new Intent(this,
                    RealTimeDataBaseMyProfileActivity.class));*/

            // we are loading the data from the updated profile activity to this home activity using launcher(register for activity result)

            activityProfileDetailsResultLauncher.launch(new Intent(this, RealTimeDataBaseMyProfileActivity.class));


        } else if (item.getItemId() == R.id.nav_sign_out) {

            showToast(this, "Signed Out");
            FirebaseAuth.getInstance().signOut();
            Intent intent = new Intent(this, RealTimeDataBaseGetStartedActivity.class);

            /* In this below line we are setting flags to clear all the other activities in stack or if this
 activity is previously running in the stack means it will not create another instance instead it will be moved to top in history*/

            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();

        } else if (item.getItemId() == R.id.nav_my_ads) {
            Intent intent = new Intent(this, AdsActivity.class);
            startActivity(intent);
            //finish();
        }

    // We the user clicks any Navigation options means we have to finally close the navigationDrawer anyway
        binding.drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }


    ActivityResultLauncher<Intent> activityProfileDetailsResultLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() {
        @Override

        // this ActivityResult contains parcelable so it store and returns every values in a single object

        public void onActivityResult(ActivityResult result) {
            if (result != null) {

                // if the result is not null
                // There are no request codes in this new method

                new RealTimeDataBaseClass().signInUserUpdateNavigationDetails(RealTimeDataBaseHomeActivity.this);

            } else {
                Log.e("HomeActivity:Cancelled", "Profile update: Cancelled ");
            }
        }
    });
    ActivityResultLauncher<Intent> activityHomeResultBoardLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() {
        @Override
        // this ActivityResult contains parcelable so it store and returns every values in a single object
        public void onActivityResult(ActivityResult result) {
            if (result != null) { // if the result is not null
                // There are no request codes in this new method

                //  new RealTimeDataBaseClass().getBoardList(RealTimeDataBaseHomeActivity.this);
                new RealTimeDataBaseClass().getPostList(RealTimeDataBaseHomeActivity.this);

            } else {
                Log.e("Board:Cancelled", "Board update: Cancelled ");
            }
        }
    });


}