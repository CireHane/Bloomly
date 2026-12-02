package com.bloomly.bloomly.category.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bloomly.bloomly.data.CategoryRepository
import com.bloomly.bloomly.data.HomeRepository
import com.bloomly.bloomly.data.Item
import com.bloomly.bloomly.data.Profile
import com.bloomly.bloomly.data.ProfileRepository
import com.bloomly.bloomly.home.HomeUiState
import com.bloomly.bloomly.profile.ProfileUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CategorySearchViewModel @Inject constructor(
    private val repository: CategoryRepository
): ViewModel() {

    private val _uiState = MutableStateFlow(
        CategorySearchUiState(
            isLoading = true,
            items = listOf()
        )
    )
    val uiState: StateFlow<CategorySearchUiState> = _uiState.asStateFlow()

    fun onFilterChange(changes : Int){
        _uiState.update { it.copy(filter = changes) }
        refresh()
    }

    fun onPromoChange(change : Boolean){
        _uiState.update { it.copy(promo = change) }
        refresh()
    }

    fun onSortChange(change : Int){
        _uiState.update { it.copy(sort = change) }
        refresh()
    }

    init{
        refresh()
    }

    fun refresh(){
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }

            var result : Result<List<Item>>
            if(_uiState.value.filter == 0)
                result = runCatching { repository.getBuket() }
            else if(_uiState.value.filter == 1)
                result = runCatching { repository.getUang() }
            else if(_uiState.value.filter == 2)
                result = runCatching { repository.getHamper() }
            else if(_uiState.value.promo)
                result = runCatching { repository.getPromo() }
            else
                result = runCatching { repository.getPopular() }

            result
                .onSuccess { items ->
                    if(_uiState.value.sort == 1)
                        _uiState.update { it.copy(isLoading = false, items = items.sortedBy { it.price }) }
                    else
                        _uiState.update { it.copy(isLoading = false, items = items) }
                }
                .onFailure { error ->
                    _uiState.update { it.copy(isLoading = false, errorMessage = error.message) }
                }
        }
    }
}