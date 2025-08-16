package com.albamon.app.ui.screens.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.albamon.app.data.model.Filter
import com.albamon.app.data.model.Job
import com.albamon.app.data.model.SampleData
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SearchUiState(
    val searchQuery: String = "",
    val selectedFilters: List<Filter> = emptyList(),
    val searchResults: List<Job> = emptyList(),
    val isLoading: Boolean = false,
    val isLoadingMore: Boolean = false,
    val error: String? = null,
    val hasMore: Boolean = true,
    val currentPage: Int = 0
)

@HiltViewModel
class SearchViewModel @Inject constructor() : ViewModel() {
    
    private val _uiState = MutableStateFlow(SearchUiState())
    val uiState: StateFlow<SearchUiState> = _uiState.asStateFlow()
    
    fun updateSearchQuery(query: String) {
        _uiState.value = _uiState.value.copy(searchQuery = query)
    }
    
    fun performSearch() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                error = null,
                currentPage = 0
            )
            
            try {
                // 실제로는 여기서 검색 API 호출
                val results = searchJobs(
                    query = _uiState.value.searchQuery,
                    filters = _uiState.value.selectedFilters,
                    page = 0
                )
                
                _uiState.value = _uiState.value.copy(
                    searchResults = results,
                    isLoading = false,
                    hasMore = results.size >= 10 // 페이지당 10개씩 가정
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message
                )
            }
        }
    }
    
    fun loadMore() {
        if (_uiState.value.isLoadingMore || !_uiState.value.hasMore) return
        
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoadingMore = true)
            
            try {
                val nextPage = _uiState.value.currentPage + 1
                val moreResults = searchJobs(
                    query = _uiState.value.searchQuery,
                    filters = _uiState.value.selectedFilters,
                    page = nextPage
                )
                
                _uiState.value = _uiState.value.copy(
                    searchResults = _uiState.value.searchResults + moreResults,
                    isLoadingMore = false,
                    currentPage = nextPage,
                    hasMore = moreResults.size >= 10
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoadingMore = false,
                    error = e.message
                )
            }
        }
    }
    
    fun toggleFilter(filter: Filter) {
        val currentFilters = _uiState.value.selectedFilters.toMutableList()
        val existingIndex = currentFilters.indexOfFirst { it.id == filter.id }
        
        if (existingIndex >= 0) {
            currentFilters.removeAt(existingIndex)
        } else {
            currentFilters.add(filter.copy(isSelected = true))
        }
        
        _uiState.value = _uiState.value.copy(selectedFilters = currentFilters)
        
        // 필터 변경 시 자동으로 재검색
        if (_uiState.value.searchQuery.isNotEmpty()) {
            performSearch()
        }
    }
    
    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
    
    private suspend fun searchJobs(
        query: String,
        filters: List<Filter>,
        page: Int
    ): List<Job> {
        // 실제로는 여기서 API 호출
        // 현재는 샘플 데이터로 필터링
        return SampleData.sampleJobs.filter { job ->
            val matchesQuery = if (query.isEmpty()) true else {
                job.title.contains(query, ignoreCase = true) ||
                job.company.contains(query, ignoreCase = true) ||
                job.location.contains(query, ignoreCase = true)
            }
            
            val matchesFilters = if (filters.isEmpty()) true else {
                filters.any { filter ->
                    when (filter.name) {
                        "서울" -> job.location.contains("서울")
                        "경기" -> job.location.contains("경기")
                        "인천" -> job.location.contains("인천")
                        "카페" -> job.title.contains("카페") || job.company.contains("카페")
                        "편의점" -> job.title.contains("편의점") || job.company.contains("편의점")
                        "배달" -> job.title.contains("배달") || job.company.contains("배달")
                        else -> true
                    }
                }
            }
            
            matchesQuery && matchesFilters
        }
    }
}
