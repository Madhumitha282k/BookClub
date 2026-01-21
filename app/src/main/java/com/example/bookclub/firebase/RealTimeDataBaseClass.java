package com.example.bookclub.firebase;

import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;

import com.example.bookclub.activity.AdsActivity;
import com.example.bookclub.activity.CreateBoardActivity;
import com.example.bookclub.activity.RealTimeDataBaseHomeActivity;
import com.example.bookclub.activity.RealTimeDataBaseMyProfileActivity;
import com.example.bookclub.activity.RealTimeDataBaseSignUpActivity;
import com.example.bookclub.activity.RealTimeDatabaseSignInActivity;
import com.example.bookclub.models.Board;
import com.example.bookclub.models.Postboard;
import com.example.bookclub.models.User;
import com.example.bookclub.utils.Constants;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.FirebaseDatabase;



import java.util.ArrayList;
import java.util.Map;

public class RealTimeDataBaseClass {

    private final FirebaseDatabase mRealTimeDataBase = FirebaseDatabase.getInstance();

    public void registerUser(RealTimeDataBaseSignUpActivity activity, User userInfo) {



/*
 Creating a reference node(or child) as Users in realTimeDatabase and
 by referring that Users node we are creating a child node to each and every registered user by it's Uid.
*/
        mRealTimeDataBase.getReference(Constants.USERS).child(getCurrentUserId()).setValue(userInfo).addOnSuccessListener(new OnSuccessListener<Void>() {
            @Override
            public void onSuccess(Void aVoid) {

                activity.userSignUpSuccess();
            }
        }).addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {

                activity.hideProgressDialog();

                Log.e(activity.getClass().getSimpleName(), "onFailure: " + e);

            }
        });
    }


    public void createBoard(CreateBoardActivity activity, Board board) {

        mRealTimeDataBase.getReference(Constants.BOARDS).child(getCurrentUserId()).push()  // push generates a random id everyTime in dataBase when we create a board(if we don't use push means it override the board by default)
                .setValue(board).addOnSuccessListener(new OnSuccessListener<Void>() {
                    @Override
                    public void onSuccess(Void aVoid) {
                        Log.i(activity.getClass().getSimpleName(), "onSuccess: Board created successfully");

                        Toast.makeText(activity, "Board Created Successfully", Toast.LENGTH_SHORT).show();

                        activity.boardCreatedSuccessfully();
                    }
                }).addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        e.printStackTrace();
                        activity.hideProgressDialog();
                        Log.e(activity.getClass().getSimpleName(), "onFailure: Error While Creating a board.", e);

                    }
                });
    }

    public void postBoard(CreateBoardActivity activity, Postboard post) {
        mRealTimeDataBase.getReference(Constants.POSTBOARDS).push().setValue(post).addOnSuccessListener(new OnSuccessListener<Void>() {
            @Override
            public void onSuccess(Void unused) {
                Log.i(activity.getClass().getSimpleName(), "onSuccess: Post created successfully ");

                Toast.makeText(activity, "Post created successfully", Toast.LENGTH_SHORT).show();

                activity.boardCreatedSuccessfully();

            }
        }).addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {
                e.printStackTrace();
                activity.hideProgressDialog();
                Log.e(activity.getClass().getSimpleName(), "onFailure: Error While Creating a post.", e);
            }
        });
    }


    public void loadSignedUpUserData(RealTimeDatabaseSignInActivity activity) {

        mRealTimeDataBase.getReference(Constants.USERS).child(getCurrentUserId()).get().addOnSuccessListener(new OnSuccessListener<DataSnapshot>() {
            @Override
            public void onSuccess(DataSnapshot dataSnapshot) {

                User loggedInUser = dataSnapshot.getValue(User.class);


                if (loggedInUser != null) {
                    activity.signInSuccess(loggedInUser);


                }

            }

                        /*  if (activity!=null){
                           new RealTimeDatabaseSignInActivity().signInSuccess(loggedInUser);{
                              //  activity.signInSuccess(loggedInUser);


                        if (loggedInUser != null){
                            activity.signInSuccess(loggedInUser);
                        */

                         /* RealTimeDatabaseSignInActivity realTimeDatabaseSignInActivity = new RealTimeDatabaseSignInActivity();
                        RealTimeDataBaseHomeActivity realTimeDataBaseHomeActivity = new RealTimeDataBaseHomeActivity();
                        */


            //  RealTimeDatabaseSignInActivity realTimeDatabaseSignInActivity = new RealTimeDatabaseSignInActivity();
            //RealTimeDataBaseHomeActivity realTimeDataBaseHomeActivity = new RealTimeDataBaseHomeActivity();

                        /*if (activity.equals(realTimeDatabaseSignInActivity)) {
                           // if (loggedInUser!=null)
                              realTimeDatabaseSignInActivity.signInSuccess(loggedInUser);


                        } else if (realTimeDataBaseHomeActivity.equals(activity)) {
                           //assert loggedInUser != null;
                            if (loggedInUser!=null){
                                realTimeDataBaseHomeActivity.updateNavigationUserDetails(loggedInUser);
                            }

                        }*/


        }).addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {

                activity.hideProgressDialog();
                /*if (new RealTimeDatabaseSignInActivity().equals(activity)) {
                    new RealTimeDatabaseSignInActivity().hideProgressDialog();

                } else if (new RealTimeDataBaseHomeActivity().equals(activity)) {

                    new RealTimeDataBaseHomeActivity().hideProgressDialog();
                }*/


                Log.e(/*activity.getLocalClassName()*/"signInError", "onFailure: " + e);

            }
        });

    }


    public void signInUserUpdateNavigationDetails(RealTimeDataBaseHomeActivity activity) {

        mRealTimeDataBase.getReference(Constants.USERS).child(getCurrentUserId()).get().addOnSuccessListener(new OnSuccessListener<DataSnapshot>() {
            @Override
            public void onSuccess(DataSnapshot dataSnapshot) {

                User loggedInUser = dataSnapshot.getValue(User.class);
                if (loggedInUser != null) activity.updateNavigationUserDetails(loggedInUser);
            }


        }).addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {
                activity.hideProgressDialog();

                Log.e(activity.getLocalClassName(), "onFailure: " + e);

            }
        });

    }

    public void getBoardList(AdsActivity activity) {

        mRealTimeDataBase.getReference().child(Constants.BOARDS).child(getCurrentUserId()).getRef()  // we are querying to only show what boards we created using our userID
                .get().addOnSuccessListener(new OnSuccessListener<DataSnapshot>() {
                    @Override
                    public void onSuccess(DataSnapshot dataSnapshot) {
                        Log.i(activity.getClass().getSimpleName(), dataSnapshot.getRef().toString());

                        ArrayList<Board> boardsList = new ArrayList<>();

                        for (DataSnapshot messageSnapshot : dataSnapshot.getChildren()) {

                            Board postboard = messageSnapshot.getValue(Board.class);
                            if (postboard != null) {
                                boardsList.add(postboard);
                            }
                        }
                        activity.populateBoardListToUI(boardsList); // passing the whole boardsList to UI
                    }
                }).addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        e.printStackTrace();
                        activity.hideProgressDialog();
                        Log.e(activity.getClass().getSimpleName(), "onFailure:Error while Creating board list", e);

                    }
                });

    }

    public void deleteBoardList(AdsActivity activity, String name,int pos) {

        mRealTimeDataBase.getReference().child(Constants.BOARDS).child(getCurrentUserId()).getRef()  // we are querying to only show what boards we created using our userID
                .get().addOnSuccessListener(new OnSuccessListener<DataSnapshot>() {
                    @Override
                    public void onSuccess(DataSnapshot dataSnapshot) {
                        for (DataSnapshot messageSnapshot : dataSnapshot.getChildren()) {
                            Board postboard = messageSnapshot.getValue(Board.class);
                            if (postboard.getName().equals(name)) {
                                messageSnapshot.getRef().removeValue();
                            }
                            deletePostList(name);
                            Toast.makeText(activity, "Deleted", Toast.LENGTH_SHORT).show();
                        }
                    }
                }).addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        e.printStackTrace();
                        Toast.makeText(activity, "Failed", Toast.LENGTH_SHORT).show();
                        Log.e(activity.getClass().getSimpleName(), "onFailure:Error while Creating board list", e);

                    }
                });

    }


    public void deletePostList(String name) {


        mRealTimeDataBase.getReference().child(Constants.POSTBOARDS)
                // .child(getCurrentUserId())
                .getRef()  // we are querying to only show what boards we created using our userID
                .get().addOnSuccessListener(new OnSuccessListener<DataSnapshot>() {
                    @Override
                    public void onSuccess(DataSnapshot dataSnapshot) {
                        for (DataSnapshot messageSnapshot : dataSnapshot.getChildren()) {
                            Board postboard = messageSnapshot.getValue(Board.class);
                            if (postboard.getName().equals(name)) {
                                messageSnapshot.getRef().removeValue();
                            }
                        }
                    }
                }).addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        e.printStackTrace();


                    }
                });

    }
    public void getPostList(RealTimeDataBaseHomeActivity activity) {

        mRealTimeDataBase.getReference().child(Constants.POSTBOARDS)
                // .child(getCurrentUserId())
                .getRef()  // we are querying to only show what boards we created without using our userID
                .get().addOnSuccessListener(new OnSuccessListener<DataSnapshot>() {
                    @Override
                    public void onSuccess(DataSnapshot dataSnapshot) {
                        Log.i(activity.getClass().getSimpleName(), dataSnapshot.getRef().toString());

                        ArrayList<Postboard> boardsList = new ArrayList<>();

                        for (DataSnapshot messageSnapshot : dataSnapshot.getChildren()) {

                            Postboard board = messageSnapshot.getValue(Postboard.class);
                            if (board != null) {
                                boardsList.add(board);
                            }
                        }
                        activity.populateBoardListToUI(boardsList); // passing the whole boardsList to UI
                    }
                }).addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        e.printStackTrace();
                        activity.hideProgressDialog();
                        Log.e(activity.getClass().getSimpleName(), "onFailure:Error while Creating board list", e);

                    }
                });

    }


    public void loadMyProfileUserData(RealTimeDataBaseMyProfileActivity activity) {

        mRealTimeDataBase.getReference(Constants.USERS).child(getCurrentUserId()).get().addOnSuccessListener(new OnSuccessListener<DataSnapshot>() {
            @Override
            public void onSuccess(DataSnapshot dataSnapshot) {

                User loggedInUser = dataSnapshot.getValue(User.class);
                if (loggedInUser != null) activity.setUserDataInUI(loggedInUser);
            }


        }).addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {
                activity.hideProgressDialog();

                Log.e(activity.getLocalClassName(), "onFailure: " + e);

            }
        });

    }

    public void updateUserProfileData(RealTimeDataBaseMyProfileActivity activity, Map<String, Object> userHashMap) {

        mRealTimeDataBase.getReference(Constants.USERS).child(getCurrentUserId()).updateChildren(userHashMap)  // updatingProfileData
                .addOnSuccessListener(new OnSuccessListener<Void>() {
                    @Override
                    public void onSuccess(Void aVoid) {
                        Log.i(activity.getClass().getSimpleName(), "onSuccess:Profile Data Updated");
                        Toast.makeText(activity, "Profile Updated Successfully!", Toast.LENGTH_LONG).show();
                        activity.profileUpdateSuccess();
                    }
                }).addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        e.printStackTrace();
                        Log.e(activity.getClass().getSimpleName(), "onFailure: Error while creating.", e);

                        Toast.makeText(activity, "Error updating the profile", Toast.LENGTH_SHORT).show();

                    }
                });
    }


    public String getCurrentUserId() {  // This is User Uid in Firebase(It generates a unique id for each user)

        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
        String currentUserId = "";

        if (currentUser != null) {
            currentUserId = currentUser.getUid();
        }
        return currentUserId;

        //   return FirebaseAuth.getInstance().getCurrentUser().getUid();
    }
}
