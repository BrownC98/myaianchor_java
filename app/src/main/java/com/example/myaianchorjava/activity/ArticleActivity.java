package com.example.myaianchorjava.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebViewClient;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.myaianchorjava.databinding.ActivityArticleBinding;

/**
 * 기사 본문 조회 액티비티
 */
public class ArticleActivity extends AppCompatActivity {

    private Long articleId;
    private String articleTitle;
    private String articleContent;
    private String articleUrl;

    private ActivityArticleBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        binding = ActivityArticleBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 액션바가 null이 아닐 경우 뒤로가기 버튼 활성화
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("");
        }

        fetchIntentData();

        setupWebView();
        binding.articleWebview.loadUrl(articleUrl);
    }

    private void fetchIntentData() {
        Intent intent = getIntent();
        if (intent != null) {
            // MainActivity에서 putExtra로 사용한 키와 동일한 키로 데이터를 꺼냄
            articleId = intent.getLongExtra("article_id", -1L);
            articleTitle = intent.getStringExtra("article_title");
            articleContent = intent.getStringExtra("article_content");
            articleUrl = intent.getStringExtra("article_url");
        }
    }

    private void setupWebView(){
        WebSettings webSettings = binding.articleWebview.getSettings();

        // ✅ JavaScript 활성화 (필요한 경우에만)
        webSettings.setJavaScriptEnabled(true);

        // ✅ DOM Storage 활성화
        webSettings.setDomStorageEnabled(true);

        // ✅ 캐시 설정
        webSettings.setCacheMode(WebSettings.LOAD_DEFAULT);

        // ✅ 줌 컨트롤 설정
        webSettings.setBuiltInZoomControls(true);
        webSettings.setDisplayZoomControls(false);

        // ✅ 화면 크기에 맞게 조정
        webSettings.setLoadWithOverviewMode(true);
        webSettings.setUseWideViewPort(true);

        // ✅ WebViewClient 설정 (앱 내에서 URL 열기)
        binding.articleWebview.setWebViewClient(new WebViewClient());

        // ✅ WebChromeClient 설정 (진행 상태, 경고창 등)
        binding.articleWebview.setWebChromeClient(new WebChromeClient());
    }

    // ✅ 뒤로가기 버튼 처리
    @Override
    public void onBackPressed() {
        if (binding.articleWebview.canGoBack()) {
            binding.articleWebview.goBack();
        } else {
            super.onBackPressed();
        }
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