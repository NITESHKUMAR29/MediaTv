package com.example.mediatv.pagingSource

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.mediatv.api.MediaAPi
import com.example.mediatv.models.Video

class VideoPagingSource(private val apiService: MediaAPi) : PagingSource<Int, Video>() {
    override fun getRefreshKey(state: PagingState<Int, Video>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            val anchorPage = state.closestPageToPosition(anchorPosition)
            anchorPage?.prevKey?.plus(1) ?: anchorPage?.nextKey?.minus(1)
        }

    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Video> {
        return try {
            val key = params.key ?: 1
            val response = apiService.getPopularVideos(key, 10)
            val videos = response.videos ?: emptyList()
            LoadResult.Page(
                data = videos, prevKey = if (key == 1) null else key - 1,
                nextKey = if (videos.isEmpty()) null else key + 1
            )

        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }
}