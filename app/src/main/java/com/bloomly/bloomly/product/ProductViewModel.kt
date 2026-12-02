package com.bloomly.bloomly.product

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bloomly.bloomly.data.HomeRepository
import com.bloomly.bloomly.data.ProductsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.text.orEmpty

@HiltViewModel
class ProductViewModel @Inject constructor(
    private val repository: ProductsRepository,
    savedStateHandle: SavedStateHandle
): ViewModel() {
    private val productId: String = savedStateHandle.get<String>("id").orEmpty()
    private var loadedJob: Job? = null
    private val _uiState = MutableStateFlow(
        ProductUiState(
            id = productId,
            isLoading = true,
        )
    )
    val uiState: StateFlow<ProductUiState> = _uiState.asStateFlow()

    init{
        refresh()
    }

    fun refresh(){
        loadedJob?.cancel()
        loadedJob = viewModelScope.launch {
            _uiState.update { it.copy(isLoading = false, item = repository.getItem(productId), errorMessage = null) }
        }
    }
}