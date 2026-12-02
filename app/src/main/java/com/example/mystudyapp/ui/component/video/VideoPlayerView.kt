package com.example.mystudyapp.ui.component.video

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ClosedCaption
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Forward10
import androidx.compose.material.icons.filled.Fullscreen
import androidx.compose.material.icons.filled.FullscreenExit
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Replay10
import androidx.compose.material.icons.filled.WifiOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.media3.ui.AspectRatioFrameLayout
import androidx.media3.ui.PlayerView
import com.example.mystudyapp.data.model.TranscriptSegment
import com.example.mystudyapp.ui.component.shared.rememberWindowInfo
import com.example.mystudyapp.ui.theme.LingoBlue
import com.example.mystudyapp.viewmodel.SubtitleMode
import com.example.mystudyapp.viewmodel.SubtitleSettings
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.PlayerConstants
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.options.IFramePlayerOptions
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView
import kotlinx.coroutines.delay

private val SPEED_OPTIONS = listOf(0.5f, 0.75f, 1.0f, 1.25f, 1.5f)

@Composable
fun VideoPlayerView(
    controller: VideoPlayerController,
    playerState: VideoPlayerState,
    onToggleFullscreen: () -> Unit,
    modifier: Modifier = Modifier,
    activeSegment: TranscriptSegment? = null,
    subtitleSettings: SubtitleSettings = SubtitleSettings(),
    onSelectSubtitleMode: ((SubtitleMode) -> Unit)? = null
) {
    val windowInfo = rememberWindowInfo()
    var controlsVisible by remember { mutableStateOf(true) }
    var showSpeedMenu by remember { mutableStateOf(false) }
    var showSubtitleMenu by remember { mutableStateOf(false) }
    var isSeeking by remember { mutableStateOf(false) }
    var sliderSeekValue by remember { mutableFloatStateOf(0f) }

    // Auto-hide controls after 3.5 seconds while video is playing
    LaunchedEffect(controlsVisible, playerState.isPlaying, showSpeedMenu, showSubtitleMenu, isSeeking) {
        if (controlsVisible && playerState.isPlaying && !showSpeedMenu && !showSubtitleMenu && !isSeeking) {
            delay(3500L)
            controlsVisible = false
        }
    }

    val containerModifier = if (playerState.isFullscreen) {
        modifier
            .fillMaxSize()
            .background(Color.Black)
    } else {
        modifier
            .fillMaxWidth()
            .aspectRatio(16f / 9f)
            .clip(RoundedCornerShape(18.dp))
            .background(Color.Black)
    }

    Box(
        modifier = containerModifier.clickable(
            interactionSource = remember { MutableInteractionSource() },
            indication = null
        ) {
            if (playerState.status == VideoPlaybackStatus.READY) {
                controlsVisible = !controlsVisible
            }
        },
        contentAlignment = Alignment.Center
    ) {
        // 1. Video Surface (YouTube IFrame Player or Media3 ExoPlayer)
        if (playerState.youtubeVideoId != null) {
            var ytViewRef by remember { mutableStateOf<YouTubePlayerView?>(null) }

            DisposableEffect(Unit) {
                onDispose {
                    controller.detachYouTubePlayer()
                    ytViewRef?.release()
                    ytViewRef = null
                }
            }

            AndroidView(
                factory = { ctx ->
                    YouTubePlayerView(ctx).apply {
                        enableAutomaticInitialization = false
                        val options = IFramePlayerOptions.Builder()
                            .controls(0)
                            .rel(0)
                            .build()
                        initialize(
                            object : AbstractYouTubePlayerListener() {
                                override fun onReady(youTubePlayer: YouTubePlayer) {
                                    controller.attachYouTubePlayer(youTubePlayer)
                                }

                                override fun onStateChange(
                                    youTubePlayer: YouTubePlayer,
                                    state: PlayerConstants.PlayerState
                                ) {
                                    controller.onYouTubeStateChange(state)
                                }

                                override fun onCurrentSecond(
                                    youTubePlayer: YouTubePlayer,
                                    second: Float
                                ) {
                                    controller.onYouTubeCurrentSecond(second)
                                }

                                override fun onVideoDuration(
                                    youTubePlayer: YouTubePlayer,
                                    duration: Float
                                ) {
                                    controller.onYouTubeDuration(duration)
                                }

                                override fun onError(
                                    youTubePlayer: YouTubePlayer,
                                    error: PlayerConstants.PlayerError
                                ) {
                                    controller.onYouTubeError(error)
                                }
                            },
                            options
                        )
                        ytViewRef = this
                    }
                },
                modifier = Modifier.fillMaxSize()
            )
        } else {
            AndroidView(
                factory = { ctx ->
                    PlayerView(ctx).apply {
                        useController = false
                        resizeMode = AspectRatioFrameLayout.RESIZE_MODE_FIT
                        player = controller.exoPlayer
                    }
                },
                update = { playerView ->
                    if (playerView.player !== controller.exoPlayer) {
                        playerView.player = controller.exoPlayer
                    }
                },
                modifier = Modifier.fillMaxSize()
            )
        }

        // 2. State Overlays (Loading, Error, No Network)
        when (playerState.status) {
            VideoPlaybackStatus.LOADING -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black.copy(alpha = 0.45f)),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        CircularProgressIndicator(color = Color.White, strokeWidth = 3.dp)
                        Text(
                            text = "Đang tải video...",
                            color = Color.White,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }

            VideoPlaybackStatus.NO_NETWORK -> {
                PlayerStatusOverlay(
                    icon = Icons.Default.WifiOff,
                    title = "Không có kết nối mạng",
                    message = playerState.errorMessage ?: "Vui lòng kiểm tra kết nối Wi-Fi hoặc 4G/5G.",
                    onRetry = controller::retry
                )
            }

            VideoPlaybackStatus.ERROR -> {
                PlayerStatusOverlay(
                    icon = Icons.Default.ErrorOutline,
                    title = "Không thể phát video",
                    message = playerState.errorMessage ?: "Đã xảy ra lỗi khi tải nội dung video.",
                    onRetry = controller::retry
                )
            }

            VideoPlaybackStatus.READY -> {
                // 3. Playback Controls Overlay
                AnimatedVisibility(
                    visible = controlsVisible,
                    enter = fadeIn(),
                    exit = fadeOut(),
                    modifier = Modifier.fillMaxSize()
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        Color.Black.copy(alpha = 0.35f),
                                        Color.Black.copy(alpha = 0.20f),
                                        Color.Black.copy(alpha = 0.72f)
                                    )
                                )
                            )
                    ) {
                        // Center controls: -10s | Play/Pause | +10s
                        Row(
                            modifier = Modifier.align(Alignment.Center),
                            horizontalArrangement = Arrangement.spacedBy(24.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            IconButton(
                                onClick = controller::seekBackward10s,
                                modifier = Modifier
                                    .size(46.dp)
                                    .background(Color.Black.copy(alpha = 0.45f), CircleShape)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Replay10,
                                    contentDescription = "Tua lại 10 giây",
                                    tint = Color.White,
                                    modifier = Modifier.size(26.dp)
                                )
                            }

                            IconButton(
                                onClick = controller::togglePlayPause,
                                modifier = Modifier
                                    .size(58.dp)
                                    .background(LingoBlue.copy(alpha = 0.92f), CircleShape)
                            ) {
                                Icon(
                                    imageVector = if (playerState.isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                                    contentDescription = if (playerState.isPlaying) "Tạm dừng" else "Phát",
                                    tint = Color.White,
                                    modifier = Modifier.size(34.dp)
                                )
                            }

                            IconButton(
                                onClick = controller::seekForward10s,
                                modifier = Modifier
                                    .size(46.dp)
                                    .background(Color.Black.copy(alpha = 0.45f), CircleShape)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Forward10,
                                    contentDescription = "Tua tiếp 10 giây",
                                    tint = Color.White,
                                    modifier = Modifier.size(26.dp)
                                )
                            }
                        }

                        // Bottom controls: Progress slider, Time, Speed selector, Fullscreen
                        Column(
                            modifier = Modifier
                                .align(Alignment.BottomCenter)
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            val duration = playerState.durationMs.coerceAtLeast(1L)
                            val displayPos = if (isSeeking) {
                                (sliderSeekValue * duration).toLong()
                            } else {
                                playerState.currentPositionMs.coerceIn(0L, duration)
                            }
                            val progressFraction = if (isSeeking) {
                                sliderSeekValue
                            } else {
                                (displayPos.toFloat() / duration.toFloat()).coerceIn(0f, 1f)
                            }

                            Slider(
                                value = progressFraction,
                                onValueChange = { value ->
                                    isSeeking = true
                                    sliderSeekValue = value
                                },
                                onValueChangeFinished = {
                                    controller.seekTo((sliderSeekValue * duration).toLong())
                                    isSeeking = false
                                },
                                colors = SliderDefaults.colors(
                                    thumbColor = Color.White,
                                    activeTrackColor = LingoBlue,
                                    inactiveTrackColor = Color.White.copy(alpha = 0.35f)
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(26.dp)
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "${formatVideoDurationMs(displayPos)} / ${formatVideoDurationMs(playerState.durationMs)}",
                                    color = Color.White,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold
                                )

                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    // Subtitle mode quick button
                                    if (onSelectSubtitleMode != null) {
                                        Box {
                                            IconButton(
                                                onClick = { showSubtitleMenu = true },
                                                modifier = Modifier.size(34.dp)
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Default.ClosedCaption,
                                                    contentDescription = "Chế độ phụ đề",
                                                    tint = if (subtitleSettings.activeMode != null) Color.White else Color.White.copy(alpha = 0.55f),
                                                    modifier = Modifier.size(20.dp)
                                                )
                                            }
                                            DropdownMenu(
                                                expanded = showSubtitleMenu,
                                                onDismissRequest = { showSubtitleMenu = false }
                                            ) {
                                                SubtitleMode.entries.forEach { mode ->
                                                    val isSelected = subtitleSettings.activeMode == mode
                                                    DropdownMenuItem(
                                                        text = {
                                                            Text(
                                                                text = mode.label,
                                                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                                                color = if (isSelected) LingoBlue else Color(0xFF0F172A)
                                                            )
                                                        },
                                                        onClick = {
                                                            onSelectSubtitleMode(mode)
                                                            showSubtitleMenu = false
                                                        }
                                                    )
                                                }
                                            }
                                        }
                                    }

                                    // Speed selector
                                    Box {
                                        Surface(
                                            shape = RoundedCornerShape(8.dp),
                                            color = Color.White.copy(alpha = 0.22f),
                                            modifier = Modifier
                                                .clip(RoundedCornerShape(8.dp))
                                                .clickable { showSpeedMenu = true }
                                        ) {
                                            Text(
                                                text = "${formatSpeedLabel(playerState.playbackSpeed)}x",
                                                color = Color.White,
                                                fontSize = 12.sp,
                                                fontWeight = FontWeight.Bold,
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                            )
                                        }

                                        DropdownMenu(
                                            expanded = showSpeedMenu,
                                            onDismissRequest = { showSpeedMenu = false }
                                        ) {
                                            SPEED_OPTIONS.forEach { speed ->
                                                DropdownMenuItem(
                                                    text = {
                                                        Text(
                                                            text = "${formatSpeedLabel(speed)}x",
                                                            fontWeight = if (speed == playerState.playbackSpeed) FontWeight.Bold else FontWeight.Normal,
                                                            color = if (speed == playerState.playbackSpeed) LingoBlue else Color(0xFF0F172A)
                                                        )
                                                    },
                                                    onClick = {
                                                        controller.setPlaybackSpeed(speed)
                                                        showSpeedMenu = false
                                                    }
                                                )
                                            }
                                        }
                                    }

                                    // Fullscreen button
                                    IconButton(
                                        onClick = onToggleFullscreen,
                                        modifier = Modifier.size(34.dp)
                                    ) {
                                        Icon(
                                            imageVector = if (playerState.isFullscreen) {
                                                Icons.Default.FullscreenExit
                                            } else {
                                                Icons.Default.Fullscreen
                                            },
                                            contentDescription = if (playerState.isFullscreen) "Thoát toàn màn hình" else "Toàn màn hình",
                                            tint = Color.White,
                                            modifier = Modifier.size(22.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // 4. Bilingual Subtitle Overlay (lifted above bottom bar when controls are visible)
                if (activeSegment != null && (subtitleSettings.showEnglish || subtitleSettings.showVietnamese)) {
                    val bottomOffset = when {
                        controlsVisible && playerState.isFullscreen -> 74.dp
                        controlsVisible -> 64.dp
                        playerState.isFullscreen -> 22.dp
                        else -> 10.dp
                    }
                    VideoSubtitleOverlay(
                        segment = activeSegment,
                        settings = subtitleSettings,
                        isFullscreen = playerState.isFullscreen,
                        isCompact = windowInfo.isCompact,
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .padding(horizontal = 12.dp)
                            .padding(bottom = bottomOffset)
                    )
                }
            }
        }
    }
}

@Composable
private fun VideoSubtitleOverlay(
    segment: TranscriptSegment,
    settings: SubtitleSettings,
    isFullscreen: Boolean,
    isCompact: Boolean,
    modifier: Modifier = Modifier
) {
    val showEn = settings.showEnglish && segment.englishText.isNotBlank()
    val showVi = settings.showVietnamese && segment.vietnameseText.isNotBlank()
    if (!showEn && !showVi) return

    val enFontSize = when {
        isFullscreen -> 16.sp
        isCompact -> 12.sp
        else -> 13.5.sp
    }
    val viFontSize = when {
        isFullscreen -> 14.sp
        isCompact -> 11.sp
        else -> 12.sp
    }

    Surface(
        modifier = modifier.widthIn(max = if (isFullscreen) 620.dp else 380.dp),
        shape = RoundedCornerShape(12.dp),
        color = Color(0xBD0F172A),
        border = BorderStroke(0.8.dp, Color.White.copy(alpha = 0.16f))
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            if (showEn) {
                Text(
                    text = segment.englishText,
                    color = Color.White,
                    fontSize = enFontSize,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    maxLines = 2,
                    lineHeight = enFontSize * 1.25f
                )
            }
            if (showVi) {
                Text(
                    text = segment.vietnameseText,
                    color = Color(0xFFBAE6FD),
                    fontSize = viFontSize,
                    fontWeight = FontWeight.Medium,
                    textAlign = TextAlign.Center,
                    maxLines = 2,
                    lineHeight = viFontSize * 1.25f
                )
            }
        }
    }
}

@Composable
private fun PlayerStatusOverlay(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    message: String,
    onRetry: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.78f))
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(32.dp)
            )
            Text(
                text = title,
                color = Color.White,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Text(
                text = message,
                color = Color.White.copy(alpha = 0.85f),
                fontSize = 12.sp,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(2.dp))
            Button(
                onClick = onRetry,
                colors = ButtonDefaults.buttonColors(containerColor = LingoBlue),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Refresh,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(Modifier.width(6.dp))
                Text(text = "Thử lại", fontSize = 13.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

private fun formatSpeedLabel(speed: Float): String {
    return if (speed == 1.0f) "1.0" else speed.toString()
}
