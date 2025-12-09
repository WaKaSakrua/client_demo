package com.example.myapplication.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.widget.ImageView;

public class VideoThumbnailUtil {

    /**
     * 直接从assets加载视频第一帧并设置到ImageView
     */
    public static void loadThumbnail(Context context, String videoPath, ImageView imageView) {
        try {
            // 从assets打开视频
            android.content.res.AssetFileDescriptor afd = context.getAssets().openFd(videoPath);

            // 使用MediaMetadataRetriever获取第一帧
            MediaMetadataRetriever retriever = new MediaMetadataRetriever();
            retriever.setDataSource(afd.getFileDescriptor(), afd.getStartOffset(), afd.getLength());
            afd.close();

            // 获取第一帧
            Bitmap bitmap = retriever.getFrameAtTime(0);
            retriever.release();

            // 设置到ImageView
            if (bitmap != null) {
                imageView.setImageBitmap(bitmap);
            } else {
                // 如果获取失败，使用默认图片
                imageView.setImageResource(android.R.drawable.ic_menu_gallery);
            }

        } catch (Exception e) {
            e.printStackTrace();
            // 出错时使用默认图片
            imageView.setImageResource(android.R.drawable.ic_menu_gallery);
        }
    }
}