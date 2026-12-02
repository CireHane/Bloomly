package com.bloomly.bloomly.cart

import com.bloomly.bloomly.data.Item

data class CartUiState (
    val isLoading : Boolean = false,
    val popularItems : List<Item>,
    val errorMessage : String? = null
) {
}