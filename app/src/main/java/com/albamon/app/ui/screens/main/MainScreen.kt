package com.albamon.app.ui.screens.main

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.albamon.app.ui.screens.webview.WebViewScreen
import com.albamon.app.ui.theme.AlbamonAppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    onNavigateToSearch: (String) -> Unit = {},
    onNavigateToWebView: (String) -> Unit = {},
    viewModel: MainViewModel = hiltViewModel()
) {
    // 알바몬 검색 결과 페이지 직접 로드
    val albamonSearchUrl = "https://m.albamon.com/total-search?keyword=%EC%95%8C%EB%B0%94"
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("알바몬") }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // WebView로 알바몬 검색 결과 페이지 바로 로드
            WebViewScreen(
                url = albamonSearchUrl,
                onNavigateBack = { /* 메인 화면이므로 뒤로가기 없음 */ }
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    AlbamonAppTheme {
        MainScreen(
            onNavigateToSearch = {},
            onNavigateToWebView = {}
        )
    }
}
