package com.example.mediatv.viewModels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.example.mediatv.repositories.VideoRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class VideoViewModels @Inject constructor(private val videoRepository: VideoRepository) : ViewModel() {
    val videos = videoRepository.getPopularVideos().cachedIn(viewModelScope)

}