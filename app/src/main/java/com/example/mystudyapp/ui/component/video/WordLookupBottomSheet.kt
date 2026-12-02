package com.example.mystudyapp.ui.component.video

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mystudyapp.ui.theme.LingoBlue
import com.example.mystudyapp.viewmodel.WordLookupState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WordLookupBottomSheet(
    state: WordLookupState,
    onSpeakWord: (String) -> Unit,
    onToggleFavorite: (String) -> Unit,
    onRetry: (String) -> Unit,
    onDismiss: () -> Unit
) {
    if (state is WordLookupState.Hidden) return

    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = Color.White,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 180.dp, max = 460.dp)
                .padding(horizontal = 20.dp)
                .padding(bottom = 24.dp)
        ) {
            when (state) {
                is WordLookupState.Hidden -> Unit

                is WordLookupState.Loading -> {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = state.word,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFF1E3A8A)
                        )
                        IconButton(onClick = onDismiss) {
                            Icon(Icons.Default.Close, contentDescription = "Đóng", tint = Color(0xFF64748B))
                        }
                    }
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(140.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            CircularProgressIndicator(color = LingoBlue, modifier = Modifier.size(32.dp))
                            Text(
                                text = "Đang tra cứu nghĩa từ '${state.word}'...",
                                fontSize = 13.sp,
                                color = Color(0xFF64748B)
                            )
                        }
                    }
                }

                is WordLookupState.Error -> {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = state.word,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFF1E3A8A)
                        )
                        IconButton(onClick = onDismiss) {
                            Icon(Icons.Default.Close, contentDescription = "Đóng", tint = Color(0xFF64748B))
                        }
                    }
                    Spacer(Modifier.height(10.dp))
                    Text(
                        text = state.message,
                        fontSize = 14.sp,
                        color = Color(0xFF64748B),
                        lineHeight = 20.sp
                    )
                    Spacer(Modifier.height(12.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        TextButton(onClick = { onSpeakWord(state.word) }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                contentDescription = null,
                                tint = LingoBlue,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text("Nghe phát âm", color = LingoBlue, fontWeight = FontWeight.Bold)
                        }
                        TextButton(onClick = { onRetry(state.word) }) {
                            Text("Thử lại", color = LingoBlue, fontWeight = FontWeight.Bold)
                        }
                    }
                }

                is WordLookupState.Success -> {
                    val result = state.result

                    // Header: Word, IPA, Speak, Favorite, Close
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = result.word,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color(0xFF1E3A8A)
                            )
                            if (!result.ipa.isNullOrBlank()) {
                                Text(
                                    text = result.ipa,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = LingoBlue
                                )
                            }
                        }

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Surface(
                                shape = CircleShape,
                                color = Color(0xFFEFF6FF),
                                modifier = Modifier.size(40.dp)
                            ) {
                                IconButton(onClick = { onSpeakWord(result.word) }) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                        contentDescription = "Nghe phát âm",
                                        tint = LingoBlue,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }

                            Spacer(Modifier.width(6.dp))

                            IconButton(onClick = { onToggleFavorite(result.word) }) {
                                Icon(
                                    imageVector = if (state.isFavorite) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                                    contentDescription = "Lưu từ vựng",
                                    tint = if (state.isFavorite) Color(0xFFF59E0B) else Color(0xFF64748B)
                                )
                            }

                            IconButton(onClick = onDismiss) {
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = "Đóng",
                                    tint = Color(0xFF64748B)
                                )
                            }
                        }
                    }

                    Spacer(Modifier.height(10.dp))
                    HorizontalDivider(color = Color(0xFFE2E8F0))
                    Spacer(Modifier.height(12.dp))

                    // Scrollable meanings
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        if (result.vietnameseMeanings.isNotEmpty()) {
                            result.vietnameseMeanings.forEach { group ->
                                MeaningGroupCard(
                                    partOfSpeech = group.partOfSpeech,
                                    definitions = group.definitions,
                                    isVietnamese = true
                                )
                            }
                        } else {
                            Text(
                                text = "Chưa tìm thấy nghĩa tiếng Việt cho từ này. Hãy kiểm tra kết nối mạng và thử lại nhé!",
                                fontSize = 14.sp,
                                color = Color(0xFF64748B)
                            )
                        }

                        if (!result.primaryExample.isNullOrBlank()) {
                            MeaningGroupCard(
                                partOfSpeech = "Ví dụ",
                                definitions = emptyList(),
                                example = result.primaryExample,
                                isVietnamese = false
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MeaningGroupCard(
    partOfSpeech: String,
    definitions: List<String>,
    example: String? = null,
    isVietnamese: Boolean
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = if (isVietnamese) Color(0xFFF8FAFF) else Color(0xFFF8FAFC),
        border = BorderStroke(1.dp, Color(0xFFE2E8F0))
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            if (partOfSpeech.isNotBlank()) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = if (isVietnamese) Color(0xFFDBEAFE) else Color(0xFFE2E8F0)
                ) {
                    Text(
                        text = partOfSpeech,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isVietnamese) LingoBlue else Color(0xFF334155),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }

            definitions.forEach { def ->
                Text(
                    text = "• $def",
                    fontSize = 14.sp,
                    color = Color(0xFF0F172A),
                    lineHeight = 20.sp
                )
            }

            if (!example.isNullOrBlank()) {
                Text(
                    text = "\"$example\"",
                    fontSize = 12.5.sp,
                    fontStyle = FontStyle.Italic,
                    color = Color(0xFF64748B),
                    lineHeight = 18.sp
                )
            }
        }
    }
}
