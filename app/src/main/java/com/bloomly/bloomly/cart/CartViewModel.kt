package com.bloomly.bloomly.cart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bloomly.bloomly.data.HomeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CartViewModel @Inject constructor(
    private val repository: HomeRepository
): ViewModel() {

    private var loadedJob: Job? = null
    private val _uiState = MutableStateFlow(
        CartUiState(
            isLoading = true,
            popularItems = listOf()
        )
    )
    val uiState: StateFlow<CartUiState> = _uiState.asStateFlow()

    init{
        refresh()
    }

    fun refresh(){
        loadedJob?.cancel()
        loadedJob = viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }

            val result =  runCatching { repository.getPopular() }

            result
                .onSuccess { items ->
                    _uiState.update { it.copy(isLoading = false, popularItems = items) }
                }
                .onFailure { error ->
                    _uiState.update { it.copy(isLoading = false, errorMessage = error.message) }
                }
        }
    }
}