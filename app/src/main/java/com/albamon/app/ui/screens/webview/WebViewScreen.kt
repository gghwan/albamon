package com.albamon.app.ui.screens.webview

import android.annotation.SuppressLint
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WebViewScreen(
    url: String,
    onNavigateBack: () -> Unit,
    viewModel: WebViewViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val context = LocalContext.current
    val lifecycle = LocalLifecycleOwner.current.lifecycle
    
    var webView by remember { mutableStateOf<WebView?>(null) }
    
    LaunchedEffect(url) {
        viewModel.loadUrl(url)
    }
    
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        // 상단 툴바
        TopAppBar(
            title = { 
                Text(
                    text = uiState.title.ifEmpty { "알바몬" },
                    maxLines = 1
                ) 
            },
            navigationIcon = {
                IconButton(onClick = onNavigateBack) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "뒤로가기"
                    )
                }
            },
            actions = {
                IconButton(
                    onClick = { 
                        webView?.reload()
                        viewModel.setLoading(true)
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = "새로고침"
                    )
                }
            }
        )
        
        // 로딩 인디케이터
        if (uiState.isLoading) {
            LinearProgressIndicator(
                modifier = Modifier.fillMaxWidth()
            )
        }
        
        // 에러 상태
        if (uiState.error != null) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "페이지를 불러올 수 없습니다",
                        style = MaterialTheme.typography.headlineSmall
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = uiState.error!!,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = { 
                            viewModel.loadUrl(url)
                            webView?.reload()
                        }
                    ) {
                        Text("다시 시도")
                    }
                }
            }
        } else {
            // WebView
            AndroidView(
                factory = { ctx ->
                    WebView(ctx).apply {
                        setupWebView(
                            onPageStarted = { viewModel.setLoading(true) },
                            onPageFinished = { title ->
                                viewModel.setLoading(false)
                                viewModel.setTitle(title ?: "")
                            },
                            onError = { error ->
                                viewModel.setError(error)
                            }
                        )
                        webView = this
                    }
                },
                update = { view ->
                    if (uiState.currentUrl != url) {
                        view.loadUrl(url)
                    }
                },
                modifier = Modifier.fillMaxSize()
            )
        }
    }
    
    // 생명주기 관리
    DisposableEffect(lifecycle) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_PAUSE -> webView?.onPause()
                Lifecycle.Event.ON_RESUME -> webView?.onResume()
                Lifecycle.Event.ON_DESTROY -> {
                    webView?.destroy()
                    webView = null
                }
                else -> {}
            }
        }
        lifecycle.addObserver(observer)
        onDispose {
            lifecycle.removeObserver(observer)
            webView?.destroy()
        }
    }
}

@SuppressLint("SetJavaScriptEnabled")
private fun WebView.setupWebView(
    onPageStarted: () -> Unit,
    onPageFinished: (String?) -> Unit,
    onError: (String) -> Unit
) {
    settings.apply {
        javaScriptEnabled = true
        domStorageEnabled = true
        loadWithOverviewMode = true
        useWideViewPort = true
        builtInZoomControls = true
        displayZoomControls = false
        setSupportZoom(true)
        allowFileAccess = false
        allowContentAccess = false
        allowFileAccessFromFileURLs = false
        allowUniversalAccessFromFileURLs = false
        mixedContentMode = android.webkit.WebSettings.MIXED_CONTENT_NEVER_ALLOW
    }
    
    webViewClient = object : WebViewClient() {
        override fun onPageStarted(view: WebView?, url: String?, favicon: android.graphics.Bitmap?) {
            super.onPageStarted(view, url, favicon)
            onPageStarted()
        }
        
        override fun onPageFinished(view: WebView?, url: String?) {
            super.onPageFinished(view, url)
            onPageFinished(view?.title)
        }
        
        override fun onReceivedError(
            view: WebView?,
            request: android.webkit.WebResourceRequest?,
            error: android.webkit.WebResourceError?
        ) {
            super.onReceivedError(view, request, error)
            onError(error?.description?.toString() ?: "알 수 없는 오류")
        }
        
        override fun shouldOverrideUrlLoading(
            view: WebView?,
            request: android.webkit.WebResourceRequest?
        ): Boolean {
            // 알바몬 도메인 내에서만 네비게이션 허용
            val url = request?.url?.toString() ?: return false
            return if (url.contains("albamon.com") || url.startsWith("https://m.albamon.com")) {
                false // WebView에서 처리
            } else {
                true // 외부 브라우저에서 처리
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun WebViewScreenPreview() {
    WebViewScreen(
        url = "https://m.albamon.com",
        onNavigateBack = {}
    )
}
