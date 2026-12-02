package com.example.mystudyapp.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.mystudyapp.data.local.DictionaryLocalStore
import com.example.mystudyapp.data.model.DictionaryResult
import com.example.mystudyapp.data.model.TranscriptSegment
import com.example.mystudyapp.data.model.Video
import com.example.mystudyapp.data.repository.DictionaryRepository
import com.example.mystudyapp.data.repository.DictionaryRepositoryImpl
import com.example.mystudyapp.data.repository.VideoRepository
import com.example.mystudyapp.data.repository.VideoRepositoryImpl
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class SubtitleMode(val label: String) {
    ENGLISH_ONLY("Chỉ tiếng Anh"),
    VIETNAMESE_ONLY("Chỉ tiếng Việt"),
    BILINGUAL("Song ngữ")
}

data class SubtitleSettings(
    val showEnglish: Boolean = true,
    val showVietnamese: Boolean = true
) {
    val activeMode: SubtitleMode?
        get() = when {
            showEnglish && showVietnamese -> SubtitleMode.BILINGUAL
            showEnglish -> SubtitleMode.ENGLISH_ONLY
            showVietnamese -> SubtitleMode.VIETNAMESE_ONLY
            else -> null
        }
}

sealed interface VideoDetailUiState {
    data object Loading : VideoDetailUiState
    data class Success(val video: Video) : VideoDetailUiState
    data class Error(val message: String) : VideoDetailUiState
}

sealed interface WordLookupState {
    data object Hidden : WordLookupState
    data class Loading(val word: String) : WordLookupState
    data class Success(
        val word: String,
        val result: DictionaryResult,
        val isFavorite: Boolean
    ) : WordLookupState
    data class Error(val word: String, val message: String) : WordLookupState
}

fun findActiveTranscriptSegment(
    segments: List<TranscriptSegment>,
    positionMs: Long
): TranscriptSegment? {
    if (segments.isEmpty() || positionMs < 0L) return null
    return segments.firstOrNull { segment ->
        positionMs >= segment.startTime && positionMs < segment.endTime
    }
}

fun cleanLookupWord(rawWord: String): String {
    return rawWord.trim()
        .trim { !it.isLetter() }
        .lowercase()
}

class VideoPlayerViewModel(
    private val videoId: String,
    private val videoRepository: VideoRepository = VideoRepositoryImpl(),
    private val dictionaryRepository: DictionaryRepository = DictionaryRepositoryImpl()
) : ViewModel() {

    private val _uiState = MutableStateFlow<VideoDetailUiState>(VideoDetailUiState.Loading)
    val uiState: StateFlow<VideoDetailUiState> = _uiState.asStateFlow()

    private val _subtitleSettings = MutableStateFlow(SubtitleSettings())
    val subtitleSettings: StateFlow<SubtitleSettings> = _subtitleSettings.asStateFlow()

    private val _wordLookupState = MutableStateFlow<WordLookupState>(WordLookupState.Hidden)
    val wordLookupState: StateFlow<WordLookupState> = _wordLookupState.asStateFlow()

    private var lookupJob: Job? = null

    init {
        loadVideoDetail()
    }

    fun loadVideoDetail() {
        if (videoId.isBlank()) {
            _uiState.value = VideoDetailUiState.Error("Mã video không hợp lệ.")
            return
        }

        _uiState.value = VideoDetailUiState.Loading
        viewModelScope.launch {
            videoRepository.getVideoById(videoId).collect { result ->
                result.fold(
                    onSuccess = { video ->
                        if (video == null) {
                            _uiState.value = VideoDetailUiState.Error("Không tìm thấy video yêu cầu.")
                        } else {
                            _uiState.value = VideoDetailUiState.Success(video)
                        }
                    },
                    onFailure = { error ->
                        _uiState.value = VideoDetailUiState.Error(
                            error.localizedMessage ?: "Không thể tải thông tin video."
                        )
                    }
                )
            }
        }
    }

    fun setSubtitleMode(mode: SubtitleMode) {
        _subtitleSettings.value = when (mode) {
            SubtitleMode.ENGLISH_ONLY -> SubtitleSettings(showEnglish = true, showVietnamese = false)
            SubtitleMode.VIETNAMESE_ONLY -> SubtitleSettings(showEnglish = false, showVietnamese = true)
            SubtitleMode.BILINGUAL -> SubtitleSettings(showEnglish = true, showVietnamese = true)
        }
    }

    fun toggleEnglishSubtitle() {
        _subtitleSettings.update { it.copy(showEnglish = !it.showEnglish) }
    }

    fun toggleVietnameseSubtitle() {
        _subtitleSettings.update { it.copy(showVietnamese = !it.showVietnamese) }
    }

    fun lookupWord(rawWord: String) {
        val clean = cleanLookupWord(rawWord)
        if (clean.isBlank()) return

        lookupJob?.cancel()
        _wordLookupState.value = WordLookupState.Loading(clean)

        lookupJob = viewModelScope.launch {
            dictionaryRepository.lookupWord(clean).collect { result ->
                result.fold(
                    onSuccess = { dictResult ->
                        dictionaryRepository.addSearchHistory(clean)
                        _wordLookupState.value = WordLookupState.Success(
                            word = dictResult.word,
                            result = dictResult,
                            isFavorite = dictionaryRepository.isFavorite(clean)
                        )
                    },
                    onFailure = { error ->
                        _wordLookupState.value = WordLookupState.Error(
                            word = clean,
                            message = error.localizedMessage
                                ?: "Không tìm thấy nghĩa cho từ '$clean'."
                        )
                    }
                )
            }
        }
    }

    fun toggleFavoriteWord(word: String) {
        val current = _wordLookupState.value
        if (current is WordLookupState.Success) {
            val isNowFav = dictionaryRepository.toggleFavorite(word)
            _wordLookupState.value = current.copy(isFavorite = isNowFav)
        }
    }

    fun dismissWordLookup() {
        lookupJob?.cancel()
        _wordLookupState.value = WordLookupState.Hidden
    }
}

class VideoPlayerViewModelFactory(
    private val videoId: String,
    private val context: Context? = null,
    private val videoRepository: VideoRepository = VideoRepositoryImpl()
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val dictionaryRepository = DictionaryRepositoryImpl(
            localStore = DictionaryLocalStore(context)
        )
        return VideoPlayerViewModel(videoId, videoRepository, dictionaryRepository) as T
    }
}
