package com.albamon.app.ui.screens.webview

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class WebViewUiState(
    val currentUrl: String = "",
    val title: String = "",
    val isLoading: Boolean = false,
    val error: String? = null,
    val canGoBack: Boolean = false,
    val canGoForward: Boolean = false
)

@HiltViewModel
class WebViewViewModel @Inject constructor() : ViewModel() {
    
    private val _uiState = MutableStateFlow(WebViewUiState())
    val uiState: StateFlow<WebViewUiState> = _uiState.asStateFlow()
    
    fun loadUrl(url: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                currentUrl = url,
                isLoading = true,
                error = null
            )
        }
    }
    
    fun setLoading(isLoading: Boolean) {
        _uiState.value = _uiState.value.copy(isLoading = isLoading)
    }
    
    fun setTitle(title: String) {
        _uiState.value = _uiState.value.copy(title = title)
    }
    
    fun setError(error: String) {
        _uiState.value = _uiState.value.copy(
            error = error,
            isLoading = false
        )
    }
    
    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
    
    fun updateNavigationState(canGoBack: Boolean, canGoForward: Boolean) {
        _uiState.value = _uiState.value.copy(
            canGoBack = canGoBack,
            canGoForward = canGoForward
        )
    }
}
