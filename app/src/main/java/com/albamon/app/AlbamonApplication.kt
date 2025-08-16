package com.albamon.app

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class AlbamonApplication : Application() {
    
    override fun onCreate() {
        super.onCreate()
        
        // 앱 초기화 로직
        initializeApp()
    }
    
    private fun initializeApp() {
        // WebView 디버깅 활성화
        try {
            android.webkit.WebView.setWebContentsDebuggingEnabled(true)
        } catch (e: Exception) {
            // WebView 초기화 실패 시 무시
        }
    }
}
