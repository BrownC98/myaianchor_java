package com.example.myaianchorjava.network;

import com.example.myaianchorjava.data.Article;
import com.example.myaianchorjava.network.request.CreateVideoRequest;
import com.example.myaianchorjava.network.response.CreateVideoResponse;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface ApiService {

    /**
     * 전체 기사 목록 조회
     *
     * @return 기사 리스트
     */
    @GET("articles")
    Call<List<Article>> getArticles();

    /**
     * 특정 기사 조회
     *
     * @param id 기사 ID
     * @return 단일 기사
     */
    @GET("articles/{id}")
    Call<Article> getArticle(@Path("id") long id);

    /**
     * 비디오 생성
     *
     * @param request 비디오 생성 요청
     * @return 비디오 생성 응답
     */
    @POST("/videos")
    Call<CreateVideoResponse> createVideo(@Body CreateVideoRequest request);

}
