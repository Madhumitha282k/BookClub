package com.example.bookclub.models;

import android.os.Parcel;
import android.os.Parcelable;

public class User implements Parcelable {

    private String fullName = "";
    private String userName = "";
    private String email = "";
    private String mobileNumber = "";
    private String profilePicture = "";
    private String fcm = "";

    public User(){
    } // No - arguments constructor
    // Default constructor or empty constructor required for calls to DataSnapshot.getValue(User.class)


    public User(String fullName, String userName, String email, String mobileNumber) {

        this.fullName = fullName;
        this.userName = userName;
        this.email = email;
        this.mobileNumber = mobileNumber;
    }

    public User(String fullName, String userName, String email, String mobileNumber, String profilePicture, String fcm) {
        this.fullName = fullName;
        this.userName = userName;
        this.email = email;
        this.mobileNumber = mobileNumber;
        this.profilePicture = profilePicture;
        this.fcm = fcm;
    }  // and we have to implement getters and setters to register(get and set) the users in realTimeDataBase



    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getProfilePicture() {
        return profilePicture;
    }

    public void setProfilePicture(String profilePicture) {
        this.profilePicture = profilePicture;
    }

    public String getFcm() {
        return fcm;
    }

    public void setFcm(String fcm) {
        this.fcm = fcm;
    }
    public static Creator<User> getCREATOR() {
        return CREATOR;
    }


    public User(Parcel in) {
        fullName = in.readString();
        userName = in.readString();
        email = in.readString();
        mobileNumber = in.readString();
        profilePicture = in.readString();
        fcm = in.readString();
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(fullName);
        dest.writeString(userName);
        dest.writeString(email);
        dest.writeString(mobileNumber);
        dest.writeString(profilePicture);
        dest.writeString(fcm);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<User> CREATOR = new Creator<User>() {
        @Override
        public User createFromParcel(Parcel in) {
            return new User(in);
        }

        @Override
        public User[] newArray(int size) {
            return new User[size];
        }
    };
}

