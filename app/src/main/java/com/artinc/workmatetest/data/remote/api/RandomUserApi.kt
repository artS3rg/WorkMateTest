package com.artinc.workmatetest.data.remote.api

import com.artinc.workmatetest.data.remote.dto.ApiResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface RandomUserApi {
    @GET("api/")
    suspend fun getRandomUser(
        @Query("gender") gender: String? = null,
        @Query("nat") nationality: String? = null
    ): ApiResponse
}

