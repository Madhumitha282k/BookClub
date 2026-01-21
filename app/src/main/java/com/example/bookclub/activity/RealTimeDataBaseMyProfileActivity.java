package com.example.bookclub.activity;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.content.ContentResolver;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.webkit.MimeTypeMap;
import android.widget.ImageView;

import com.bumptech.glide.Glide;
import com.example.bookclub.R;
import com.example.bookclub.databinding.ActivityRealTimeDataBaseMyProfileBinding;
import com.example.bookclub.firebase.RealTimeDataBaseClass;
import com.example.bookclub.models.User;
import com.example.bookclub.utils.Constants;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;

import java.util.HashMap;
import java.util.Map;

public class RealTimeDataBaseMyProfileActivity extends BaseActivity {

    private static final String TAG = "RealTimeDBMyProfile";

    private final int READ_STORAGE_PERMISSION_CODE = 1;

    // public static final int PICK_IMAGE_REQUEST_CODE = 44;


    // Uri is just a type of address(reference) for an image in this case, similar to Url(link)
    private Uri mSelectedImageFileUri;
    private User mUserDetails;
    private String mProfileImageURL = "";

    ActivityRealTimeDataBaseMyProfileBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRealTimeDataBaseMyProfileBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setUpActionBar();

        new RealTimeDataBaseClass().loadMyProfileUserData(this);

        binding.ivProfileUserImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (ContextCompat.checkSelfPermission(RealTimeDataBaseMyProfileActivity.this,
                        Manifest.permission.READ_EXTERNAL_STORAGE)
                        == PackageManager.PERMISSION_GRANTED){

                        showImageChooser();

                } else {
                    ActivityCompat.requestPermissions(
                            RealTimeDataBaseMyProfileActivity.this,
                            new String[]{Manifest.permission.READ_EXTERNAL_STORAGE},
                            READ_STORAGE_PERMISSION_CODE
                    );
                }

            }
        });


        binding.btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mSelectedImageFileUri != null){

                    uploadUserImage();
                }else {
                    showProgressDialog(getResources().getString(R.string.please_wait));

                    updateUserProfileData();
                }
            }
        });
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
                                    .with(RealTimeDataBaseMyProfileActivity.this)
                                    .load(mSelectedImageFileUri)
                                    .centerCrop()
                                    .placeholder(R.drawable.ic_user_place_holder)
                                    .into((ImageView) findViewById(R.id.iv_profile_user_image));
                        }catch (Exception e){
                            e.printStackTrace();
                        }

                    }
                }
            });
    /*            // using old method to reuse code
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == Activity.RESULT_OK
            && requestCode == Constants.PICK_IMAGE_REQUEST_CODE
            && data != null){

            mSelectedImageFileUri = data.getData();

            try {

                Glide
                        .with(RealTimeDataBaseMyProfileActivity.this)
                        .load(mSelectedImageFileUri)
                        .centerCrop()
                        .placeholder(R.drawable.ic_user_place_holder)
                        .into((ImageView) findViewById(R.id.iv_profile_user_image));
            }catch (Exception e){
                e.printStackTrace();
            }


        }

    }*/

   /* @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == Constants.READ_STORAGE_PERMISSION_CODE){
            if (grantResults[0] == PackageManager.PERMISSION_GRANTED){

                Constants.showImageChooser(RealTimeDataBaseMyProfileActivity.this);
            }
        }else {
            showToast(this,"You just denied the storage permission , you can allow it on settings");

        }
    }*/
// showImageChooser

    public void showImageChooser(){
        // select an image from the storage
        Intent galleryIntent = new Intent(Intent.ACTION_PICK,
                MediaStore.Images.Media.EXTERNAL_CONTENT_URI);

        //activity.startActivityForResult(galleryIntent,PICK_IMAGE_REQUEST_CODE);
        activityProfileResultLauncher.launch(galleryIntent);
    }



    public void setUserDataInUI(User user){

        mUserDetails = user;

        Glide
                .with(this)
                .load(user.getProfilePicture())
                .centerCrop()
                .placeholder(R.drawable.ic_user_place_holder)
                .into((ImageView) findViewById(R.id.iv_profile_user_image));

        binding.etName.setText(user.getFullName());
        binding.etEmail.setText(user.getEmail());
        if (user.getMobileNumber() != null){  //0L - long

            binding.etMobile.setText(user.getMobileNumber());
        }

    }

    private void updateUserProfileData(){

        Map<String,Object> userHashMap = new HashMap<>();
        // HashMap<String,Object> userHashMap = new HashMap<>();
        // userHashMap = new HashMap<String,Object>();

        boolean anyChangesMade = false;


        if (!mProfileImageURL.isEmpty() && !mProfileImageURL.equals(mUserDetails.getProfilePicture())){


            userHashMap.put(Constants.IMAGE,mProfileImageURL);
            //         anyChangesMade = true;
            //userHashMap[Constants.IMAGE] = mProfileImageURL;
            //userHashMap = mProfileImageURL;
        }

        if (!binding.etName.toString().equals(mUserDetails.getFullName())){

            userHashMap.put(Constants.NAME,binding.etName.getText().toString());
            //         anyChangesMade = true;
        }

        if (!binding.etMobile.toString().equals(mUserDetails.getMobileNumber())){

            userHashMap.put(Constants.MOBILE,binding.etMobile.getText().toString());
            //         anyChangesMade = true;
        }

        //    if (anyChangesMade){  // if it's true then update data

        new RealTimeDataBaseClass().updateUserProfileData(this,userHashMap);
        //  }



    }

    private void uploadUserImage(){
        showProgressDialog(getResources().getString(R.string.please_wait));

        if (mSelectedImageFileUri !=null){
          /*  // Create an FirebaseStorage instance to access storage it(create,delete etc)
            FirebaseStorage storage = FirebaseStorage.getInstance();
            // Create a storage reference from our app
            StorageReference storageRef = storage.getReference(); */

          /*   we can also do these code in a single line and
            These below lines will make sure to generate an unique name for an image.*/
            StorageReference storageReference =
                    FirebaseStorage.getInstance().getReference().child(
                            "USER_IMAGE" + System.currentTimeMillis()
                                    + "." + getFileExtension(mSelectedImageFileUri));

            storageReference.putFile(mSelectedImageFileUri).addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>() {
                @Override
                public void onSuccess(UploadTask.TaskSnapshot taskSnapshot) {

                    if (taskSnapshot != null){
                        Log.i("FireBase Image URL",   // this will download the url of the image uploaded in the cloud storage
                                taskSnapshot.getMetadata().getReference().getDownloadUrl().toString());

                        taskSnapshot.getMetadata().getReference().getDownloadUrl().addOnSuccessListener(new OnSuccessListener<Uri>() {
                            @Override
                            public void onSuccess(Uri uri) {
                                if (uri != null){         // This will download the image URL(uri) and store into String
                                    Log.i("Downloadable Image URL", uri.toString());

                                    mProfileImageURL = uri.toString();

                                    hideProgressDialog();
                                    // TODO Update UserProfileData
                                    updateUserProfileData();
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
                            RealTimeDataBaseMyProfileActivity.this,
                            e.getMessage());

                    hideProgressDialog();

                }
            });





        }
    }
// getFileExtension


    public String getFileExtension(Uri uri){

        ContentResolver contentResolver = getContentResolver();
        MimeTypeMap mimeTypeMap = MimeTypeMap.getSingleton();
        return mimeTypeMap.getExtensionFromMimeType(contentResolver.getType(uri));
    }
/*    mimeTypeMap is used to find out the type of the uri(format of data using link (address)
 and we are returning the extension in string (for example png,jpg etc))   */



    public void profileUpdateSuccess(){
        hideProgressDialog();
        //   setResult(Activity.RESULT_OK);
        finish();
    }



    private void setUpActionBar() {

        setSupportActionBar(binding.toolbarProfileActivity);

        // Get a support ActionBar corresponding to this toolbar
        ActionBar actionBar = getSupportActionBar();


        if (actionBar!=null){

            // Enable the Up button
            actionBar.setDisplayHomeAsUpEnabled(true);
            actionBar.setHomeAsUpIndicator(R.drawable.ic_arrow_back_24);
            actionBar.setTitle(getResources().getString(R.string.my_profile_title));
        }
        binding.toolbarProfileActivity.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

    }
}