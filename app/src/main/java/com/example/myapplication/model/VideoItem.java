package com.example.myapplication.model;

/**
 * 视频数据模型 - 纯数据结构
 * 对应构造方法：VideoItem(id, title, userName, likeCount, imageHeight, videoPath)
 */
public class VideoItem {
    // 基础信息
    private String id;          // 视频ID
    private String title;       // 视频标题
    private String userName;    // 发布者用户名

    // 互动数据
    private int likeCount;      // 点赞数

    // UI相关
    private int imageHeight;    // 封面图片高度（用于瀑布流）

    // 视频资源
    private String videoPath;   // 视频文件路径（如：videos/video1.mp4）

    // 构造方法 - 对应你的使用方式
    public VideoItem(String id, String title, String userName,
                     int likeCount, int imageHeight, String videoPath) {
        this.id = id;
        this.title = title;
        this.userName = userName;
        this.likeCount = likeCount;
        this.imageHeight = imageHeight;
        this.videoPath = videoPath;
    }

    // Getter方法 - 只有数据访问，没有业务逻辑
    public String getId() {
        return id;
    }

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

    public String getVideoPath() {
        return videoPath;
    }

    // Setter方法（可选，如果需要修改数据）
    public void setId(String id) {
        this.id = id;
    }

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

    public void setVideoPath(String videoPath) {
        this.videoPath = videoPath;
    }
}