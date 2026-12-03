package com.example.applouaraya.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.applouaraya.data.remote.ExternalApiService
import com.example.applouaraya.data.remote.ExternalRetrofitInstance
import com.example.applouaraya.model.PostExterno
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ApiExternaUiState(
    val isLoading: Boolean = false,
    val posts: List<PostExterno> = emptyList(),
    val errorMessage: String? = null
)

class ApiExternaViewModel(
    private val apiService: ExternalApiService = ExternalRetrofitInstance.api
) : ViewModel() {

    private val _uiState = MutableStateFlow(ApiExternaUiState(isLoading = true))
    val uiState: StateFlow<ApiExternaUiState> = _uiState.asStateFlow()

    init {
        cargarPosts()
    }

    fun cargarPosts() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            try {
                val resultado = apiService.getPosts().take(10)
                _uiState.update {
                    it.copy(isLoading = false, posts = resultado, errorMessage = null)
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = "No se pudo cargar la API externa: ${e.message ?: "error de red"}"
                    )
                }
            }
        }
    }
}