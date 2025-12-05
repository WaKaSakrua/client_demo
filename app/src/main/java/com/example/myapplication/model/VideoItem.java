package com.example.myapplication.model;

public class VideoItem {
    private String title;      // 视频标题
    private String userName;   // 用户名
    private int likeCount;     // 点赞数
    private int imageHeight;   // 图片高度（dp）

    public VideoItem(String title, String userName, int likeCount, int imageHeight) {
        this.title = title;
        this.userName = userName;
        this.likeCount = likeCount;
        this.imageHeight = imageHeight;
    }

    // Getter方法
    public String getTitle() {
        return title;
    }

    public String getUserName() {
        return userName;
    }

    public int getLikeCount() {
        return likeCount;
    }

    public int getImageHeight() {
        return imageHeight;
    }

    // Setter方法
    public void setTitle(String title) {
        this.title = title;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setLikeCount(int likeCount) {
        this.likeCount = likeCount;
    }

    public void setImageHeight(int imageHeight) {
        this.imageHeight = imageHeight;
    }
}
