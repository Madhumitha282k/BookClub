package com.example.bookclub.activity;

import static com.example.bookclub.utils.Constants.setUpCustomToolbar;

import android.os.Bundle;
import android.view.View;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.bookclub.adapter.PostItemAdapter;
import com.example.bookclub.databinding.ActivityAdsBinding;
import com.example.bookclub.firebase.RealTimeDataBaseClass;
import com.example.bookclub.models.Board;



import java.util.ArrayList;

public class AdsActivity extends BaseActivity {

    // private String mUserName;
    //   List<Board> list;
    PostItemAdapter adapter;
    private OnAdapterClickListener onClickListener;
    ArrayList<Board> boardsList = new ArrayList<>();
    // RecyclerView recyclerView;
    //   DatabaseReference databaseReference;
    //  ValueEventListener valueEventListener;
    ActivityAdsBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAdsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setUpCustomToolbar(AdsActivity.this);

        new RealTimeDataBaseClass().getBoardList(AdsActivity.this);

        onClickListener=new OnAdapterClickListener() {
            @Override
            public void onClick(int position) {
                boardsList.remove(position);
                adapter.notifyDataSetChanged();
            }
        };

    }

    public void populateBoardListToUI(ArrayList<Board> boardsLists) {
        boardsList.clear();
        boardsList.addAll(boardsLists);
        hideProgressDialog();

        if (!boardsList.isEmpty()) {
            binding.rvAds.setVisibility(View.VISIBLE);
            binding.tvNoBoardsAvailable.setVisibility(View.GONE);
            binding.rvAds.setLayoutManager(new LinearLayoutManager(this));
            binding.rvAds.setHasFixedSize(true);
            adapter = new PostItemAdapter(this, boardsList,onClickListener);
            binding.rvAds.setAdapter(adapter);
        } else {
            binding.rvAds.setVisibility(View.GONE);
            binding.tvNoBoardsAvailable.setVisibility(View.VISIBLE);
        }
    }
}