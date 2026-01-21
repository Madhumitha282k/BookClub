package com.example.bookclub.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.bookclub.R;
import com.example.bookclub.activity.AdsActivity;
import com.example.bookclub.activity.OnAdapterClickListener;
import com.example.bookclub.firebase.RealTimeDataBaseClass;
import com.example.bookclub.models.Board;
import com.google.firebase.database.FirebaseDatabase;

import java.util.List;

public class PostItemAdapter extends RecyclerView.Adapter<PostItemAdapter.MyViewHolder> {

    private Context context;
    private List<Board> list;
    OnAdapterClickListener onClickListener;
    private FirebaseDatabase database;


    public PostItemAdapter(Context context, List<Board> list, OnAdapterClickListener onClickListener) {

        this.context = context;
        this.list = list;
        this.onClickListener = onClickListener;

    }


    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context).inflate(R.layout.rv_board_item_delete, parent, false);
        database = FirebaseDatabase.getInstance();
        return new PostItemAdapter.MyViewHolder(view);


    }


    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, @SuppressLint("RecyclerView") final int position) {

        Board model = list.get(position); // accessing the list position and storing it in a model object
        //       if (holder.equals(MyViewHolder.class)) {

        Glide.with(context).load(model.getImage()).centerCrop().placeholder(R.drawable.ic_gallery).into((ImageView) holder.itemView.findViewById(R.id.iv_item_board_image));

        holder.itemBoardName.setText(model.getName());
        holder.itemBoardCreatedBy.setText(model.getCreatedBy());
        holder.itemBoardClsAndDept.setText(model.getClsAndDept());
        holder.itemBoardPhNo.setText(model.getPhoneNum());
        holder.itemBoardPrice.setText(model.getPrice());

        holder.itemBoardDelete.setOnClickListener(new View.OnClickListener() {
            int postId;

            @Override
            public void onClick(View v) {
                new RealTimeDataBaseClass().deleteBoardList((AdsActivity) context, model.getName(), position);
                onClickListener.onClick(position);
            }
        });


       /*holder.itemView.setOnClickListener(new View.OnClickListener() { // this is for ripple effect for an item row
            @Override
            public void onClick(View v) {

                if (onClickListener!= null){
                    onClickListener.onItemClick(position,model);
                }

            }
        });*/


    }

    @Override
    public int getItemCount() {
        return list.size();
    }

  /* @Override
    public void onItemClick(int position) {
        Board itemToDelete = list.get(position);
        String boards = itemToDelete.getCreatedBy();

        database.getReference().child("boards").removeValue().addOnSuccessListener(new OnSuccessListener<Void>() {
            @Override
            public void onSuccess(Void unused) {
                list.remove(position);
                notifyItemRemoved(position);
            }
        }).addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {
                Log.e("PostItemAdapter", "onFailure: error deleting item ", e);
            }
        });

    }*/


    public static class MyViewHolder extends RecyclerView.ViewHolder {

        public TextView itemBoardName, itemBoardCreatedBy, itemBoardPrice, itemBoardClsAndDept, itemBoardPhNo, itemBoardDelete;
        public ImageView itemBoardImage;


        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            itemBoardName = itemView.findViewById(R.id.tv_item_board_name);
            itemBoardCreatedBy = itemView.findViewById(R.id.tv_item_board_created_by);
            itemBoardImage = itemView.findViewById(R.id.iv_item_board_image);
            itemBoardPrice = itemView.findViewById(R.id.tv_item_board_price);
            itemBoardPhNo = itemView.findViewById(R.id.tv_item_board_phn_no);
            itemBoardClsAndDept = itemView.findViewById(R.id.tv_item_board_cls_dept);
            itemBoardDelete = itemView.findViewById(R.id.tv_item_delete);

            itemBoardDelete.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    getAdapterPosition();
                }
            });

        }
    }


}
