package com.bloomly.bloomly.cart

import com.bloomly.bloomly.data.Item

data class CartUiState (
    val isLoading : Boolean = false,
    val id : String,
    val item : Item? = null,
    val pengiriman : Int = 0,
    val payment : Int = 0,
    val errorMessage : String? = null
) {
}