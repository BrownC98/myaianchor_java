package com.example.myaianchorjava.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myaianchorjava.R;
import com.example.myaianchorjava.adapter.ArticleAdapter;
import com.example.myaianchorjava.data.Article;
import com.example.myaianchorjava.databinding.ActivityMainBinding;
import com.example.myaianchorjava.network.ApiService;
import com.example.myaianchorjava.network.RetrofitClient;
import com.example.myaianchorjava.network.request.CreateVideoRequest;
import com.example.myaianchorjava.network.response.CreateVideoResponse;
import com.orhanobut.logger.Logger;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    //    private List<Article> articles = new ArrayList<>();
    private ArticleAdapter adapter;
    private List<Long> checkedIds = new ArrayList<>();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 액션바가 null이 아닐 경우 뒤로가기 버튼 활성화
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("기사 리스트"); // 제목 변경 (선택사항)
        }

        Logger.d("MainActivity onCreate");

        initRecyclerView();
        fetchArticlesFromServer();

        // 비디오 목록으로 이동 버튼
        binding.btnVideoList.setOnClickListener(v -> {
            Intent intent = new Intent(this, VideoListActivity.class);
            startActivity(intent);
        });

        // 영상 생성 요청 버튼 클릭 이벤트
        binding.btnGenerateVideo.setOnClickListener(v -> {
            Logger.d("btnGenerateVideo 클릭했습니다. 영상 생성을 요청한 ID 목록: " + checkedIds.toString());
            sendGenerateVideoRequest();
        });

    }

    private void initRecyclerView() {
        // 리사이클러뷰에 LinearLayoutManager 객체 지정.
        RecyclerView recyclerView = binding.rvMainArticles;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // 리스트 구분선
        recyclerView.addItemDecoration(new DividerItemDecoration(this, DividerItemDecoration.VERTICAL));

        // 최초 기사 체크개수는 0이므로 비활성화
        binding.btnGenerateVideo.setEnabled(false);

        // 리소스 xml에서 최대 체크 가능횟수 가져옴
        int maxCheckCount = getResources().getInteger(R.integer.max_checked_count);
        binding.btnGenerateVideo.setText(String.format("체크한 기사들로 영상 생성 (0/%d)", maxCheckCount));

        // 리사이클러뷰에 SimpleTextAdapter 객체 지정.
        // 클릭시 하단 버튼에 체크개수 표시
        adapter = new ArticleAdapter(
                null,
                maxCheckCount,
                (article) -> {
                    Intent intent = new Intent(this, ArticleActivity.class);

                    // 2. Article 객체의 원시 데이터를 각각의 키-값으로 Intent에 추가
                    // Article 클래스에 getter가 있다고 가정 (e.g., article.getId(), article.getTitle())
                    intent.putExtra("article_id", article.getId());
                    intent.putExtra("article_title", article.getTitle());
                    intent.putExtra("article_content", article.getContent());
                    intent.putExtra("article_url", article.getUrl());
                    // 필요에 따라 다른 데이터도 추가할 수 있습니다.
                    // Instant 타입은 String으로 변환하여 전달

                    startActivity(intent);
                },
                idList -> {
                    int count = idList.size();
                    checkedIds = idList;
                    binding.btnGenerateVideo.setText(String.format("체크한 기사들로 영상 생성 (%d/%d)", count, maxCheckCount));
                    if (count > 0) binding.btnGenerateVideo.setEnabled(true);
                    else binding.btnGenerateVideo.setEnabled(false);
                });

        recyclerView.setAdapter(adapter);
    }

    private int logCount = 3;

    /**
     * 서버로부터 기사 목록을 가져옵니다.
     */
    private void fetchArticlesFromServer() {
        ApiService apiService = RetrofitClient.getInstance().getNewsService();
        Call<List<Article>> call = apiService.getArticles();

        call.enqueue(new Callback<List<Article>>() {
            @Override
            public void onResponse(Call<List<Article>> call, Response<List<Article>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Article> articles = response.body();
                    Logger.d("받은 기사 수: " + articles.size());

                    adapter.setArticles(articles);

                    Toast.makeText(MainActivity.this,
                            articles.size() + "개의 기사를 불러왔습니다",
                            Toast.LENGTH_SHORT).show();
                } else {
                    Logger.d("응답 실패: " + response.code());
                    Toast.makeText(MainActivity.this,
                            "서버 오류: " + response.code(),
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Article>> call, Throwable t) {
                Logger.e("네트워크 오류", t);
                Toast.makeText(MainActivity.this,
                        "네트워크 오류: " + t.getMessage(),
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    /**
     * 체크한 기사 목록으로 비디오 생성을 요청
     */
    private void sendGenerateVideoRequest() {
        ApiService apiService = RetrofitClient.getInstance().getNewsService();
        Call<CreateVideoResponse> call = apiService.createVideo(
                new CreateVideoRequest(checkedIds)
        );

        call.enqueue(new Callback<CreateVideoResponse>() {

            @Override
            public void onResponse(Call<CreateVideoResponse> call, Response<CreateVideoResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    CreateVideoResponse responseObj = response.body();
                    Logger.d("요청에 대한 응답 객체: " + responseObj);

                } else {
                    Logger.d("응답 실패: " + response.code());
                    Toast.makeText(MainActivity.this,
                            "서버 오류: " + response.code(),
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<CreateVideoResponse> call, Throwable t) {
                Logger.e("네트워크 오류", t);
                Toast.makeText(MainActivity.this,
                        "네트워크 오류: " + t.getMessage(),
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}