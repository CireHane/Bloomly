package com.bloomly.bloomly.remote

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ProductsDto (
    val total : Int = 0,
    val items : List<ProductDto> = emptyList()
)

@Serializable
data class ProductDto (
    val product_id : String? = "",
    val product_name: String? = "",
    val product_image : String? = "",
    val price : Int? = 0,
    val description : String? = "",
    val stock_qty : Int? = 0,
    val status : String? = "",
    val popularity : Int? = 0,
    val rating : Double? = 0.0,
    val rating_amount : Int? = 1,
)