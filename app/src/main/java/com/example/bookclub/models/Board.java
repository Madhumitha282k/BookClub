package com.example.bookclub.models;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;

public class Board implements Parcelable {
    private int boardId;
    private String name = "";
    private String image = "";
    private String createdBy = "";
    private String phoneNum = "";
    private String clsAndDept = "";
    private String price = "";

    public Board() {
    }

    public Board(int postId, String name, String image, String createdBy, String phoneNum, String clsAndDept, String price) {
        this.boardId = postId;
        this.name = name;
        this.image = image;
        this.createdBy = createdBy;
        this.phoneNum = phoneNum;
        this.clsAndDept = clsAndDept;
        this.price = price;
    }

    protected Board(Parcel in) {
        boardId = in.readInt();
        name = in.readString();
        image = in.readString();
        createdBy = in.readString();
        phoneNum = in.readString();
        clsAndDept = in.readString();
        price = in.readString();
    }

    public static final Creator<Board> CREATOR = new Creator<Board>() {
        @Override
        public Board createFromParcel(Parcel in) {
            return new Board(in);
        }

        @Override
        public Board[] newArray(int size) {
            return new Board[size];
        }
    };

    public int getBoardId() {
        return boardId;
    }

    public void setBoardId(int boardId) {
        this.boardId = boardId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public String getPhoneNum() {
        return phoneNum;
    }

    public void setPhoneNum(String phoneNum) {
        this.phoneNum = phoneNum;
    }

    public String getClsAndDept() {
        return clsAndDept;
    }

    public void setClsAndDept(String clsAndDept) {
        this.clsAndDept = clsAndDept;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeInt(boardId);
        dest.writeString(name);
        dest.writeString(image);
        dest.writeString(createdBy);
        dest.writeString(phoneNum);
        dest.writeString(clsAndDept);
        dest.writeString(price);
    }

    // we have to declare a empty or default constructor to use or get firebase snapshot(data)
}
