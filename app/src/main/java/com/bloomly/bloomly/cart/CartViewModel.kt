package com.bloomly.bloomly.cart

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bloomly.bloomly.data.CartRepository
import com.bloomly.bloomly.data.HomeRepository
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
class CartViewModel @Inject constructor(
    private val repository: CartRepository,
    savedStateHandle: SavedStateHandle
): ViewModel() {

    private val productId: String = savedStateHandle.get<String>("id").orEmpty()
    private var loadedJob: Job? = null
    private val _uiState = MutableStateFlow(
        CartUiState(
            isLoading = true,
            id = productId,
        )
    )
    val uiState: StateFlow<CartUiState> = _uiState.asStateFlow()

    init{
        refresh()
    }

    fun onPengirimChange(id: Int){
        _uiState.update { it.copy(pengiriman = id) }
    }

    fun onPaymentChange(id: Int){
        _uiState.update { it.copy(payment = id) }
    }

    fun refresh(){
        loadedJob?.cancel()
        loadedJob = viewModelScope.launch {
            _uiState.update { it.copy(isLoading = false, item = repository.getItem(productId), errorMessage = null) }
        }
    }
}