package com.albamon.app.ui.screens.main

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.albamon.app.ui.components.SearchBar
import com.albamon.app.ui.components.FilterChips
import com.albamon.app.ui.components.JobCard
import com.albamon.app.ui.theme.AlbamonAppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    onNavigateToSearch: () -> Unit,
    onNavigateToWebView: (String) -> Unit,
    viewModel: MainViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // 상단 검색 영역
        SearchSection(
            searchQuery = uiState.searchQuery,
            onSearchQueryChange = viewModel::updateSearchQuery,
            onSearchClick = { 
                viewModel.performSearch()
                onNavigateToWebView(viewModel.buildSearchUrl())
            },
            onFilterClick = { /* TODO: 필터 모달 열기 */ }
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // 필터 칩들
        FilterChips(
            selectedFilters = uiState.selectedFilters,
            onFilterSelected = viewModel::toggleFilter
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // 메인 컨텐츠 영역
        when (uiState.isLoading) {
            true -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
            false -> {
                if (uiState.showWebView) {
                    // WebView 영역을 위한 플레이스홀더
                    Card(
                        modifier = Modifier
                            .fillMaxSize()
                            .testTag("webview_placeholder"),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = "WebView 영역",
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "검색 버튼을 클릭하면\n알바몬 웹사이트가 로드됩니다",
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Button(
                                onClick = { onNavigateToWebView("https://m.albamon.com") }
                            ) {
                                Text("알바몬 사이트 열기")
                            }
                        }
                    }
                } else {
                    // 기본 상태 - 추천 공고 등
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        item {
                            Text(
                                text = "추천 알바",
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        
                        items(uiState.recommendedJobs) { job ->
                            JobCard(
                                job = job,
                                onClick = { onNavigateToWebView(job.url) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SearchSection(
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    onSearchClick: () -> Unit,
    onFilterClick: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        SearchBar(
            query = searchQuery,
            onQueryChange = onSearchQueryChange,
            onSearch = onSearchClick,
            placeholder = "알바 검색",
            modifier = Modifier
                .weight(1f)
                .testTag("search_input")
        )
        
        Spacer(modifier = Modifier.width(8.dp))
        
        IconButton(
            onClick = onFilterClick,
            modifier = Modifier.testTag("filter_button")
        ) {
            Icon(
                imageVector = Icons.Default.Settings,
                contentDescription = "필터"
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
