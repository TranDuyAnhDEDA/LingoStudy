package com.example.mystudyapp.ui.component.video

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withLink
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mystudyapp.data.model.TranscriptSegment
import com.example.mystudyapp.ui.theme.LingoBlue

enum class TranscriptSegmentStatus {
    UPCOMING,
    ACTIVE,
    PLAYED
}

fun getTranscriptSegmentStatus(
    segment: TranscriptSegment,
    positionMs: Long
): TranscriptSegmentStatus {
    return when {
        positionMs < segment.startTime -> TranscriptSegmentStatus.UPCOMING
        positionMs >= segment.endTime -> TranscriptSegmentStatus.PLAYED
        else -> TranscriptSegmentStatus.ACTIVE
    }
}

@Composable
fun BilingualTranscriptHeader(
    activeSegment: TranscriptSegment?,
    isReplayingSegment: Boolean,
    onReplayActiveSegment: (TranscriptSegment) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Transcript song ngữ",
            fontSize = 15.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color(0xFF1E3A8A)
        )

        if (activeSegment != null) {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = if (isReplayingSegment) Color(0xFFDBEAFE) else LingoBlue,
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .clickable { onReplayActiveSegment(activeSegment) }
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Replay,
                        contentDescription = "Phát lại câu hiện tại",
                        tint = if (isReplayingSegment) LingoBlue else Color.White,
                        modifier = Modifier.size(15.dp)
                    )
                    Text(
                        text = if (isReplayingSegment) "Đang phát lại" else "Phát lại câu",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isReplayingSegment) LingoBlue else Color.White
                    )
                }
            }
        }
    }
}

@Composable
fun BilingualTranscriptList(
    segments: List<TranscriptSegment>,
    statuses: List<TranscriptSegmentStatus>,
    listState: LazyListState,
    onSegmentClick: (TranscriptSegment) -> Unit,
    onReplaySegment: (TranscriptSegment) -> Unit,
    onWordClick: (String) -> Unit = {},
    modifier: Modifier = Modifier
) {
    if (segments.isEmpty()) {
        Surface(
            modifier = modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            color = Color.White,
            border = BorderStroke(1.dp, Color(0xFFE2E8F0))
        ) {
            Text(
                text = "Video này chưa có dữ liệu transcript.",
                fontSize = 13.sp,
                color = Color(0xFF64748B),
                modifier = Modifier.padding(20.dp)
            )
        }
        return
    }

    LazyColumn(
        state = listState,
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        itemsIndexed(
            items = segments,
            key = { _, segment -> segment.id }
        ) { index, segment ->
            val status = statuses.getOrElse(index) { TranscriptSegmentStatus.UPCOMING }
            TranscriptSegmentCard(
                segment = segment,
                status = status,
                onClick = { onSegmentClick(segment) },
                onReplayClick = { onReplaySegment(segment) },
                onWordClick = onWordClick
            )
        }
    }
}

@Composable
private fun TranscriptSegmentCard(
    segment: TranscriptSegment,
    status: TranscriptSegmentStatus,
    onClick: () -> Unit,
    onReplayClick: () -> Unit,
    onWordClick: (String) -> Unit
) {
    val bgColor = when (status) {
        TranscriptSegmentStatus.ACTIVE -> Color(0xFFEFF6FF)
        TranscriptSegmentStatus.PLAYED -> Color(0xFFF8FAFC)
        TranscriptSegmentStatus.UPCOMING -> Color.White
    }
    val borderColor = when (status) {
        TranscriptSegmentStatus.ACTIVE -> LingoBlue
        TranscriptSegmentStatus.PLAYED -> Color(0xFFE2E8F0)
        TranscriptSegmentStatus.UPCOMING -> Color(0xFFCBD5E1)
    }
    val borderWidth = if (status == TranscriptSegmentStatus.ACTIVE) 1.5.dp else 1.dp

    val enColor = when (status) {
        TranscriptSegmentStatus.ACTIVE -> Color(0xFF0F172A)
        TranscriptSegmentStatus.PLAYED -> Color(0xFF64748B)
        TranscriptSegmentStatus.UPCOMING -> Color(0xFF1E293B)
    }
    val viColor = when (status) {
        TranscriptSegmentStatus.ACTIVE -> Color(0xFF1D4ED8)
        TranscriptSegmentStatus.PLAYED -> Color(0xFF94A3B8)
        TranscriptSegmentStatus.UPCOMING -> Color(0xFF475569)
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        color = bgColor,
        border = BorderStroke(borderWidth, borderColor),
        shadowElevation = if (status == TranscriptSegmentStatus.ACTIVE) 2.dp else 0.dp
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Timestamp
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = if (status == TranscriptSegmentStatus.ACTIVE) LingoBlue else Color(0xFFE2E8F0)
                    ) {
                        Text(
                            text = formatVideoDurationMs(segment.startTime),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (status == TranscriptSegmentStatus.ACTIVE) Color.White else Color(0xFF334155),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }

                    // Status label
                    val statusLabel = when (status) {
                        TranscriptSegmentStatus.ACTIVE -> "Đang phát"
                        TranscriptSegmentStatus.PLAYED -> "Đã qua"
                        TranscriptSegmentStatus.UPCOMING -> "Chưa phát"
                    }
                    Text(
                        text = statusLabel,
                        fontSize = 11.sp,
                        fontWeight = if (status == TranscriptSegmentStatus.ACTIVE) FontWeight.Bold else FontWeight.Medium,
                        color = when (status) {
                            TranscriptSegmentStatus.ACTIVE -> LingoBlue
                            TranscriptSegmentStatus.PLAYED -> Color(0xFF94A3B8)
                            TranscriptSegmentStatus.UPCOMING -> Color(0xFF64748B)
                        },
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                IconButton(
                    onClick = onReplayClick,
                    modifier = Modifier.size(28.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Replay,
                        contentDescription = "Phát lại câu này",
                        tint = if (status == TranscriptSegmentStatus.ACTIVE) LingoBlue else Color(0xFF64748B),
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            // English sentence with interactive word lookup
            val clickableEnglish = remember(segment.englishText, segment.vocabulary, enColor, status) {
                buildClickableTranscriptText(
                    text = segment.englishText,
                    highlightedVocab = segment.vocabulary,
                    textColor = enColor,
                    isActive = status == TranscriptSegmentStatus.ACTIVE,
                    onWordClick = onWordClick
                )
            }
            Text(
                text = clickableEnglish,
                fontSize = 14.5.sp,
                fontWeight = if (status == TranscriptSegmentStatus.ACTIVE) FontWeight.Bold else FontWeight.SemiBold,
                lineHeight = 22.sp
            )

            // Vietnamese translation
            if (segment.vietnameseText.isNotBlank()) {
                Spacer(Modifier.width(2.dp))
                Text(
                    text = segment.vietnameseText,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Normal,
                    color = viColor,
                    lineHeight = 18.sp
                )
            }
        }
    }
}

private val WORD_TOKEN_REGEX = Regex("[A-Za-z]+(?:'[A-Za-z]+)?")

private fun buildClickableTranscriptText(
    text: String,
    highlightedVocab: List<String>,
    textColor: Color,
    isActive: Boolean,
    onWordClick: (String) -> Unit
) = buildAnnotatedString {
    val vocabTokens = highlightedVocab
        .flatMap { it.lowercase().split(" ") }
        .filter { it.isNotBlank() }
        .toSet()

    var lastIndex = 0
    for (match in WORD_TOKEN_REGEX.findAll(text)) {
        if (match.range.first > lastIndex) {
            append(text.substring(lastIndex, match.range.first))
        }
        val word = match.value
        val isKeyVocab = vocabTokens.contains(word.lowercase())
        val linkStyle = TextLinkStyles(
            style = SpanStyle(
                color = if (isKeyVocab && isActive) LingoBlue else textColor,
                textDecoration = if (isKeyVocab) TextDecoration.Underline else TextDecoration.None
            )
        )
        withLink(
            LinkAnnotation.Clickable(
                tag = word,
                styles = linkStyle,
                linkInteractionListener = { onWordClick(word) }
            )
        ) {
            append(word)
        }
        lastIndex = match.range.last + 1
    }
    if (lastIndex < text.length) {
        append(text.substring(lastIndex))
    }
}
