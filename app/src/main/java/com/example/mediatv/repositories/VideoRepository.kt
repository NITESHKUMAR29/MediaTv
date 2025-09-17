package com.example.mediatv.repositories


import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.liveData
import com.example.mediatv.api.MediaAPi
import com.example.mediatv.pagingSource.VideoPagingSource
import javax.inject.Inject

class VideoRepository @Inject constructor(private val apiService: MediaAPi) {
    fun getPopularVideos() =
        Pager(
            config = PagingConfig(pageSize = 10, maxSize = 100),
            pagingSourceFactory = { VideoPagingSource(apiService) }).liveData
}