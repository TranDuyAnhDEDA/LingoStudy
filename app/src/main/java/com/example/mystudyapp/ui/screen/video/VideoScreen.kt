package com.example.mystudyapp.ui.screen.video

import android.content.Context
import android.media.MediaMetadataRetriever
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.FlightTakeoff
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.Newspaper
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mystudyapp.data.model.Video
import com.example.mystudyapp.data.model.VideoCategory
import com.example.mystudyapp.data.model.VideoLevel
import com.example.mystudyapp.ui.component.shared.LingoBottomNav
import com.example.mystudyapp.ui.component.shared.rememberWindowInfo
import com.example.mystudyapp.ui.component.shared.responsiveContentWidth
import com.example.mystudyapp.ui.theme.LingoBlue
import com.example.mystudyapp.viewmodel.VideoContentState
import com.example.mystudyapp.viewmodel.VideoViewModel
import com.example.mystudyapp.viewmodel.VideoViewModelFactory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.concurrent.ConcurrentHashMap

private val thumbnailMemoryCache = ConcurrentHashMap<String, ImageBitmap>()

private suspend fun loadVideoAssetThumbnail(
    context: Context,
    videoUrl: String
): ImageBitmap? {
    if (!videoUrl.startsWith("asset:///")) return null
    thumbnailMemoryCache[videoUrl]?.let { return it }

    val assetPath = videoUrl.removePrefix("asset:///")
    return withContext(Dispatchers.IO) {
        val retriever = MediaMetadataRetriever()
        try {
            context.assets.openFd(assetPath).use { afd ->
                retriever.setDataSource(afd.fileDescriptor, afd.startOffset, afd.length)
            }
            val frame = retriever.getFrameAtTime(15_000_000L, MediaMetadataRetriever.OPTION_CLOSEST_SYNC)
                ?: retriever.getFrameAtTime(2_000_000L, MediaMetadataRetriever.OPTION_CLOSEST_SYNC)
            frame?.asImageBitmap()?.also { bitmap ->
                thumbnailMemoryCache[videoUrl] = bitmap
            }
        } catch (_: Exception) {
            null
        } finally {
            try {
                retriever.release()
            } catch (_: Exception) {
            }
        }
    }
}

private fun categoryIllustrationIcon(category: VideoCategory): ImageVector {
    return when (category) {
        VideoCategory.DAILY_CONVERSATION -> Icons.Default.Forum
        VideoCategory.TRAVEL -> Icons.Default.FlightTakeoff
        VideoCategory.WORK -> Icons.Default.Work
        VideoCategory.LIFESTYLE -> Icons.Default.WbSunny
        VideoCategory.MOVIES_ANIMATION -> Icons.Default.Movie
        VideoCategory.NEWS -> Icons.Default.Newspaper
        VideoCategory.FOR_BEGINNERS -> Icons.Default.School
    }
}

@Composable
fun VideoScreen(
    onNavigate: (String) -> Unit = {},
    onVideoClick: (String) -> Unit = {},
    viewModel: VideoViewModel = viewModel(factory = VideoViewModelFactory())
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val windowInfo = rememberWindowInfo()

    val gridColumns = if (windowInfo.isTablet) 2 else 1
    val horizontalPadding = if (windowInfo.isCompact) 14.dp else 18.dp
    val maxContentWidth = if (windowInfo.isTablet) 880.dp else 580.dp
    val thumbnailHeight = when {
        windowInfo.isCompact -> 136.dp
        windowInfo.isTablet -> 160.dp
        else -> 152.dp
    }

    Scaffold(
        containerColor = Color.Transparent,
        bottomBar = {
            LingoBottomNav(
                selectedIndex = 2,
                onItemSelected = { index ->
                    when (index) {
                        0 -> onNavigate("home")
                        1 -> onNavigate("learn")
                        2 -> onNavigate("video")
                        3 -> onNavigate("dictionary")
                        4 -> onNavigate("me")
                    }
                }
            )
        }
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
            LazyVerticalGrid(
                columns = GridCells.Fixed(gridColumns),
                modifier = Modifier
                    .fillMaxSize()
                    .responsiveContentWidth(maxContentWidth),
                contentPadding = PaddingValues(
                    start = horizontalPadding,
                    end = horizontalPadding,
                    top = 14.dp,
                    bottom = 24.dp
                ),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // 1. HEADER & SEARCH BAR
                item(span = { GridItemSpan(maxLineSpan) }) {
                    VideoLibraryHeader(
                        searchQuery = uiState.searchQuery,
                        onSearchQueryChange = viewModel::onSearchQueryChange,
                        isCompact = windowInfo.isCompact
                    )
                }

                // 2. CATEGORY CHIPS
                item(span = { GridItemSpan(maxLineSpan) }) {
                    CategoryFilterRow(
                        selectedCategory = uiState.selectedCategory,
                        onSelectCategory = viewModel::onSelectCategory
                    )
                }

                // 3. LEVEL FILTER & RESULT SUMMARY
                item(span = { GridItemSpan(maxLineSpan) }) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        LevelFilterRow(
                            selectedLevel = uiState.selectedLevel,
                            onSelectLevel = viewModel::onSelectLevel
                        )

                        val hasFilter = uiState.searchQuery.isNotBlank() ||
                            uiState.selectedCategory != null ||
                            uiState.selectedLevel != null

                        val videoCount = when (val content = uiState.contentState) {
                            is VideoContentState.Success -> content.videos.size
                            else -> 0
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "$videoCount bài học video",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF334155)
                            )
                            if (hasFilter) {
                                TextButton(
                                    onClick = viewModel::clearFilters,
                                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp)
                                ) {
                                    Text(
                                        text = "Xóa bộ lọc",
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = LingoBlue
                                    )
                                }
                            }
                        }
                    }
                }

                // 4. VIDEO LIST / LOADING / EMPTY / ERROR STATE
                when (val content = uiState.contentState) {
                    is VideoContentState.Loading -> {
                        item(span = { GridItemSpan(maxLineSpan) }) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 48.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                CircularProgressIndicator(color = LingoBlue)
                            }
                        }
                    }
                    is VideoContentState.Empty -> {
                        item(span = { GridItemSpan(maxLineSpan) }) {
                            EmptyVideoState(onReset = viewModel::clearFilters)
                        }
                    }
                    is VideoContentState.Error -> {
                        item(span = { GridItemSpan(maxLineSpan) }) {
                            ErrorVideoState(
                                message = content.message,
                                onRetry = viewModel::loadVideos
                            )
                        }
                    }
                    is VideoContentState.Success -> {
                        items(
                            items = content.videos,
                            key = { it.id }
                        ) { video ->
                            VideoLessonCard(
                                video = video,
                                thumbnailHeight = thumbnailHeight,
                                onClick = { onVideoClick(video.id) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun VideoLibraryHeader(
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    isCompact: Boolean
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(
            text = "Học tiếng Anh qua video",
            fontSize = if (isCompact) 22.sp else 25.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color(0xFF1E3A8A),
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )

        Text(
            text = "Luyện nghe, đọc và giao tiếp qua những tình huống thực tế",
            fontSize = if (isCompact) 13.sp else 14.sp,
            color = Color(0xFF475569),
            lineHeight = 20.sp
        )

        Spacer(Modifier.height(2.dp))

        // Search Bar
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            shape = RoundedCornerShape(16.dp),
            color = Color.White,
            shadowElevation = 2.dp,
            border = BorderStroke(1.dp, Color(0xFFCBD5E1))
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Tìm kiếm",
                    tint = Color(0xFF64748B),
                    modifier = Modifier.size(20.dp)
                )

                Spacer(Modifier.width(10.dp))

                Box(
                    modifier = Modifier.weight(1f),
                    contentAlignment = Alignment.CenterStart
                ) {
                    if (searchQuery.isEmpty()) {
                        Text(
                            text = "Tìm kiếm video theo tên hoặc chủ đề...",
                            fontSize = 14.sp,
                            color = Color(0xFF94A3B8),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    BasicTextField(
                        value = searchQuery,
                        onValueChange = onSearchQueryChange,
                        singleLine = true,
                        textStyle = TextStyle(
                            fontSize = 14.sp,
                            color = Color(0xFF0F172A),
                            fontWeight = FontWeight.Medium
                        ),
                        cursorBrush = SolidColor(LingoBlue),
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                if (searchQuery.isNotEmpty()) {
                    IconButton(
                        onClick = { onSearchQueryChange("") },
                        modifier = Modifier.size(28.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Xóa tìm kiếm",
                            tint = Color(0xFF64748B),
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CategoryFilterRow(
    selectedCategory: VideoCategory?,
    onSelectCategory: (VideoCategory?) -> Unit
) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        item {
            FilterChipItem(
                label = "Tất cả",
                isSelected = selectedCategory == null,
                onClick = { onSelectCategory(null) }
            )
        }
        items(VideoCategory.entries) { category ->
            FilterChipItem(
                label = category.labelVi,
                isSelected = selectedCategory == category,
                onClick = { onSelectCategory(category) }
            )
        }
    }
}

@Composable
private fun LevelFilterRow(
    selectedLevel: VideoLevel?,
    onSelectLevel: (VideoLevel?) -> Unit
) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        item {
            LevelChipItem(
                label = "Mọi trình độ",
                isSelected = selectedLevel == null,
                onClick = { onSelectLevel(null) }
            )
        }
        items(VideoLevel.entries) { level ->
            LevelChipItem(
                label = level.label,
                isSelected = selectedLevel == level,
                onClick = { onSelectLevel(level) }
            )
        }
    }
}

@Composable
private fun FilterChipItem(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = if (isSelected) LingoBlue else Color.White.copy(alpha = 0.94f),
        border = BorderStroke(
            width = 1.dp,
            color = if (isSelected) LingoBlue else Color(0xFFCBD5E1)
        ),
        shadowElevation = if (isSelected) 2.dp else 0.dp,
        modifier = Modifier
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
    ) {
        Text(
            text = label,
            fontSize = 13.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
            color = if (isSelected) Color.White else Color(0xFF334155),
            maxLines = 1,
            softWrap = false,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
        )
    }
}

@Composable
private fun LevelChipItem(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = if (isSelected) Color(0xFF1E3A8A) else Color(0xFFE0F2FE),
        border = BorderStroke(
            width = 1.dp,
            color = if (isSelected) Color(0xFF1E3A8A) else Color(0xFFBAE6FD)
        ),
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
    ) {
        Text(
            text = label,
            fontSize = 12.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.SemiBold,
            color = if (isSelected) Color.White else Color(0xFF0369A1),
            maxLines = 1,
            softWrap = false,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
        )
    }
}

@Composable
private fun VideoLessonCard(
    video: Video,
    thumbnailHeight: Dp,
    onClick: () -> Unit
) {
    val context = LocalContext.current
    val thumbnailBitmap by produceState<ImageBitmap?>(
        initialValue = thumbnailMemoryCache[video.videoUrl],
        key1 = video.videoUrl
    ) {
        if (value == null && video.videoUrl.startsWith("asset:///")) {
            value = loadVideoAssetThumbnail(context, video.videoUrl)
        }
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        color = Color.White,
        shadowElevation = 3.dp,
        border = BorderStroke(1.dp, Color(0xFFE2E8F0))
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Thumbnail (Real extracted video frame or themed category illustration)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(thumbnailHeight)
                    .clip(RoundedCornerShape(14.dp))
                    .background(
                        Brush.linearGradient(
                            colors = listOf(
                                Color(video.thumbnailStartColor),
                                Color(video.thumbnailEndColor)
                            )
                        )
                    )
            ) {
                if (thumbnailBitmap != null) {
                    Image(
                        bitmap = thumbnailBitmap!!,
                        contentDescription = video.titleVi.ifBlank { video.title },
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    // Subtle scrim for badge & play button readability
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color.Black.copy(alpha = 0.18f))
                    )
                } else {
                    // Subtle decorative shapes + thematic category watermark
                    Box(
                        modifier = Modifier
                            .size(90.dp)
                            .align(Alignment.TopEnd)
                            .offset(x = 22.dp, y = (-22).dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.14f))
                    )
                    Box(
                        modifier = Modifier
                            .size(64.dp)
                            .align(Alignment.BottomStart)
                            .offset(x = (-16).dp, y = 16.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.10f))
                    )
                    Icon(
                        imageVector = categoryIllustrationIcon(video.category),
                        contentDescription = null,
                        tint = Color.White.copy(alpha = 0.22f),
                        modifier = Modifier
                            .size(72.dp)
                            .align(Alignment.BottomEnd)
                            .padding(end = 14.dp, bottom = 10.dp)
                    )
                }

                // Center Play Indicator
                Surface(
                    shape = CircleShape,
                    color = Color.White.copy(alpha = 0.92f),
                    shadowElevation = 4.dp,
                    modifier = Modifier
                        .size(46.dp)
                        .align(Alignment.Center)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.PlayArrow,
                            contentDescription = null,
                            tint = Color(video.thumbnailStartColor),
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }

                // Learned status badge (top-left)
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = if (video.isWatched) Color(0xFFDCFCE7) else Color(0xE6FFFFFF),
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(10.dp)
                ) {
                    Text(
                        text = if (video.isWatched) "Đã học" else "Chưa học",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (video.isWatched) Color(0xFF15803D) else Color(0xFF334155),
                        maxLines = 1,
                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                    )
                }

                // Duration badge (bottom-right)
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = Color(0xBF0F172A),
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(10.dp)
                ) {
                    Text(
                        text = video.durationFormatted,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        maxLines = 1,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }

            // Concise Title (long description removed for clean card layout)
            Text(
                text = video.titleVi.ifBlank { video.title },
                fontSize = 15.5.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0F172A),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                lineHeight = 21.sp
            )

            // Bottom metadata: Category + Level
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = Color(0xFFEFF6FF),
                    modifier = Modifier.weight(1f, fill = false)
                ) {
                    Text(
                        text = video.category.labelVi,
                        fontSize = 11.5.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = LingoBlue,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }

                Spacer(Modifier.width(8.dp))

                LevelBadge(level = video.level)
            }
        }
    }
}

@Composable
private fun LevelBadge(level: VideoLevel) {
    val (bgColor, textColor) = when (level) {
        VideoLevel.BEGINNER -> Color(0xFFECFDF5) to Color(0xFF047857)
        VideoLevel.INTERMEDIATE -> Color(0xFFFEF3C7) to Color(0xFFB45309)
        VideoLevel.ADVANCED -> Color(0xFFF3E8FF) to Color(0xFF7E22CE)
    }
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = bgColor
    ) {
        Text(
            text = level.label,
            fontSize = 11.5.sp,
            fontWeight = FontWeight.Bold,
            color = textColor,
            maxLines = 1,
            softWrap = false,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
        )
    }
}

@Composable
private fun EmptyVideoState(onReset: () -> Unit) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        shape = RoundedCornerShape(20.dp),
        color = Color.White.copy(alpha = 0.95f),
        border = BorderStroke(1.dp, Color(0xFFE2E8F0))
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "Không tìm thấy video phù hợp",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1E3A8A)
            )
            Text(
                text = "Hãy thử từ khóa khác hoặc đặt lại bộ lọc danh mục và trình độ.",
                fontSize = 13.sp,
                color = Color(0xFF64748B)
            )
            TextButton(onClick = onReset) {
                Text(
                    text = "Hiển thị tất cả video",
                    fontWeight = FontWeight.Bold,
                    color = LingoBlue
                )
            }
        }
    }
}

@Composable
private fun ErrorVideoState(
    message: String,
    onRetry: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        shape = RoundedCornerShape(20.dp),
        color = Color.White.copy(alpha = 0.95f),
        border = BorderStroke(1.dp, Color(0xFFFECACA))
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "Không thể tải danh sách video",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF991B1B)
            )
            Text(
                text = message,
                fontSize = 13.sp,
                color = Color(0xFF64748B)
            )
            TextButton(onClick = onRetry) {
                Text(
                    text = "Thử lại",
                    fontWeight = FontWeight.Bold,
                    color = LingoBlue
                )
            }
        }
    }
}
