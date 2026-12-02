package com.example.mystudyapp.ui.screen.video

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.content.pm.ActivityInfo
import android.speech.tts.TextToSpeech
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ClosedCaption
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mystudyapp.data.model.Video
import com.example.mystudyapp.ui.component.shared.rememberWindowInfo
import com.example.mystudyapp.ui.component.shared.responsiveContentWidth
import com.example.mystudyapp.ui.component.video.BilingualTranscriptHeader
import com.example.mystudyapp.ui.component.video.BilingualTranscriptList
import com.example.mystudyapp.ui.component.video.VideoPlaybackStatus
import com.example.mystudyapp.ui.component.video.VideoPlayerController
import com.example.mystudyapp.ui.component.video.VideoPlayerView
import com.example.mystudyapp.ui.component.video.WordLookupBottomSheet
import com.example.mystudyapp.ui.component.video.getTranscriptSegmentStatus
import com.example.mystudyapp.ui.theme.LingoBlue
import com.example.mystudyapp.viewmodel.SubtitleMode
import com.example.mystudyapp.viewmodel.SubtitleSettings
import com.example.mystudyapp.viewmodel.VideoDetailUiState
import com.example.mystudyapp.viewmodel.VideoPlayerViewModel
import com.example.mystudyapp.viewmodel.VideoPlayerViewModelFactory
import com.example.mystudyapp.viewmodel.WordLookupState
import com.example.mystudyapp.viewmodel.findActiveTranscriptSegment
import kotlinx.coroutines.delay
import java.util.Locale

@Composable
fun VideoPlayerScreen(
    videoId: String,
    onBackClick: () -> Unit,
    viewModel: VideoPlayerViewModel = viewModel(
        factory = VideoPlayerViewModelFactory(videoId, LocalContext.current)
    )
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val subtitleSettings by viewModel.subtitleSettings.collectAsStateWithLifecycle()
    val wordLookupState by viewModel.wordLookupState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val activity = remember(context) { context.findActivity() }
    val controller = remember(context) { VideoPlayerController(context) }
    val playerState by controller.playerState.collectAsStateWithLifecycle()

    var tts by remember { mutableStateOf<TextToSpeech?>(null) }
    DisposableEffect(context) {
        var instance: TextToSpeech? = null
        instance = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                instance?.language = Locale.US
            }
        }
        tts = instance
        onDispose {
            instance?.stop()
            instance?.shutdown()
            tts = null
        }
    }

    val currentVideo = (uiState as? VideoDetailUiState.Success)?.video
    val activeSegment = remember(currentVideo, playerState.currentPositionMs) {
        currentVideo?.let { findActiveTranscriptSegment(it.transcriptSegments, playerState.currentPositionMs) }
    }

    // Prepare ExoPlayer when Video metadata is loaded
    LaunchedEffect(uiState) {
        if (uiState is VideoDetailUiState.Success) {
            val video = (uiState as VideoDetailUiState.Success).video
            controller.prepare(video.videoUrl)
        }
    }

    // Periodically sync current playback position while playing
    LaunchedEffect(playerState.isPlaying, playerState.status) {
        while (playerState.isPlaying && playerState.status == VideoPlaybackStatus.READY) {
            controller.syncPosition()
            delay(250L)
        }
    }

    // Apply fullscreen orientation & system bar visibility
    LaunchedEffect(playerState.isFullscreen, activity) {
        if (activity != null) {
            val insetsController = WindowCompat.getInsetsController(activity.window, activity.window.decorView)
            if (playerState.isFullscreen) {
                activity.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE
                insetsController.systemBarsBehavior =
                    WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
                insetsController.hide(WindowInsetsCompat.Type.systemBars())
            } else {
                activity.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
                insetsController.show(WindowInsetsCompat.Type.systemBars())
            }
        }
    }

    // Pause when backgrounded and release ExoPlayer + restore orientation on dispose
    DisposableEffect(lifecycleOwner, controller, activity) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_PAUSE || event == Lifecycle.Event.ON_STOP) {
                controller.onHostPause()
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)

        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
            controller.release()
            if (activity != null) {
                activity.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
                WindowCompat.getInsetsController(activity.window, activity.window.decorView)
                    .show(WindowInsetsCompat.Type.systemBars())
            }
        }
    }

    BackHandler(enabled = playerState.isFullscreen) {
        controller.setFullscreen(false)
    }

    if (playerState.isFullscreen) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black)
        ) {
            VideoPlayerView(
                controller = controller,
                playerState = playerState,
                onToggleFullscreen = { controller.setFullscreen(false) },
                modifier = Modifier.fillMaxSize(),
                activeSegment = activeSegment,
                subtitleSettings = subtitleSettings,
                onSelectSubtitleMode = viewModel::setSubtitleMode
            )
        }
        return
    }

    val windowInfo = rememberWindowInfo()
    val maxWidth = if (windowInfo.isTablet) 760.dp else 580.dp

    Scaffold(
        containerColor = Color.Transparent
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFFBAE0FD),
                            Color(0xFFD6EEFF),
                            Color(0xFFEDF6FF)
                        )
                    )
                )
                .padding(innerPadding)
                .statusBarsPadding(),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .responsiveContentWidth(maxWidth)
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Top App Bar
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color.White.copy(alpha = 0.92f),
                        border = BorderStroke(1.dp, Color(0xFFE2E8F0))
                    ) {
                        IconButton(
                            onClick = {
                                controller.pause()
                                onBackClick()
                            },
                            modifier = Modifier.size(40.dp)
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Quay lại",
                                tint = Color(0xFF1E3A8A)
                            )
                        }
                    }

                    Spacer(Modifier.width(12.dp))

                    Text(
                        text = "Phát video bài học",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF1E3A8A),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                when (val state = uiState) {
                    is VideoDetailUiState.Loading -> {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(220.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator(color = LingoBlue)
                        }
                    }

                    is VideoDetailUiState.Error -> {
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = Color.White,
                            border = BorderStroke(1.dp, Color(0xFFFECACA)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(24.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = state.message,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color(0xFF991B1B)
                                )
                                TextButton(onClick = viewModel::loadVideoDetail) {
                                    Text("Thử lại", color = LingoBlue, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }

                    is VideoDetailUiState.Success -> {
                        val video = state.video
                        val transcriptListState = rememberLazyListState()

                        // Only recomposes transcript items when a segment status changes (UPCOMING / ACTIVE / PLAYED)
                        val segmentStatuses by remember(video.id) {
                            derivedStateOf {
                                video.transcriptSegments.map { segment ->
                                    getTranscriptSegmentStatus(segment, playerState.currentPositionMs)
                                }
                            }
                        }

                        // Auto-scroll smoothly only when active segment ID changes and user isn't manually scrolling
                        LaunchedEffect(activeSegment?.id) {
                            val activeId = activeSegment?.id ?: return@LaunchedEffect
                            val index = video.transcriptSegments.indexOfFirst { it.id == activeId }
                            if (index >= 0 && !transcriptListState.isScrollInProgress) {
                                transcriptListState.animateScrollToItem(index)
                            }
                        }

                        VideoPlayerView(
                            controller = controller,
                            playerState = playerState,
                            onToggleFullscreen = { controller.setFullscreen(true) },
                            activeSegment = activeSegment,
                            subtitleSettings = subtitleSettings,
                            onSelectSubtitleMode = viewModel::setSubtitleMode
                        )

                        SubtitleControlCard(
                            settings = subtitleSettings,
                            onSelectMode = viewModel::setSubtitleMode,
                            onToggleEnglish = viewModel::toggleEnglishSubtitle,
                            onToggleVietnamese = viewModel::toggleVietnameseSubtitle
                        )

                        BilingualTranscriptHeader(
                            activeSegment = activeSegment,
                            isReplayingSegment = playerState.isReplayingSegment,
                            onReplayActiveSegment = { segment ->
                                controller.replaySegment(segment.startTime, segment.endTime)
                            }
                        )

                        BilingualTranscriptList(
                            segments = video.transcriptSegments,
                            statuses = segmentStatuses,
                            listState = transcriptListState,
                            onSegmentClick = { segment ->
                                controller.seekTo(segment.startTime)
                                controller.play()
                            },
                            onReplaySegment = { segment ->
                                controller.replaySegment(segment.startTime, segment.endTime)
                            },
                            onWordClick = { word ->
                                controller.pause()
                                viewModel.lookupWord(word)
                            },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    }

    if (wordLookupState !is WordLookupState.Hidden) {
        WordLookupBottomSheet(
            state = wordLookupState,
            onSpeakWord = { word ->
                tts?.speak(word, TextToSpeech.QUEUE_FLUSH, null, "video_word_tts")
            },
            onToggleFavorite = viewModel::toggleFavoriteWord,
            onRetry = viewModel::lookupWord,
            onDismiss = viewModel::dismissWordLookup
        )
    }
}

@Composable
private fun SubtitleControlCard(
    settings: SubtitleSettings,
    onSelectMode: (SubtitleMode) -> Unit,
    onToggleEnglish: () -> Unit,
    onToggleVietnamese: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = Color.White.copy(alpha = 0.96f),
        shadowElevation = 2.dp,
        border = BorderStroke(1.dp, Color(0xFFE2E8F0))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 12.dp, vertical = 9.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Label with CC icon
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.ClosedCaption,
                    contentDescription = null,
                    tint = LingoBlue,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = "Phụ đề",
                    fontSize = 12.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1E3A8A),
                    maxLines = 1
                )
            }

            // Segmented 3-mode selector
            Surface(
                shape = RoundedCornerShape(11.dp),
                color = Color(0xFFF1F5F9),
                border = BorderStroke(1.dp, Color(0xFFE2E8F0))
            ) {
                Row(
                    modifier = Modifier.padding(3.dp),
                    horizontalArrangement = Arrangement.spacedBy(2.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val modeLabels = listOf(
                        SubtitleMode.ENGLISH_ONLY to "Anh",
                        SubtitleMode.VIETNAMESE_ONLY to "Việt",
                        SubtitleMode.BILINGUAL to "Song ngữ"
                    )
                    modeLabels.forEach { (mode, shortLabel) ->
                        val isSelected = settings.activeMode == mode
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = if (isSelected) LingoBlue else Color.Transparent,
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .clickable { onSelectMode(mode) }
                        ) {
                            Text(
                                text = shortLabel,
                                fontSize = 12.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                color = if (isSelected) Color.White else Color(0xFF475569),
                                maxLines = 1,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                            )
                        }
                    }
                }
            }

            // Compact EN / VI toggles
            CompactLangTogglePill(
                label = "EN",
                checked = settings.showEnglish,
                onClick = onToggleEnglish
            )
            CompactLangTogglePill(
                label = "VI",
                checked = settings.showVietnamese,
                onClick = onToggleVietnamese
            )
        }
    }
}

@Composable
private fun CompactLangTogglePill(
    label: String,
    checked: Boolean,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = if (checked) Color(0xFFEFF6FF) else Color(0xFFF8FAFC),
        border = BorderStroke(
            width = 1.dp,
            color = if (checked) LingoBlue else Color(0xFFCBD5E1)
        ),
        modifier = Modifier
            .clip(RoundedCornerShape(10.dp))
            .clickable(onClick = onClick)
    ) {
        Text(
            text = label,
            fontSize = 11.5.sp,
            fontWeight = FontWeight.Bold,
            color = if (checked) LingoBlue else Color(0xFF94A3B8),
            maxLines = 1,
            modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp)
        )
    }
}

@Composable
private fun VideoMetadataCard(video: Video) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = Color.White,
        shadowElevation = 2.dp,
        border = BorderStroke(1.dp, Color(0xFFE2E8F0))
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = Color(0xFFEFF6FF)
                ) {
                    Text(
                        text = video.category.labelVi,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = LingoBlue,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }

                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = Color(0xFFF1F5F9)
                ) {
                    Text(
                        text = "${video.level.label} • ${video.durationFormatted}",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF334155),
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            Text(
                text = video.titleVi.ifBlank { video.title },
                fontSize = 19.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF0F172A),
                lineHeight = 26.sp
            )

            if (video.title.isNotBlank() && video.title != video.titleVi) {
                Text(
                    text = video.title,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF475569)
                )
            }

            Text(
                text = video.descriptionVi.ifBlank { video.description },
                fontSize = 14.sp,
                color = Color(0xFF64748B),
                lineHeight = 21.sp
            )
        }
    }
}

private tailrec fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}
