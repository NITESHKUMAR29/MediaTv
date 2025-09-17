package com.example.mediatv.api

import com.example.mediatv.models.VideoResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface MediaAPi {
    @GET("/videos/popular")
    suspend fun getPopularVideos(@Query("page") page: Int,@Query("per_page") perPage: Int): VideoResponse
}