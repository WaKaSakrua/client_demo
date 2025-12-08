package com.example.myapplication.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.myapplication.R;
import com.example.myapplication.model.VideoItem;
import java.util.ArrayList;
import java.util.List;

public class VideoAdapter extends RecyclerView.Adapter<VideoAdapter.ViewHolder> {

    private List<VideoItem> videoList = new ArrayList<>();

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // 加载item布局
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.video_item_layout, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        VideoItem videoItem = videoList.get(position);

        // 绑定数据到UI
        holder.tvUserName.setText(videoItem.getUserName());
        holder.tvVideoTitle.setText(videoItem.getTitle());
        holder.tvLikeCount.setText(formatLikeCount(videoItem.getLikeCount()));

        // 设置图片高度（瀑布流效果）
        ViewGroup.LayoutParams params = holder.ivVideoCover.getLayoutParams();
        params.height = dpToPx(holder.itemView.getContext(), videoItem.getImageHeight());
        holder.ivVideoCover.setLayoutParams(params);
    }

    @Override
    public int getItemCount() {
        return videoList.size();
    }

    // 更新数据的方法
    public void submitList(List<VideoItem> newList) {
        this.videoList = newList;
        notifyDataSetChanged();
    }

    // 格式化点赞数
    private String formatLikeCount(int count) {
        if (count >= 10000) {
            return String.format("%.1fw", count / 10000.0);
        } else if (count >= 1000) {
            return String.format("%.1fk", count / 1000.0);
        }
        return String.valueOf(count);
    }

    // dp转px
    private int dpToPx(android.content.Context context, int dp) {
        float density = context.getResources().getDisplayMetrics().density;
        return Math.round(dp * density);
    }

    // ViewHolder
    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivVideoCover;
        TextView tvUserName;
        TextView tvVideoTitle;
        TextView tvLikeCount;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivVideoCover = itemView.findViewById(R.id.ivVideoCover);
            tvUserName = itemView.findViewById(R.id.tvUserName);
            tvVideoTitle = itemView.findViewById(R.id.tvVideoTitle);
            tvLikeCount = itemView.findViewById(R.id.tvLikeCount);
        }
    }
}