package com.example.myaianchorjava;

import android.app.Application;

import com.orhanobut.logger.AndroidLogAdapter;
import com.orhanobut.logger.Logger;

/**
 * 앱 전역 초기 세팅
 */
public class App extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        // Initialize Firebase

        // Logger 초기화
        Logger.addLogAdapter(new AndroidLogAdapter());

    }
}
