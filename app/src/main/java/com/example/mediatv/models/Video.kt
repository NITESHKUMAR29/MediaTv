package com.example.mediatv.models

import androidx.recyclerview.widget.DiffUtil
import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

data class Video(
    @SerializedName("avg_color")
    @Expose
    val avgColor: Any? = null,

    @SerializedName("duration")
    @Expose
    val duration: Int? = null,

    @SerializedName("full_res")
    @Expose
    val fullRes: Any? = null,

    @SerializedName("height")
    @Expose
    val height: Int? = null,

    @SerializedName("id")
    @Expose
    val id: Int? = null,

    @SerializedName("image")
    @Expose
    val image: String? = null,

    @SerializedName("tags")
    @Expose
    val tags: List<Any>? = null,

    @SerializedName("url")
    @Expose
    val url: String? = null,

    @SerializedName("user")
    @Expose
    val user: User? = null,

    @SerializedName("video_files")
    @Expose
    val videoFiles: List<VideoFile>? = null,

    @SerializedName("video_pictures")
    @Expose
    val videoPictures: List<VideoPicture>? = null,

    @SerializedName("width")
    @Expose
    val width: Int? = null
) {
    companion object  : DiffUtil.ItemCallback<Video>() {
        override fun areItemsTheSame(oldItem: Video, newItem: Video): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Video, newItem: Video): Boolean {
            return oldItem == newItem
        }
    }
}