package com.example.mystudyapp.data.seed

import com.example.mystudyapp.data.model.Grammar
import com.example.mystudyapp.data.model.Listening
import com.example.mystudyapp.data.model.Pronunciation
import com.example.mystudyapp.data.model.Quiz
import com.example.mystudyapp.data.model.Vocabulary

object BeginnerUnits9To10Data {

    val vocabularies: List<Vocabulary> = listOf(
        // lesson_3_1_1: At the Airport
        Vocabulary("v_3_1_1_1", "lesson_3_1_1", "Passport", "hộ chiếu", "hộ chiếu", "noun", "Please show your passport at check-in.", "Vui lòng xuất trình hộ chiếu tại quầy làm thủ tục.", "Vui lòng xuất trình hộ chiếu tại quầy làm thủ tục.", "", "/ˈpæspɔːrt/", 1),
        Vocabulary("v_3_1_1_2", "lesson_3_1_1", "Boarding pass", "thẻ lên máy bay", "thẻ lên máy bay", "noun", "Here is your boarding pass for flight VN210.", "Đây là thẻ lên máy bay của chuyến bay VN210.", "Đây là thẻ lên máy bay của chuyến bay VN210.", "", "/ˈbɔːrdɪŋ pæs/", 2),
        Vocabulary("v_3_1_1_3", "lesson_3_1_1", "Luggage", "hành lý", "hành lý", "noun", "How many pieces of luggage do you have?", "Bạn có bao nhiêu kiện hành lý?", "Bạn có bao nhiêu kiện hành lý?", "", "/ˈlʌɡɪdʒ/", 3),
        Vocabulary("v_3_1_1_4", "lesson_3_1_1", "Check in", "làm thủ tục (sân bay)", "làm thủ tục (sân bay)", "phrase", "We need to check in two hours early.", "Chúng ta cần làm thủ tục sớm hai tiếng.", "Chúng ta cần làm thủ tục sớm hai tiếng.", "", "/tʃek ɪn/", 4),
        Vocabulary("v_3_1_1_5", "lesson_3_1_1", "Gate", "cổng lên máy bay", "cổng lên máy bay", "noun", "Our flight leaves from Gate 12.", "Chuyến bay của chúng ta khởi hành từ Cổng 12.", "Chuyến bay của chúng ta khởi hành từ Cổng 12.", "", "/ɡeɪt/", 5),
        Vocabulary("v_3_1_1_6", "lesson_3_1_1", "Flight", "chuyến bay", "chuyến bay", "noun", "The flight to Da Nang is on time.", "Chuyến bay đi Đà Nẵng đúng giờ.", "Chuyến bay đi Đà Nẵng đúng giờ.", "", "/flaɪt/", 6),
        Vocabulary("v_3_1_1_7", "lesson_3_1_1", "Window seat", "ghế cạnh cửa sổ", "ghế cạnh cửa sổ", "noun", "I would like a window seat, please.", "Làm ơn cho tôi một ghế cạnh cửa sổ.", "Làm ơn cho tôi một ghế cạnh cửa sổ.", "", "/ˈwɪndoʊ siːt/", 7),
        Vocabulary("v_3_1_1_8", "lesson_3_1_1", "Delayed", "bị hoãn, trễ", "bị hoãn, trễ", "adjective", "Sorry, the flight is delayed by thirty minutes.", "Xin lỗi, chuyến bay bị hoãn ba mươi phút.", "Xin lỗi, chuyến bay bị hoãn ba mươi phút.", "", "/dɪˈleɪd/", 8),
        Vocabulary("v_3_1_1_9", "lesson_3_1_1", "Security", "an ninh (kiểm tra an ninh)", "an ninh (kiểm tra an ninh)", "noun", "Please go through security over there.", "Vui lòng đi qua cửa kiểm tra an ninh ở đằng kia.", "Vui lòng đi qua cửa kiểm tra an ninh ở đằng kia.", "", "/sɪˈkjʊrəti/", 9),
        Vocabulary("v_3_1_1_10", "lesson_3_1_1", "Departure", "sự khởi hành", "sự khởi hành", "noun", "Check the departure time on the screen.", "Hãy kiểm tra giờ khởi hành trên màn hình.", "Hãy kiểm tra giờ khởi hành trên màn hình.", "", "/dɪˈpɑːrtʃər/", 10),

        // lesson_3_1_2: At the Hotel
        Vocabulary("v_3_1_2_1", "lesson_3_1_2", "Reservation", "sự đặt phòng trước", "sự đặt phòng trước", "noun", "I have a reservation under the name Tran.", "Tôi có đặt phòng trước dưới tên Trần.", "Tôi có đặt phòng trước dưới tên Trần.", "", "/ˌrezərˈveɪʃn/", 1),
        Vocabulary("v_3_1_2_2", "lesson_3_1_2", "Reception", "quầy lễ tân", "quầy lễ tân", "noun", "Ask the reception for the Wi-Fi password.", "Hãy hỏi quầy lễ tân mật khẩu Wi-Fi.", "Hãy hỏi quầy lễ tân mật khẩu Wi-Fi.", "", "/rɪˈsepʃn/", 2),
        Vocabulary("v_3_1_2_3", "lesson_3_1_2", "Key card", "thẻ từ mở phòng", "thẻ từ mở phòng", "noun", "Here is your room key card.", "Đây là thẻ từ mở phòng của quý khách.", "Đây là thẻ từ mở phòng của quý khách.", "", "/kiː kɑːrd/", 3),
        Vocabulary("v_3_1_2_4", "lesson_3_1_2", "Single room", "phòng đơn", "phòng đơn", "noun", "I booked a single room for two nights.", "Tôi đã đặt một phòng đơn cho hai đêm.", "Tôi đã đặt một phòng đơn cho hai đêm.", "", "/ˈsɪŋɡl ruːm/", 4),
        Vocabulary("v_3_1_2_5", "lesson_3_1_2", "Double room", "phòng đôi", "phòng đôi", "noun", "The double room has a sea view.", "Phòng đôi có hướng nhìn ra biển.", "Phòng đôi có hướng nhìn ra biển.", "", "/ˈdʌbl ruːm/", 5),
        Vocabulary("v_3_1_2_6", "lesson_3_1_2", "Check out", "trả phòng", "trả phòng", "phrase", "What time do we need to check out?", "Mấy giờ chúng tôi phải trả phòng?", "Mấy giờ chúng tôi phải trả phòng?", "", "/tʃek aʊt/", 6),
        Vocabulary("v_3_1_2_7", "lesson_3_1_2", "Elevator", "thang máy", "thang máy", "noun", "Take the elevator to the fifth floor.", "Hãy đi thang máy lên tầng năm.", "Hãy đi thang máy lên tầng năm.", "", "/ˈelɪveɪtər/", 7),
        Vocabulary("v_3_1_2_8", "lesson_3_1_2", "Towel", "khăn tắm", "khăn tắm", "noun", "Could we have two extra towels?", "Cho chúng tôi xin thêm hai chiếc khăn tắm được không?", "Cho chúng tôi xin thêm hai chiếc khăn tắm được không?", "", "/ˈtaʊəl/", 8),
        Vocabulary("v_3_1_2_9", "lesson_3_1_2", "Breakfast included", "bao gồm bữa sáng", "bao gồm bữa sáng", "phrase", "Is breakfast included with this room?", "Phòng này có bao gồm bữa sáng không?", "Phòng này có bao gồm bữa sáng không?", "", "/ˈbrekfəst ɪnˈkluːdɪd/", 9),
        Vocabulary("v_3_1_2_10", "lesson_3_1_2", "Guest", "khách lưu trú", "khách lưu trú", "noun", "Our hotel welcomes guests from everywhere.", "Khách sạn của chúng tôi chào đón du khách từ khắp nơi.", "Khách sạn của chúng tôi chào đón du khách từ khắp nơi.", "", "/ɡest/", 10),

        // lesson_3_1_3: Asking for Directions (Travel & Transport)
        Vocabulary("v_3_1_3_1", "lesson_3_1_3", "Ticket", "vé", "vé", "noun", "Where can I buy a train ticket?", "Tôi có thể mua vé tàu ở đâu?", "Tôi có thể mua vé tàu ở đâu?", "", "/ˈtɪkɪt/", 1),
        Vocabulary("v_3_1_3_2", "lesson_3_1_3", "One-way", "một chiều", "một chiều", "adjective", "A one-way ticket to Hue, please.", "Cho tôi một vé một chiều đi Huế.", "Cho tôi một vé một chiều đi Huế.", "", "/ˌwʌn ˈweɪ/", 2),
        Vocabulary("v_3_1_3_3", "lesson_3_1_3", "Round-trip", "khứ hồi", "khứ hồi", "adjective", "A round-trip ticket is cheaper.", "Vé khứ hồi rẻ hơn.", "Vé khứ hồi rẻ hơn.", "", "/ˌraʊnd ˈtrɪp/", 3),
        Vocabulary("v_3_1_3_4", "lesson_3_1_3", "Platform", "sân ga", "sân ga", "noun", "The train leaves from Platform 3.", "Tàu khởi hành từ Sân ga số 3.", "Tàu khởi hành từ Sân ga số 3.", "", "/ˈplætfɔːrm/", 4),
        Vocabulary("v_3_1_3_5", "lesson_3_1_3", "Taxi", "xe taxi", "xe taxi", "noun", "Let's take a taxi to the city center.", "Chúng ta hãy bắt taxi vào trung tâm thành phố.", "Chúng ta hãy bắt taxi vào trung tâm thành phố.", "", "/ˈtæksi/", 5),
        Vocabulary("v_3_1_3_6", "lesson_3_1_3", "Subway", "tàu điện ngầm", "tàu điện ngầm", "noun", "The subway is fast during rush hour.", "Tàu điện ngầm đi rất nhanh vào giờ cao điểm.", "Tàu điện ngầm đi rất nhanh vào giờ cao điểm.", "", "/ˈsʌbweɪ/", 6),
        Vocabulary("v_3_1_3_7", "lesson_3_1_3", "Tourist", "khách du lịch", "khách du lịch", "noun", "Many tourists visit the old town.", "Nhiều khách du lịch ghé thăm phố cổ.", "Nhiều khách du lịch ghé thăm phố cổ.", "", "/ˈtʊrɪst/", 7),
        Vocabulary("v_3_1_3_8", "lesson_3_1_3", "Destination", "điểm đến", "điểm đến", "noun", "Hoi An is a popular destination.", "Hội An là một điểm đến nổi tiếng.", "Hội An là một điểm đến nổi tiếng.", "", "/ˌdestɪˈneɪʃn/", 8),
        Vocabulary("v_3_1_3_9", "lesson_3_1_3", "Timetable", "lịch trình tàu xe", "lịch trình tàu xe", "noun", "Check the bus timetable before leaving.", "Hãy xem lịch trình xe buýt trước khi đi.", "Hãy xem lịch trình xe buýt trước khi đi.", "", "/ˈtaɪmteɪbl/", 9),
        Vocabulary("v_3_1_3_10", "lesson_3_1_3", "Arrive", "đến nơi", "đến nơi", "verb", "When does the train arrive?", "Mấy giờ tàu đến nơi?", "Mấy giờ tàu đến nơi?", "", "/əˈraɪv/", 10),

        // lesson_b1_10_1: Making Social Plans
        Vocabulary("v_b1_10_1_1", "lesson_b1_10_1", "Plan", "kế hoạch", "kế hoạch", "noun", "Do you have any plans this Saturday?", "Thứ Bảy này bạn có kế hoạch gì không?", "Thứ Bảy này bạn có kế hoạch gì không?", "", "/plæn/", 1),
        Vocabulary("v_b1_10_1_2", "lesson_b1_10_1", "Free", "rảnh rỗi", "rảnh rỗi", "adjective", "Are you free tomorrow evening?", "Tối mai bạn có rảnh không?", "Tối mai bạn có rảnh không?", "", "/friː/", 2),
        Vocabulary("v_b1_10_1_3", "lesson_b1_10_1", "Invite", "mời", "mời", "verb", "I want to invite you to my party.", "Tôi muốn mời bạn đến bữa tiệc của tôi.", "Tôi muốn mời bạn đến bữa tiệc của tôi.", "", "/ɪnˈvaɪt/", 3),
        Vocabulary("v_b1_10_1_4", "lesson_b1_10_1", "Hang out", "đi chơi cùng nhau", "đi chơi cùng nhau", "phrase", "Let's hang out after work.", "Sau giờ làm đi chơi cùng nhau nhé.", "Sau giờ làm đi chơi cùng nhau nhé.", "", "/hæŋ aʊt/", 4),
        Vocabulary("v_b1_10_1_5", "lesson_b1_10_1", "Movie", "bộ phim", "bộ phim", "noun", "Do you want to watch a movie?", "Bạn có muốn đi xem phim không?", "Bạn có muốn đi xem phim không?", "", "/ˈmuːvi/", 5),
        Vocabulary("v_b1_10_1_6", "lesson_b1_10_1", "Picnic", "buổi dã ngoại", "buổi dã ngoại", "noun", "We are having a picnic in the park.", "Chúng tôi sẽ đi dã ngoại ở công viên.", "Chúng tôi sẽ đi dã ngoại ở công viên.", "", "/ˈpɪknɪk/", 6),
        Vocabulary("v_b1_10_1_7", "lesson_b1_10_1", "Sounds great", "nghe tuyệt đấy", "nghe tuyệt đấy", "phrase", "Coffee at five? That sounds great!", "Uống cà phê lúc 5 giờ nhé? Nghe tuyệt đấy!", "Uống cà phê lúc 5 giờ nhé? Nghe tuyệt đấy!", "", "/saʊndz ɡreɪt/", 7),
        Vocabulary("v_b1_10_1_8", "lesson_b1_10_1", "Join", "tham gia", "tham gia", "verb", "Would you like to join us?", "Bạn có muốn tham gia cùng chúng tôi không?", "Bạn có muốn tham gia cùng chúng tôi không?", "", "/dʒɔɪn/", 8),
        Vocabulary("v_b1_10_1_9", "lesson_b1_10_1", "Meet up", "gặp mặt", "gặp mặt", "phrase", "Let's meet up at the bookstore.", "Chúng ta hẹn gặp ở hiệu sách nhé.", "Chúng ta hẹn gặp ở hiệu sách nhé.", "", "/miːt ʌp/", 9),
        Vocabulary("v_b1_10_1_10", "lesson_b1_10_1", "Tonight", "tối nay", "tối nay", "adverb", "See you tonight at seven!", "Hẹn gặp bạn tối nay lúc bảy giờ!", "Hẹn gặp bạn tối nay lúc bảy giờ!", "", "/təˈnaɪt/", 10),

        // lesson_b1_10_2: Polite Requests with 'Would Like'
        Vocabulary("v_b1_10_2_1", "lesson_b1_10_2", "Would like", "muốn (lịch sự)", "muốn (lịch sự)", "phrase", "I would like a glass of water.", "Tôi muốn xin một ly nước lọc.", "Tôi muốn xin một ly nước lọc.", "", "/wʊd laɪk/", 1),
        Vocabulary("v_b1_10_2_2", "lesson_b1_10_2", "Could you", "bạn có thể (lịch sự)", "bạn có thể (lịch sự)", "phrase", "Could you speak more slowly?", "Bạn có thể nói chậm hơn được không?", "Bạn có thể nói chậm hơn được không?", "", "/kʊd juː/", 2),
        Vocabulary("v_b1_10_2_3", "lesson_b1_10_2", "Help", "giúp đỡ", "giúp đỡ", "verb", "Can you help me carry this box?", "Bạn giúp tôi bê chiếc hộp này được không?", "Bạn giúp tôi bê chiếc hộp này được không?", "", "/help/", 3),
        Vocabulary("v_b1_10_2_4", "lesson_b1_10_2", "Borrow", "mượn", "mượn", "verb", "May I borrow your pen?", "Tôi có thể mượn bút của bạn không?", "Tôi có thể mượn bút của bạn không?", "", "/ˈbɑːroʊ/", 4),
        Vocabulary("v_b1_10_2_5", "lesson_b1_10_2", "Lend", "cho mượn", "cho mượn", "verb", "Could you lend me your charger?", "Bạn cho tôi mượn sạc điện thoại được không?", "Bạn cho tôi mượn sạc điện thoại được không?", "", "/lend/", 5),
        Vocabulary("v_b1_10_2_6", "lesson_b1_10_2", "Repeat", "nhắc lại, lặp lại", "nhắc lại, lặp lại", "verb", "Could you repeat that, please?", "Bạn có thể nhắc lại điều đó không?", "Bạn có thể nhắc lại điều đó không?", "", "/rɪˈpiːt/", 6),
        Vocabulary("v_b1_10_2_7", "lesson_b1_10_2", "Certainly", "chắc chắn rồi", "chắc chắn rồi", "adverb", "Certainly! I am happy to help.", "Chắc chắn rồi! Tôi rất sẵn lòng giúp.", "Chắc chắn rồi! Tôi rất sẵn lòng giúp.", "", "/ˈsɜːrtnli/", 7),
        Vocabulary("v_b1_10_2_8", "lesson_b1_10_2", "No problem", "không vấn đề gì", "không vấn đề gì", "phrase", "No problem, take your time.", "Không vấn đề gì đâu, cứ từ từ nhé.", "Không vấn đề gì đâu, cứ từ từ nhé.", "", "/noʊ ˈprɑːbləm/", 8),
        Vocabulary("v_b1_10_2_9", "lesson_b1_10_2", "Favor", "sự giúp đỡ, ân huệ", "sự giúp đỡ, ân huệ", "noun", "Could you do me a favor?", "Bạn có thể giúp tôi một việc được không?", "Bạn có thể giúp tôi một việc được không?", "", "/ˈfeɪvər/", 9),
        Vocabulary("v_b1_10_2_10", "lesson_b1_10_2", "Polite", "lịch sự", "lịch sự", "adjective", "Using 'please' makes requests polite.", "Dùng 'please' giúp lời đề nghị lịch sự hơn.", "Dùng 'please' giúp lời đề nghị lịch sự hơn.", "", "/pəˈlaɪt/", 10),

        // lesson_b1_10_3: Course Wrap-Up & Review
        Vocabulary("v_b1_10_3_1", "lesson_b1_10_3", "Practice", "luyện tập", "luyện tập", "verb", "Practice English for fifteen minutes daily.", "Hãy luyện tiếng Anh mười lăm phút mỗi ngày.", "Hãy luyện tiếng Anh mười lăm phút mỗi ngày.", "", "/ˈpræktɪs/", 1),
        Vocabulary("v_b1_10_3_2", "lesson_b1_10_3", "Improve", "cải thiện", "cải thiện", "verb", "Your listening skills improve every week.", "Kỹ năng nghe của bạn tiến bộ mỗi tuần.", "Kỹ năng nghe của bạn tiến bộ mỗi tuần.", "", "/ɪmˈpruːv/", 2),
        Vocabulary("v_b1_10_3_3", "lesson_b1_10_3", "Confident", "tự tin", "tự tin", "adjective", "Feel confident when you speak English.", "Hãy tự tin khi bạn nói tiếng Anh.", "Hãy tự tin khi bạn nói tiếng Anh.", "", "/ˈkɑːnfɪdənt/", 3),
        Vocabulary("v_b1_10_3_4", "lesson_b1_10_3", "Goal", "mục tiêu", "mục tiêu", "noun", "My goal is fluent daily conversation.", "Mục tiêu của tôi là giao tiếp hằng ngày trôi chảy.", "Mục tiêu của tôi là giao tiếp hằng ngày trôi chảy.", "", "/ɡoʊl/", 4),
        Vocabulary("v_b1_10_3_5", "lesson_b1_10_3", "Review", "ôn tập", "ôn tập", "verb", "Let's review all ten units together.", "Hãy cùng ôn lại cả mười bài học nhé.", "Hãy cùng ôn lại cả mười bài học nhé.", "", "/rɪˈvjuː/", 5),
        Vocabulary("v_b1_10_3_6", "lesson_b1_10_3", "Progress", "sự tiến bộ", "sự tiến bộ", "noun", "You made great progress in this course.", "Bạn đã có sự tiến bộ vượt bậc trong khóa học này.", "Bạn đã có sự tiến bộ vượt bậc trong khóa học này.", "", "/ˈprɑːɡres/", 6),
        Vocabulary("v_b1_10_3_7", "lesson_b1_10_3", "Conversation", "cuộc hội thoại", "cuộc hội thoại", "noun", "Start a simple conversation with a friend.", "Hãy bắt đầu một cuộc hội thoại đơn giản với bạn bè.", "Hãy bắt đầu một cuộc hội thoại đơn giản với bạn bè.", "", "/ˌkɑːnvərˈseɪʃn/", 7),
        Vocabulary("v_b1_10_3_8", "lesson_b1_10_3", "Vocabulary", "từ vựng", "từ vựng", "noun", "Review new vocabulary before sleeping.", "Hãy ôn lại từ vựng mới trước khi đi ngủ.", "Hãy ôn lại từ vựng mới trước khi đi ngủ.", "", "/voʊˈkæbjəleri/", 8),
        Vocabulary("v_b1_10_3_9", "lesson_b1_10_3", "Understand", "hiểu", "hiểu", "verb", "Now I understand common English phrases.", "Giờ tôi đã hiểu các cụm từ tiếng Anh thông dụng.", "Giờ tôi đã hiểu các cụm từ tiếng Anh thông dụng.", "", "/ˌʌndərˈstænd/", 9),
        Vocabulary("v_b1_10_3_10", "lesson_b1_10_3", "Ready", "sẵn sàng", "sẵn sàng", "adjective", "You are ready for the next level!", "Bạn đã sẵn sàng cho cấp độ tiếp theo rồi!", "Bạn đã sẵn sàng cho cấp độ tiếp theo rồi!", "", "/ˈredi/", 10)
    )

    val grammars: List<Grammar> = listOf(
        Grammar(
            id = "g_3_1_1_1",
            lessonId = "lesson_3_1_1",
            title = "Essential Airport Check-In Phrases",
            titleVi = "Cụm từ & Cấu trúc giao tiếp tại Sân bay",
            explanation = "Learn useful expressions for check-in, seat requests, and flight status.",
            explanationVi = "1. LÀM THỦ TỤC CHECK-IN:\n- Please show your passport. (Vui lòng xuất trình hộ chiếu.)\n- How many pieces of luggage do you have? (Bạn có mấy kiện hành lý?)\n\n2. CHỌN CHỖ NGỒI LỊCH SỰ:\n- I would like a window seat, please. (Cho tôi ghế cửa sổ.)\n\n3. TÌNH TRẠNG CHUYẾN BAY:\n- on time (đúng giờ) <-> delayed (bị hoãn).",
            examples = listOf("Please show your passport at check-in.", "I would like a window seat, please.", "Our flight leaves from Gate 12."),
            examplesVi = listOf("Vui lòng xuất trình hộ chiếu tại quầy làm thủ tục.", "Làm ơn cho tôi một ghế cạnh cửa sổ.", "Chuyến bay của chúng ta khởi hành từ Cổng 12."),
            order = 1
        ),
        Grammar(
            id = "g_3_1_2_1",
            lessonId = "lesson_3_1_2",
            title = "Hotel Check-In & Polite Requests",
            titleVi = "Nhận phòng Khách sạn & Yêu cầu dịch vụ",
            explanation = "Check into a hotel and politely ask about facilities and check-out time.",
            explanationVi = "1. NHẬN PHÒNG (CHECK IN):\n- I have a reservation under the name [Tên]. (Tôi có đặt phòng tên...)\n- single room (phòng đơn) / double room (phòng đôi).\n\n2. HỎI THÔNG TIN DỊCH VỤ:\n- Is breakfast included? (Có bao gồm bữa sáng không?)\n- What time do we need to check out? (Mấy giờ phải trả phòng?)\n\n3. XIN THÊM ĐỒ DÙNG:\n- Could we have two extra towels?",
            examples = listOf("I have a reservation under the name Tran.", "Is breakfast included with this room?", "Could we have two extra towels?"),
            examplesVi = listOf("Tôi có đặt phòng trước dưới tên Trần.", "Phòng này có bao gồm bữa sáng không?", "Cho chúng tôi xin thêm hai chiếc khăn tắm được không?"),
            order = 1
        ),
        Grammar(
            id = "g_3_1_3_1",
            lessonId = "lesson_3_1_3",
            title = "Buying Tickets & Asking Transport Schedules",
            titleVi = "Mua vé tàu xe & Hỏi lịch trình di chuyển",
            explanation = "Use 'Where can I buy...?' and 'When does... arrive?' for smooth travel.",
            explanationVi = "1. MUA VÉ TÀU / XE:\n- Where can I buy a train ticket?\n- A one-way ticket (vé một chiều) / A round-trip ticket (vé khứ hồi).\n\n2. HỎI GIỜ TÀU CHẠY & SÂN GA:\n- When does the train arrive / leave? (Mấy giờ tàu đến / chạy?)\n- The train leaves from Platform 3. (Tàu đi từ Sân ga số 3.)",
            examples = listOf("Where can I buy a train ticket?", "A round-trip ticket is cheaper.", "The train leaves from Platform 3."),
            examplesVi = listOf("Tôi có thể mua vé tàu ở đâu?", "Vé khứ hồi rẻ hơn.", "Tàu khởi hành từ Sân ga số 3."),
            order = 1
        ),
        Grammar(
            id = "g_b1_10_1_1",
            lessonId = "lesson_b1_10_1",
            title = "Making Invitations: 'Let's...' & 'Do you want to...?'",
            titleVi = "Rủ bạn bè & Lên kế hoạch với 'Let's' và 'Do you want to'",
            explanation = "Use friendly invitation patterns and natural responses.",
            explanationVi = "1. ĐƯA RA LỜI MỜI:\n- Let's + V nguyên mẫu: Let's hang out after work! Let's meet up at 7.\n- Do you want to + V nguyên mẫu? (Bạn có muốn... không?)\n- Would you like to + V nguyên mẫu? (Lịch sự hơn)\n\n2. ĐỒNG Ý LỜI MỜI:\n- That sounds great! / Sure, I'd love to!",
            examples = listOf("Are you free tomorrow evening?", "Do you want to watch a movie?", "Let's meet up at the bookstore."),
            examplesVi = listOf("Tối mai bạn có rảnh không?", "Bạn có muốn đi xem phim không?", "Chúng ta hẹn gặp ở hiệu sách nhé."),
            order = 1
        ),
        Grammar(
            id = "g_b1_10_2_1",
            lessonId = "lesson_b1_10_2",
            title = "Polite Requests: 'Would like', 'Could you', 'May I'",
            titleVi = "Yêu cầu lịch sự với 'Would like', 'Could you', 'May I'",
            explanation = "Make requests politely in daily and workplace situations.",
            explanationVi = "1. WOULD LIKE (Muốn gì / muốn làm gì):\n- S + would like + Danh từ / to V.\n- VD: I would like a glass of water.\n\n2. NHỜ VẢ LỊCH SỰ:\n- Could you + V nguyên mẫu, please? (Bạn có thể... giúp tôi không?)\n- May I + V nguyên mẫu? (Tôi có thể... được không? - dùng khi xin phép).\n\n3. ĐÁP LẠI LỊCH SỰ:\n- Certainly! / No problem!",
            examples = listOf("I would like a glass of water.", "Could you speak more slowly?", "May I borrow your pen? - Certainly!"),
            examplesVi = listOf("Tôi muốn xin một ly nước lọc.", "Bạn có thể nói chậm hơn được không?", "Tôi mượn bút bạn được không? - Chắc chắn rồi!"),
            order = 1
        ),
        Grammar(
            id = "g_b1_10_3_1",
            lessonId = "lesson_b1_10_3",
            title = "Course Consolidation: Key Beginner Patterns",
            titleVi = "Tổng hợp các cấu trúc nền tảng đã học",
            explanation = "Review To Be, Simple Present, There is/are, and Polite Requests.",
            explanationVi = "1. ĐỘNG TỪ TO BE & HIỆN TẠI ĐƠN:\n- Giới thiệu bản thân, quốc tịch, nghề nghiệp (I am a student / I work for...).\n- Thói quen hằng ngày với trạng từ tần suất (always, usually, sometimes).\n\n2. THERE IS / THERE ARE & VỊ TRÍ:\n- Mô tả nhà cửa, đường phố (next to, opposite, between).\n\n3. GIAO TIẾP THỰC TẾ:\n- Gọi món, hỏi giá, mua vé, du lịch và đặt lịch hẹn lịch sự với 'would like / could you'.",
            examples = listOf("My goal is fluent daily conversation.", "Let's review all ten units together.", "You are ready for the next level!"),
            examplesVi = listOf("Mục tiêu của tôi là giao tiếp hằng ngày trôi chảy.", "Hãy cùng ôn lại cả mười bài học nhé.", "Bạn đã sẵn sàng cho cấp độ tiếp theo rồi!"),
            order = 1
        )
    )

    val grammarQuickQuizzes: List<Quiz> = listOf(
        // lesson_3_1_1
        Quiz("gq_3_1_1_1", "lesson_3_1_1", "grammar_quick", "Thẻ lên máy bay trong tiếng Anh gọi là gì?", "Thẻ lên máy bay trong tiếng Anh gọi là gì?", listOf("Boarding pass", "Passport", "Luggage", "Departure"), "Boarding pass", "'Boarding pass' là thẻ lên máy bay.", 2, 1),
        Quiz("gq_3_1_1_2", "lesson_3_1_1", "grammar_quick", "Từ 'Delayed' khi nói về chuyến bay nghĩa là gì?", "Từ 'Delayed' khi nói về chuyến bay nghĩa là gì?", listOf("Bị hoãn, trễ giờ", "Bay sớm", "Hạ cánh an toàn", "Đúng giờ"), "Bị hoãn, trễ giờ", "'Delayed' nghĩa là bị trễ, hoãn lại.", 2, 2),
        Quiz("gq_3_1_1_3", "lesson_3_1_1", "grammar_quick", "Câu nào dùng để xin ghế cạnh cửa sổ một cách lịch sự?", "Câu nào dùng để xin ghế cạnh cửa sổ một cách lịch sự?", listOf("I would like a window seat, please.", "Give me a window seat.", "Window seat for me.", "Where is passport?"), "I would like a window seat, please.", "Dùng 'I would like..., please' để yêu cầu lịch sự.", 2, 3),
        Quiz("gq_3_1_1_4", "lesson_3_1_1", "grammar_quick", "Cụm 'Check in' ở sân bay nghĩa là gì?", "Cụm 'Check in' ở sân bay nghĩa là gì?", listOf("Làm thủ tục lên chuyến bay", "Nhận hành lý khi về", "Rời khỏi sân bay", "Mua đồ miễn thuế"), "Làm thủ tục lên chuyến bay", "'Check in' là làm thủ tục nhận vé/gửi hành lý.", 2, 4),
        Quiz("gq_3_1_1_5", "lesson_3_1_1", "grammar_quick", "Danh từ 'Luggage' có đếm được trực tiếp (thêm s) không?", "Danh từ 'Luggage' có đếm được trực tiếp (thêm s) không?", listOf("Không, dùng 'pieces of luggage'", "Có, luggages", "Có, a luggage", "Tùy từng chuyến bay"), "Không, dùng 'pieces of luggage'", "'Luggage' là danh từ không đếm được.", 2, 5),

        // lesson_3_1_2
        Quiz("gq_3_1_2_1", "lesson_3_1_2", "grammar_quick", "Khi đã đặt phòng trước, bạn nói câu nào với lễ tân?", "Khi đã đặt phòng trước, bạn nói câu nào với lễ tân?", listOf("I have a reservation.", "I have a towel.", "I have a check out.", "I take the elevator."), "I have a reservation.", "'reservation' là sự đặt phòng trước.", 2, 1),
        Quiz("gq_3_1_2_2", "lesson_3_1_2", "grammar_quick", "Cụm 'Check out' tại khách sạn nghĩa là gì?", "Cụm 'Check out' tại khách sạn nghĩa là gì?", listOf("Trả phòng", "Nhận phòng", "Đặt phòng", "Ăn sáng"), "Trả phòng", "'Check out' là làm thủ tục trả phòng.", 2, 2),
        Quiz("gq_3_1_2_3", "lesson_3_1_2", "grammar_quick", "Câu 'Is breakfast included?' hỏi về điều gì?", "Câu 'Is breakfast included?' hỏi về điều gì?", listOf("Giá phòng có bao gồm bữa sáng không?", "Bữa sáng ăn ở tầng mấy?", "Khách sạn có phục vụ tối không?", "Phòng có khăn tắm không?"), "Giá phòng có bao gồm bữa sáng không?", "'included' nghĩa là đã bao gồm.", 2, 3),
        Quiz("gq_3_1_2_4", "lesson_3_1_2", "grammar_quick", "Từ 'Elevator' có nghĩa là gì?", "Từ 'Elevator' có nghĩa là gì?", listOf("Thang máy", "Quầy lễ tân", "Thẻ từ", "Phòng đôi"), "Thang máy", "'Elevator' là thang máy.", 2, 4),
        Quiz("gq_3_1_2_5", "lesson_3_1_2", "grammar_quick", "Từ 'Towel' nghĩa là gì?", "Từ 'Towel' nghĩa là gì?", listOf("Khăn tắm", "Chìa khóa", "Cái gối", "Bữa sáng"), "Khăn tắm", "'Towel' là khăn tắm.", 2, 5),

        // lesson_3_1_3
        Quiz("gq_3_1_3_1", "lesson_3_1_3", "grammar_quick", "Vé đi và về (hai chiều) gọi là gì?", "Vé đi và về (hai chiều) gọi là gì?", listOf("Round-trip ticket", "One-way ticket", "Platform ticket", "Passport"), "Round-trip ticket", "'Round-trip' là vé khứ hồi.", 2, 1),
        Quiz("gq_3_1_3_2", "lesson_3_1_3", "grammar_quick", "Từ 'Platform' trong nhà ga nghĩa là gì?", "Từ 'Platform' trong nhà ga nghĩa là gì?", listOf("Sân ga (nơi tàu đỗ)", "Bảng giờ tàu", "Quầy bán vé", "Phòng chờ"), "Sân ga (nơi tàu đỗ)", "'Platform' là sân ga đón tàu.", 2, 2),
        Quiz("gq_3_1_3_3", "lesson_3_1_3", "grammar_quick", "Điền trợ động từ đúng: 'When ___ the train arrive?'", "Điền trợ động từ đúng: 'When ___ the train arrive?'", listOf("does", "do", "is", "are"), "does", "'the train' là số ít đi với động từ thường 'arrive' -> dùng 'does'.", 2, 3),
        Quiz("gq_3_1_3_4", "lesson_3_1_3", "grammar_quick", "Từ 'Subway' nghĩa là gì?", "Từ 'Subway' nghĩa là gì?", listOf("Tàu điện ngầm", "Xe buýt", "Xe taxi", "Máy bay"), "Tàu điện ngầm", "'Subway' là tàu điện ngầm.", 2, 4),
        Quiz("gq_3_1_3_5", "lesson_3_1_3", "grammar_quick", "Từ 'Destination' có nghĩa là gì?", "Từ 'Destination' có nghĩa là gì?", listOf("Điểm đến", "Lịch trình", "Khách du lịch", "Tấm vé"), "Điểm đến", "'Destination' là điểm đến.", 2, 5),

        // lesson_b1_10_1
        Quiz("gq_b1_10_1_1", "lesson_b1_10_1", "grammar_quick", "Sau 'Let's' ta dùng dạng động từ nào?", "Sau 'Let's' ta dùng dạng động từ nào?", listOf("Động từ nguyên mẫu (hang out, meet up)", "V-ing", "Quá khứ đơn", "to + V"), "Động từ nguyên mẫu (hang out, meet up)", "Cấu trúc 'Let's + V nguyên mẫu'.", 2, 1),
        Quiz("gq_b1_10_1_2", "lesson_b1_10_1", "grammar_quick", "Khi đồng ý hào hứng với một lời rủ, bạn nói gì?", "Khi đồng ý hào hứng với một lời rủ, bạn nói gì?", listOf("That sounds great!", "No, I am busy.", "I am lost.", "You're welcome."), "That sounds great!", "'That sounds great!' nghĩa là 'Nghe tuyệt đấy!'.", 2, 2),
        Quiz("gq_b1_10_1_3", "lesson_b1_10_1", "grammar_quick", "Điền từ: 'Are you ___ tomorrow evening?' (rảnh rỗi)", "Điền từ: 'Are you ___ tomorrow evening?' (rảnh rỗi)", listOf("free", "plan", "join", "movie"), "free", "'free' nghĩa là rảnh rỗi.", 2, 3),
        Quiz("gq_b1_10_1_4", "lesson_b1_10_1", "grammar_quick", "Cụm 'Hang out' nghĩa là gì?", "Cụm 'Hang out' nghĩa là gì?", listOf("Đi chơi, tụ tập bạn bè", "Làm việc muộn", "Trả phòng khách sạn", "Đặt vé tàu"), "Đi chơi, tụ tập bạn bè", "'Hang out' là đi chơi thư giãn cùng bạn bè.", 2, 4),
        Quiz("gq_b1_10_1_5", "lesson_b1_10_1", "grammar_quick", "Động từ 'Join' có nghĩa là gì?", "Động từ 'Join' có nghĩa là gì?", listOf("Tham gia", "Mời gọi", "Hủy bỏ", "Lên kế hoạch"), "Tham gia", "'Join' nghĩa là tham gia cùng.", 2, 5),

        // lesson_b1_10_2
        Quiz("gq_b1_10_2_1", "lesson_b1_10_2", "grammar_quick", "Điền từ đúng: 'I ___ like a glass of water.'", "Điền từ đúng: 'I ___ like a glass of water.'", listOf("would", "am", "does", "have"), "would", "'I would like...' là cách nói muốn gì lịch sự.", 2, 1),
        Quiz("gq_b1_10_2_2", "lesson_b1_10_2", "grammar_quick", "Động từ nào dùng khi bạn muốn mượn đồ của người khác?", "Động từ nào dùng khi bạn muốn mượn đồ của người khác?", listOf("borrow", "lend", "repeat", "help"), "borrow", "'May I borrow...?' là xin mượn từ ai đó.", 2, 2),
        Quiz("gq_b1_10_2_3", "lesson_b1_10_2", "grammar_quick", "Động từ nào dùng khi nhờ ai đó cho mình mượn ('Could you ___ me...?')?", "Động từ nào dùng khi nhờ ai đó cho mình mượn ('Could you ___ me...?')?", listOf("lend", "borrow", "repeat", "polite"), "lend", "'lend + người + vật' nghĩa là cho ai đó mượn.", 2, 3),
        Quiz("gq_b1_10_2_4", "lesson_b1_10_2", "grammar_quick", "Khi đồng ý giúp ai đó rất vui vẻ, bạn nói gì?", "Khi đồng ý giúp ai đó rất vui vẻ, bạn nói gì?", listOf("Certainly!", "Excuse me!", "I am lost.", "It is delayed."), "Certainly!", "'Certainly!' nghĩa là 'Chắc chắn rồi!'.", 2, 4),
        Quiz("gq_b1_10_2_5", "lesson_b1_10_2", "grammar_quick", "Cụm 'Do me a favor' nghĩa là gì?", "Cụm 'Do me a favor' nghĩa là gì?", listOf("Giúp tôi một việc", "Cho tôi xem thực đơn", "Hỏi giờ tàu chạy", "Gọi món ăn"), "Giúp tôi một việc", "'do someone a favor' là giúp ai một ân huệ / việc gì đó.", 2, 5),

        // lesson_b1_10_3
        Quiz("gq_b1_10_3_1", "lesson_b1_10_3", "grammar_quick", "Động từ 'Improve' có nghĩa là gì?", "Động từ 'Improve' có nghĩa là gì?", listOf("Cải thiện, tiến bộ", "Quên đi", "Lặp lại", "Bắt đầu"), "Cải thiện, tiến bộ", "'Improve' nghĩa là cải thiện.", 2, 1),
        Quiz("gq_b1_10_3_2", "lesson_b1_10_3", "grammar_quick", "Tính từ 'Confident' nghĩa là gì?", "Tính từ 'Confident' nghĩa là gì?", listOf("Tự tin", "Ngại ngùng", "Mệt mỏi", "Lịch sự"), "Tự tin", "'Confident' nghĩa là tự tin.", 2, 2),
        Quiz("gq_b1_10_3_3", "lesson_b1_10_3", "grammar_quick", "Từ 'Goal' có nghĩa là gì?", "Từ 'Goal' có nghĩa là gì?", listOf("Mục tiêu", "Kế hoạch", "Bài học", "Sự tiến bộ"), "Mục tiêu", "'Goal' nghĩa là mục tiêu.", 2, 3),
        Quiz("gq_b1_10_3_4", "lesson_b1_10_3", "grammar_quick", "Danh từ 'Progress' có nghĩa là gì?", "Danh từ 'Progress' có nghĩa là gì?", listOf("Sự tiến bộ", "Từ vựng", "Hội thoại", "Thói quen"), "Sự tiến bộ", "'make progress' là đạt được sự tiến bộ.", 2, 4),
        Quiz("gq_b1_10_3_5", "lesson_b1_10_3", "grammar_quick", "Động từ 'Understand' nghĩa là gì?", "Động từ 'Understand' nghĩa là gì?", listOf("Hiểu", "Nói", "Nghe", "Ôn tập"), "Hiểu", "'Understand' nghĩa là hiểu.", 2, 5)
    )

    val listenings: List<Listening> by lazy {
        buildListeningsFromVocab(vocabularies, "l_b1", "beginner")
    }

    val pronunciations: List<Pronunciation> = listOf(
        // Unit 9
        Pronunciation("p_3_1_1_1", "lesson_3_1_1", "passport", "/ˈpæspɔːrt/", "", 80, "Nhấn trọng âm âm tiết đầu của 'passport'.", 1),
        Pronunciation("p_3_1_1_2", "lesson_3_1_1", "luggage", "/ˈlʌɡɪdʒ/", "", 80, "Phát âm rõ âm cuối /dʒ/ trong 'luggage'.", 2),
        Pronunciation("p_3_1_1_3", "lesson_3_1_1", "departure", "/dɪˈpɑːrtʃər/", "", 80, "Nhấn trọng âm ở âm tiết thứ hai của 'departure'.", 3),

        Pronunciation("p_3_1_2_1", "lesson_3_1_2", "reservation", "/ˌrezərˈveɪʃn/", "", 80, "Nhấn trọng âm chính ở âm tiết thứ ba của 'reservation'.", 1),
        Pronunciation("p_3_1_2_2", "lesson_3_1_2", "reception", "/rɪˈsepʃn/", "", 80, "Phát âm âm /ʃn/ ở cuối từ 'reception'.", 2),
        Pronunciation("p_3_1_2_3", "lesson_3_1_2", "elevator", "/ˈelɪveɪtər/", "", 80, "Nhấn trọng âm vào âm đầu của 'elevator'.", 3),

        Pronunciation("p_3_1_3_1", "lesson_3_1_3", "ticket", "/ˈtɪkɪt/", "", 80, "Nghe và lặp lại rõ từ 'ticket'.", 1),
        Pronunciation("p_3_1_3_2", "lesson_3_1_3", "destination", "/ˌdestɪˈneɪʃn/", "", 80, "Nhấn trọng âm chính ở âm tiết thứ ba của 'destination'.", 2),
        Pronunciation("p_3_1_3_3", "lesson_3_1_3", "arrive", "/əˈraɪv/", "", 80, "Phát âm nhẹ âm /ə/ đầu từ và nhấn vào /raɪv/ trong 'arrive'.", 3),

        // Unit 10
        Pronunciation("p_b1_10_1_1", "lesson_b1_10_1", "invite", "/ɪnˈvaɪt/", "", 80, "Nhấn trọng âm ở âm tiết thứ hai của 'invite'.", 1),
        Pronunciation("p_b1_10_1_2", "lesson_b1_10_1", "picnic", "/ˈpɪknɪk/", "", 80, "Nghe và lặp lại từ 'picnic'.", 2),
        Pronunciation("p_b1_10_1_3", "lesson_b1_10_1", "tonight", "/təˈnaɪt/", "", 80, "Nhấn trọng âm ở âm tiết thứ hai của 'tonight'.", 3),

        Pronunciation("p_b1_10_2_1", "lesson_b1_10_2", "would like", "/wʊd laɪk/", "", 80, "Phát âm mượt mà cụm 'would like'.", 1),
        Pronunciation("p_b1_10_2_2", "lesson_b1_10_2", "certainly", "/ˈsɜːrtnli/", "", 80, "Nhấn trọng âm vào âm tiết đầu của 'certainly'.", 2),
        Pronunciation("p_b1_10_2_3", "lesson_b1_10_2", "borrow", "/ˈbɑːroʊ/", "", 80, "Nghe và lặp lại từ 'borrow'.", 3),

        Pronunciation("p_b1_10_3_1", "lesson_b1_10_3", "confident", "/ˈkɑːnfɪdənt/", "", 80, "Nhấn trọng âm âm tiết đầu của 'confident'.", 1),
        Pronunciation("p_b1_10_3_2", "lesson_b1_10_3", "improve", "/ɪmˈpruːv/", "", 80, "Kéo dài nguyên âm /uː/ trong 'improve'.", 2),
        Pronunciation("p_b1_10_3_3", "lesson_b1_10_3", "conversation", "/ˌkɑːnvərˈseɪʃn/", "", 80, "Nhấn trọng âm chính ở âm tiết thứ ba của 'conversation'.", 3)
    )

    val quizzes: List<Quiz> = listOf(
        // lesson_3_1_1
        Quiz("q_3_1_1_1", "lesson_3_1_1", "multiple_choice", "Từ 'Passport' nghĩa là gì?", "Từ 'Passport' nghĩa là gì?", listOf("Hộ chiếu", "Thẻ lên máy bay", "Hành lý", "Cổng bay"), "Hộ chiếu", "'Passport' là hộ chiếu.", 2, 1),
        Quiz("q_3_1_1_2", "lesson_3_1_1", "multiple_choice", "Cụm từ 'Boarding pass' nghĩa là gì?", "Cụm từ 'Boarding pass' nghĩa là gì?", listOf("Thẻ lên máy bay", "Hộ chiếu", "Quầy an ninh", "Giờ khởi hành"), "Thẻ lên máy bay", "'Boarding pass' là thẻ lên máy bay.", 2, 2),
        Quiz("q_3_1_1_3", "lesson_3_1_1", "multiple_choice", "Từ 'Luggage' có nghĩa là gì?", "Từ 'Luggage' có nghĩa là gì?", listOf("Hành lý", "Chuyến bay", "Ghế ngồi", "Cổng ra máy bay"), "Hành lý", "'Luggage' là hành lý.", 2, 3),
        Quiz("q_3_1_1_4", "lesson_3_1_1", "multiple_choice", "Từ 'Gate' ở sân bay nghĩa là gì?", "Từ 'Gate' ở sân bay nghĩa là gì?", listOf("Cổng lên máy bay", "Đường băng", "Phòng chờ", "Quầy vé"), "Cổng lên máy bay", "'Gate 12' là Cổng số 12.", 2, 4),
        Quiz("q_3_1_1_5", "lesson_3_1_1", "multiple_choice", "Từ 'Flight' nghĩa là gì?", "Từ 'Flight' nghĩa là gì?", listOf("Chuyến bay", "Sân bay", "Hành khách", "Phi công"), "Chuyến bay", "'Flight' là chuyến bay.", 2, 5),
        Quiz("q_3_1_1_6", "lesson_3_1_1", "multiple_choice", "Cụm 'Window seat' nghĩa là gì?", "Cụm 'Window seat' nghĩa là gì?", listOf("Ghế cạnh cửa sổ", "Ghế lối đi", "Khoang hành lý", "Cửa thoát hiểm"), "Ghế cạnh cửa sổ", "'Window seat' là ghế ngồi sát cửa sổ.", 2, 6),
        Quiz("q_3_1_1_7", "lesson_3_1_1", "multiple_choice", "Tính từ 'Delayed' nghĩa là gì?", "Tính từ 'Delayed' nghĩa là gì?", listOf("Bị hoãn, trễ", "Đúng giờ", "Đã hủy", "Sẵn sàng"), "Bị hoãn, trễ", "'Delayed' nghĩa là bị hoãn lại.", 2, 7),
        Quiz("q_3_1_1_8", "lesson_3_1_1", "multiple_choice", "Từ 'Departure' có nghĩa là gì?", "Từ 'Departure' có nghĩa là gì?", listOf("Sự khởi hành", "Sự hạ cánh", "Sự kiểm tra", "Sự đặt vé"), "Sự khởi hành", "'Departure time' là giờ khởi hành.", 2, 8),
        Quiz("q_3_1_1_9", "lesson_3_1_1", "multiple_choice", "Điền cụm đúng: 'How many ___ of luggage do you have?'", "Điền cụm đúng: 'How many ___ of luggage do you have?'", listOf("pieces", "piece", "luggages", "bags of"), "pieces", "'pieces of luggage' là cách đếm kiện hành lý.", 2, 9),
        Quiz("q_3_1_1_10", "lesson_3_1_1", "multiple_choice", "Điền giới từ: 'Our flight leaves ___ Gate 12.'", "Điền giới từ: 'Our flight leaves ___ Gate 12.'", listOf("from", "in", "on", "between"), "from", "'leave from + cổng' nghĩa là khởi hành từ cổng nào.", 2, 10),
        Quiz("q_3_1_1_11", "lesson_3_1_1", "multiple_choice", "Câu nào dùng để xin ghế cạnh cửa sổ lịch sự?", "Câu nào dùng để xin ghế cạnh cửa sổ lịch sự?", listOf("I would like a window seat, please.", "Show your passport, please.", "The flight is delayed.", "Go through security."), "I would like a window seat, please.", "'I would like..., please' diễn đạt yêu cầu lịch sự.", 2, 11),
        Quiz("q_3_1_1_12", "lesson_3_1_1", "multiple_choice", "Điền từ: 'Please go through ___ over there.' (kiểm tra an ninh)", "Điền từ: 'Please go through ___ over there.' (kiểm tra an ninh)", listOf("security", "flight", "departure", "boarding"), "security", "'go through security' là đi qua cổng an ninh.", 2, 12),
        Quiz("q_3_1_1_13", "lesson_3_1_1", "multiple_choice", "Dịch câu: 'Chuyến bay đi Đà Nẵng đúng giờ.'", "Dịch câu: 'Chuyến bay đi Đà Nẵng đúng giờ.'", listOf("The flight to Da Nang is on time.", "The flight is delayed.", "Check the departure time.", "Here is your boarding pass."), "The flight to Da Nang is on time.", "'on time' nghĩa là đúng giờ.", 2, 13),
        Quiz("q_3_1_1_14", "lesson_3_1_1", "multiple_choice", "Khi nhân viên nói 'Please show your passport.', bạn cần đưa gì?", "Khi nhân viên nói 'Please show your passport.', bạn cần đưa gì?", listOf("Hộ chiếu", "Thẻ tín dụng", "Hóa đơn", "Khăn tắm"), "Hộ chiếu", "'passport' là hộ chiếu.", 2, 14),
        Quiz("q_3_1_1_15", "lesson_3_1_1", "multiple_choice", "Cụm 'Check in two hours early' nghĩa là gì?", "Cụm 'Check in two hours early' nghĩa là gì?", listOf("Làm thủ tục sớm hai tiếng", "Trả phòng trước hai tiếng", "Bay mất hai tiếng", "Đợi ở cổng hai tiếng"), "Làm thủ tục sớm hai tiếng", "'check in' là làm thủ tục sân bay.", 2, 15),

        // lesson_3_1_2
        Quiz("q_3_1_2_1", "lesson_3_1_2", "multiple_choice", "Từ 'Reservation' trong khách sạn nghĩa là gì?", "Từ 'Reservation' trong khách sạn nghĩa là gì?", listOf("Sự đặt phòng trước", "Quầy lễ tân", "Thẻ mở cửa", "Tiền đặt cọc"), "Sự đặt phòng trước", "'Reservation' là việc đặt chỗ/đặt phòng trước.", 2, 1),
        Quiz("q_3_1_2_2", "lesson_3_1_2", "multiple_choice", "Từ 'Reception' nghĩa là gì?", "Từ 'Reception' nghĩa là gì?", listOf("Quầy lễ tân", "Phòng ăn", "Thang máy", "Bãi đỗ xe"), "Quầy lễ tân", "'Reception' là bộ phận/quầy lễ tân.", 2, 2),
        Quiz("q_3_1_2_3", "lesson_3_1_2", "multiple_choice", "Cụm 'Key card' nghĩa là gì?", "Cụm 'Key card' nghĩa là gì?", listOf("Thẻ từ mở phòng", "Thẻ tín dụng", "Thẻ lên máy bay", "Hộ chiếu"), "Thẻ từ mở phòng", "'Key card' là thẻ khóa phòng khách sạn.", 2, 3),
        Quiz("q_3_1_2_4", "lesson_3_1_2", "multiple_choice", "Cụm 'Single room' nghĩa là gì?", "Cụm 'Single room' nghĩa là gì?", listOf("Phòng đơn", "Phòng đôi", "Phòng họp", "Phòng khách"), "Phòng đơn", "'Single room' là phòng cho 1 người.", 2, 4),
        Quiz("q_3_1_2_5", "lesson_3_1_2", "multiple_choice", "Cụm 'Double room' nghĩa là gì?", "Cụm 'Double room' nghĩa là gì?", listOf("Phòng đôi", "Phòng đơn", "Ban công", "Nhà bếp"), "Phòng đôi", "'Double room' là phòng có giường đôi hoặc cho 2 người.", 2, 5),
        Quiz("q_3_1_2_6", "lesson_3_1_2", "multiple_choice", "Cụm 'Check out' nghĩa là gì?", "Cụm 'Check out' nghĩa là gì?", listOf("Trả phòng", "Nhận phòng", "Dọn phòng", "Đổi phòng"), "Trả phòng", "'Check out' là làm thủ tục trả phòng.", 2, 6),
        Quiz("q_3_1_2_7", "lesson_3_1_2", "multiple_choice", "Từ 'Elevator' có nghĩa là gì?", "Từ 'Elevator' có nghĩa là gì?", listOf("Thang máy", "Cầu thang bộ", "Cửa sổ", "Sảnh chờ"), "Thang máy", "'Elevator' là thang máy.", 2, 7),
        Quiz("q_3_1_2_8", "lesson_3_1_2", "multiple_choice", "Từ 'Towel' nghĩa là gì?", "Từ 'Towel' nghĩa là gì?", listOf("Khăn tắm", "Bàn chải", "Cái gối", "Tấm nệm"), "Khăn tắm", "'Towel' là khăn tắm.", 2, 8),
        Quiz("q_3_1_2_9", "lesson_3_1_2", "multiple_choice", "Điền từ: 'I have a reservation ___ the name Tran.'", "Điền từ: 'I have a reservation ___ the name Tran.'", listOf("under", "at", "between", "from"), "under", "Cụm chuẩn là 'under the name...'.", 2, 9),
        Quiz("q_3_1_2_10", "lesson_3_1_2", "multiple_choice", "Câu hỏi nào hỏi mấy giờ phải trả phòng?", "Câu hỏi nào hỏi mấy giờ phải trả phòng?", listOf("What time do we need to check out?", "What time is breakfast?", "Where is the elevator?", "Do you have a single room?"), "What time do we need to check out?", "'need to check out' là cần trả phòng.", 2, 10),
        Quiz("q_3_1_2_11", "lesson_3_1_2", "multiple_choice", "Điền từ: 'Take the elevator ___ the fifth floor.'", "Điền từ: 'Take the elevator ___ the fifth floor.'", listOf("to", "in", "at", "from"), "to", "Đi thang máy lên tới tầng nào dùng 'to'.", 2, 11),
        Quiz("q_3_1_2_12", "lesson_3_1_2", "multiple_choice", "Câu 'Is breakfast included with this room?' hỏi về điều gì?", "Câu 'Is breakfast included with this room?' hỏi về điều gì?", listOf("Phòng có bao gồm bữa sáng không?", "Bữa sáng có ngon không?", "Phòng có hướng biển không?", "Wi-Fi có miễn phí không?"), "Phòng có bao gồm bữa sáng không?", "'breakfast included' nghĩa là bao gồm ăn sáng.", 2, 12),
        Quiz("q_3_1_2_13", "lesson_3_1_2", "multiple_choice", "Dịch câu: 'Cho chúng tôi xin thêm hai chiếc khăn tắm được không?'", "Dịch câu: 'Cho chúng tôi xin thêm hai chiếc khăn tắm được không?'", listOf("Could we have two extra towels?", "Here is your key card.", "Ask the reception for Wi-Fi.", "I booked a single room."), "Could we have two extra towels?", "'two extra towels' là hai chiếc khăn tắm thêm.", 2, 13),
        Quiz("q_3_1_2_14", "lesson_3_1_2", "multiple_choice", "Từ 'Guest' trong khách sạn dùng để gọi ai?", "Từ 'Guest' trong khách sạn dùng để gọi ai?", listOf("Khách lưu trú", "Lễ tân", "Nhân viên dọn phòng", "Quản lý"), "Khách lưu trú", "'Guest' là khách nghỉ tại khách sạn.", 2, 14),
        Quiz("q_3_1_2_15", "lesson_3_1_2", "multiple_choice", "Cụm 'sea view' trong 'The double room has a sea view.' nghĩa là gì?", "Cụm 'sea view' trong 'The double room has a sea view.' nghĩa là gì?", listOf("Hướng nhìn ra biển", "Gần sân bay", "Có ban công nhỏ", "Ở tầng trệt"), "Hướng nhìn ra biển", "'sea view' là tầm nhìn hướng biển.", 2, 15),

        // lesson_3_1_3
        Quiz("q_3_1_3_1", "lesson_3_1_3", "multiple_choice", "Từ 'Ticket' nghĩa là gì?", "Từ 'Ticket' nghĩa là gì?", listOf("Vé", "Sân ga", "Lịch trình", "Điểm đến"), "Vé", "'Ticket' là tấm vé.", 2, 1),
        Quiz("q_3_1_3_2", "lesson_3_1_3", "multiple_choice", "Tính từ 'One-way' dùng cho loại vé nào?", "Tính từ 'One-way' dùng cho loại vé nào?", listOf("Vé một chiều", "Vé khứ hồi", "Vé tháng", "Vé trẻ em"), "Vé một chiều", "'One-way ticket' là vé một chiều.", 2, 2),
        Quiz("q_3_1_3_3", "lesson_3_1_3", "multiple_choice", "Tính từ 'Round-trip' dùng cho loại vé nào?", "Tính từ 'Round-trip' dùng cho loại vé nào?", listOf("Vé khứ hồi", "Vé một chiều", "Vé giảm giá", "Vé tàu ngầm"), "Vé khứ hồi", "'Round-trip ticket' là vé khứ hồi.", 2, 3),
        Quiz("q_3_1_3_4", "lesson_3_1_3", "multiple_choice", "Từ 'Platform' trong nhà ga nghĩa là gì?", "Từ 'Platform' trong nhà ga nghĩa là gì?", listOf("Sân ga", "Cổng an ninh", "Phòng vé", "Trạm taxi"), "Sân ga", "'Platform' là sân ga.", 2, 4),
        Quiz("q_3_1_3_5", "lesson_3_1_3", "multiple_choice", "Từ 'Subway' nghĩa là gì?", "Từ 'Subway' nghĩa là gì?", listOf("Tàu điện ngầm", "Xe buýt hai tầng", "Taxi", "Máy bay"), "Tàu điện ngầm", "'Subway' là tàu điện ngầm.", 2, 5),
        Quiz("q_3_1_3_6", "lesson_3_1_3", "multiple_choice", "Từ 'Tourist' nghĩa là gì?", "Từ 'Tourist' nghĩa là gì?", listOf("Khách du lịch", "Tài xế", "Nhân viên bán vé", "Hướng dẫn viên"), "Khách du lịch", "'Tourist' là du khách.", 2, 6),
        Quiz("q_3_1_3_7", "lesson_3_1_3", "multiple_choice", "Từ 'Destination' có nghĩa là gì?", "Từ 'Destination' có nghĩa là gì?", listOf("Điểm đến", "Nơi xuất phát", "Bản đồ", "Bảng giờ"), "Điểm đến", "'Destination' là điểm đến.", 2, 7),
        Quiz("q_3_1_3_8", "lesson_3_1_3", "multiple_choice", "Từ 'Timetable' nghĩa là gì?", "Từ 'Timetable' nghĩa là gì?", listOf("Lịch trình tàu xe", "Đồng hồ", "Tấm vé", "Nhà ga"), "Lịch trình tàu xe", "'Timetable' là bảng giờ tàu/xe chạy.", 2, 8),
        Quiz("q_3_1_3_9", "lesson_3_1_3", "multiple_choice", "Hoàn thành câu: 'When ___ the train arrive?'", "Hoàn thành câu: 'When ___ the train arrive?'", listOf("does", "do", "is", "are"), "does", "'the train' là số ít dùng trợ động từ 'does'.", 2, 9),
        Quiz("q_3_1_3_10", "lesson_3_1_3", "multiple_choice", "Câu nào hỏi nơi mua vé tàu?", "Câu nào hỏi nơi mua vé tàu?", listOf("Where can I buy a train ticket?", "Where does the bus stop?", "What is your destination?", "Is this platform 3?"), "Where can I buy a train ticket?", "'Where can I buy...?' nghĩa là tôi có thể mua ở đâu.", 2, 10),
        Quiz("q_3_1_3_11", "lesson_3_1_3", "multiple_choice", "Điền giới từ: 'The train leaves ___ Platform 3.'", "Điền giới từ: 'The train leaves ___ Platform 3.'", listOf("from", "in", "under", "between"), "from", "Rời khỏi từ sân ga dùng 'leaves from'.", 2, 11),
        Quiz("q_3_1_3_12", "lesson_3_1_3", "multiple_choice", "Điền động từ: 'Let's ___ a taxi to the city center.'", "Điền động từ: 'Let's ___ a taxi to the city center.'", listOf("take", "buy", "arrive", "cross"), "take", "'take a taxi' nghĩa là bắt/đi xe taxi.", 2, 12),
        Quiz("q_3_1_3_13", "lesson_3_1_3", "multiple_choice", "Dịch câu: 'Vé khứ hồi rẻ hơn.'", "Dịch câu: 'Vé khứ hồi rẻ hơn.'", listOf("A round-trip ticket is cheaper.", "A one-way ticket is expensive.", "Check the bus timetable.", "Many tourists visit Hue."), "A round-trip ticket is cheaper.", "'cheaper' là rẻ hơn.", 2, 13),
        Quiz("q_3_1_3_14", "lesson_3_1_3", "multiple_choice", "Cụm 'rush hour' trong 'The subway is fast during rush hour.' nghĩa là gì?", "Cụm 'rush hour' trong 'The subway is fast during rush hour.' nghĩa là gì?", listOf("Giờ cao điểm", "Nửa đêm", "Cuối tuần", "Ngày lễ"), "Giờ cao điểm", "'rush hour' là giờ cao điểm đông xe.", 2, 14),
        Quiz("q_3_1_3_15", "lesson_3_1_3", "multiple_choice", "Động từ 'Arrive' có nghĩa là gì?", "Động từ 'Arrive' có nghĩa là gì?", listOf("Đến nơi", "Khởi hành", "Mua vé", "Đổi tàu"), "Đến nơi", "'Arrive' là đến nơi.", 2, 15),

        // lesson_b1_10_1
        Quiz("q_b1_10_1_1", "lesson_b1_10_1", "multiple_choice", "Từ 'Plan' có nghĩa là gì?", "Từ 'Plan' có nghĩa là gì?", listOf("Kế hoạch", "Lời mời", "Bữa tiệc", "Hiệu sách"), "Kế hoạch", "'Plan' là kế hoạch.", 2, 1),
        Quiz("q_b1_10_1_2", "lesson_b1_10_1", "multiple_choice", "Tính từ 'Free' trong 'Are you free tonight?' nghĩa là gì?", "Tính từ 'Free' trong 'Are you free tonight?' nghĩa là gì?", listOf("Rảnh rỗi", "Miễn phí", "Bận rộn", "Mệt mỏi"), "Rảnh rỗi", "'Are you free?' là hỏi xem bạn có rảnh không.", 2, 2),
        Quiz("q_b1_10_1_3", "lesson_b1_10_1", "multiple_choice", "Động từ 'Invite' nghĩa là gì?", "Động từ 'Invite' nghĩa là gì?", listOf("Mời", "Tham gia", "Gặp mặt", "Xem phim"), "Mời", "'Invite' nghĩa là mời.", 2, 3),
        Quiz("q_b1_10_1_4", "lesson_b1_10_1", "multiple_choice", "Cụm từ 'Hang out' nghĩa là gì?", "Cụm từ 'Hang out' nghĩa là gì?", listOf("Đi chơi cùng nhau", "Ở nhà làm việc", "Đi siêu thị", "Nấu ăn tối"), "Đi chơi cùng nhau", "'Hang out' là đi chơi, tụ tập với bạn bè.", 2, 4),
        Quiz("q_b1_10_1_5", "lesson_b1_10_1", "multiple_choice", "Từ 'Picnic' nghĩa là gì?", "Từ 'Picnic' nghĩa là gì?", listOf("Buổi dã ngoại", "Rạp chiếu phim", "Quán cà phê", "Bữa tối"), "Buổi dã ngoại", "'Picnic' là buổi dã ngoại ngoài trời.", 2, 5),
        Quiz("q_b1_10_1_6", "lesson_b1_10_1", "multiple_choice", "Động từ 'Join' nghĩa là gì?", "Động từ 'Join' nghĩa là gì?", listOf("Tham gia", "Từ chối", "Đợi chờ", "Gọi điện"), "Tham gia", "'Join' là tham gia cùng ai.", 2, 6),
        Quiz("q_b1_10_1_7", "lesson_b1_10_1", "multiple_choice", "Cụm 'Meet up' nghĩa là gì?", "Cụm 'Meet up' nghĩa là gì?", listOf("Gặp mặt, hẹn gặp", "Tạm biệt", "Nhắn tin", "Đi bộ"), "Gặp mặt, hẹn gặp", "'Meet up' là hẹn gặp nhau.", 2, 7),
        Quiz("q_b1_10_1_8", "lesson_b1_10_1", "multiple_choice", "Từ 'Tonight' có nghĩa là gì?", "Từ 'Tonight' có nghĩa là gì?", listOf("Tối nay", "Sáng mai", "Hôm qua", "Cuối tuần"), "Tối nay", "'Tonight' nghĩa là tối hôm nay.", 2, 8),
        Quiz("q_b1_10_1_9", "lesson_b1_10_1", "multiple_choice", "Chọn câu rủ bạn đúng ngữ pháp:", "Chọn câu rủ bạn đúng ngữ pháp:", listOf("Let's hang out after work.", "Let's hanging out after work.", "Let's to hang out after work.", "Let hang out after work."), "Let's hang out after work.", "Sau 'Let's' là động từ nguyên mẫu.", 2, 9),
        Quiz("q_b1_10_1_10", "lesson_b1_10_1", "multiple_choice", "Chọn câu mời lịch sự đúng:", "Chọn câu mời lịch sự đúng:", listOf("Would you like to join us?", "Would you like join us?", "Do you want join us?", "Are you join us?"), "Would you like to join us?", "Cấu trúc 'Would you like to + V?'.", 2, 10),
        Quiz("q_b1_10_1_11", "lesson_b1_10_1", "multiple_choice", "Hoàn thành câu: 'Do you want ___ a movie?'", "Hoàn thành câu: 'Do you want ___ a movie?'", listOf("to watch", "watch", "watching", "watched"), "to watch", "Cấu trúc 'want + to V'.", 2, 11),
        Quiz("q_b1_10_1_12", "lesson_b1_10_1", "multiple_choice", "Khi bạn thích ý tưởng hẹn cà phê lúc 5 giờ, bạn nói gì?", "Khi bạn thích ý tưởng hẹn cà phê lúc 5 giờ, bạn nói gì?", listOf("That sounds great!", "Take care!", "I am lost.", "It is delayed."), "That sounds great!", "'That sounds great!' bày tỏ sự đồng ý hào hứng.", 2, 12),
        Quiz("q_b1_10_1_13", "lesson_b1_10_1", "multiple_choice", "Dịch câu: 'Thứ Bảy này bạn có kế hoạch gì không?'", "Dịch câu: 'Thứ Bảy này bạn có kế hoạch gì không?'", listOf("Do you have any plans this Saturday?", "Are you free tonight?", "Let's meet up at the bookstore.", "I want to invite you."), "Do you have any plans this Saturday?", "'have any plans' là có kế hoạch gì không.", 2, 13),
        Quiz("q_b1_10_1_14", "lesson_b1_10_1", "multiple_choice", "Điền giới từ: 'Let's meet up ___ the bookstore.'", "Điền giới từ: 'Let's meet up ___ the bookstore.'", listOf("at", "on", "under", "between"), "at", "Hẹn gặp tại một địa điểm dùng 'at'.", 2, 14),
        Quiz("q_b1_10_1_15", "lesson_b1_10_1", "multiple_choice", "Câu 'See you tonight at seven!' nghĩa là gì?", "Câu 'See you tonight at seven!' nghĩa là gì?", listOf("Hẹn gặp bạn tối nay lúc bảy giờ!", "Tối mai bạn có rảnh không?", "Tôi muốn mời bạn dự tiệc.", "Chúng tôi đi dã ngoại ở công viên."), "Hẹn gặp bạn tối nay lúc bảy giờ!", "'See you tonight at seven' hẹn gặp lúc 7h tối nay.", 2, 15),

        // lesson_b1_10_2
        Quiz("q_b1_10_2_1", "lesson_b1_10_2", "multiple_choice", "Cụm 'Would like' dùng để diễn đạt điều gì?", "Cụm 'Would like' dùng để diễn đạt điều gì?", listOf("Muốn (cách nói lịch sự)", "Không thích", "Ra lệnh", "Từ chối"), "Muốn (cách nói lịch sự)", "'Would like' lịch sự hơn 'want'.", 2, 1),
        Quiz("q_b1_10_2_2", "lesson_b1_10_2", "multiple_choice", "Cụm 'Could you...?' dùng để làm gì?", "Cụm 'Could you...?' dùng để làm gì?", listOf("Nhờ vả, đề nghị ai đó một cách lịch sự", "Hỏi giá tiền", "Nói về quá khứ", "Chào buổi sáng"), "Nhờ vả, đề nghị ai đó một cách lịch sự", "'Could you...?' là mẫu câu nhờ giúp đỡ lịch sự.", 2, 2),
        Quiz("q_b1_10_2_3", "lesson_b1_10_2", "multiple_choice", "Động từ 'Borrow' nghĩa là gì?", "Động từ 'Borrow' nghĩa là gì?", listOf("Mượn (từ ai đó)", "Cho mượn", "Mua mới", "Trả lại"), "Mượn (từ ai đó)", "'Borrow' là đi mượn.", 2, 3),
        Quiz("q_b1_10_2_4", "lesson_b1_10_2", "multiple_choice", "Động từ 'Lend' nghĩa là gì?", "Động từ 'Lend' nghĩa là gì?", listOf("Cho mượn", "Đi mượn", "Giúp đỡ", "Nhắc lại"), "Cho mượn", "'Lend' là cho ai đó mượn.", 2, 4),
        Quiz("q_b1_10_2_5", "lesson_b1_10_2", "multiple_choice", "Động từ 'Repeat' nghĩa là gì?", "Động từ 'Repeat' nghĩa là gì?", listOf("Nhắc lại, lặp lại", "Nói chậm lại", "Viết ra", "Dịch sang tiếng Việt"), "Nhắc lại, lặp lại", "'Repeat' là nhắc lại.", 2, 5),
        Quiz("q_b1_10_2_6", "lesson_b1_10_2", "multiple_choice", "Từ 'Certainly' nghĩa tiếng Việt là gì?", "Từ 'Certainly' nghĩa tiếng Việt là gì?", listOf("Chắc chắn rồi", "Xin lỗi", "Có lẽ", "Không thể"), "Chắc chắn rồi", "'Certainly' dùng để đồng ý một cách lịch sự.", 2, 6),
        Quiz("q_b1_10_2_7", "lesson_b1_10_2", "multiple_choice", "Cụm 'No problem' nghĩa là gì?", "Cụm 'No problem' nghĩa là gì?", listOf("Không vấn đề gì", "Rất rắc rối", "Không thể được", "Làm ơn giúp tôi"), "Không vấn đề gì", "'No problem' nghĩa là không sao đâu / không vấn đề gì.", 2, 7),
        Quiz("q_b1_10_2_8", "lesson_b1_10_2", "multiple_choice", "Từ 'Favor' trong 'do me a favor' nghĩa là gì?", "Từ 'Favor' trong 'do me a favor' nghĩa là gì?", listOf("Sự giúp đỡ, ân huệ", "Món quà", "Món ăn yêu thích", "Bức thư"), "Sự giúp đỡ, ân huệ", "'do me a favor' là giúp tôi một việc.", 2, 8),
        Quiz("q_b1_10_2_9", "lesson_b1_10_2", "multiple_choice", "Chọn câu đúng khi bạn không nghe rõ người khác nói:", "Chọn câu đúng khi bạn không nghe rõ người khác nói:", listOf("Could you repeat that, please?", "May I borrow your pen?", "I would like water.", "No problem, take your time."), "Could you repeat that, please?", "Nhờ người nói nhắc lại lịch sự.", 2, 9),
        Quiz("q_b1_10_2_10", "lesson_b1_10_2", "multiple_choice", "Điền từ đúng: 'May I ___ your pen?'", "Điền từ đúng: 'May I ___ your pen?'", listOf("borrow", "lend", "help", "polite"), "borrow", "'May I borrow...?' dùng khi mình muốn mượn.", 2, 10),
        Quiz("q_b1_10_2_11", "lesson_b1_10_2", "multiple_choice", "Điền từ đúng: 'Could you ___ me your charger?'", "Điền từ đúng: 'Could you ___ me your charger?'", listOf("lend", "borrow", "repeat", "certainly"), "lend", "'Could you lend me...?' là nhờ bạn cho mình mượn.", 2, 11),
        Quiz("q_b1_10_2_12", "lesson_b1_10_2", "multiple_choice", "Điền từ đúng: 'Can you ___ me carry this box?'", "Điền từ đúng: 'Can you ___ me carry this box?'", listOf("help", "borrow", "repeat", "would"), "help", "'help me carry' là giúp tôi bê.", 2, 12),
        Quiz("q_b1_10_2_13", "lesson_b1_10_2", "multiple_choice", "Dịch câu: 'Bạn có thể nói chậm hơn được không?'", "Dịch câu: 'Bạn có thể nói chậm hơn được không?'", listOf("Could you speak more slowly?", "Could you repeat that?", "Could you do me a favor?", "Could you lend me a pen?"), "Could you speak more slowly?", "'speak more slowly' là nói chậm hơn.", 2, 13),
        Quiz("q_b1_10_2_14", "lesson_b1_10_2", "multiple_choice", "Từ 'Polite' có nghĩa là gì?", "Từ 'Polite' có nghĩa là gì?", listOf("Lịch sự", "Nhanh chóng", "Chính xác", "Tự tin"), "Lịch sự", "'Polite' nghĩa là lịch sự, lễ phép.", 2, 14),
        Quiz("q_b1_10_2_15", "lesson_b1_10_2", "multiple_choice", "Từ nào nên thêm vào cuối câu yêu cầu để lịch sự hơn?", "Từ nào nên thêm vào cuối câu yêu cầu để lịch sự hơn?", listOf("please", "favor", "polite", "borrow"), "please", "Thêm 'please' giúp câu đề nghị lịch sự hơn.", 2, 15),

        // lesson_b1_10_3
        Quiz("q_b1_10_3_1", "lesson_b1_10_3", "multiple_choice", "Động từ 'Practice' nghĩa là gì?", "Động từ 'Practice' nghĩa là gì?", listOf("Luyện tập", "Kiểm tra", "Hoàn thành", "Bắt đầu"), "Luyện tập", "'Practice' nghĩa là thực hành, luyện tập.", 2, 1),
        Quiz("q_b1_10_3_2", "lesson_b1_10_3", "multiple_choice", "Động từ 'Improve' có nghĩa là gì?", "Động từ 'Improve' có nghĩa là gì?", listOf("Cải thiện, nâng cao", "Giảm bớt", "Ôn tập", "Ghi nhớ"), "Cải thiện, nâng cao", "'Improve' là cải thiện, tiến bộ.", 2, 2),
        Quiz("q_b1_10_3_3", "lesson_b1_10_3", "multiple_choice", "Tính từ 'Confident' nghĩa là gì?", "Tính từ 'Confident' nghĩa là gì?", listOf("Tự tin", "Lo lắng", "Bận rộn", "Lịch sự"), "Tự tin", "'Confident' là tự tin.", 2, 3),
        Quiz("q_b1_10_3_4", "lesson_b1_10_3", "multiple_choice", "Từ 'Goal' nghĩa là gì?", "Từ 'Goal' nghĩa là gì?", listOf("Mục tiêu", "Thói quen", "Kinh nghiệm", "Bài kiểm tra"), "Mục tiêu", "'Goal' là mục tiêu.", 2, 4),
        Quiz("q_b1_10_3_5", "lesson_b1_10_3", "multiple_choice", "Động từ 'Review' nghĩa là gì?", "Động từ 'Review' nghĩa là gì?", listOf("Ôn tập", "Ghi âm", "Dịch thuật", "Phát âm"), "Ôn tập", "'Review' là xem lại, ôn tập.", 2, 5),
        Quiz("q_b1_10_3_6", "lesson_b1_10_3", "multiple_choice", "Danh từ 'Progress' nghĩa là gì?", "Danh từ 'Progress' nghĩa là gì?", listOf("Sự tiến bộ", "Sự khó khăn", "Cuộc trò chuyện", "Cấp độ"), "Sự tiến bộ", "'Progress' là sự tiến bộ.", 2, 6),
        Quiz("q_b1_10_3_7", "lesson_b1_10_3", "multiple_choice", "Danh từ 'Conversation' có nghĩa là gì?", "Danh từ 'Conversation' có nghĩa là gì?", listOf("Cuộc hội thoại", "Từ vựng", "Ngữ pháp", "Phát âm"), "Cuộc hội thoại", "'Conversation' là cuộc trò chuyện / hội thoại.", 2, 7),
        Quiz("q_b1_10_3_8", "lesson_b1_10_3", "multiple_choice", "Danh từ 'Vocabulary' có nghĩa là gì?", "Danh từ 'Vocabulary' có nghĩa là gì?", listOf("Từ vựng", "Ngữ pháp", "Kỹ năng nghe", "Mục tiêu"), "Từ vựng", "'Vocabulary' là vốn từ vựng.", 2, 8),
        Quiz("q_b1_10_3_9", "lesson_b1_10_3", "multiple_choice", "Động từ 'Understand' nghĩa là gì?", "Động từ 'Understand' nghĩa là gì?", listOf("Hiểu", "Đọc", "Viết", "Hỏi"), "Hiểu", "'Understand' là hiểu.", 2, 9),
        Quiz("q_b1_10_3_10", "lesson_b1_10_3", "multiple_choice", "Tính từ 'Ready' có nghĩa là gì?", "Tính từ 'Ready' có nghĩa là gì?", listOf("Sẵn sàng", "Hoàn hảo", "Dễ dàng", "Nhanh nhẹn"), "Sẵn sàng", "'Ready' nghĩa là sẵn sàng.", 2, 10),
        Quiz("q_b1_10_3_11", "lesson_b1_10_3", "multiple_choice", "Chọn động từ đi với 'progress': 'You ___ great progress.'", "Chọn động từ đi với 'progress': 'You ___ great progress.'", listOf("made", "did", "spoke", "lived"), "made", "Cụm từ tự nhiên là 'make progress' (quá khứ: made).", 2, 11),
        Quiz("q_b1_10_3_12", "lesson_b1_10_3", "multiple_choice", "Điền giới từ: 'You are ready ___ the next level!'", "Điền giới từ: 'You are ready ___ the next level!'", listOf("for", "in", "on", "with"), "for", "Cụm cố định: 'ready for + something'.", 2, 12),
        Quiz("q_b1_10_3_13", "lesson_b1_10_3", "multiple_choice", "Dịch câu: 'Hãy luyện tiếng Anh 15 phút mỗi ngày.'", "Dịch câu: 'Hãy luyện tiếng Anh 15 phút mỗi ngày.'", listOf("Practice English for fifteen minutes daily.", "Review new vocabulary before sleeping.", "Start a simple conversation.", "Feel confident when speaking."), "Practice English for fifteen minutes daily.", "'daily' tương đương với 'every day' (mỗi ngày).", 2, 13),
        Quiz("q_b1_10_3_14", "lesson_b1_10_3", "multiple_choice", "Câu 'Now I understand common English phrases.' nghĩa là gì?", "Câu 'Now I understand common English phrases.' nghĩa là gì?", listOf("Giờ tôi đã hiểu các cụm từ tiếng Anh thông dụng.", "Tôi muốn ôn tập lại cả mười bài.", "Mục tiêu của tôi là giao tiếp trôi chảy.", "Kỹ năng nghe của bạn tiến bộ mỗi tuần."), "Giờ tôi đã hiểu các cụm từ tiếng Anh thông dụng.", "'common phrases' là các cụm từ phổ biến/thông dụng.", 2, 14),
        Quiz("q_b1_10_3_15", "lesson_b1_10_3", "multiple_choice", "Câu 'My goal is fluent daily conversation.' dùng để nói về điều gì?", "Câu 'My goal is fluent daily conversation.' dùng để nói về điều gì?", listOf("Mục tiêu học tiếng Anh", "Cách hỏi đường", "Thủ tục ở sân bay", "Sở thích ăn uống"), "Mục tiêu học tiếng Anh", "'goal' là mục tiêu đặt ra.", 2, 15)
    )
}
