package com.example.myapplication.viewmodel;

import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.example.myapplication.model.VideoItem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HomeViewModel extends ViewModel {

    // LiveData用于向View层暴露数据
    private MutableLiveData<Integer> currentTabLiveData = new MutableLiveData<>(0);
    private MutableLiveData<List<VideoItem>> videoListLiveData = new MutableLiveData<>();
    private MutableLiveData<VideoItem> selectedVideoLiveData = new MutableLiveData<>();

    // 数据（ViewModel内部管理）
    private List<VideoItem> recommendVideos = new ArrayList<>();
    private List<VideoItem> friendVideos = new ArrayList<>();

    public HomeViewModel() {
        // 初始化数据
        initData();
        // 默认显示推荐
        switchToRecommend();
    }

    // ========== 向View层暴露的数据 ==========
    public LiveData<Integer> getCurrentTab() {
        return currentTabLiveData;
    }

    public LiveData<List<VideoItem>> getVideoList() {
        return videoListLiveData;
    }

    public LiveData<VideoItem> getSelectedVideo() {
        return selectedVideoLiveData;
    }

    // ========== 处理用户操作 ==========
    public void onRecommendTabClicked() {
        switchToRecommend();
    }

    public void onFriendTabClicked() {
        switchToFriend();
    }

    public void onVideoItemClicked(VideoItem video) {
        selectedVideoLiveData.setValue(video);
    }

    // ========== 业务逻辑方法 ==========
    private void initData() {
        loadRecommendVideos();
        loadFriendVideos();
    }

    private void switchToRecommend() {
        currentTabLiveData.setValue(0);
        videoListLiveData.setValue(recommendVideos);
    }

    private void switchToFriend() {
        currentTabLiveData.setValue(1);
        videoListLiveData.setValue(friendVideos);
    }

    private void loadRecommendVideos() {
        recommendVideos = new ArrayList<>();
        // 这里加载推荐视频数据
        recommendVideos.add(new VideoItem("1", "推荐视频1", "作者1", 1000, 200, "videos/video1.mp4"));
        recommendVideos.add(new VideoItem("2", "推荐视频2", "作者2", 2000, 220, "videos/video2.mp4"));
        recommendVideos.add(new VideoItem("3", "视频1", "作者1", 300, 180, "videos/video3.mp4"));
        recommendVideos.add(new VideoItem("4", "视频2", "作者2", 400, 240, "videos/video4.mp4"));
        recommendVideos.add(new VideoItem("5", "推荐视频4", "作者1", 1000, 200, "videos/video6.mp4"));
        recommendVideos.add(new VideoItem("6", "推荐视频5", "作者1", 1000, 200, "videos/video5.mp4"));
    }

    private void loadFriendVideos() {
        friendVideos = new ArrayList<>();
        // 这里加载朋友视频数据
        friendVideos.add(new VideoItem("3", "朋友视频1", "朋友1", 300, 180, "videos/video3.mp4"));
        friendVideos.add(new VideoItem("4", "朋友视频2", "朋友2", 400, 240, "videos/video4.mp4"));
    }

    public void RefreshRecommendVideos(){
        Log.d("LoadMoreDebug", "打乱列表" + recommendVideos.size());
        //刷新推荐视频列表
        Collections.shuffle(recommendVideos);
        videoListLiveData.setValue(recommendVideos);
    }
    public void loadmoreRecommendVideos(){
        Log.d("LoadMoreDebug", "加载更多方法被调用，当前列表大小：" + recommendVideos.size());
        //为推荐视频列表添加更多视频
        recommendVideos.add(new VideoItem("5", "推荐视频1", "作者1", 1000, 200, "videos/video1.mp4"));
        recommendVideos.add(new VideoItem("6", "推荐视频1", "作者1", 1000, 200, "videos/video1.mp4"));
        videoListLiveData.setValue(new ArrayList<>(recommendVideos));
    }
}