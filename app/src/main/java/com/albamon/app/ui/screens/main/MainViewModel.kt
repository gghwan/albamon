package com.albamon.app.ui.screens.main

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
import java.net.URLEncoder
import javax.inject.Inject

data class MainUiState(
    val searchQuery: String = "",
    val selectedFilters: List<Filter> = emptyList(),
    val recommendedJobs: List<Job> = emptyList(),
    val isLoading: Boolean = false,
    val showWebView: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class MainViewModel @Inject constructor() : ViewModel() {
    
    private val _uiState = MutableStateFlow(MainUiState())
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()
    
    init {
        loadRecommendedJobs()
    }
    
    fun updateSearchQuery(query: String) {
        _uiState.value = _uiState.value.copy(searchQuery = query)
    }
    
    fun performSearch() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                error = null
            )
            
            try {
                // 실제로는 여기서 검색 API를 호출하거나 WebView URL을 구성
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    showWebView = true
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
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
    }
    
    fun buildSearchUrl(): String {
        val baseUrl = "https://m.albamon.com"
        val query = _uiState.value.searchQuery
        val filters = _uiState.value.selectedFilters
        
        return if (query.isNotEmpty()) {
            val encodedQuery = URLEncoder.encode(query, "UTF-8")
            "$baseUrl/search?keyword=$encodedQuery"
        } else {
            baseUrl
        }
    }
    
    private fun loadRecommendedJobs() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            
            try {
                // 실제로는 여기서 API 호출
                val jobs = SampleData.sampleJobs
                _uiState.value = _uiState.value.copy(
                    recommendedJobs = jobs,
                    isLoading = false
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message
                )
            }
        }
    }
    
    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}
