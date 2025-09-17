package com.example.mediatv.models

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class VideoResponse(
    @SerializedName("next_page")
    @Expose
    val nextPage: String? = null,

    @SerializedName("page")
    @Expose
    val page: Int? = null,

    @SerializedName("per_page")
    @Expose
    val perPage: Int? = null,

    @SerializedName("total_results")
    @Expose
    val totalResults: Int? = null,

    @SerializedName("url")
    @Expose
    val url: String? = null,

    @SerializedName("videos")
    @Expose
    val videos: List<Video>? = null
)