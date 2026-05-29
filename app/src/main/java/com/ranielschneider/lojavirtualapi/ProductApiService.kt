package com.ranielschneider.lojavirtualapi

import retrofit2.http.GET

interface ProductApiService {

    @GET("products")
    suspend fun getProducts(): ProductResponse

}