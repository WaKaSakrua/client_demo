package com.example.myapplication.adapter;

import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.myapplication.R;
import com.example.myapplication.model.VideoItem;
import java.util.List;

public class VideoAdapter extends RecyclerView.Adapter<VideoAdapter.ViewHolder> {

    private Context context;
    private List<VideoItem> videoList;

    public VideoAdapter(Context context, List<VideoItem> videoList) {
        this.context = context;
        this.videoList = videoList;
    }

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
        VideoItem item = videoList.get(position);

        // 设置数据
        holder.tvUserName.setText(item.getUserName());
        holder.tvVideoTitle.setText(item.getTitle());
        holder.tvLikeCount.setText(formatLikeCount(item.getLikeCount()));

        // 动态设置图片高度
        ViewGroup.LayoutParams layoutParams = holder.ivVideoCover.getLayoutParams();
        int heightInPx = (int) TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP,
                item.getImageHeight(),
                context.getResources().getDisplayMetrics()
        );
        layoutParams.height = heightInPx;
        holder.ivVideoCover.setLayoutParams(layoutParams);

        // 设置默认图片（后面可以换成Glide加载网络图片）
        holder.ivVideoCover.setImageResource(android.R.drawable.ic_menu_gallery);
        holder.ivUserAvatar.setImageResource(android.R.drawable.ic_menu_my_calendar);
    }

    @Override
    public int getItemCount() {
        return videoList != null ? videoList.size() : 0;
    }

    // 格式化点赞数：1.2k, 1.2w格式
    private String formatLikeCount(int count) {
        if (count >= 10000) {
            return String.format("%.1fw", count / 10000.0);
        } else if (count >= 1000) {
            return String.format("%.1fk", count / 1000.0);
        } else {
            return String.valueOf(count);
        }
    }

    // ViewHolder类，缓存View引用
    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivVideoCover;
        ImageView ivUserAvatar;
        TextView tvUserName;
        TextView tvVideoTitle;
        TextView tvLikeCount;
        ImageView ivLikeIcon;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            // 找到所有View
            ivVideoCover = itemView.findViewById(R.id.ivVideoCover);
            ivUserAvatar = itemView.findViewById(R.id.ivUserAvatar);
            tvUserName = itemView.findViewById(R.id.tvUserName);
            tvVideoTitle = itemView.findViewById(R.id.tvVideoTitle);
            tvLikeCount = itemView.findViewById(R.id.tvLikeCount);
            ivLikeIcon = itemView.findViewById(R.id.ivLikeIcon);
        }
    }
}