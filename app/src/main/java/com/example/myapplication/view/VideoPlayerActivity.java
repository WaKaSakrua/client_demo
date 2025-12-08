package com.example.myapplication.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;

import java.util.ArrayList;
import java.util.List;

public class VideoPlayerActivity extends AppCompatActivity {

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

        tvVideoTitle.setText(videoTitle != null ? videoTitle : "视频标题");
        tvAuthorName.setText(authorName != null ? authorName : "作者");

        likeCount = initialLikes;
        updateLikeDisplay();

        commentCount = initialComments;
        tvCommentCount.setText(formatCount(commentCount));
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