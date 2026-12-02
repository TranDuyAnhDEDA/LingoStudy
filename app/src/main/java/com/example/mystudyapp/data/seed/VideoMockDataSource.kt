package com.example.mystudyapp.data.seed

import com.example.mystudyapp.data.model.TranscriptSegment
import com.example.mystudyapp.data.model.Video
import com.example.mystudyapp.data.model.VideoCategory
import com.example.mystudyapp.data.model.VideoLevel

object VideoMockDataSource {

    val mockVideos: List<Video> = listOf(
        Video(
            id = "video_01",
            title = "Ordering Coffee at a Cafe",
            titleVi = "Gọi đồ uống tại quán cà phê",
            description = "Learn polite expressions for ordering drinks, choosing sizes, and paying at a coffee shop.",
            descriptionVi = "Học các mẫu câu lịch sự khi gọi món, chọn kích cỡ và thanh toán tại quán cà phê.",
            thumbnailUrl = "",
            videoUrl = "asset:///videos/Coffe.mp4",
            duration = 153,
            level = VideoLevel.BEGINNER,
            category = VideoCategory.DAILY_CONVERSATION,
            isWatched = true,
            thumbnailStartColor = 0xFF2563EB,
            thumbnailEndColor = 0xFF60A5FA,
            transcriptSegments = listOf(
                TranscriptSegment("v01_s1", 13600L, 15615L, "Hi. What would you like?", "Xin chào. Bạn muốn gọi món gì ạ?", listOf("would like")),
                TranscriptSegment("v01_s2", 15615L, 17575L, "I would like a coffee, please!", "Làm ơn cho tôi một ly cà phê!", listOf("coffee")),
                TranscriptSegment("v01_s3", 17760L, 20880L, "No problem. Will you have it here to go?", "Không vấn đề gì. Bạn dùng tại quán hay mang đi?", listOf("to go")),
                TranscriptSegment("v01_s4", 20880L, 22637L, "Could I have it to go?", "Tôi lấy mang đi được không?", listOf("could")),
                TranscriptSegment("v01_s5", 22880L, 25840L, "Ok. What kind of coffee would you like?", "Được thôi. Bạn muốn loại cà phê nào?", listOf("kind of")),
                TranscriptSegment("v01_s6", 25840L, 27322L, "Dark roast, please!", "Cho tôi cà phê rang đậm nhé!", listOf("dark roast")),
                TranscriptSegment("v01_s7", 27322L, 29976L, "and what size would you like?", "và bạn muốn kích cỡ nào ạ?", listOf("size")),
                TranscriptSegment("v01_s8", 30080L, 31760L, "Can I have a medium?", "Cho tôi cỡ vừa được không?", listOf("medium")),
                TranscriptSegment("v01_s9", 31760L, 34727L, "Sure. Would you like sugar and cream?", "Chắc chắn rồi. Bạn có muốn thêm đường và kem không?", listOf("sugar", "cream")),
                TranscriptSegment("v01_s10", 34967L, 36557L, "Yes, please!", "Có, làm ơn!", listOf("please")),
                TranscriptSegment("v01_s11", 38400L, 42072L, "Here you go. Would you like anything else?", "Của bạn đây. Bạn có muốn gọi thêm gì nữa không?", listOf("anything else")),
                TranscriptSegment("v01_s12", 42640L, 43840L, "No, thanks!", "Không, cảm ơn!", listOf("thanks")),
                TranscriptSegment("v01_s13", 43840L, 45600L, "That will be four dollars.", "Của bạn hết bốn đô la ạ.", listOf("dollars")),
                TranscriptSegment("v01_s14", 45600L, 47360L, "Great, thank you!", "Tuyệt vời, cảm ơn bạn!", listOf("great")),
                TranscriptSegment("v01_s15", 47360L, 50084L, "You're welcome. Have a nice day!", "Không có gì. Chúc bạn một ngày tốt lành!", listOf("you're welcome")),
                TranscriptSegment("v01_s16", 54240L, 56145L, "Hi, how can I help you?", "Xin chào, tôi có thể giúp gì cho bạn?", listOf("help")),
                TranscriptSegment("v01_s17", 56145L, 57912L, "Do you have tea?", "Quán bạn có trà không?", listOf("tea")),
                TranscriptSegment("v01_s18", 57912L, 60624L, "Yes, we have many kinds of tea.", "Có ạ, chúng tôi có rất nhiều loại trà.", listOf("many kinds")),
                TranscriptSegment("v01_s19", 60880L, 63360L, "I will have green tea, please!", "Làm ơn cho tôi trà xanh nhé!", listOf("green tea")),
                TranscriptSegment("v01_s20", 63360L, 66160L, "Sure. Will you have it here to go?", "Chắc chắn rồi. Bạn dùng tại đây hay mang đi?", listOf("to go")),
                TranscriptSegment("v01_s21", 66160L, 68160L, "I will have it here, please!", "Tôi sẽ dùng tại quán nhé!", listOf("here")),
                TranscriptSegment("v01_s22", 68160L, 70800L, "Ok. Would you like anything to eat?", "Vâng. Bạn có muốn gọi thêm đồ ăn gì không?", listOf("eat")),
                TranscriptSegment("v01_s23", 70800L, 72720L, "Do you have sandwiches?", "Quán có bánh mì kẹp không?", listOf("sandwiches")),
                TranscriptSegment("v01_s24", 72720L, 76560L, "Sorry, we are out of sandwiches at the moment.", "Xin lỗi, hiện tại chúng tôi vừa hết bánh mì kẹp rồi.", listOf("out of", "at the moment")),
                TranscriptSegment("v01_s25", 76560L, 79200L, "That's fine! Do you have cookies?", "Không sao đâu! Thế quán có bánh quy không?", listOf("cookies")),
                TranscriptSegment("v01_s26", 79200L, 80720L, "Yes, we do!", "Có ạ, chúng tôi có!", listOf("yes")),
                TranscriptSegment("v01_s27", 80720L, 83600L, "Can I have cookies to take away, please?", "Làm ơn cho tôi bánh quy gói mang về nhé?", listOf("take away")),
                TranscriptSegment("v01_s28", 83600L, 87200L, "Yes, of course! Would you like anything else?", "Vâng, tất nhiên rồi! Bạn có cần thêm gì nữa không?", listOf("of course")),
                TranscriptSegment("v01_s29", 87200L, 88792L, "No, thank you.", "Không, cảm ơn bạn.", listOf("thank you")),
                TranscriptSegment("v01_s30", 90640L, 92960L, "That will be ten dollars.", "Tổng cộng của bạn là mười đô la ạ.", listOf("total")),
                TranscriptSegment("v01_s31", 92960L, 95680L, "Thank you! Can I pay with card?", "Cảm ơn! Tôi có thể thanh toán bằng thẻ không?", listOf("pay with card")),
                TranscriptSegment("v01_s32", 95680L, 97170L, "Yes, you can.", "Vâng, được ạ.", listOf("can")),
                TranscriptSegment("v01_s33", 99360L, 101360L, "Can I have the receipt, please?", "Cho tôi xin hóa đơn được không?", listOf("receipt")),
                TranscriptSegment("v01_s34", 101360L, 102837L, "Here it is.", "Của bạn đây ạ.", listOf("here it is")),
                TranscriptSegment("v01_s35", 104000L, 105317L, "Thank you!", "Cảm ơn bạn!", listOf("thank you")),
                TranscriptSegment("v01_s36", 105601L, 108000L, "You're welcome!", "Không có gì ạ!", listOf("you're welcome")),
                TranscriptSegment("v01_s37", 119760L, 122758L, "Hi. Can I have our bill, please!", "Xin chào. Làm ơn cho tôi xin hóa đơn thanh toán!", listOf("bill")),
                TranscriptSegment("v01_s38", 122758L, 126800L, "Yes, for sure. Your total is eight dollars.", "Vâng, chắc chắn rồi. Tổng hóa đơn của bạn là tám đô la.", listOf("for sure", "total")),
                TranscriptSegment("v01_s39", 126800L, 130951L, "Thank you. I will use my loyalty card points today.", "Cảm ơn. Hôm nay tôi sẽ dùng điểm thẻ thành viên.", listOf("loyalty card", "points")),
                TranscriptSegment("v01_s40", 133049L, 138497L, "That's great. You should do that more often... You have lots of points!", "Tuyệt quá. Bạn nên dùng thường xuyên hơn... Bạn có nhiều điểm lắm!", listOf("more often")),
                TranscriptSegment("v01_s41", 138497L, 143120L, "You're right, I should. I have to use some points before they expire.", "Bạn nói đúng, tôi nên thế. Tôi phải dùng bớt điểm trước khi hết hạn.", listOf("expire")),
                TranscriptSegment("v01_s42", 143120L, 147131L, "Don't forget. Your points expire at the end of the month.", "Đừng quên nhé. Điểm của bạn sẽ hết hạn vào cuối tháng này.", listOf("end of the month")),
                TranscriptSegment("v01_s43", 147440L, 150240L, "I will see you tomorrow then. Thank you very much!", "Vậy hẹn gặp lại bạn ngày mai nhé. Cảm ơn rất nhiều!", listOf("tomorrow")),
                TranscriptSegment("v01_s44", 150240L, 152787L, "You're welcome! See you!", "Không có gì! Hẹn gặp lại!", listOf("see you"))
            )
        ),
        Video(
            id = "video_02",
            title = "Greetings and First Introductions",
            titleVi = "Chào hỏi và làm quen lần đầu",
            description = "Natural conversation starters when meeting new friends and asking about hobbies.",
            descriptionVi = "Những câu mở đầu tự nhiên khi gặp gỡ bạn mới và hỏi thăm công việc, sở thích.",
            thumbnailUrl = "",
            videoUrl = "",
            duration = 220,
            level = VideoLevel.BEGINNER,
            category = VideoCategory.FOR_BEGINNERS,
            isWatched = true,
            thumbnailStartColor = 0xFF0284C7,
            thumbnailEndColor = 0xFF38BDF8,
            transcriptSegments = listOf(
                TranscriptSegment(
                    id = "v02_s1",
                    startTime = 0L,
                    endTime = 4000L,
                    englishText = "Hello! It is really nice to meet you.",
                    vietnameseText = "Xin chào! Rất vui được làm quen với bạn.",
                    vocabulary = listOf("nice to meet you")
                ),
                TranscriptSegment(
                    id = "v02_s2",
                    startTime = 4000L,
                    endTime = 8500L,
                    englishText = "Nice to meet you too. What do you do in your free time?",
                    vietnameseText = "Mình cũng rất vui được gặp bạn. Bạn thường làm gì lúc rảnh?",
                    vocabulary = listOf("free time")
                )
            )
        ),
        Video(
            id = "video_03",
            title = "Checking In at the Airport",
            titleVi = "Làm thủ tục check-in tại sân bay",
            description = "Essential vocabulary and dialogues at the check-in counter, baggage drop, and security.",
            descriptionVi = "Từ vựng và hội thoại thực tế tại quầy làm thủ tục, gửi hành lý và kiểm tra an ninh.",
            thumbnailUrl = "",
            videoUrl = "",
            duration = 330,
            level = VideoLevel.BEGINNER,
            category = VideoCategory.TRAVEL,
            isWatched = false,
            thumbnailStartColor = 0xFF1D4ED8,
            thumbnailEndColor = 0xFF3B82F6,
            transcriptSegments = listOf(
                TranscriptSegment(
                    id = "v03_s1",
                    startTime = 0L,
                    endTime = 4500L,
                    englishText = "Good morning. May I see your passport and boarding pass?",
                    vietnameseText = "Chào buổi sáng. Tôi có thể xem hộ chiếu và thẻ lên máy bay của bạn không?",
                    vocabulary = listOf("passport", "boarding pass")
                ),
                TranscriptSegment(
                    id = "v03_s2",
                    startTime = 4500L,
                    endTime = 9500L,
                    englishText = "Here you go. I would like a window seat if possible.",
                    vietnameseText = "Đây ạ. Nếu được thì cho tôi xin ghế cạnh cửa sổ nhé.",
                    vocabulary = listOf("window seat")
                )
            )
        ),
        Video(
            id = "video_04",
            title = "Project Updates in a Team Meeting",
            titleVi = "Thảo luận tiến độ dự án trong cuộc họp",
            description = "How to share opinions, give status updates, and ask professional questions at work.",
            descriptionVi = "Cách trình bày ý kiến, cập nhật công việc và đặt câu hỏi chuyên nghiệp nơi công sở.",
            thumbnailUrl = "",
            videoUrl = "",
            duration = 405,
            level = VideoLevel.INTERMEDIATE,
            category = VideoCategory.WORK,
            isWatched = false,
            thumbnailStartColor = 0xFF1E40AF,
            thumbnailEndColor = 0xFF6366F1,
            transcriptSegments = listOf(
                TranscriptSegment(
                    id = "v04_s1",
                    startTime = 0L,
                    endTime = 5000L,
                    englishText = "Let's walk through the current milestones for this sprint.",
                    vietnameseText = "Hãy cùng điểm qua các cột mốc hiện tại của giai đoạn này.",
                    vocabulary = listOf("milestone", "sprint")
                ),
                TranscriptSegment(
                    id = "v04_s2",
                    startTime = 5000L,
                    endTime = 10000L,
                    englishText = "We are on schedule, though we need extra time for testing.",
                    vietnameseText = "Chúng ta vẫn đúng tiến độ, tuy nhiên cần thêm thời gian để kiểm thử.",
                    vocabulary = listOf("on schedule")
                )
            )
        ),
        Video(
            id = "video_05",
            title = "Morning Routine and Daily Habits",
            titleVi = "Một ngày làm việc và thói quen buổi sáng",
            description = "Practice listening to natural storytelling about daily routines and time management.",
            descriptionVi = "Luyện nghe câu kể tự nhiên về sinh hoạt hàng ngày, quản lý thời gian và thư giãn.",
            thumbnailUrl = "",
            videoUrl = "",
            duration = 310,
            level = VideoLevel.INTERMEDIATE,
            category = VideoCategory.LIFESTYLE,
            isWatched = true,
            thumbnailStartColor = 0xFF0369A1,
            thumbnailEndColor = 0xFF0EA5E9,
            transcriptSegments = listOf(
                TranscriptSegment(
                    id = "v05_s1",
                    startTime = 0L,
                    endTime = 5000L,
                    englishText = "I usually wake up at six thirty and stretch for ten minutes.",
                    vietnameseText = "Tôi thường thức dậy lúc sáu giờ rưỡi và giãn cơ trong mười phút.",
                    vocabulary = listOf("stretch", "routine")
                )
            )
        ),
        Video(
            id = "video_06",
            title = "Intonation Practice with Animated Clips",
            titleVi = "Học ngữ điệu qua trích đoạn hoạt hình ngắn",
            description = "Get familiar with linking sounds, word stress, and natural expressions through movie clips.",
            descriptionVi = "Làm quen với cách nối âm, nhấn trọng âm và biểu cảm tự nhiên qua hội thoại phim.",
            thumbnailUrl = "",
            videoUrl = "",
            duration = 290,
            level = VideoLevel.INTERMEDIATE,
            category = VideoCategory.MOVIES_ANIMATION,
            isWatched = false,
            thumbnailStartColor = 0xFF4F46E5,
            thumbnailEndColor = 0xFF818CF8,
            transcriptSegments = listOf(
                TranscriptSegment(
                    id = "v06_s1",
                    startTime = 0L,
                    endTime = 4500L,
                    englishText = "Wait a minute! Did you actually figure out the secret?",
                    vietnameseText = "Khoan đã nào! Cậu thực sự đã tìm ra bí mật đó rồi sao?",
                    vocabulary = listOf("figure out")
                )
            )
        ),
        Video(
            id = "video_07",
            title = "Global Tech News and AI Trends",
            titleVi = "Bản tin công nghệ và xu hướng AI toàn cầu",
            description = "Expand academic vocabulary and listening comprehension at natural news anchor speed.",
            descriptionVi = "Nâng cao vốn từ vựng học thuật và khả năng nghe hiểu tốc độ chuẩn qua bản tin thời sự.",
            thumbnailUrl = "",
            videoUrl = "",
            duration = 440,
            level = VideoLevel.ADVANCED,
            category = VideoCategory.NEWS,
            isWatched = false,
            thumbnailStartColor = 0xFF0F172A,
            thumbnailEndColor = 0xFF2563EB,
            transcriptSegments = listOf(
                TranscriptSegment(
                    id = "v07_s1",
                    startTime = 0L,
                    endTime = 5500L,
                    englishText = "Artificial intelligence is rapidly transforming modern education worldwide.",
                    vietnameseText = "Trí tuệ nhân tạo đang nhanh chóng thay đổi nền giáo dục hiện đại trên toàn cầu.",
                    vocabulary = listOf("transform", "rapidly")
                )
            )
        ),
        Video(
            id = "video_08",
            title = "Acing Your English Job Interview",
            titleVi = "Phỏng vấn xin việc bằng tiếng Anh",
            description = "Strategies to answer challenging questions about strengths, experience, and career goals.",
            descriptionVi = "Chiến lược trả lời các câu hỏi hóc búa về điểm mạnh, kinh nghiệm và định hướng nghề nghiệp.",
            thumbnailUrl = "",
            videoUrl = "",
            duration = 485,
            level = VideoLevel.ADVANCED,
            category = VideoCategory.WORK,
            isWatched = false,
            thumbnailStartColor = 0xFF1E3A8A,
            thumbnailEndColor = 0xFF0284C7,
            transcriptSegments = listOf(
                TranscriptSegment(
                    id = "v08_s1",
                    startTime = 0L,
                    endTime = 5500L,
                    englishText = "Could you tell me about a challenge you overcame in your previous role?",
                    vietnameseText = "Bạn có thể chia sẻ về một thử thách bạn đã vượt qua ở vị trí trước đây không?",
                    vocabulary = listOf("overcome", "previous role")
                )
            )
        ),
        Video(
            id = "video_09",
            title = "Asking for Directions and Taking the Subway",
            titleVi = "Hỏi đường và di chuyển bằng tàu điện",
            description = "Essential phrases for independent travel and communicating with locals abroad.",
            descriptionVi = "Các cụm từ thiết yếu khi đi du lịch tự túc và giao tiếp với người dân bản địa.",
            thumbnailUrl = "",
            videoUrl = "",
            duration = 295,
            level = VideoLevel.INTERMEDIATE,
            category = VideoCategory.TRAVEL,
            isWatched = false,
            thumbnailStartColor = 0xFF0D9488,
            thumbnailEndColor = 0xFF38BDF8,
            transcriptSegments = listOf(
                TranscriptSegment(
                    id = "v09_s1",
                    startTime = 0L,
                    endTime = 5000L,
                    englishText = "Excuse me, which line should I take to get to Central Station?",
                    vietnameseText = "Xin lỗi, tôi nên đi tuyến tàu nào để tới Ga Trung tâm ạ?",
                    vocabulary = listOf("subway line", "Central Station")
                )
            )
        )
    )
}
