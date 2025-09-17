package com.example.mediatv.models

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class VideoFile(
    @SerializedName("file_type")
    @Expose
    val fileType: String? = null,

    @SerializedName("fps")
    @Expose
    val fps: Double? = null,

    @SerializedName("height")
    @Expose
    val height: Int? = null,

    @SerializedName("id")
    @Expose
    val id: Int? = null,

    @SerializedName("link")
    @Expose
    val link: String? = null,

    @SerializedName("quality")
    @Expose
    val quality: String? = null,

    @SerializedName("size")
    @Expose
    val size: Int? = null,

    @SerializedName("width")
    @Expose
    val width: Int? = null
)