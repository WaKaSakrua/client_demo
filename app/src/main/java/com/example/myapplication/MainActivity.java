package com.example.myapplication;

import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.example.myapplication.adapter.VideoAdapter;
import com.example.myapplication.model.VideoItem;
import java.util.ArrayList;
import java.util.List;


public class MainActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private VideoAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. 找到RecyclerView
        recyclerView = findViewById(R.id.recyclerView);

        // 2. 创建测试数据
        List<VideoItem> videoList = createTestData();

        // 3. 创建适配器
        adapter = new VideoAdapter(this, videoList);

        // 4. 设置两列瀑布流布局
        StaggeredGridLayoutManager layoutManager =
                new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL);

        // 防止滑动时item重新排列
        layoutManager.setGapStrategy(StaggeredGridLayoutManager.GAP_HANDLING_NONE);

        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(adapter);
        Log.d("MainActivity", "RecyclerView found: " + (recyclerView != null));
        Log.d("MainActivity", "Adapter created");
    }

    // 创建测试数据
    private List<VideoItem> createTestData() {
        List<VideoItem> list = new ArrayList<>();

        // 添加20个测试item
        list.add(new VideoItem("海边的日落美景", "旅行达人小王", 12500, 220));
        list.add(new VideoItem("学会这道菜，家人都夸你", "美食博主小李", 8900, 180));
        list.add(new VideoItem("健身三个月的变化", "健身教练阿强", 15600, 260));
        list.add(new VideoItem("编程入门教程", "程序员小明", 5400, 200));
        list.add(new VideoItem("猫咪的日常", "宠物爱好者", 23400, 240));
        list.add(new VideoItem("日本旅行攻略", "旅行家小美", 11200, 280));
        list.add(new VideoItem("电影推荐", "影评人老张", 7800, 190));
        list.add(new VideoItem("音乐分享", "音乐爱好者", 6500, 210));
        list.add(new VideoItem("游戏直播技巧", "游戏主播", 18900, 230));
        list.add(new VideoItem("科技新闻", "科技博主", 4300, 170));
        list.add(new VideoItem("周末露营日记", "户外爱好者", 9200, 250));
        list.add(new VideoItem("手把手教你做手工", "手工达人", 3100, 195));
        list.add(new VideoItem("职场穿搭技巧", "时尚博主", 12700, 225));
        list.add(new VideoItem("亲子活动推荐", "宝妈分享", 6800, 275));
        list.add(new VideoItem("摄影技巧教学", "摄影师", 15300, 245));
        list.add(new VideoItem("读书分享会", "书友会", 4200, 205));
        list.add(new VideoItem("理财知识科普", "财经博主", 8900, 185));
        list.add(new VideoItem("汽车保养小技巧", "车友会", 11200, 230));
        list.add(new VideoItem("装修日记分享", "家居博主", 7600, 290));
        list.add(new VideoItem("瑜伽入门教程", "瑜伽教练", 9800, 220));

        return list;
    }
}