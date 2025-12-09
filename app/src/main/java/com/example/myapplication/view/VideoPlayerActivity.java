package com.example.myapplication.view;

import android.content.Intent;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.MediaController;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;


import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;

public class VideoPlayerActivity extends AppCompatActivity {
    private MediaController mediaController;
    private VideoView videoView;
    private ImageView ivPlayPause;
    private ImageView ivBack;
    private TextView tvVideoTitle;
    private TextView tvAuthorName;
    private ImageView ivLike;
    private TextView tvLikeCount;
    private TextView tvCommentCount;
    private LinearLayout btnComments;
    private LinearLayout commentPanel;
    private RecyclerView rvComments;
    private EditText etComment;
    private Button btnSendComment;

    private boolean isPlaying = false;
    private boolean isLiked = false;
    private int likeCount = 0;
    private int commentCount = 0;
    private List<Comment> commentList;
    private CommentAdapter commentAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video_player);

        initViews();
        setupClickListeners();
        loadVideoData();
        initComments();
    }

    private void initViews() {
        ivPlayPause = findViewById(R.id.ivPlayPause);
        ivBack = findViewById(R.id.ivBack);
        tvVideoTitle = findViewById(R.id.tvVideoTitle);
        tvAuthorName = findViewById(R.id.tvAuthorName);
        ivLike = findViewById(R.id.ivLike);
        tvLikeCount = findViewById(R.id.tvLikeCount);
        tvCommentCount = findViewById(R.id.tvCommentCount);
        btnComments = findViewById(R.id.btnComments);
        commentPanel = findViewById(R.id.commentPanel);
        rvComments = findViewById(R.id.rvComments);
        etComment = findViewById(R.id.etComment);
        btnSendComment = findViewById(R.id.btnSendComment);
        videoView = new VideoView(this);
        FrameLayout videoContainer = findViewById(R.id.videoContainer);
        videoContainer.addView(videoView); // 将播放器添加到容器中
        // 获取从列表页传递的视频ID
        String videoId = getIntent().getStringExtra("video_id");
        // 设置与列表项对应的 transitionName
        videoContainer.setTransitionName("video_cover_" + videoId);


    }

    private void initComments() {
        commentList = new ArrayList<>();

        // 添加示例评论
        commentList.add(new Comment("用户A", "这个视频太棒了！", "2小时前"));
        commentList.add(new Comment("用户B", "作者讲得很详细，学到了", "3小时前"));
        commentList.add(new Comment("用户C", "期待更多这样的内容", "5小时前"));

        commentAdapter = new CommentAdapter(commentList);
        rvComments.setLayoutManager(new LinearLayoutManager(this));
        rvComments.setAdapter(commentAdapter);
    }

    private void setupClickListeners() {
        // 返回按钮
        ivBack.setOnClickListener(v -> finish());

        // 播放/暂停按钮
        ivPlayPause.setOnClickListener(v -> togglePlayPause());

        // 点赞按钮
        ivLike.setOnClickListener(v -> toggleLike());

        // 评论按钮
        btnComments.setOnClickListener(v -> toggleCommentPanel());

        // 发送评论
        btnSendComment.setOnClickListener(v -> sendComment());

        // 点击视频容器也可以播放/暂停
        findViewById(R.id.videoContainer).setOnClickListener(v -> togglePlayPause());
    }




    private void loadVideoData() {
        Intent intent = getIntent();
        String videoTitle = intent.getStringExtra("video_title");
        String authorName = intent.getStringExtra("author_name");
        int initialLikes = intent.getIntExtra("like_count", 12500);
        int initialComments = intent.getIntExtra("comment_count", 345);
        //标题和作者
        tvVideoTitle.setText(videoTitle != null ? videoTitle : "视频标题");
        tvAuthorName.setText(authorName != null ? authorName : "作者");
        //点赞和评论数量
        likeCount = initialLikes;
        updateLikeDisplay();

        commentCount = initialComments;
        tvCommentCount.setText(formatCount(commentCount));
        //处理视频加载逻辑
        try {
            // 1. 从assets复制视频到缓存目录
            File videoFile = copyVideoFromAssetsToCache(intent.getStringExtra("video_path"));

            if (videoFile != null && videoFile.exists()) {
                // 2. 设置MediaController
                mediaController = new MediaController(this);
                mediaController.setAnchorView(videoView);
                videoView.setMediaController(mediaController);

                // 3. 设置视频路径
                videoView.setVideoPath(videoFile.getAbsolutePath());

                // 4. 设置准备监听器
                videoView.setOnPreparedListener(mp -> {
                    // 自动播放
                     videoView.start();
                });

                // 5. 设置完成监听器
                videoView.setOnCompletionListener(mp -> {
                    videoView.seekTo(0); // 回到开始位置
                });

                // 6. 设置错误监听器
                videoView.setOnErrorListener((mp, what, extra) -> {
                    return false;
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    private File copyVideoFromAssetsToCache(String fileName) {
        InputStream inputStream=null;
        OutputStream outputStream=null;
         try {
             inputStream=getAssets().open(fileName);
             // 创建缓存文件
             String outputFileName = fileName.contains("/")
                     ? fileName.substring(fileName.lastIndexOf("/") + 1)
                     : fileName;
             File outputFile = new File(getCacheDir(), outputFileName);

             // 如果文件已存在，先删除
             if (outputFile.exists()) {
                 outputFile.delete();
             }
             // 写入缓存文件
             outputStream = new FileOutputStream(outputFile);
             byte[] buffer = new byte[1024];
             int length;
             while ((length = inputStream.read(buffer)) > 0) {
                 outputStream.write(buffer, 0, length);
             }
             outputStream.flush();

             return outputFile;
         }catch (IOException e){
             e.printStackTrace();
             return null;

         } finally {
             try {
                 if (inputStream != null) {
                     inputStream.close();
                 }
                 if (outputStream != null) {
                     outputStream.close();
                 }
             } catch (IOException e) {
                 e.printStackTrace();
             }
         }
    }

    private void togglePlayPause() {
        isPlaying = !isPlaying;

        if (isPlaying) {
            ivPlayPause.setImageResource(android.R.drawable.ic_media_pause);
            ivPlayPause.setVisibility(View.INVISIBLE);
        } else {
            ivPlayPause.setImageResource(android.R.drawable.ic_media_play);
            ivPlayPause.setVisibility(View.VISIBLE);
        }
    }

    private void toggleLike() {
        isLiked = !isLiked;

        if (isLiked) {
            likeCount++;
            ivLike.setColorFilter(getResources().getColor(android.R.color.holo_red_dark));
        } else {
            likeCount--;
            ivLike.clearColorFilter();
        }

        updateLikeDisplay();
    }

    private void updateLikeDisplay() {
        tvLikeCount.setText(formatCount(likeCount));
    }

    private void toggleCommentPanel() {
        if (commentPanel.getVisibility() == View.VISIBLE) {
            // 隐藏评论区
            commentPanel.setVisibility(View.GONE);
            commentPanel.setLayoutParams(new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT, 0, 0));
        } else {
            // 显示评论区
            commentPanel.setVisibility(View.VISIBLE);
            commentPanel.setLayoutParams(new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT, 0, 3)); // 占3份高度
        }
    }

    private void sendComment() {
        String content = etComment.getText().toString().trim();

        if (content.isEmpty()) {
            Toast.makeText(this, "评论内容不能为空", Toast.LENGTH_SHORT).show();
            return;
        }

        // 添加新评论
        commentList.add(0, new Comment("我", content, "刚刚"));
        commentAdapter.notifyItemInserted(0);
        rvComments.scrollToPosition(0);

        // 更新评论数
        commentCount++;
        tvCommentCount.setText(formatCount(commentCount));

        // 清空输入框
        etComment.setText("");

        Toast.makeText(this, "评论发表成功", Toast.LENGTH_SHORT).show();
    }

    private String formatCount(int count) {
        if (count >= 10000) {
            return String.format("%.1fw", count / 10000.0);
        } else if (count >= 1000) {
            return String.format("%.1fk", count / 1000.0);
        }
        return String.valueOf(count);
    }

    // 评论数据类
    class Comment {
        String userName;
        String content;
        String time;

        Comment(String userName, String content, String time) {
            this.userName = userName;
            this.content = content;
            this.time = time;
        }
    }

    // 简单评论适配器
    class CommentAdapter extends RecyclerView.Adapter<CommentAdapter.ViewHolder> {
        private List<Comment> comments;

        CommentAdapter(List<Comment> comments) {
            this.comments = comments;
        }

        @Override
        public ViewHolder onCreateViewHolder(android.view.ViewGroup parent, int viewType) {
            View view = android.view.LayoutInflater.from(parent.getContext())
                    .inflate(android.R.layout.simple_list_item_2, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(ViewHolder holder, int position) {
            Comment comment = comments.get(position);
            holder.text1.setText(comment.userName);
            holder.text2.setText(comment.content);
        }

        @Override
        public int getItemCount() {
            return comments.size();
        }

        class ViewHolder extends RecyclerView.ViewHolder {
            TextView text1, text2;

            ViewHolder(View itemView) {
                super(itemView);
                text1 = itemView.findViewById(android.R.id.text1);
                text2 = itemView.findViewById(android.R.id.text2);
            }
        }
    }
}