package com.example.myaianchorjava.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myaianchorjava.adapter.VideoAdapter;
import com.example.myaianchorjava.databinding.ActivityVideoListBinding;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;

public class VideoListActivity extends AppCompatActivity {

    private ActivityVideoListBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        binding = ActivityVideoListBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 액션바가 null이 아닐 경우 뒤로가기 버튼 활성화
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("생성된 비디오 리스트"); // 제목 변경 (선택사항)
        }

        initRecyclerView();
    }

    private void initRecyclerView() {
        ArrayList<String> videoList = new ArrayList<>(Arrays.asList("긴제목긴제목긴제목긴제목긴제목긴제목긴제목긴제목긴제목긴제목긴제목긴제목긴제목긴제목긴제목긴제목긴제목", "나", "다", "라", "마", "바", "사", "아", "자", "차", "카", "타", "파", "하"));

        // 리사이클러뷰에 LinearLayoutManager 객체 지정.
        RecyclerView recyclerView = binding.rvVideos;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // 리스트 구분선
        recyclerView.addItemDecoration(new DividerItemDecoration(this, DividerItemDecoration.VERTICAL));

        // 클릭한 영상의 조회 페이지로 이동
        VideoAdapter adapter = new VideoAdapter(videoList, () -> {
            Intent intent = new Intent(VideoListActivity.this, VideoActivity.class);
            startActivity(intent);
        });

        recyclerView.setAdapter(adapter);
    }

    // 뒤로가기 버튼 클릭 시 동작 정의
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish(); // 현재 Activity 종료 (이전 화면으로 이동)
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

}

