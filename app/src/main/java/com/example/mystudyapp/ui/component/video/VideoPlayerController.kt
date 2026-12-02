package com.example.mystudyapp.ui.component.video

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import androidx.media3.common.MediaItem
import androidx.media3.common.PlaybackException
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.PlayerConstants
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

enum class VideoPlaybackStatus {
    LOADING,
    READY,
    ERROR,
    NO_NETWORK
}

data class VideoPlayerState(
    val status: VideoPlaybackStatus = VideoPlaybackStatus.LOADING,
    val isPlaying: Boolean = false,
    val currentPositionMs: Long = 0L,
    val durationMs: Long = 0L,
    val playbackSpeed: Float = 1.0f,
    val isFullscreen: Boolean = false,
    val isReplayingSegment: Boolean = false,
    val youtubeVideoId: String? = null,
    val errorMessage: String? = null
)

class VideoPlayerController(context: Context) {

    private val appContext = context.applicationContext
    val exoPlayer: ExoPlayer = ExoPlayer.Builder(appContext).build()

    private val _playerState = MutableStateFlow(VideoPlayerState())
    val playerState: StateFlow<VideoPlayerState> = _playerState.asStateFlow()

    private var currentVideoUrl: String = ""
    private var youTubePlayer: YouTubePlayer? = null
    private var replayTargetEndMs: Long? = null
    private var isReleased: Boolean = false

    private val playerListener = object : Player.Listener {
        override fun onPlaybackStateChanged(playbackState: Int) {
            if (_playerState.value.youtubeVideoId != null) return
            when (playbackState) {
                Player.STATE_BUFFERING -> {
                    _playerState.update {
                        it.copy(
                            status = VideoPlaybackStatus.LOADING,
                            errorMessage = null
                        )
                    }
                }
                Player.STATE_READY -> {
                    val totalDuration = exoPlayer.duration.coerceAtLeast(0L)
                    _playerState.update {
                        it.copy(
                            status = VideoPlaybackStatus.READY,
                            durationMs = totalDuration,
                            currentPositionMs = exoPlayer.currentPosition.coerceAtLeast(0L),
                            errorMessage = null
                        )
                    }
                }
                Player.STATE_ENDED -> {
                    _playerState.update {
                        it.copy(
                            status = VideoPlaybackStatus.READY,
                            isPlaying = false,
                            currentPositionMs = exoPlayer.duration.coerceAtLeast(0L)
                        )
                    }
                }
                Player.STATE_IDLE -> Unit
            }
        }

        override fun onIsPlayingChanged(isPlaying: Boolean) {
            if (_playerState.value.youtubeVideoId != null) return
            _playerState.update { it.copy(isPlaying = isPlaying) }
        }

        override fun onPlayerError(error: PlaybackException) {
            if (_playerState.value.youtubeVideoId != null) return
            val offline = !hasNetworkConnection()
            _playerState.update {
                it.copy(
                    status = if (offline) VideoPlaybackStatus.NO_NETWORK else VideoPlaybackStatus.ERROR,
                    isPlaying = false,
                    errorMessage = if (offline) {
                        "Không có kết nối mạng. Vui lòng kiểm tra lại Internet."
                    } else {
                        "Không thể phát video này. Vui lòng thử lại sau."
                    }
                )
            }
        }
    }

    init {
        exoPlayer.addListener(playerListener)
    }

    fun prepare(videoUrl: String) {
        if (isReleased) return
        currentVideoUrl = videoUrl.trim()

        if (currentVideoUrl.isBlank()) {
            _playerState.update {
                it.copy(
                    status = VideoPlaybackStatus.ERROR,
                    isPlaying = false,
                    youtubeVideoId = null,
                    errorMessage = "Video chưa có đường dẫn phát hợp lệ."
                )
            }
            return
        }

        val isRemoteUrl = currentVideoUrl.startsWith("http://", ignoreCase = true) ||
            currentVideoUrl.startsWith("https://", ignoreCase = true)

        if (isRemoteUrl && !hasNetworkConnection()) {
            _playerState.update {
                it.copy(
                    status = VideoPlaybackStatus.NO_NETWORK,
                    isPlaying = false,
                    errorMessage = "Không có kết nối mạng. Vui lòng kiểm tra Wi-Fi hoặc dữ liệu di động."
                )
            }
            return
        }

        val ytId = extractYouTubeVideoId(currentVideoUrl)
        if (ytId != null) {
            exoPlayer.stop()
            _playerState.update {
                it.copy(
                    status = VideoPlaybackStatus.LOADING,
                    youtubeVideoId = ytId,
                    errorMessage = null,
                    currentPositionMs = 0L,
                    isPlaying = false
                )
            }
            youTubePlayer?.let { player ->
                player.loadVideo(ytId, 0f)
                player.setPlaybackRate(toYouTubeRate(_playerState.value.playbackSpeed))
            }
            return
        }

        _playerState.update {
            it.copy(
                status = VideoPlaybackStatus.LOADING,
                youtubeVideoId = null,
                errorMessage = null,
                currentPositionMs = 0L
            )
        }

        exoPlayer.setMediaItem(MediaItem.fromUri(currentVideoUrl))
        exoPlayer.setPlaybackSpeed(_playerState.value.playbackSpeed)
        exoPlayer.prepare()
        exoPlayer.playWhenReady = true
    }

    fun attachYouTubePlayer(player: YouTubePlayer) {
        if (isReleased) return
        youTubePlayer = player
        val ytId = _playerState.value.youtubeVideoId
        if (!ytId.isNullOrBlank()) {
            val startSeconds = (_playerState.value.currentPositionMs / 1000f).coerceAtLeast(0f)
            player.loadVideo(ytId, startSeconds)
            player.setPlaybackRate(toYouTubeRate(_playerState.value.playbackSpeed))
        }
    }

    fun detachYouTubePlayer() {
        youTubePlayer = null
    }

    fun onYouTubeStateChange(state: PlayerConstants.PlayerState) {
        if (isReleased) return
        when (state) {
            PlayerConstants.PlayerState.BUFFERING -> {
                _playerState.update { it.copy(status = VideoPlaybackStatus.LOADING) }
            }
            PlayerConstants.PlayerState.PLAYING -> {
                _playerState.update {
                    it.copy(
                        status = VideoPlaybackStatus.READY,
                        isPlaying = true,
                        errorMessage = null
                    )
                }
            }
            PlayerConstants.PlayerState.PAUSED,
            PlayerConstants.PlayerState.VIDEO_CUED -> {
                _playerState.update {
                    it.copy(
                        status = VideoPlaybackStatus.READY,
                        isPlaying = false,
                        errorMessage = null
                    )
                }
            }
            PlayerConstants.PlayerState.ENDED -> {
                _playerState.update {
                    it.copy(
                        status = VideoPlaybackStatus.READY,
                        isPlaying = false
                    )
                }
            }
            PlayerConstants.PlayerState.UNSTARTED,
            PlayerConstants.PlayerState.UNKNOWN -> Unit
        }
    }

    fun onYouTubeCurrentSecond(second: Float) {
        if (isReleased) return
        val ms = (second * 1000L).toLong().coerceAtLeast(0L)
        _playerState.update { it.copy(currentPositionMs = ms) }
        checkReplayBounds(ms)
    }

    fun onYouTubeDuration(durationSeconds: Float) {
        if (isReleased) return
        val ms = (durationSeconds * 1000L).toLong().coerceAtLeast(0L)
        if (ms > 0L) {
            _playerState.update { it.copy(durationMs = ms) }
        }
    }

    fun onYouTubeError(error: PlayerConstants.PlayerError) {
        if (isReleased) return
        val offline = !hasNetworkConnection()
        _playerState.update {
            it.copy(
                status = if (offline) VideoPlaybackStatus.NO_NETWORK else VideoPlaybackStatus.ERROR,
                isPlaying = false,
                errorMessage = if (offline) {
                    "Không có kết nối mạng. Vui lòng kiểm tra lại Internet."
                } else {
                    "Không thể phát video YouTube ($error). Vui lòng thử lại sau."
                }
            )
        }
    }

    fun retry() {
        prepare(currentVideoUrl)
    }

    fun play() {
        if (isReleased) return
        if (_playerState.value.youtubeVideoId != null) {
            youTubePlayer?.play()
            return
        }
        if (exoPlayer.playbackState == Player.STATE_ENDED) {
            exoPlayer.seekTo(0L)
        }
        exoPlayer.playWhenReady = true
        exoPlayer.play()
    }

    fun replaySegment(startTimeMs: Long, endTimeMs: Long) {
        if (isReleased || endTimeMs <= startTimeMs) return
        seekTo(startTimeMs)
        replayTargetEndMs = endTimeMs
        _playerState.update { it.copy(isReplayingSegment = true) }
        play()
    }

    fun togglePlayPause() {
        if (isReleased) return
        if (_playerState.value.youtubeVideoId != null) {
            val yt = youTubePlayer ?: return
            if (_playerState.value.isPlaying) {
                replayTargetEndMs = null
                _playerState.update { it.copy(isReplayingSegment = false) }
                yt.pause()
            } else {
                yt.play()
            }
            return
        }

        if (exoPlayer.playbackState == Player.STATE_ENDED) {
            exoPlayer.seekTo(0L)
            exoPlayer.playWhenReady = true
            exoPlayer.play()
            return
        }
        if (exoPlayer.isPlaying) {
            replayTargetEndMs = null
            _playerState.update { it.copy(isReplayingSegment = false) }
            exoPlayer.pause()
        } else {
            exoPlayer.playWhenReady = true
            exoPlayer.play()
        }
    }

    fun pause() {
        if (isReleased) return
        replayTargetEndMs = null
        _playerState.update { it.copy(isReplayingSegment = false) }
        if (_playerState.value.youtubeVideoId != null) {
            youTubePlayer?.pause()
            _playerState.update { it.copy(isPlaying = false) }
            return
        }
        exoPlayer.playWhenReady = false
        exoPlayer.pause()
    }

    fun onHostPause() {
        pause()
    }

    fun seekTo(positionMs: Long) {
        if (isReleased) return
        replayTargetEndMs = null
        _playerState.update { it.copy(isReplayingSegment = false) }
        if (_playerState.value.youtubeVideoId != null) {
            val maxDur = _playerState.value.durationMs
            val target = if (maxDur > 0L) positionMs.coerceIn(0L, maxDur) else positionMs.coerceAtLeast(0L)
            youTubePlayer?.seekTo(target / 1000f)
            _playerState.update { it.copy(currentPositionMs = target) }
            return
        }
        val maxDuration = exoPlayer.duration.coerceAtLeast(0L)
        val target = if (maxDuration > 0L) positionMs.coerceIn(0L, maxDuration) else positionMs.coerceAtLeast(0L)
        exoPlayer.seekTo(target)
        _playerState.update { it.copy(currentPositionMs = target) }
    }

    fun seekBackward10s() {
        val basePos = if (_playerState.value.youtubeVideoId != null) {
            _playerState.value.currentPositionMs
        } else {
            exoPlayer.currentPosition
        }
        seekTo(basePos - 10_000L)
    }

    fun seekForward10s() {
        val basePos = if (_playerState.value.youtubeVideoId != null) {
            _playerState.value.currentPositionMs
        } else {
            exoPlayer.currentPosition
        }
        seekTo(basePos + 10_000L)
    }

    fun setPlaybackSpeed(speed: Float) {
        if (isReleased) return
        if (_playerState.value.youtubeVideoId != null) {
            youTubePlayer?.setPlaybackRate(toYouTubeRate(speed))
        } else {
            exoPlayer.setPlaybackSpeed(speed)
        }
        _playerState.update { it.copy(playbackSpeed = speed) }
    }

    fun setFullscreen(fullscreen: Boolean) {
        _playerState.update { it.copy(isFullscreen = fullscreen) }
    }

    fun syncPosition() {
        if (isReleased || _playerState.value.youtubeVideoId != null) return
        val pos = exoPlayer.currentPosition.coerceAtLeast(0L)
        val dur = exoPlayer.duration.coerceAtLeast(0L)
        _playerState.update {
            it.copy(
                currentPositionMs = pos,
                durationMs = if (dur > 0L) dur else it.durationMs
            )
        }
        checkReplayBounds(pos)
    }

    private fun checkReplayBounds(posMs: Long) {
        val targetEnd = replayTargetEndMs ?: return
        if (posMs >= targetEnd) {
            replayTargetEndMs = null
            pause()
        }
    }

    fun release() {
        if (isReleased) return
        isReleased = true
        youTubePlayer = null
        exoPlayer.removeListener(playerListener)
        exoPlayer.release()
    }

    private fun toYouTubeRate(speed: Float): PlayerConstants.PlaybackRate {
        return when {
            speed <= 0.5f -> PlayerConstants.PlaybackRate.RATE_0_5
            speed <= 0.75f -> PlayerConstants.PlaybackRate.RATE_0_75
            speed <= 1.0f -> PlayerConstants.PlaybackRate.RATE_1
            speed <= 1.25f -> PlayerConstants.PlaybackRate.RATE_1_25
            else -> PlayerConstants.PlaybackRate.RATE_1_5
        }
    }

    private fun hasNetworkConnection(): Boolean {
        val cm = appContext.getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager
            ?: return false
        val network = cm.activeNetwork ?: return false
        val capabilities = cm.getNetworkCapabilities(network) ?: return false
        return capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
    }
}

fun extractYouTubeVideoId(url: String): String? {
    val trimmed = url.trim()
    if (trimmed.isBlank()) return null
    val patterns = listOf(
        Regex("(?:youtube\\.com/watch\\?.*v=|youtu\\.be/|youtube\\.com/embed/|youtube\\.com/shorts/)([A-Za-z0-9_-]{11})")
    )
    for (regex in patterns) {
        val match = regex.find(trimmed)
        if (match != null) {
            return match.groupValues[1]
        }
    }
    return null
}

fun formatVideoDurationMs(ms: Long): String {
    val totalSeconds = (ms.coerceAtLeast(0L) / 1000L).toInt()
    val hours = totalSeconds / 3600
    val minutes = (totalSeconds % 3600) / 60
    val seconds = totalSeconds % 60
    return if (hours > 0) {
        "%d:%02d:%02d".format(hours, minutes, seconds)
    } else {
        "%02d:%02d".format(minutes, seconds)
    }
}
