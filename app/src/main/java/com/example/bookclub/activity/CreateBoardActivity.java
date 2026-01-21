package com.example.bookclub.activity;

import static androidx.constraintlayout.helper.widget.MotionEffect.TAG;

import android.content.ContentResolver;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;

import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.webkit.MimeTypeMap;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.bumptech.glide.Glide;
import com.example.bookclub.R;

import com.example.bookclub.databinding.ActivityCreateBoardBinding;
import com.example.bookclub.firebase.RealTimeDataBaseClass;
import com.example.bookclub.models.Board;
import com.example.bookclub.models.Postboard;
import com.example.bookclub.utils.Constants;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;


import java.util.Objects;

public class CreateBoardActivity extends BaseActivity {

    private Uri mSelectedImageFileUri;

    private final int READ_STORAGE_PERMISSION_CODE = 1;

    private String mUserName;

    private String mBoardImageURL = "";

   // int postId;
   //int  boardId = 1;
   int postId = 0;
   int boardId = 0;

    ActivityCreateBoardBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCreateBoardBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setUpActionBar();

        binding.btnCreate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
            }
   });

        // this below type code make sure of database calling less number of times

        if (getIntent().getExtras().containsKey((Constants.NAME))){
            mUserName = getIntent().getStringExtra(Constants.NAME);

        }

        binding.ivBoardImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    showImageChooser();

                } else {

                    String storagePermission = android.Manifest.permission.WRITE_EXTERNAL_STORAGE;
                    requestStoragePermission.launch(storagePermission);
                } /*else {
                    ActivityCompat.requestPermissions(
                            CreateBoardActivity.this,
                            new String[]{ android.Manifest.permission.WRITE_EXTERNAL_STORAGE},
                            READ_STORAGE_PERMISSION_CODE
                    );



           } */




           /*     if (
                        Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                                (
                                        ContextCompat.checkSelfPermission(CreateBoardActivity.this, READ_MEDIA_IMAGES) == PERMISSION_GRANTED ||
                                                ContextCompat.checkSelfPermission(CreateBoardActivity.this, READ_MEDIA_VIDEO) == PackageManager.PERMISSION_GRANTED


                                )
                ) {
                    // Full access on Android 13 (API level 33) or higher
                    showImageChooser();
                } else if (
                        Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE &&
                                ContextCompat.checkSelfPermission(CreateBoardActivity.this, READ_MEDIA_VISUAL_USER_SELECTED) == PERMISSION_GRANTED
                ) {
                    // Partial access on Android 14 (API level 34) or higher
                     showImageChooser();

                }  else if (ContextCompat.checkSelfPermission(CreateBoardActivity.this, READ_EXTERNAL_STORAGE) == PERMISSION_GRANTED) {
                    // Full access up to Android 12 (API level 32)
                     showImageChooser();

                } else {
                    // Access denied

                    ContextCompat.checkSelfPermission(CreateBoardActivity.this,
                 android.Manifest.permission.WRITE_EXTERNAL_STORAGE)
                        == PackageManager.PERMISSION_GRANTED

                    ActivityCompat.requestPermissions(
                            CreateBoardActivity.this,
                            new String[]{ android.Manifest.permission.WRITE_EXTERNAL_STORAGE},
                            READ_STORAGE_PERMISSION_CODE

                    );
                } */

            }
        });

        binding.btnCreate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                postAdUser();

            }
        });
    }

    private ActivityResultLauncher<String> requestStoragePermission = registerForActivityResult(
            new ActivityResultContracts.RequestPermission(),
            new ActivityResultCallback<Boolean>() {
                @Override
                public void onActivityResult(Boolean isGranted) {
                    Log.d(TAG, "onActivityResult: isGranted: " +isGranted);

                    if(isGranted) {
                        showImageChooser();

                    } else {
                        Constants.toast(CreateBoardActivity.this,"Storage Permission denied...");
                    }
                }
            }
    );


    public void boardCreatedSuccessfully(){
        hideProgressDialog();
        finish();
    }

    private boolean validatePostAd(String strTitle, String strPrice, String strYourName, String strClsAndDept, String strPhNo){

        //Long longValue = null;

        if (TextUtils.isEmpty(strTitle) && TextUtils.isEmpty(strPrice)
                && TextUtils.isEmpty(strYourName) && TextUtils.isEmpty(strClsAndDept)
                && TextUtils.isEmpty(strPhNo)) {
            binding.etBoardName.setError("Please Enter Book Title and Author name");
            binding.etPrice.setError("Please Enter the Price ");
            binding.etUName.setError("Please Enter your Name");
            binding.etClsDept.setError("Please Enter your Class and Department");
            binding.etPhnNo.setError("Please Enter Mobile Number");

        }else if (TextUtils.isEmpty(strTitle)){
            binding.etBoardName.setError("Please Enter Book Title and Author name");

        }else if (TextUtils.isEmpty(strPrice)){
            binding.etPrice.setError("Please Enter the price");

        }else if (TextUtils.isEmpty(strYourName)){
            binding.etUName.setError("Please Enter your Name");

        }else if (TextUtils.isEmpty(strClsAndDept)){
            binding.etClsDept.setError("Enter your Class and Department");

        }else if (TextUtils.isEmpty(strPhNo)) {
            binding.etPhnNo.setError("Please Enter your Mobile Number");
        }else {
            return true;
        }
        return false;
    }
    public void postAdUser(){

        String strTitle = Objects.requireNonNull(binding.etBoardName.getText()).toString();
        String strPrice = Objects.requireNonNull(binding.etPrice.getText()).toString().trim();
        String strYourName    = Objects.requireNonNull(binding.etUName.getText()).toString().trim();
        String strClsAndDept = Objects.requireNonNull(binding.etClsDept.getText()).toString().trim();
        String strPhNo   = Objects.requireNonNull(binding.etPhnNo.getText()).toString().trim();

        if(validatePostAd(strTitle,strPrice,strYourName,strClsAndDept,strPhNo)){

            //  showProgressBar();
            if (mSelectedImageFileUri != null){
                uploadBoardImage();
            }else {
                showProgressDialog(getResources().getString(R.string.please_wait));
                createBoard();  // creates board even if we don't upload the board image
                postBoard();
            }

            /*   we are directly getting the instance and creatingUserWithEmail*/

        } else {
            // If sign up   fails, display a message to the user.
            Toast.makeText(this,"Please fill all the Details",Toast.LENGTH_SHORT);


        }
    }


    public void showImageChooser(){
        // select an image from the storage
        Intent galleryIntent = new Intent(Intent.ACTION_PICK,
                MediaStore.Images.Media.EXTERNAL_CONTENT_URI);

        //activity.startActivityForResult(galleryIntent,PICK_IMAGE_REQUEST_CODE);
        activityProfileResultLauncher.launch(galleryIntent);
    }

    ActivityResultLauncher<Intent> activityProfileResultLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult result) {
                    if (result != null) { // if the result is not null
                        // There are no request codes

                        Intent data = result.getData(); //  result's getData returns intent
                        assert data != null;
                        mSelectedImageFileUri = data.getData(); // data's getData returns an Uri

                        // setting the image in imageView using glide library

                        // using try and catch (Exception handling) if something goes wrong while loading something
                        try {

                            Glide
                                    .with(CreateBoardActivity.this)
                                    .load(mSelectedImageFileUri)
                                    .centerCrop()
                                    .placeholder(R.drawable.ic_gallery)
                                    .into((ImageView) findViewById(R.id.iv_board_image));
                        }catch (Exception e){
                            e.printStackTrace();
                        }

                    }
                }
            });








    private void setUpActionBar() {

        setSupportActionBar(binding.toolbarCreateBoardActivity);

        // Get a support ActionBar corresponding to this toolbar
        ActionBar actionBar = getSupportActionBar();


        if (actionBar!=null){

            // Enable the Up button
            actionBar.setDisplayHomeAsUpEnabled(true);
            actionBar.setHomeAsUpIndicator(R.drawable.ic_arrow_back_24);
            actionBar.setTitle(getResources().getString(R.string.create_board_title));
        }
        binding.toolbarCreateBoardActivity.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

    }


    private void createBoard(){


        Board board = new Board(
                boardId,
                Objects.requireNonNull(binding.etBoardName.getText()).toString(),
                mBoardImageURL,
                mUserName,
                Objects.requireNonNull(binding.etPhnNo.getText()).toString(),
                Objects.requireNonNull(binding.etClsDept.getText()).toString(),
                Objects.requireNonNull(binding.etPrice.getText()).toString());
        // passing the values from constructor and using it in realTimeDataBaseClass() method to create board details

        new RealTimeDataBaseClass().createBoard(CreateBoardActivity.this,board);


    }

    private void postBoard(){
         //  int postId;
        Postboard post = new Postboard(
                postId,
                Objects.requireNonNull(binding.etBoardName.getText()).toString(),
                mBoardImageURL,
                mUserName,
                Objects.requireNonNull(binding.etPhnNo.getText()).toString(),
                Objects.requireNonNull(binding.etClsDept.getText()).toString(),
                Objects.requireNonNull(binding.etPrice.getText()).toString());
        // passing the values from constructor and using it in realTimeDataBaseClass() method to create board details

        new RealTimeDataBaseClass().postBoard(CreateBoardActivity.this,post);


    }

    private void uploadBoardImage(){
        showProgressDialog(getResources().getString(R.string.please_wait));


        StorageReference storageReference =
                FirebaseStorage.getInstance().getReference().child(
                        "BOARD_IMAGE" + System.currentTimeMillis()
                                + "." + getFileExtension(mSelectedImageFileUri));
        //UserSelectedImage
        storageReference.putFile(mSelectedImageFileUri).addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>() {
            @Override
            public void onSuccess(UploadTask.TaskSnapshot taskSnapshot) {

                if (taskSnapshot != null){
                    Log.i(
                            "Board Image URL",   // this will download the url of the image uploaded in the cloud storage
                            taskSnapshot.getMetadata().getReference().getDownloadUrl().toString());

                    taskSnapshot.getMetadata().getReference().getDownloadUrl().addOnSuccessListener(new OnSuccessListener<Uri>() {
                        @Override
                        public void onSuccess(Uri uri) {
                            if (uri != null){         // This will download the image URL(uri) and store into String
                                Log.i("Downloadable Image URL", uri.toString());

                                mBoardImageURL = uri.toString();

                                hideProgressDialog();

                                createBoard();
                            //  boardId = boardId+1;
                                postBoard();
                          //   postId = postId+1;

                            }

                        }
                    });
                }



            }
        }).addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {

                e.printStackTrace();
                showToast(
                        CreateBoardActivity.this,
                        e.getMessage());

                hideProgressDialog();

            }
        });

    }


    public String getFileExtension(Uri uri){

        ContentResolver contentResolver = getContentResolver();
        MimeTypeMap mimeTypeMap = MimeTypeMap.getSingleton();
        return mimeTypeMap.getExtensionFromMimeType(contentResolver.getType(uri));
    }
/*    mimeTypeMap is used to find out the type of the uri(format of data using link (address)
 and we are returning the extension in string (for example png,jpg etc))   */




    /* @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == Activity.RESULT_OK
                && requestCode == Constants.PICK_IMAGE_REQUEST_CODE
                && data != null){

            mSelectedImageFileUri = data.getData();

            try {

                    Glide
                        .with(CreateBoardActivity.this)
                        .load(mSelectedImageFileUri)
                        .centerCrop()
                        .placeholder(R.drawable.background_image)
                        .into((ImageView) findViewById(R.id.iv_board_image));

            }catch (Exception e){
                e.printStackTrace();
            }


        }


    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == Constants.READ_STORAGE_PERMISSION_CODE){
            if (grantResults[0] == PackageManager.PERMISSION_GRANTED){

                Constants.showImageChooser(CreateBoardActivity.this);
            }
        }else {
            showToast(this,"You just denied the storage permission , you can allow it on settings");

        }
    }
*/
}