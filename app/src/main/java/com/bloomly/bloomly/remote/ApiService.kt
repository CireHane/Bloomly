package com.bloomly.bloomly.remote

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {

    @GET("products")
    suspend fun getPopular(
        @Query("limit") limit : Int = -1
    ) : ProductsDto

    @GET("products")
    suspend fun getProducts(
        @Query("search") search: String = ""
    ) : ProductsDto

    @GET("products/{id}")
    suspend fun getProductById(
        @Path("id") productId : String
    ) : ProductsDto
}