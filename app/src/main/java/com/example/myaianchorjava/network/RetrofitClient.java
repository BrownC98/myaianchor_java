package com.example.myaianchorjava.network;

import com.squareup.moshi.Moshi;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.moshi.MoshiConverterFactory;

/**
 * Retrofit 클라이언트 싱글톤
 */
public class RetrofitClient {

    private static final String BASE_URL = "";

    private static RetrofitClient instance;
    private final Retrofit retrofit;

    private  ApiService apiService;

    private RetrofitClient() {
        // 로깅 인터셉터 (디버그용)
        HttpLoggingInterceptor loggingInterceptor = new HttpLoggingInterceptor();
        loggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);

        // OkHttp 클라이언트 설정
        OkHttpClient okHttpClient = new OkHttpClient.Builder()
                .addInterceptor(loggingInterceptor)
                .build();

        // Moshi 인스턴스 생성 (Instant 어댑터 추가)
        Moshi moshi = new Moshi.Builder()
                .add(new InstantAdapter())  // 커스텀 Instant 어댑터 등록
                .build();

        // Retrofit 인스턴스 생성
        this.retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .client(okHttpClient)
                .addConverterFactory(MoshiConverterFactory.create(moshi))
                .build();
    }

    /**
     * 싱글톤 인스턴스 가져오기
     */
    public static synchronized RetrofitClient getInstance() {
        if (instance == null) {
            instance = new RetrofitClient();
        }
        return instance;
    }

    /**
     * 뉴스 API 서비스
     */
    public ApiService getNewsService() {
        if (apiService == null) {
            apiService = retrofit.create(ApiService.class);
        }
        return apiService;
    }
}