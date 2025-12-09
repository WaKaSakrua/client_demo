package com.example.myapplication.view;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.example.myapplication.R;
import com.example.myapplication.viewmodel.HomeViewModel;
import com.example.myapplication.adapter.VideoAdapter; // 需要Adapter来显示

import org.jetbrains.annotations.NotNull;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private TextView tabRecommend;
    private TextView tabFriend;
    private HomeViewModel viewModel;
    private VideoAdapter adapter; // 需要Adapter

    private SwipeRefreshLayout swipeRefreshLayout;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initUI();
        initViewModel();
        setupRecyclerView(); // 新增：设置RecyclerView和Adapter
        setupUIListeners();
        setupObservers();
        setupSwipeRefresh();
        setupLoadMore();
    }

    private void initUI() {
        recyclerView = findViewById(R.id.recyclerView);
        tabRecommend = findViewById(R.id.tabRecommend);
        tabFriend = findViewById(R.id.tabFriend);
        swipeRefreshLayout = findViewById(R.id.swipeRefreshLayout);
    }

    // 新增：设置下拉刷新
    private void setupSwipeRefresh() {
        // 设置刷新颜色
        swipeRefreshLayout.setColorSchemeResources(android.R.color.holo_red_dark);
        // 绑定下拉刷新事件
        swipeRefreshLayout.setOnRefreshListener(() -> {
            // 调用ViewModel的刷新方法
            viewModel.RefreshRecommendVideos();
            // 刷新完成后停止动画
            swipeRefreshLayout.setRefreshing(false);
        });
    }
    // 新增：设置加载更多（监听RecyclerView滚动到底部）
    private void setupLoadMore() {
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(@NotNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                // 获取布局管理器（这里使用StaggeredGridLayoutManager）
                StaggeredGridLayoutManager layoutManager = (StaggeredGridLayoutManager) recyclerView.getLayoutManager();
                if (layoutManager == null) return;

                // 获取最后可见的item位置
                int[] lastVisibleItemPositions = layoutManager.findLastVisibleItemPositions(null);
                int lastVisibleItemPosition = getMaxPosition(lastVisibleItemPositions);

                // 当滚动到倒数第2个item时，触发加载更多
                if (lastVisibleItemPosition + 2 >= adapter.getItemCount()
                        && dy > 0 // 向下滚动
                        && !swipeRefreshLayout.isRefreshing()) { // 不在刷新中
                    // 调用ViewModel的加载更多方法
                    viewModel.loadmoreRecommendVideos();
                }
            }
        });
    }

    // 辅助方法：获取最后可见item的最大位置（适配瀑布流多列布局）
    private int getMaxPosition(int[] positions) {
        int max = positions[0];
        for (int pos : positions) {
            if (pos > max) max = pos;
        }
        return max;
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