package com.example.mystudyapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.mystudyapp.data.model.Video
import com.example.mystudyapp.data.model.VideoCategory
import com.example.mystudyapp.data.model.VideoLevel
import com.example.mystudyapp.data.repository.VideoRepository
import com.example.mystudyapp.data.repository.VideoRepositoryImpl
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

sealed interface VideoContentState {
    data object Loading : VideoContentState
    data class Success(val videos: List<Video>) : VideoContentState
    data object Empty : VideoContentState
    data class Error(val message: String) : VideoContentState
}

data class VideoUiState(
    val searchQuery: String = "",
    val selectedCategory: VideoCategory? = null,
    val selectedLevel: VideoLevel? = null,
    val allVideos: List<Video> = emptyList(),
    val contentState: VideoContentState = VideoContentState.Loading
)

class VideoViewModel(
    private val videoRepository: VideoRepository = VideoRepositoryImpl()
) : ViewModel() {

    private val _uiState = MutableStateFlow(VideoUiState())
    val uiState: StateFlow<VideoUiState> = _uiState.asStateFlow()

    init {
        loadVideos()
    }

    fun loadVideos() {
        _uiState.update { it.copy(contentState = VideoContentState.Loading) }
        viewModelScope.launch {
            videoRepository.getVideos().collect { result ->
                result.fold(
                    onSuccess = { videos ->
                        _uiState.update { current ->
                            val updated = current.copy(allVideos = videos)
                            updated.copy(contentState = resolveContentState(updated))
                        }
                    },
                    onFailure = { error ->
                        _uiState.update { current ->
                            current.copy(
                                contentState = VideoContentState.Error(
                                    error.localizedMessage ?: "Không thể tải danh sách video."
                                )
                            )
                        }
                    }
                )
            }
        }
    }

    fun onSearchQueryChange(query: String) {
        _uiState.update { current ->
            val updated = current.copy(searchQuery = query)
            updated.copy(contentState = resolveContentState(updated))
        }
    }

    fun onSelectCategory(category: VideoCategory?) {
        _uiState.update { current ->
            val updated = current.copy(selectedCategory = category)
            updated.copy(contentState = resolveContentState(updated))
        }
    }

    fun onSelectLevel(level: VideoLevel?) {
        _uiState.update { current ->
            val updated = current.copy(selectedLevel = level)
            updated.copy(contentState = resolveContentState(updated))
        }
    }

    fun clearFilters() {
        _uiState.update { current ->
            val updated = current.copy(
                searchQuery = "",
                selectedCategory = null,
                selectedLevel = null
            )
            updated.copy(contentState = resolveContentState(updated))
        }
    }

    private fun resolveContentState(state: VideoUiState): VideoContentState {
        if (state.allVideos.isEmpty()) {
            return VideoContentState.Empty
        }
        val query = state.searchQuery.trim().lowercase()
        val filtered = state.allVideos.filter { video ->
            val matchesCategory = state.selectedCategory == null || video.category == state.selectedCategory
            val matchesLevel = state.selectedLevel == null || video.level == state.selectedLevel
            val matchesQuery = query.isEmpty() ||
                video.titleVi.lowercase().contains(query) ||
                video.title.lowercase().contains(query) ||
                video.descriptionVi.lowercase().contains(query) ||
                video.description.lowercase().contains(query) ||
                video.category.labelVi.lowercase().contains(query)
            matchesCategory && matchesLevel && matchesQuery
        }
        return if (filtered.isEmpty()) {
            VideoContentState.Empty
        } else {
            VideoContentState.Success(filtered)
        }
    }
}

class VideoViewModelFactory(
    private val videoRepository: VideoRepository = VideoRepositoryImpl()
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return VideoViewModel(videoRepository) as T
    }
}
