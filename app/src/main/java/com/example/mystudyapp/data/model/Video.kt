package com.example.mystudyapp.data.model

enum class VideoLevel(val label: String) {
    BEGINNER("Beginner"),
    INTERMEDIATE("Intermediate"),
    ADVANCED("Advanced")
}

enum class VideoCategory(val labelVi: String) {
    DAILY_CONVERSATION("Giao tiếp hàng ngày"),
    TRAVEL("Du lịch"),
    WORK("Công việc"),
    LIFESTYLE("Đời sống"),
    MOVIES_ANIMATION("Phim và hoạt hình"),
    NEWS("Tin tức"),
    FOR_BEGINNERS("Dành cho người mới bắt đầu")
}

data class TranscriptSegment(
    val id: String,
    val startTime: Long,
    val endTime: Long,
    val englishText: String,
    val vietnameseText: String,
    val vocabulary: List<String> = emptyList()
)

data class Video(
    val id: String,
    val title: String,
    val titleVi: String,
    val description: String,
    val descriptionVi: String,
    val thumbnailUrl: String = "",
    val videoUrl: String = "",
    val duration: Int = 0,
    val level: VideoLevel = VideoLevel.BEGINNER,
    val category: VideoCategory = VideoCategory.DAILY_CONVERSATION,
    val transcriptSegments: List<TranscriptSegment> = emptyList(),
    val isWatched: Boolean = false,
    val thumbnailStartColor: Long = 0xFF2563EB,
    val thumbnailEndColor: Long = 0xFF38BDF8
) {
    val durationFormatted: String
        get() {
            val mins = duration / 60
            val secs = duration % 60
            return "%02d:%02d".format(mins, secs)
        }
}
