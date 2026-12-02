package com.example.mystudyapp

import com.example.mystudyapp.data.model.TranscriptSegment
import com.example.mystudyapp.ui.component.video.TranscriptSegmentStatus
import com.example.mystudyapp.ui.component.video.getTranscriptSegmentStatus
import com.example.mystudyapp.viewmodel.SubtitleMode
import com.example.mystudyapp.viewmodel.SubtitleSettings
import com.example.mystudyapp.viewmodel.VideoPlayerViewModel
import com.example.mystudyapp.viewmodel.WordLookupState
import com.example.mystudyapp.viewmodel.cleanLookupWord
import com.example.mystudyapp.viewmodel.findActiveTranscriptSegment
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class VideoSubtitleSyncTest {

    private val testDispatcher = StandardTestDispatcher()

    private val sampleSegments = listOf(
        TranscriptSegment(
            id = "s1",
            startTime = 0L,
            endTime = 4500L,
            englishText = "Hi there! What can I get started for you today?",
            vietnameseText = "Xin chào! Hôm nay bạn muốn gọi món gì ạ?"
        ),
        TranscriptSegment(
            id = "s2",
            startTime = 4500L,
            endTime = 9000L,
            englishText = "Could I have a medium iced latte, please?",
            vietnameseText = "Cho mình một ly latte đá cỡ vừa nhé?"
        ),
        TranscriptSegment(
            id = "s3",
            startTime = 10000L,
            endTime = 14000L,
            englishText = "Sure thing! For here or to go?",
            vietnameseText = "Chắc chắn rồi! Dùng tại quán hay mang đi ạ?"
        )
    )

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun syncAdvancesAcrossSegmentsDuringPlayback() {
        val atStart = findActiveTranscriptSegment(sampleSegments, 0L)
        assertEquals("s1", atStart?.id)

        val midFirst = findActiveTranscriptSegment(sampleSegments, 3200L)
        assertEquals("s1", midFirst?.id)

        val exactSecondBoundary = findActiveTranscriptSegment(sampleSegments, 4500L)
        assertEquals("s2", exactSecondBoundary?.id)

        val midSecond = findActiveTranscriptSegment(sampleSegments, 7000L)
        assertEquals("s2", midSecond?.id)
    }

    @Test
    fun syncKeepsCurrentSentenceWhenPausedAndUpdatesOnSeek() {
        // Simulating pause at 6000ms: position stays 6000ms -> segment s2 remains displayed
        val pausedSegment = findActiveTranscriptSegment(sampleSegments, 6000L)
        assertEquals("s2", pausedSegment?.id)

        // Simulating seek forward to 11200ms -> jumps to s3
        val seekForwardSegment = findActiveTranscriptSegment(sampleSegments, 11200L)
        assertEquals("s3", seekForwardSegment?.id)

        // Simulating seek backward to 1500ms -> jumps back to s1
        val seekBackSegment = findActiveTranscriptSegment(sampleSegments, 1500L)
        assertEquals("s1", seekBackSegment?.id)

        // Simulating gap between s2 (9000ms) and s3 (10000ms) -> null
        val gapSegment = findActiveTranscriptSegment(sampleSegments, 9500L)
        assertNull(gapSegment)
    }

    @Test
    fun subtitleModesAndTogglesWorkCorrectly() = runTest {
        val vm = VideoPlayerViewModel(videoId = "video_01")
        advanceUntilIdle()

        // Default: bilingual
        assertEquals(SubtitleMode.BILINGUAL, vm.subtitleSettings.value.activeMode)

        vm.setSubtitleMode(SubtitleMode.ENGLISH_ONLY)
        assertEquals(SubtitleSettings(showEnglish = true, showVietnamese = false), vm.subtitleSettings.value)
        assertEquals(SubtitleMode.ENGLISH_ONLY, vm.subtitleSettings.value.activeMode)

        vm.setSubtitleMode(SubtitleMode.VIETNAMESE_ONLY)
        assertEquals(SubtitleSettings(showEnglish = false, showVietnamese = true), vm.subtitleSettings.value)
        assertEquals(SubtitleMode.VIETNAMESE_ONLY, vm.subtitleSettings.value.activeMode)

        vm.toggleEnglishSubtitle()
        assertTrue(vm.subtitleSettings.value.showEnglish)
        assertEquals(SubtitleMode.BILINGUAL, vm.subtitleSettings.value.activeMode)

        vm.toggleEnglishSubtitle()
        vm.toggleVietnameseSubtitle()
        assertFalse(vm.subtitleSettings.value.showEnglish)
        assertFalse(vm.subtitleSettings.value.showVietnamese)
        assertNull(vm.subtitleSettings.value.activeMode)
    }

    @Test
    fun transcriptSegmentStatusesUpdateOnPlaybackAndManualSeek() {
        // At 5000ms: s1 (0..4500) is PLAYED, s2 (4500..9000) is ACTIVE, s3 (10000..14000) is UPCOMING
        assertEquals(TranscriptSegmentStatus.PLAYED, getTranscriptSegmentStatus(sampleSegments[0], 5000L))
        assertEquals(TranscriptSegmentStatus.ACTIVE, getTranscriptSegmentStatus(sampleSegments[1], 5000L))
        assertEquals(TranscriptSegmentStatus.UPCOMING, getTranscriptSegmentStatus(sampleSegments[2], 5000L))

        // Manual tap/seek back to s1.startTime (0ms): s1 becomes ACTIVE, s2 and s3 become UPCOMING
        assertEquals(TranscriptSegmentStatus.ACTIVE, getTranscriptSegmentStatus(sampleSegments[0], 0L))
        assertEquals(TranscriptSegmentStatus.UPCOMING, getTranscriptSegmentStatus(sampleSegments[1], 0L))
        assertEquals(TranscriptSegmentStatus.UPCOMING, getTranscriptSegmentStatus(sampleSegments[2], 0L))

        // Manual seek to s3.startTime (10000ms): s1 and s2 become PLAYED, s3 becomes ACTIVE
        assertEquals(TranscriptSegmentStatus.PLAYED, getTranscriptSegmentStatus(sampleSegments[0], 10000L))
        assertEquals(TranscriptSegmentStatus.PLAYED, getTranscriptSegmentStatus(sampleSegments[1], 10000L))
        assertEquals(TranscriptSegmentStatus.ACTIVE, getTranscriptSegmentStatus(sampleSegments[2], 10000L))
    }

    @Test
    fun wordCleaningAndLookupDismissalWorkCorrectly() = runTest {
        assertEquals("coffee", cleanLookupWord("coffee,"))
        assertEquals("hello", cleanLookupWord("Hello!"))
        assertEquals("you're", cleanLookupWord("You're"))

        val vm = VideoPlayerViewModel(videoId = "video_01")
        advanceUntilIdle()
        assertEquals(WordLookupState.Hidden, vm.wordLookupState.value)

        vm.dismissWordLookup()
        assertEquals(WordLookupState.Hidden, vm.wordLookupState.value)
    }
}
