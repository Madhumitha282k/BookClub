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
import com.example.bookclub.models.Board;
import com.example.bookclub.models.Postboard;

import java.util.List;

public class BoardsItemAdapter extends RecyclerView.Adapter<BoardsItemAdapter.MyViewHolder> {

    private Context context;
   // private List<Board> list;

    List<Postboard> postList;
    private onClickListener onClickListener;



//    public BoardsItemAdapter(Context context, List<Board> list) {
//        this.context = context;
//        this.list = list;
//
//    }

    public BoardsItemAdapter(Context context, List<Postboard> postList) {
        this.context = context;
        this.postList = postList;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {


        View view = LayoutInflater.from(context).inflate(R.layout.item_board, parent, false);
        return new MyViewHolder(view);

//        new MyViewHolder(
//                LayoutInflater.from(context)
//                        .inflate(R.layout.item_board,
//                                parent,
//                                false));
    }


    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, @SuppressLint("RecyclerView") int position) {


        Postboard model = postList.get(position); // accessing the list position and storing it in a model object
        //       if (holder.equals(MyViewHolder.class)) {

        Glide
                .with(context)
                .load(model.getImage())
                .centerCrop()
                .placeholder(R.drawable.ic_gallery)
                .into((ImageView) holder.itemView.findViewById(R.id.iv_item_board_image));

        holder.itemBoardName.setText(model.getName());
        holder.itemBoardCreatedBy.setText(model.getCreatedBy());
        holder.itemBoardClsAndDept.setText(model.getClsAndDept());
        holder.itemBoardPhNo.setText(model.getPhoneNum());
        holder.itemBoardPrice.setText(model.getPrice());

        holder.itemView.setOnClickListener(new View.OnClickListener() { // this is for ripple effect for an item row
            @Override
            public void onClick(View v) {

                if (onClickListener!= null){
                    onClickListener.onClick(position,model);
                }

            }
        });



    }

    //   }


    @Override
    public int getItemCount() {
        return postList.size();
    }

    interface onClickListener{
        void onClick(int position,Postboard model);
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder{

        public TextView itemBoardName, itemBoardCreatedBy, itemBoardPrice, itemBoardClsAndDept, itemBoardPhNo;
        public ImageView itemBoardImage;


        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            itemBoardName = itemView.findViewById(R.id.tv_item_board_name);
            itemBoardCreatedBy = itemView.findViewById(R.id.tv_item_board_created_by);
            itemBoardImage = itemView.findViewById(R.id.iv_item_board_image);
            itemBoardPrice=itemView.findViewById(R.id.tv_item_board_price);
            itemBoardPhNo=itemView.findViewById(R.id.tv_item_board_phn_no);
            itemBoardClsAndDept=itemView.findViewById(R.id.tv_item_board_cls_dept);


        }

    }



    // FirebaseRecyclerAdapter is a class provided by
// FirebaseUI. it provides functions to bind, adapt and show
// database contents in a Recycler View

//    public BoardsItemAdapter(@NonNull FirebaseRecyclerOptions<Board> firebaseRecyclerOptions) {
//        super(firebaseRecyclerOptions);
//    }
//
//
//    // Function to tell the class about the Card view (here
//    // "item_board.xml")in
//    // which the data will be shown
//    @NonNull
//    @Override
//    public MyViewHolder
//    onCreateViewHolder(@NonNull ViewGroup parent,
//                       int viewType)
//    {
//        View view
//                = LayoutInflater.from(parent.getContext())
//                .inflate(R.layout.item_board, parent, false);
//        return new MyViewHolder(view);
//    }
//
//    // Function to bind the view in Card view(here
//    // "person.xml") iwth data in
//    // model class(here "person.class")
//    @Override
//    protected void onBindViewHolder(@NonNull BoardsItemAdapter.MyViewHolder holder, int position, @NonNull Board model) {
//
//
//       // blogPostHolder.setBlogPost(blogPost);
//            Glide
//                .with(context)
//                .load(model.getImage())
//                .centerCrop()
//                .placeholder(R.drawable.ic_user_place_holder)
//                .into((ImageView) holder.itemView.findViewById(R.id.iv_item_board_image));
//
//        holder.itemBoardName.setText(model.getName());
//        holder.itemBoardCreatedBy.setText("Created by: "+model.getCreatedBy());
//
//        holder.itemView.setOnClickListener(new View.OnClickListener() { // this is for ripple effect for an item row
//            @Override
//            public void onClick(View v) {
//
//                if (onClickListener!= null){
//                    onClickListener.onClick(position,model);
//                }
//
//            }
//        });
//
//
//        // Add firstname from model class (here
//        // "person.class")to appropriate view in Card
//        // view (here "person.xml")
//      //  holder.firstname.setText(model.getFirstname());
//
//        // Add lastname from model class (here
//        // "person.class")to appropriate view in Card
//        // view (here "person.xml")
//    //    holder.lastname.setText(model.getLastname());
//    }
//
//    interface onClickListener{
//        void onClick(int position,Board model);
//    }
//
//
//
//        // Sub Class to create references of the views
//        // view (here "item_board.xml")
//
//      public static class MyViewHolder extends RecyclerView.ViewHolder {
//
//            public TextView itemBoardName, itemBoardCreatedBy;
//            public ImageView itemBoardImage;
//            public MyViewHolder(@NonNull View itemView)
//            {
//                super(itemView);
//
//                itemBoardName = itemView.findViewById(R.id.tv_item_board_name);
//                itemBoardCreatedBy = itemView.findViewById(R.id.tv_item_board_created_by);
//                itemBoardImage = itemView.findViewById(R.id.iv_item_board_image);
//            }
//        }
//    }

}

