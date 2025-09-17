package com.example.mediatv.models

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class VideoPicture(
    @SerializedName("id")
    @Expose
    val id: Int? = null,

    @SerializedName("nr")
    @Expose
    val nr: Int? = null,

    @SerializedName("picture")
    @Expose
    val picture: String? = null
)
