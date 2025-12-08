package com.example.myapplication.view;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.example.myapplication.R;
import com.example.myapplication.viewmodel.HomeViewModel;
import com.example.myapplication.adapter.VideoAdapter; // 需要Adapter来显示

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private TextView tabRecommend;
    private TextView tabFriend;
    private HomeViewModel viewModel;
    private VideoAdapter adapter; // 需要Adapter

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initUI();
        initViewModel();
        setupRecyclerView(); // 新增：设置RecyclerView和Adapter
        setupUIListeners();
        setupObservers();
    }

    private void initUI() {
        recyclerView = findViewById(R.id.recyclerView);
        tabRecommend = findViewById(R.id.tabRecommend);
        tabFriend = findViewById(R.id.tabFriend);
    }

    private void initViewModel() {
        viewModel = new ViewModelProvider(this).get(HomeViewModel.class);
    }

    // 新增：设置RecyclerView和Adapter
    private void setupRecyclerView() {
        // 1. 设置布局管理器
        recyclerView.setLayoutManager(
                new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL)
        );

        // 2. 创建Adapter
        adapter = new VideoAdapter();
        recyclerView.setAdapter(adapter);
    }

    private void setupUIListeners() {
        tabRecommend.setOnClickListener(v -> viewModel.onRecommendTabClicked());
        tabFriend.setOnClickListener(v -> viewModel.onFriendTabClicked());
    }

    private void setupObservers() {
        // 观察当前Tab
        viewModel.getCurrentTab().observe(this, tabIndex -> {
            updateTabAppearance(tabIndex);
        });

        // 🔥 关键：观察VideoItem数据列表
        viewModel.getVideoList().observe(this, videoItems -> {
            if (videoItems != null && !videoItems.isEmpty()) {
                // 把VideoItem数据传给Adapter显示
                adapter.submitList(videoItems);
            }
        });
    }

    private void updateTabAppearance(int tabIndex) {
        if (tabIndex == 0) {
            tabRecommend.setTextColor(getColor(android.R.color.holo_red_dark));
            tabRecommend.setTextSize(18);
            tabFriend.setTextColor(getColor(android.R.color.darker_gray));
            tabFriend.setTextSize(16);
        } else {
            tabFriend.setTextColor(getColor(android.R.color.holo_red_dark));
            tabFriend.setTextSize(18);
            tabRecommend.setTextColor(getColor(android.R.color.darker_gray));
            tabRecommend.setTextSize(16);
        }
    }
}