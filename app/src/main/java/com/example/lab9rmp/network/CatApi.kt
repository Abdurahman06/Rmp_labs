package com.example.lab9rmp.network

import com.example.lab9rmp.model.Cat
import retrofit2.http.GET
import retrofit2.http.Query

interface CatApi {
    @GET("v1/images/search")
    suspend fun getCats(
        @Query("limit") limit: Int = 10
    ): List<Cat>
}
