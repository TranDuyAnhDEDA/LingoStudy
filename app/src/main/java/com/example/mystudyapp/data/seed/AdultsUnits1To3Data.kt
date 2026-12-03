package com.example.mystudyapp.data.seed

import com.example.mystudyapp.data.model.Grammar
import com.example.mystudyapp.data.model.Listening
import com.example.mystudyapp.data.model.Pronunciation
import com.example.mystudyapp.data.model.Quiz
import com.example.mystudyapp.data.model.Vocabulary

object AdultsUnits1To3Data {

    val vocabularies: List<Vocabulary> = listOf(
        // lesson_adults_1_1: Workplace Greetings & Etiquette
        Vocabulary("v_adults_1_1_1", "lesson_adults_1_1", "Colleague", "đồng nghiệp", "đồng nghiệp", "noun", "She is a helpful colleague in my team.", "Cô ấy là một đồng nghiệp hay giúp đỡ trong nhóm tôi.", "Cô ấy là một đồng nghiệp hay giúp đỡ trong nhóm tôi.", "", "/ˈkɑːliːɡ/", 1),
        Vocabulary("v_adults_1_1_2", "lesson_adults_1_1", "Pleased to meet you", "rất hân hạnh được gặp bạn", "rất hân hạnh được gặp bạn", "phrase", "Pleased to meet you, Mr. Nam.", "Rất hân hạnh được gặp anh Nam.", "Rất hân hạnh được gặp anh Nam.", "", "/pliːzd tuː miːt juː/", 2),
        Vocabulary("v_adults_1_1_3", "lesson_adults_1_1", "Welcome aboard", "chào mừng gia nhập đội ngũ", "chào mừng gia nhập đội ngũ", "phrase", "Welcome aboard! We are glad you joined us.", "Chào mừng bạn gia nhập! Chúng tôi rất vui khi có bạn.", "Chào mừng bạn gia nhập! Chúng tôi rất vui khi có bạn.", "", "/ˈwelkəm əˈbɔːrd/", 3),
        Vocabulary("v_adults_1_1_4", "lesson_adults_1_1", "Department", "phòng ban", "phòng ban", "noun", "Which department do you work in?", "Bạn làm việc ở phòng ban nào?", "Bạn làm việc ở phòng ban nào?", "", "/dɪˈpɑːrtmənt/", 4),
        Vocabulary("v_adults_1_1_5", "lesson_adults_1_1", "Supervisor", "người giám sát, quản lý trực tiếp", "người giám sát, quản lý trực tiếp", "noun", "Ask your supervisor for approval.", "Hãy xin phê duyệt từ người quản lý trực tiếp của bạn.", "Hãy xin phê duyệt từ người quản lý trực tiếp của bạn.", "", "/ˈsuːpərvaɪzər/", 5),
        Vocabulary("v_adults_1_1_6", "lesson_adults_1_1", "Receptionist", "nhân viên lễ tân", "nhân viên lễ tân", "noun", "The receptionist welcomed our clients warmly.", "Nhân viên lễ tân đón tiếp khách hàng rất niềm nở.", "Nhân viên lễ tân đón tiếp khách hàng rất niềm nở.", "", "/rɪˈsepʃənɪst/", 6),
        Vocabulary("v_adults_1_1_7", "lesson_adults_1_1", "Client", "khách hàng (dịch vụ/doanh nghiệp)", "khách hàng (dịch vụ/doanh nghiệp)", "noun", "We have a meeting with a key client today.", "Hôm nay chúng tôi có buổi họp với một khách hàng quan trọng.", "Hôm nay chúng tôi có buổi họp với một khách hàng quan trọng.", "", "/ˈklaɪənt/", 7),
        Vocabulary("v_adults_1_1_8", "lesson_adults_1_1", "Professional", "chuyên nghiệp", "chuyên nghiệp", "adjective", "Maintain a professional tone at work.", "Hãy duy trì thái độ chuyên nghiệp tại nơi làm việc.", "Hãy duy trì thái độ chuyên nghiệp tại nơi làm việc.", "", "/prəˈfeʃənl/", 8),
        Vocabulary("v_adults_1_1_9", "lesson_adults_1_1", "Handshake", "cái bắt tay", "cái bắt tay", "noun", "A firm handshake shows confidence.", "Một cái bắt tay chắc chắn thể hiện sự tự tin.", "Một cái bắt tay chắc chắn thể hiện sự tự tin.", "", "/ˈhændʃeɪk/", 9),
        Vocabulary("v_adults_1_1_10", "lesson_adults_1_1", "Business card", "danh thiếp", "danh thiếp", "noun", "May I give you my business card?", "Tôi có thể gửi bạn danh thiếp của mình không?", "Tôi có thể gửi bạn danh thiếp của mình không?", "", "/ˈbɪznəs kɑːrd/", 10),

        // lesson_adults_1_2: Introducing Your Role & Team
        Vocabulary("v_adults_1_2_1", "lesson_adults_1_2", "Position", "vị trí công việc", "vị trí công việc", "noun", "What is your current position?", "Vị trí hiện tại của bạn là gì?", "Vị trí hiện tại của bạn là gì?", "", "/pəˈzɪʃn/", 1),
        Vocabulary("v_adults_1_2_2", "lesson_adults_1_2", "Responsible for", "chịu trách nhiệm về", "chịu trách nhiệm về", "phrase", "I am responsible for customer support.", "Tôi chịu trách nhiệm về mảng hỗ trợ khách hàng.", "Tôi chịu trách nhiệm về mảng hỗ trợ khách hàng.", "", "/rɪˈspɑːnsəbl fɔːr/", 2),
        Vocabulary("v_adults_1_2_3", "lesson_adults_1_2", "In charge of", "phụ trách", "phụ trách", "phrase", "She is in charge of the marketing team.", "Cô ấy phụ trách đội ngũ marketing.", "Cô ấy phụ trách đội ngũ marketing.", "", "/ɪn tʃɑːrdʒ ʌv/", 3),
        Vocabulary("v_adults_1_2_4", "lesson_adults_1_2", "Report to", "báo cáo trực tiếp cho", "báo cáo trực tiếp cho", "phrase", "I report to the sales director.", "Tôi báo cáo trực tiếp cho giám đốc kinh doanh.", "Tôi báo cáo trực tiếp cho giám đốc kinh doanh.", "", "/rɪˈpɔːrt tuː/", 4),
        Vocabulary("v_adults_1_2_5", "lesson_adults_1_2", "Branch", "chi nhánh", "chi nhánh", "noun", "Our company has a branch in Da Nang.", "Công ty chúng tôi có một chi nhánh ở Đà Nẵng.", "Công ty chúng tôi có một chi nhánh ở Đà Nẵng.", "", "/bræntʃ/", 5),
        Vocabulary("v_adults_1_2_6", "lesson_adults_1_2", "Headquarters", "trụ sở chính", "trụ sở chính", "noun", "The headquarters is located in District 1.", "Trụ sở chính nằm tại Quận 1.", "Trụ sở chính nằm tại Quận 1.", "", "/ˈhedkwɔːrtərz/", 6),
        Vocabulary("v_adults_1_2_7", "lesson_adults_1_2", "Manage", "quản lý", "quản lý", "verb", "He manages a team of ten developers.", "Anh ấy quản lý một nhóm mười lập trình viên.", "Anh ấy quản lý một nhóm mười lập trình viên.", "", "/ˈmænɪdʒ/", 7),
        Vocabulary("v_adults_1_2_8", "lesson_adults_1_2", "Collaborate", "phối hợp, cộng tác", "phối hợp, cộng tác", "verb", "We collaborate closely with the design team.", "Chúng tôi phối hợp chặt chẽ với nhóm thiết kế.", "Chúng tôi phối hợp chặt chẽ với nhóm thiết kế.", "", "/kəˈlæbəreɪt/", 8),
        Vocabulary("v_adults_1_2_9", "lesson_adults_1_2", "Full-time", "toàn thời gian", "toàn thời gian", "adjective", "I work full-time from Monday to Friday.", "Tôi làm việc toàn thời gian từ thứ Hai đến thứ Sáu.", "Tôi làm việc toàn thời gian từ thứ Hai đến thứ Sáu.", "", "/ˌfʊl ˈtaɪm/", 9),
        Vocabulary("v_adults_1_2_10", "lesson_adults_1_2", "Remote", "làm việc từ xa", "làm việc từ xa", "adjective", "Our team works in a remote setup twice a week.", "Nhóm chúng tôi làm việc từ xa hai lần một tuần.", "Nhóm chúng tôi làm việc từ xa hai lần một tuần.", "", "/rɪˈmoʊt/", 10),

        // lesson_adults_1_3: Small Talk with Colleagues
        Vocabulary("v_adults_1_3_1", "lesson_adults_1_3", "Small talk", "trò chuyện xã giao", "trò chuyện xã giao", "noun", "Small talk builds friendly connections at work.", "Trò chuyện xã giao giúp xây dựng kết nối thân thiện ở công sở.", "Trò chuyện xã giao giúp xây dựng kết nối thân thiện ở công sở.", "", "/ˈsmɔːl tɔːk/", 1),
        Vocabulary("v_adults_1_3_2", "lesson_adults_1_3", "Commute", "quãng đường đi làm / việc đi lại", "quãng đường đi làm / việc đi lại", "noun", "How is your morning commute?", "Đường đi làm buổi sáng của bạn thế nào?", "Đường đi làm buổi sáng của bạn thế nào?", "", "/kəˈmjuːt/", 2),
        Vocabulary("v_adults_1_3_3", "lesson_adults_1_3", "Coffee break", "giờ giải lao uống cà phê", "giờ giải lao uống cà phê", "noun", "Let's chat during our coffee break.", "Cùng trò chuyện trong giờ nghỉ cà phê nhé.", "Cùng trò chuyện trong giờ nghỉ cà phê nhé.", "", "/ˈkɔːfi breɪk/", 3),
        Vocabulary("v_adults_1_3_4", "lesson_adults_1_3", "Weather", "thời tiết", "thời tiết", "noun", "The weather is lovely today, isn't it?", "Hôm nay thời tiết thật đẹp phải không?", "Hôm nay thời tiết thật đẹp phải không?", "", "/ˈweðər/", 4),
        Vocabulary("v_adults_1_3_5", "lesson_adults_1_3", "Catch up", "hàn huyên, cập nhật tình hình", "hàn huyên, cập nhật tình hình", "phrase", "Let's catch up over lunch sometime.", "Hôm nào rảnh đi ăn trưa trò chuyện nhé.", "Hôm nào rảnh đi ăn trưa trò chuyện nhé.", "", "/kætʃ ʌp/", 5),
        Vocabulary("v_adults_1_3_6", "lesson_adults_1_3", "Have a good weekend", "chúc cuối tuần vui vẻ", "chúc cuối tuần vui vẻ", "phrase", "See you Monday, have a good weekend!", "Hẹn thứ Hai nhé, chúc cuối tuần vui vẻ!", "Hẹn thứ Hai nhé, chúc cuối tuần vui vẻ!", "", "/hæv ə ɡʊd ˈwiːkend/", 6),
        Vocabulary("v_adults_1_3_7", "lesson_adults_1_3", "Keep in touch", "giữ liên lạc", "giữ liên lạc", "phrase", "Let's keep in touch after the workshop.", "Hãy giữ liên lạc sau buổi hội thảo nhé.", "Hãy giữ liên lạc sau buổi hội thảo nhé.", "", "/kiːp ɪn tʌtʃ/", 7),
        Vocabulary("v_adults_1_3_8", "lesson_adults_1_3", "Traffic", "giao thông", "giao thông", "noun", "The traffic was heavy this morning.", "Sáng nay giao thông rất đông đúc.", "Sáng nay giao thông rất đông đúc.", "", "/ˈtræfɪk/", 8),
        Vocabulary("v_adults_1_3_9", "lesson_adults_1_3", "Plan", "kế hoạch", "kế hoạch", "noun", "Do you have any weekend plans?", "Cuối tuần này bạn có kế hoạch gì chưa?", "Cuối tuần này bạn có kế hoạch gì chưa?", "", "/plæn/", 9),
        Vocabulary("v_adults_1_3_10", "lesson_adults_1_3", "Excuse me", "xin lỗi (khi xin phép rời đi)", "xin lỗi (khi xin phép rời đi)", "phrase", "Excuse me, I need to join a call now.", "Xin phép nhé, giờ tôi phải vào cuộc họp trực tuyến rồi.", "Xin phép nhé, giờ tôi phải vào cuộc họp trực tuyến rồi.", "", "/ɪkˈskjuːz miː/", 10),

        // lesson_adults_2_1: Daily Office Routines
        Vocabulary("v_adults_2_1_1", "lesson_adults_2_1", "Shift", "ca làm việc", "ca làm việc", "noun", "My morning shift starts at eight.", "Ca sáng của tôi bắt đầu lúc tám giờ.", "Ca sáng của tôi bắt đầu lúc tám giờ.", "", "/ʃɪft/", 1),
        Vocabulary("v_adults_2_1_2", "lesson_adults_2_1", "Check in", "chấm công / điểm danh đầu giờ", "chấm công / điểm danh đầu giờ", "phrase", "Remember to check in before nine.", "Nhớ chấm công trước chín giờ nhé.", "Nhớ chấm công trước chín giờ nhé.", "", "/tʃek ɪn/", 2),
        Vocabulary("v_adults_2_1_3", "lesson_adults_2_1", "Inbox", "hộp thư đến", "hộp thư đến", "noun", "I check my inbox first thing in the morning.", "Tôi kiểm tra hộp thư đến đầu tiên vào buổi sáng.", "Tôi kiểm tra hộp thư đến đầu tiên vào buổi sáng.", "", "/ˈɪnbɑːks/", 3),
        Vocabulary("v_adults_2_1_4", "lesson_adults_2_1", "To-do list", "danh sách việc cần làm", "danh sách việc cần làm", "noun", "Write a clear to-do list each day.", "Hãy viết danh sách việc cần làm rõ ràng mỗi ngày.", "Hãy viết danh sách việc cần làm rõ ràng mỗi ngày.", "", "/tə ˈduː lɪst/", 4),
        Vocabulary("v_adults_2_1_5", "lesson_adults_2_1", "Priority", "sự ưu tiên", "sự ưu tiên", "noun", "Finish the top priority task first.", "Hãy hoàn thành nhiệm vụ ưu tiên hàng đầu trước.", "Hãy hoàn thành nhiệm vụ ưu tiên hàng đầu trước.", "", "/praɪˈɔːrəti/", 5),
        Vocabulary("v_adults_2_1_6", "lesson_adults_2_1", "Break", "giờ nghỉ giải lao", "giờ nghỉ giải lao", "noun", "Take a short break at three.", "Hãy nghỉ giải lao ngắn lúc ba giờ.", "Hãy nghỉ giải lao ngắn lúc ba giờ.", "", "/breɪk/", 6),
        Vocabulary("v_adults_2_1_7", "lesson_adults_2_1", "Workspace", "không gian làm việc", "không gian làm việc", "noun", "Keep your workspace clean and organized.", "Giữ góc làm việc của bạn sạch sẽ và gọn gàng.", "Giữ góc làm việc của bạn sạch sẽ và gọn gàng.", "", "/ˈwɜːrkspeɪs/", 7),
        Vocabulary("v_adults_2_1_8", "lesson_adults_2_1", "Focus", "tập trung", "tập trung", "verb", "I need quiet time to focus on this report.", "Tôi cần sự yên tĩnh để tập trung làm báo cáo này.", "Tôi cần sự yên tĩnh để tập trung làm báo cáo này.", "", "/ˈfoʊkəs/", 8),
        Vocabulary("v_adults_2_1_9", "lesson_adults_2_1", "Overtime", "làm thêm giờ", "làm thêm giờ", "noun", "We rarely work overtime on Fridays.", "Chúng tôi hiếm khi làm thêm giờ vào thứ Sáu.", "Chúng tôi hiếm khi làm thêm giờ vào thứ Sáu.", "", "/ˈoʊvərtaɪm/", 9),
        Vocabulary("v_adults_2_1_10", "lesson_adults_2_1", "Wrap up", "kết thúc, tổng kết công việc", "kết thúc, tổng kết công việc", "phrase", "Let's wrap up before five thirty.", "Hãy hoàn tất công việc trước năm giờ rưỡi nhé.", "Hãy hoàn tất công việc trước năm giờ rưỡi nhé.", "", "/ræp ʌp/", 10),

        // lesson_adults_2_2: Deadlines & Time Management
        Vocabulary("v_adults_2_2_1", "lesson_adults_2_2", "Deadline", "hạn chót", "hạn chót", "noun", "The deadline for this project is Friday.", "Hạn chót cho dự án này là thứ Sáu.", "Hạn chót cho dự án này là thứ Sáu.", "", "/ˈdedlaɪn/", 1),
        Vocabulary("v_adults_2_2_2", "lesson_adults_2_2", "On schedule", "đúng tiến độ", "đúng tiến độ", "phrase", "Everything is moving right on schedule.", "Mọi thứ đang diễn ra đúng tiến độ.", "Mọi thứ đang diễn ra đúng tiến độ.", "", "/ɑːn ˈskedʒuːl/", 2),
        Vocabulary("v_adults_2_2_3", "lesson_adults_2_2", "Behind schedule", "chậm tiến độ", "chậm tiến độ", "phrase", "We are slightly behind schedule this week.", "Tuần này chúng ta hơi chậm tiến độ một chút.", "Tuần này chúng ta hơi chậm tiến độ một chút.", "", "/bɪˈhaɪnd ˈskedʒuːl/", 3),
        Vocabulary("v_adults_2_2_4", "lesson_adults_2_2", "Urgent", "khẩn cấp, gấp", "khẩn cấp, gấp", "adjective", "Please handle this urgent request today.", "Vui lòng xử lý yêu cầu khẩn cấp này trong hôm nay.", "Vui lòng xử lý yêu cầu khẩn cấp này trong hôm nay.", "", "/ˈɜːrdʒənt/", 4),
        Vocabulary("v_adults_2_2_5", "lesson_adults_2_2", "Postpone", "trì hoãn, dời lại", "trì hoãn, dời lại", "verb", "We had to postpone the launch date.", "Chúng tôi phải dời ngày ra mắt sản phẩm.", "Chúng tôi phải dời ngày ra mắt sản phẩm.", "", "/poʊstˈpoʊn/", 5),
        Vocabulary("v_adults_2_2_6", "lesson_adults_2_2", "Extend", "gia hạn", "gia hạn", "verb", "Can we extend the deadline by two days?", "Chúng ta có thể gia hạn thêm hai ngày được không?", "Chúng ta có thể gia hạn thêm hai ngày được không?", "", "/ɪkˈstend/", 6),
        Vocabulary("v_adults_2_2_7", "lesson_adults_2_2", "Submit", "nộp, gửi lên", "nộp, gửi lên", "verb", "Submit your timesheet by noon.", "Hãy nộp bảng chấm công trước mười hai giờ trưa.", "Hãy nộp bảng chấm công trước mười hai giờ trưa.", "", "/səbˈmɪt/", 7),
        Vocabulary("v_adults_2_2_8", "lesson_adults_2_2", "Reminder", "lời nhắc nhở", "lời nhắc nhở", "noun", "Set a calendar reminder for the meeting.", "Hãy đặt lời nhắc trên lịch cho cuộc họp.", "Hãy đặt lời nhắc trên lịch cho cuộc họp.", "", "/rɪˈmaɪndər/", 8),
        Vocabulary("v_adults_2_2_9", "lesson_adults_2_2", "Reschedule", "đổi lịch", "đổi lịch", "verb", "Let's reschedule the review to Thursday.", "Hãy dời buổi rà soát sang thứ Năm.", "Hãy dời buổi rà soát sang thứ Năm.", "", "/ˌriːˈskedʒuːl/", 9),
        Vocabulary("v_adults_2_2_10", "lesson_adults_2_2", "Available", "có mặt, rảnh", "có mặt, rảnh", "adjective", "Are you available at two p.m.?", "Hai giờ chiều bạn có rảnh không?", "Hai giờ chiều bạn có rảnh không?", "", "/əˈveɪləbl/", 10),

        // lesson_adults_2_3: Delegating & Asking for Help
        Vocabulary("v_adults_2_3_1", "lesson_adults_2_3", "Assign", "giao việc, phân công", "giao việc, phân công", "verb", "The manager assigned this task to me.", "Quản lý đã giao nhiệm vụ này cho tôi.", "Quản lý đã giao nhiệm vụ này cho tôi.", "", "/əˈsaɪn/", 1),
        Vocabulary("v_adults_2_3_2", "lesson_adults_2_3", "Task", "nhiệm vụ, đầu việc", "nhiệm vụ, đầu việc", "noun", "Break big tasks into smaller steps.", "Hãy chia các đầu việc lớn thành nhiều bước nhỏ.", "Hãy chia các đầu việc lớn thành nhiều bước nhỏ.", "", "/tæsk/", 2),
        Vocabulary("v_adults_2_3_3", "lesson_adults_2_3", "Handle", "xử lý, đảm nhận", "xử lý, đảm nhận", "verb", "I can handle the client presentation.", "Tôi có thể đảm nhận phần thuyết trình khách hàng.", "Tôi có thể đảm nhận phần thuyết trình khách hàng.", "", "/ˈhændl/", 3),
        Vocabulary("v_adults_2_3_4", "lesson_adults_2_3", "Assist", "hỗ trợ", "hỗ trợ", "verb", "Could you assist me with these slides?", "Bạn có thể hỗ trợ tôi làm mấy trang slide này không?", "Bạn có thể hỗ trợ tôi làm mấy trang slide này không?", "", "/əˈsɪst/", 4),
        Vocabulary("v_adults_2_3_5", "lesson_adults_2_3", "Cover for", "làm thay, trực thay", "làm thay, trực thay", "phrase", "Can you cover for me on Friday?", "Thứ Sáu bạn trực thay giúp tôi được không?", "Thứ Sáu bạn trực thay giúp tôi được không?", "", "/ˈkʌvər fɔːr/", 5),
        Vocabulary("v_adults_2_3_6", "lesson_adults_2_3", "Workload", "khối lượng công việc", "khối lượng công việc", "noun", "Let's balance the team's workload fairly.", "Hãy phân chia khối lượng công việc của nhóm hợp lý.", "Hãy phân chia khối lượng công việc của nhóm hợp lý.", "", "/ˈwɜːrkloʊd/", 6),
        Vocabulary("v_adults_2_3_7", "lesson_adults_2_3", "Double-check", "kiểm tra kỹ lại", "kiểm tra kỹ lại", "verb", "Please double-check the numbers before sending.", "Vui lòng kiểm tra kỹ các con số trước khi gửi.", "Vui lòng kiểm tra kỹ các con số trước khi gửi.", "", "/ˌdʌbl ˈtʃek/", 7),
        Vocabulary("v_adults_2_3_8", "lesson_adults_2_3", "Update", "cập nhật", "cập nhật", "verb", "Keep me updated on your progress.", "Hãy cập nhật tiến độ cho tôi biết nhé.", "Hãy cập nhật tiến độ cho tôi biết nhé.", "", "/ˈʌpdeɪt/", 8),
        Vocabulary("v_adults_2_3_9", "lesson_adults_2_3", "Support", "sự hỗ trợ", "sự hỗ trợ", "noun", "Thank you for your quick support.", "Cảm ơn sự hỗ trợ nhanh chóng của bạn.", "Cảm ơn sự hỗ trợ nhanh chóng của bạn.", "", "/səˈpɔːrt/", 9),
        Vocabulary("v_adults_2_3_10", "lesson_adults_2_3", "Appreciate", "trân trọng, cảm kích", "trân trọng, cảm kích", "verb", "I really appreciate your help today.", "Tôi thật sự cảm kích sự giúp đỡ của bạn hôm nay.", "Tôi thật sự cảm kích sự giúp đỡ của bạn hôm nay.", "", "/əˈpriːʃieɪt/", 10),

        // lesson_adults_3_1: Writing Professional Emails
        Vocabulary("v_adults_3_1_1", "lesson_adults_3_1", "Subject line", "dòng tiêu đề email", "dòng tiêu đề email", "noun", "Write a clear and short subject line.", "Hãy viết dòng tiêu đề ngắn gọn và rõ ràng.", "Hãy viết dòng tiêu đề ngắn gọn và rõ ràng.", "", "/ˈsʌbdʒɪkt laɪn/", 1),
        Vocabulary("v_adults_3_1_2", "lesson_adults_3_1", "Recipient", "người nhận", "người nhận", "noun", "Check the recipient address before sending.", "Kiểm tra địa chỉ người nhận trước khi gửi.", "Kiểm tra địa chỉ người nhận trước khi gửi.", "", "/rɪˈsɪpiənt/", 2),
        Vocabulary("v_adults_3_1_3", "lesson_adults_3_1", "Attachment", "tệp đính kèm", "tệp đính kèm", "noun", "Please find the report in the attachment.", "Vui lòng xem báo cáo trong tệp đính kèm.", "Vui lòng xem báo cáo trong tệp đính kèm.", "", "/əˈtætʃmənt/", 3),
        Vocabulary("v_adults_3_1_4", "lesson_adults_3_1", "Regarding", "về việc, liên quan đến", "về việc, liên quan đến", "preposition", "I am writing regarding the monthly invoice.", "Tôi viết thư này về việc hóa đơn tháng.", "Tôi viết thư này về việc hóa đơn tháng.", "", "/rɪˈɡɑːrdɪŋ/", 4),
        Vocabulary("v_adults_3_1_5", "lesson_adults_3_1", "Sincerely", "trân trọng (kết thư trang trọng)", "trân trọng (kết thư trang trọng)", "adverb", "End formal emails with 'Sincerely'.", "Kết thúc email trang trọng bằng 'Sincerely'.", "Kết thúc email trang trọng bằng 'Sincerely'.", "", "/sɪnˈsɪrli/", 5),
        Vocabulary("v_adults_3_1_6", "lesson_adults_3_1", "Best regards", "trân trọng (thân thiện)", "trân trọng (thân thiện)", "phrase", "Best regards, Minh Tran.", "Trân trọng, Trần Minh.", "Trân trọng, Trần Minh.", "", "/best rɪˈɡɑːrdz/", 6),
        Vocabulary("v_adults_3_1_7", "lesson_adults_3_1", "Forward", "chuyển tiếp (email)", "chuyển tiếp (email)", "verb", "Please forward this email to the HR team.", "Vui lòng chuyển tiếp email này cho phòng nhân sự.", "Vui lòng chuyển tiếp email này cho phòng nhân sự.", "", "/ˈfɔːrwərd/", 7),
        Vocabulary("v_adults_3_1_8", "lesson_adults_3_1", "Reply", "trả lời, phản hồi", "trả lời, phản hồi", "verb", "Click Reply All when answering the group.", "Nhấn Trả lời tất cả khi phản hồi cả nhóm.", "Nhấn Trả lời tất cả khi phản hồi cả nhóm.", "", "/rɪˈplaɪ/", 8),
        Vocabulary("v_adults_3_1_9", "lesson_adults_3_1", "Document", "tài liệu", "tài liệu", "noun", "The signed document is ready for review.", "Tài liệu đã ký sẵn sàng để xem xét.", "Tài liệu đã ký sẵn sàng để xem xét.", "", "/ˈdɑːkjumənt/", 9),
        Vocabulary("v_adults_3_1_10", "lesson_adults_3_1", "Signature", "chữ ký (email)", "chữ ký (email)", "noun", "Include your phone number in your signature.", "Hãy thêm số điện thoại vào chữ ký email của bạn.", "Hãy thêm số điện thoại vào chữ ký email của bạn.", "", "/ˈsɪɡnətʃər/", 10),

        // lesson_adults_3_2: Requesting Leave & Changes
        Vocabulary("v_adults_3_2_1", "lesson_adults_3_2", "Annual leave", "nghỉ phép năm", "nghỉ phép năm", "noun", "I would like to request two days of annual leave.", "Tôi muốn xin nghỉ phép năm hai ngày.", "Tôi muốn xin nghỉ phép năm hai ngày.", "", "/ˈænjuəl liːv/", 1),
        Vocabulary("v_adults_3_2_2", "lesson_adults_3_2", "Sick leave", "nghỉ ốm", "nghỉ ốm", "noun", "He is taking sick leave today.", "Hôm nay anh ấy xin nghỉ ốm.", "Hôm nay anh ấy xin nghỉ ốm.", "", "/sɪk liːv/", 2),
        Vocabulary("v_adults_3_2_3", "lesson_adults_3_2", "Day off", "ngày nghỉ", "ngày nghỉ", "noun", "I need a day off next Wednesday.", "Tôi cần xin nghỉ một ngày vào thứ Tư tới.", "Tôi cần xin nghỉ một ngày vào thứ Tư tới.", "", "/deɪ ɔːf/", 3),
        Vocabulary("v_adults_3_2_4", "lesson_adults_3_2", "Out of office", "vắng mặt tại văn phòng", "vắng mặt tại văn phòng", "phrase", "Set an out-of-office reply before your trip.", "Hãy cài đặt trả lời tự động vắng mặt trước chuyến đi.", "Hãy cài đặt trả lời tự động vắng mặt trước chuyến đi.", "", "/aʊt ʌv ˈɔːfɪs/", 4),
        Vocabulary("v_adults_3_2_5", "lesson_adults_3_2", "Approve", "phê duyệt", "phê duyệt", "verb", "My manager approved my leave request.", "Quản lý của tôi đã phê duyệt đơn xin nghỉ phép.", "Quản lý của tôi đã phê duyệt đơn xin nghỉ phép.", "", "/əˈpruːv/", 5),
        Vocabulary("v_adults_3_2_6", "lesson_adults_3_2", "Hand over", "bàn giao công việc", "bàn giao công việc", "phrase", "I will hand over my tasks before leaving.", "Tôi sẽ bàn giao công việc trước khi nghỉ.", "Tôi sẽ bàn giao công việc trước khi nghỉ.", "", "/hænd ˈoʊvər/", 6),
        Vocabulary("v_adults_3_2_7", "lesson_adults_3_2", "In advance", "trước (về thời gian)", "trước (về thời gian)", "phrase", "Thank you in advance for understanding.", "Cảm ơn trước vì sự thông cảm của anh/chị.", "Cảm ơn trước vì sự thông cảm của anh/chị.", "", "/ɪn ədˈvæns/", 7),
        Vocabulary("v_adults_3_2_8", "lesson_adults_3_2", "Reachable", "có thể liên hệ được", "có thể liên hệ được", "adjective", "I will be reachable by phone for emergencies.", "Tôi vẫn liên lạc được qua điện thoại nếu có việc khẩn.", "Tôi vẫn liên lạc được qua điện thoại nếu có việc khẩn.", "", "/ˈriːtʃəbl/", 8),
        Vocabulary("v_adults_3_2_9", "lesson_adults_3_2", "Notice", "thông báo trước", "thông báo trước", "noun", "Please give two days' notice for leave.", "Vui lòng báo trước hai ngày khi xin nghỉ.", "Vui lòng báo trước hai ngày khi xin nghỉ.", "", "/ˈnoʊtɪs/", 9),
        Vocabulary("v_adults_3_2_10", "lesson_adults_3_2", "Return", "quay trở lại làm việc", "quay trở lại làm việc", "verb", "I will return to work on Monday.", "Tôi sẽ quay lại làm việc vào thứ Hai.", "Tôi sẽ quay lại làm việc vào thứ Hai.", "", "/rɪˈtɜːrn/", 10),

        // lesson_adults_3_3: Follow-ups & Confirmations
        Vocabulary("v_adults_3_3_1", "lesson_adults_3_3", "Follow up", "theo dõi, nhắc lại tiến độ", "theo dõi, nhắc lại tiến độ", "phrase", "I am writing to follow up on my email.", "Tôi viết thư để hỏi lại về email trước đó của tôi.", "Tôi viết thư để hỏi lại về email trước đó của tôi.", "", "/ˈfɑːloʊ ʌp/", 1),
        Vocabulary("v_adults_3_3_2", "lesson_adults_3_3", "Confirm", "xác nhận", "xác nhận", "verb", "Please confirm if tomorrow at ten works.", "Vui lòng xác nhận xem 10 giờ ngày mai có tiện không.", "Vui lòng xác nhận xem 10 giờ ngày mai có tiện không.", "", "/kənˈfɜːrm/", 2),
        Vocabulary("v_adults_3_3_3", "lesson_adults_3_3", "Acknowledge", "xác nhận đã nhận", "xác nhận đã nhận", "verb", "Kindly acknowledge receipt of this file.", "Vui lòng xác nhận bạn đã nhận được tệp này.", "Vui lòng xác nhận bạn đã nhận được tệp này.", "", "/əkˈnɑːlɪdʒ/", 3),
        Vocabulary("v_adults_3_3_4", "lesson_adults_3_3", "Clarify", "làm rõ", "làm rõ", "verb", "Could you clarify the second requirement?", "Bạn có thể làm rõ yêu cầu thứ hai được không?", "Bạn có thể làm rõ yêu cầu thứ hai được không?", "", "/ˈklærəfaɪ/", 4),
        Vocabulary("v_adults_3_3_5", "lesson_adults_3_3", "Look forward to", "mong đợi, mong chờ", "mong đợi, mong chờ", "phrase", "I look forward to hearing from you.", "Tôi rất mong nhận được phản hồi từ bạn.", "Tôi rất mong nhận được phản hồi từ bạn.", "", "/lʊk ˈfɔːrwərd tuː/", 5),
        Vocabulary("v_adults_3_3_6", "lesson_adults_3_3", "As soon as possible", "càng sớm càng tốt", "càng sớm càng tốt", "phrase", "Please reply as soon as possible.", "Vui lòng phản hồi sớm nhất có thể.", "Vui lòng phản hồi sớm nhất có thể.", "", "/æz suːn æz ˈpɑːsəbl/", 6),
        Vocabulary("v_adults_3_3_7", "lesson_adults_3_3", "Gentle reminder", "lời nhắc nhẹ nhàng", "lời nhắc nhẹ nhàng", "noun", "Here is a gentle reminder about the survey.", "Đây là lời nhắc nhẹ về bài khảo sát.", "Đây là lời nhắc nhẹ về bài khảo sát.", "", "/ˈdʒentl rɪˈmaɪndər/", 7),
        Vocabulary("v_adults_3_3_8", "lesson_adults_3_3", "Enclosed", "được gửi kèm theo", "được gửi kèm theo", "adjective", "Please review the enclosed contract.", "Vui lòng xem qua bản hợp đồng đính kèm.", "Vui lòng xem qua bản hợp đồng đính kèm.", "", "/ɪnˈkloʊzd/", 8),
        Vocabulary("v_adults_3_3_9", "lesson_adults_3_3", "Schedule", "lên lịch", "lên lịch", "verb", "Let's schedule a quick call this week.", "Hãy lên lịch một cuộc gọi nhanh trong tuần này.", "Hãy lên lịch một cuộc gọi nhanh trong tuần này.", "", "/ˈskedʒuːl/", 9),
        Vocabulary("v_adults_3_3_10", "lesson_adults_3_3", "Prompt", "nhanh chóng, kịp thời", "nhanh chóng, kịp thời", "adjective", "Thank you for your prompt response.", "Cảm ơn phản hồi kịp thời của bạn.", "Cảm ơn phản hồi kịp thời của bạn.", "", "/prɑːmpt/", 10)
    )

    val grammars: List<Grammar> = listOf(
        Grammar(
            id = "g_adults_1_1_1",
            lessonId = "lesson_adults_1_1",
            title = "Formal vs. Friendly Workplace Introductions",
            titleVi = "Chào hỏi Trang trọng và Thân thiện nơi công sở",
            explanation = "Adjust greeting expressions depending on whether you meet a client, manager, or teammate.",
            explanationVi = "1. GẶP KHÁCH HÀNG / CẤP TRÊN:\n- Pleased to meet you / Nice to meet you.\n- May I give you my business card?\n\n2. CHÀO ĐÓN THÀNH VIÊN MỚI:\n- Welcome aboard! We are glad you joined us.\n\n3. HỎI PHÒNG BAN:\n- Which department do you work in? -> I work in the Sales department.",
            examples = listOf("Pleased to meet you, Mr. Nam.", "Welcome aboard! We are glad you joined us.", "Which department do you work in?"),
            examplesVi = listOf("Rất hân hạnh được gặp anh Nam.", "Chào mừng bạn gia nhập! Chúng tôi rất vui khi có bạn.", "Bạn làm việc ở phòng ban nào?"),
            order = 1
        ),
        Grammar(
            id = "g_adults_1_2_1",
            lessonId = "lesson_adults_1_2",
            title = "Describing Job Responsibilities",
            titleVi = "Cấu trúc mô tả trách nhiệm & vai trò công việc",
            explanation = "Use 'responsible for', 'in charge of', and 'report to' naturally.",
            explanationVi = "1. MÔ TẢ TRÁCH NHIỆM:\n- I am responsible for + Danh từ / V-ing.\n- She is in charge of + Nhóm / Dự án.\n\n2. CẤP BÁO CÁO & PHỐI HỢP:\n- I report to + [Chức danh quản lý].\n- We collaborate closely with + [Phòng ban].",
            examples = listOf("I am responsible for customer support.", "She is in charge of the marketing team.", "I report to the sales director."),
            examplesVi = listOf("Tôi chịu trách nhiệm về mảng hỗ trợ khách hàng.", "Cô ấy phụ trách đội ngũ marketing.", "Tôi báo cáo trực tiếp cho giám đốc kinh doanh."),
            order = 1
        ),
        Grammar(
            id = "g_adults_1_3_1",
            lessonId = "lesson_adults_1_3",
            title = "Tag Questions & Polite Closings in Small Talk",
            titleVi = "Câu hỏi đuôi nhẹ nhàng & Kết thúc trò chuyện lịch sự",
            explanation = "Keep workplace small talk natural and know how to exit politely.",
            explanationVi = "1. BẮT CHUYỆN TỰ NHIÊN:\n- The weather is lovely today, isn't it?\n- How was your morning commute?\n\n2. XIN PHÉP RỜI ĐI LỊCH SỰ:\n- Excuse me, I need to join a call now.\n- Let's catch up over lunch sometime!",
            examples = listOf("The weather is lovely today, isn't it?", "Let's catch up over lunch sometime.", "Excuse me, I need to join a call now."),
            examplesVi = listOf("Hôm nay thời tiết thật đẹp phải không?", "Hôm nào rảnh đi ăn trưa trò chuyện nhé.", "Xin phép nhé, giờ tôi phải vào cuộc họp trực tuyến rồi."),
            order = 1
        ),
        Grammar(
            id = "g_adults_2_1_1",
            lessonId = "lesson_adults_2_1",
            title = "Imperatives & Sequence in Daily Work",
            titleVi = "Diễn đạt trình tự & thói quen làm việc văn phòng",
            explanation = "Describe daily office habits using 'first thing', 'before', and phrasal verbs.",
            explanationVi = "1. TRÌNH TỰ CÔNG VIỆC:\n- First thing in the morning, I check my inbox.\n- Finish top priority tasks first.\n\n2. CỤM ĐỘNG TỪ VĂN PHÒNG:\n- check in (chấm công), focus on (tập trung vào), wrap up (tổng kết/kết thúc).",
            examples = listOf("I check my inbox first thing in the morning.", "I need quiet time to focus on this report.", "Let's wrap up before five thirty."),
            examplesVi = listOf("Tôi kiểm tra hộp thư đến đầu tiên vào buổi sáng.", "Tôi cần sự yên tĩnh để tập trung làm báo cáo này.", "Hãy hoàn tất công việc trước năm giờ rưỡi nhé."),
            order = 1
        ),
        Grammar(
            id = "g_adults_2_2_1",
            lessonId = "lesson_adults_2_2",
            title = "Prepositions with Deadlines & Scheduling",
            titleVi = "Giới từ với Deadline và Lịch trình (by / on / to)",
            explanation = "Use 'by' for deadlines, 'on' for schedule status, and 'to' for rescheduling.",
            explanationVi = "1. HẠN CHÓT VỚI 'BY':\n- Submit your report by noon / by Friday (nộp trước hoặc chậm nhất vào lúc...).\n\n2. TIẾN ĐỘ VỚI 'ON / BEHIND':\n- on schedule (đúng tiến độ) <-> behind schedule (chậm tiến độ).\n\n3. DỜI LỊCH VỚI 'TO':\n- reschedule A to Thursday (dời lịch sang thứ Năm).",
            examples = listOf("Submit your timesheet by noon.", "Everything is moving right on schedule.", "Let's reschedule the review to Thursday."),
            examplesVi = listOf("Hãy nộp bảng chấm công trước mười hai giờ trưa.", "Mọi thứ đang diễn ra đúng tiến độ.", "Hãy dời buổi rà soát sang thứ Năm."),
            order = 1
        ),
        Grammar(
            id = "g_adults_2_3_1",
            lessonId = "lesson_adults_2_3",
            title = "Polite Requests & Delegation Expressions",
            titleVi = "Giao việc và Nhờ hỗ trợ chuyên nghiệp",
            explanation = "Ask teammates for help politely and express appreciation.",
            explanationVi = "1. NHỜ ĐỒNG NGHIỆP HỖ TRỢ:\n- Could you assist me with...? / Can you cover for me on Friday?\n\n2. CẬP NHẬT & XÁC NHẬN:\n- Keep me updated on your progress.\n- Please double-check the numbers before sending.\n\n3. CẢM ƠN CHUYÊN NGHIỆP:\n- I really appreciate your help today.",
            examples = listOf("Could you assist me with these slides?", "Keep me updated on your progress.", "I really appreciate your help today."),
            examplesVi = listOf("Bạn có thể hỗ trợ tôi làm mấy trang slide này không?", "Hãy cập nhật tiến độ cho tôi biết nhé.", "Tôi thật sự cảm kích sự giúp đỡ của bạn hôm nay."),
            order = 1
        ),
        Grammar(
            id = "g_adults_3_1_1",
            lessonId = "lesson_adults_3_1",
            title = "Standard Structure of a Business Email",
            titleVi = "Cấu trúc chuẩn của một Email công việc",
            explanation = "Organize greeting, purpose, attachment reference, and sign-off clearly.",
            explanationVi = "1. MỞ ĐẦU & MỤC ĐÍCH:\n- I am writing regarding + [Chủ đề].\n\n2. ĐÍNH KÈM TÀI LIỆU:\n- Please find the report in the attachment.\n\n3. KẾT THƯ:\n- Trang trọng: Sincerely,\n- Thân thiện chuyên nghiệp: Best regards,",
            examples = listOf("I am writing regarding the monthly invoice.", "Please find the report in the attachment.", "Best regards, Minh Tran."),
            examplesVi = listOf("Tôi viết thư này về việc hóa đơn tháng.", "Vui lòng xem báo cáo trong tệp đính kèm.", "Trân trọng, Trần Minh."),
            order = 1
        ),
        Grammar(
            id = "g_adults_3_2_1",
            lessonId = "lesson_adults_3_2",
            title = "Polite Leave Requests & Handover Notes",
            titleVi = "Viết đơn xin nghỉ phép & Thông báo bàn giao",
            explanation = "State dates clearly, mention task handover, and thank in advance.",
            explanationVi = "1. XIN NGHỈ PHÉP LỊCH SỰ:\n- I would like to request two days of annual leave.\n- I need a day off next Wednesday.\n\n2. CAM KẾT BÀN GIAO:\n- I will hand over my tasks before leaving.\n- I will be reachable by phone for emergencies.\n\n3. CẢM ƠN TRƯỚC:\n- Thank you in advance for understanding.",
            examples = listOf("I would like to request two days of annual leave.", "I will hand over my tasks before leaving.", "Thank you in advance for understanding."),
            examplesVi = listOf("Tôi muốn xin nghỉ phép năm hai ngày.", "Tôi sẽ bàn giao công việc trước khi nghỉ.", "Cảm ơn trước vì sự thông cảm của anh/chị."),
            order = 1
        ),
        Grammar(
            id = "g_adults_3_3_1",
            lessonId = "lesson_adults_3_3",
            title = "Follow-Up & Confirmation Phrasing",
            titleVi = "Mẫu câu nhắc tiến độ & Xác nhận email",
            explanation = "Follow up politely without sounding demanding.",
            explanationVi = "1. NHẮC LẠI LỊCH SỰ:\n- I am writing to follow up on my email.\n- Here is a gentle reminder about...\n\n2. XÁC NHẬN & LÀM RÕ:\n- Please confirm if tomorrow at ten works.\n- Could you clarify the second requirement?\n\n3. KẾT CÂU MONG PHẢN HỒI:\n- I look forward to hearing from you. (Lưu ý: sau 'look forward to' dùng V-ing hoặc Danh từ).",
            examples = listOf("I am writing to follow up on my email.", "Please confirm if tomorrow at ten works.", "I look forward to hearing from you."),
            examplesVi = listOf("Tôi viết thư để hỏi lại về email trước đó của tôi.", "Vui lòng xác nhận xem 10 giờ ngày mai có tiện không.", "Tôi rất mong nhận được phản hồi từ bạn."),
            order = 1
        )
    )

    val grammarQuickQuizzes: List<Quiz> = listOf(
        // 1_1
        Quiz("gq_adults_1_1_1", "lesson_adults_1_1", "grammar_quick", "Cụm từ nào dùng để chào đón nhân viên mới gia nhập công ty?", "Cụm từ nào dùng để chào đón nhân viên mới gia nhập công ty?", listOf("Welcome aboard!", "Business card!", "Client meeting!", "Department!"), "Welcome aboard!", "'Welcome aboard!' nghĩa là chào mừng gia nhập đội ngũ.", 2, 1),
        Quiz("gq_adults_1_1_2", "lesson_adults_1_1", "grammar_quick", "Từ 'Colleague' nghĩa là gì?", "Từ 'Colleague' nghĩa là gì?", listOf("Đồng nghiệp", "Khách hàng", "Lễ tân", "Giám đốc"), "Đồng nghiệp", "'Colleague' là người làm cùng công ty / đồng nghiệp.", 2, 2),
        Quiz("gq_adults_1_1_3", "lesson_adults_1_1", "grammar_quick", "Điền giới từ đúng: 'Which department do you work ___?'", "Điền giới từ đúng: 'Which department do you work ___?'", listOf("in", "on", "to", "under"), "in", "'work in + tên phòng ban'.", 2, 3),
        Quiz("gq_adults_1_1_4", "lesson_adults_1_1", "grammar_quick", "Cụm 'Business card' là gì?", "Cụm 'Business card' là gì?", listOf("Danh thiếp", "Thẻ nhân viên", "Thẻ ngân hàng", "Hồ sơ xin việc"), "Danh thiếp", "'Business card' là danh thiếp trao đổi khi gặp đối tác.", 2, 4),
        Quiz("gq_adults_1_1_5", "lesson_adults_1_1", "grammar_quick", "Câu 'Pleased to meet you.' dùng trong ngữ cảnh nào?", "Câu 'Pleased to meet you.' dùng trong ngữ cảnh nào?", listOf("Chào hỏi trang trọng khi gặp đối tác/đồng nghiệp mới", "Khi xin nghỉ việc", "Khi kết thúc cuộc gọi", "Khi gửi báo cáo"), "Chào hỏi trang trọng khi gặp đối tác/đồng nghiệp mới", "'Pleased to meet you' lịch sự và chuyên nghiệp.", 2, 5),

        // 1_2
        Quiz("gq_adults_1_2_1", "lesson_adults_1_2", "grammar_quick", "Điền giới từ: 'I am responsible ___ customer support.'", "Điền giới từ: 'I am responsible ___ customer support.'", listOf("for", "of", "to", "at"), "for", "Cụm cố định: 'responsible for + nhiệm vụ'.", 2, 1),
        Quiz("gq_adults_1_2_2", "lesson_adults_1_2", "grammar_quick", "Điền giới từ: 'She is in charge ___ the marketing team.'", "Điền giới từ: 'She is in charge ___ the marketing team.'", listOf("of", "for", "with", "on"), "of", "Cụm cố định: 'in charge of'.", 2, 2),
        Quiz("gq_adults_1_2_3", "lesson_adults_1_2", "grammar_quick", "Cụm 'Report to' nghĩa là gì?", "Cụm 'Report to' nghĩa là gì?", listOf("Báo cáo trực tiếp cho ai", "Chuyển sang chi nhánh khác", "Quản lý mười người", "Làm việc từ xa"), "Báo cáo trực tiếp cho ai", "'report to + cấp trên' chỉ người quản lý trực tiếp.", 2, 3),
        Quiz("gq_adults_1_2_4", "lesson_adults_1_2", "grammar_quick", "Từ 'Headquarters' nghĩa là gì?", "Từ 'Headquarters' nghĩa là gì?", listOf("Trụ sở chính", "Chi nhánh nhỏ", "Phòng họp", "Chức vụ"), "Trụ sở chính", "'Headquarters' là trụ sở chính của công ty.", 2, 4),
        Quiz("gq_adults_1_2_5", "lesson_adults_1_2", "grammar_quick", "Động từ 'Collaborate' có nghĩa là gì?", "Động từ 'Collaborate' có nghĩa là gì?", listOf("Phối hợp, cộng tác", "Tuyển dụng", "Phê duyệt", "Chấm công"), "Phối hợp, cộng tác", "'Collaborate with...' là hợp tác cùng ai/nhóm nào.", 2, 5),

        // 1_3
        Quiz("gq_adults_1_3_1", "lesson_adults_1_3", "grammar_quick", "Hoàn thành câu hỏi đuôi: 'The weather is lovely today, ___?'", "Hoàn thành câu hỏi đuôi: 'The weather is lovely today, ___?'", listOf("isn't it", "is it", "doesn't it", "aren't they"), "isn't it", "Vế trước khẳng định 'is', câu hỏi đuôi dùng 'isn't it'.", 2, 1),
        Quiz("gq_adults_1_3_2", "lesson_adults_1_3", "grammar_quick", "Cụm 'Catch up' trong 'Let's catch up over lunch' nghĩa là gì?", "Cụm 'Catch up' trong 'Let's catch up over lunch' nghĩa là gì?", listOf("Hàn huyên, cập nhật tình hình của nhau", "Ăn thật nhanh", "Chạy đuổi theo", "Kết thúc dự án"), "Hàn huyên, cập nhật tình hình của nhau", "'Catch up' là trò chuyện hỏi thăm sau một thời gian.", 2, 2),
        Quiz("gq_adults_1_3_3", "lesson_adults_1_3", "grammar_quick", "Từ 'Commute' dùng để nói về việc gì?", "Từ 'Commute' dùng để nói về việc gì?", listOf("Việc đi lại từ nhà đến chỗ làm", "Giờ nghỉ trưa", "Thời tiết cuối tuần", "Cuộc họp trực tuyến"), "Việc đi lại từ nhà đến chỗ làm", "'Commute' là quãng đường/hành trình đi làm hằng ngày.", 2, 3),
        Quiz("gq_adults_1_3_4", "lesson_adults_1_3", "grammar_quick", "Cụm 'Keep in touch' nghĩa là gì?", "Cụm 'Keep in touch' nghĩa là gì?", listOf("Giữ liên lạc", "Tạm biệt vĩnh viễn", "Xin phép rời đi", "Đi làm đúng giờ"), "Giữ liên lạc", "'Keep in touch' là giữ liên lạc với nhau.", 2, 4),
        Quiz("gq_adults_1_3_5", "lesson_adults_1_3", "grammar_quick", "Cách lịch sự để xin phép dừng nói chuyện vì sắp vào cuộc họp:", "Cách lịch sự để xin phép dừng nói chuyện vì sắp vào cuộc họp:", listOf("Excuse me, I need to join a call now.", "Small talk builds connections.", "The traffic was heavy.", "Do you have plans?"), "Excuse me, I need to join a call now.", "Bắt đầu bằng 'Excuse me' và nêu lý do lịch sự.", 2, 5),

        // 2_1
        Quiz("gq_adults_2_1_1", "lesson_adults_2_1", "grammar_quick", "Cụm 'First thing in the morning' nghĩa là gì?", "Cụm 'First thing in the morning' nghĩa là gì?", listOf("Việc đầu tiên vào buổi sáng", "Cuối buổi chiều", "Giờ nghỉ trưa", "Làm thêm giờ"), "Việc đầu tiên vào buổi sáng", "Chỉ việc làm ngay khi bắt đầu ngày làm việc.", 2, 1),
        Quiz("gq_adults_2_1_2", "lesson_adults_2_1", "grammar_quick", "Điền giới từ: 'I need quiet time to focus ___ this report.'", "Điền giới từ: 'I need quiet time to focus ___ this report.'", listOf("on", "at", "in", "for"), "on", "Cụm cố định: 'focus on + việc gì'.", 2, 2),
        Quiz("gq_adults_2_1_3", "lesson_adults_2_1", "grammar_quick", "Từ 'Priority' nghĩa là gì?", "Từ 'Priority' nghĩa là gì?", listOf("Sự ưu tiên", "Giờ giải lao", "Hộp thư đến", "Ca làm việc"), "Sự ưu tiên", "'top priority' là ưu tiên hàng đầu.", 2, 3),
        Quiz("gq_adults_2_1_4", "lesson_adults_2_1", "grammar_quick", "Cụm 'Wrap up' cuối ngày làm việc nghĩa là gì?", "Cụm 'Wrap up' cuối ngày làm việc nghĩa là gì?", listOf("Kết thúc, hoàn tất công việc", "Bắt đầu ca sáng", "Mở hộp thư đến", "Làm thêm giờ"), "Kết thúc, hoàn tất công việc", "'Wrap up' nghĩa là khép lại/hoàn tất.", 2, 4),
        Quiz("gq_adults_2_1_5", "lesson_adults_2_1", "grammar_quick", "Từ 'Overtime' nghĩa là gì?", "Từ 'Overtime' nghĩa là gì?", listOf("Làm thêm giờ", "Nghỉ giải lao", "Chấm công", "Bàn làm việc"), "Làm thêm giờ", "'work overtime' là tăng ca / làm thêm giờ.", 2, 5),

        // 2_2
        Quiz("gq_adults_2_2_1", "lesson_adults_2_2", "grammar_quick", "Điền giới từ chỉ hạn chót: 'Submit your timesheet ___ noon.'", "Điền giới từ chỉ hạn chót: 'Submit your timesheet ___ noon.'", listOf("by", "on", "under", "between"), "by", "'by + mốc thời gian' nghĩa là chậm nhất trước lúc đó.", 2, 1),
        Quiz("gq_adults_2_2_2", "lesson_adults_2_2", "grammar_quick", "Cụm 'On schedule' có nghĩa là gì?", "Cụm 'On schedule' có nghĩa là gì?", listOf("Đúng tiến độ", "Chậm tiến độ", "Hủy kế hoạch", "Khẩn cấp"), "Đúng tiến độ", "'On schedule' là theo đúng kế hoạch đề ra.", 2, 2),
        Quiz("gq_adults_2_2_3", "lesson_adults_2_2", "grammar_quick", "Động từ nào có nghĩa là 'gia hạn thêm thời gian'?", "Động từ nào có nghĩa là 'gia hạn thêm thời gian'?", listOf("extend", "submit", "postpone", "reschedule"), "extend", "'extend the deadline' là gia hạn deadline.", 2, 3),
        Quiz("gq_adults_2_2_4", "lesson_adults_2_2", "grammar_quick", "Điền giới từ: 'Let's reschedule the review ___ Thursday.'", "Điền giới từ: 'Let's reschedule the review ___ Thursday.'", listOf("to", "by", "from", "at"), "to", "'reschedule ... to + ngày mới'.", 2, 4),
        Quiz("gq_adults_2_2_5", "lesson_adults_2_2", "grammar_quick", "Tính từ 'Urgent' có nghĩa là gì?", "Tính từ 'Urgent' có nghĩa là gì?", listOf("Khẩn cấp, gấp", "Rảnh rỗi", "Trễ hạn", "Thoải mái"), "Khẩn cấp, gấp", "'Urgent' nghĩa là khẩn cấp, cần xử lý ngay.", 2, 5),

        // 2_3
        Quiz("gq_adults_2_3_1", "lesson_adults_2_3", "grammar_quick", "Cụm 'Cover for me' trong công việc nghĩa là gì?", "Cụm 'Cover for me' trong công việc nghĩa là gì?", listOf("Trực thay / làm thay phần việc giúp tôi", "Kiểm tra lại số liệu", "Giao việc cho tôi", "Từ chối giúp tôi"), "Trực thay / làm thay phần việc giúp tôi", "'cover for someone' là làm thay khi người đó vắng mặt.", 2, 1),
        Quiz("gq_adults_2_3_2", "lesson_adults_2_3", "grammar_quick", "Động từ 'Double-check' nghĩa là gì?", "Động từ 'Double-check' nghĩa là gì?", listOf("Kiểm tra kỹ lại lần nữa", "Chia đôi công việc", "Hủy bỏ nhiệm vụ", "Báo cáo nhanh"), "Kiểm tra kỹ lại lần nữa", "'Double-check' là rà soát lại cho chắc chắn.", 2, 2),
        Quiz("gq_adults_2_3_3", "lesson_adults_2_3", "grammar_quick", "Động từ 'Appreciate' trong 'I really appreciate your help' nghĩa là gì?", "Động từ 'Appreciate' trong 'I really appreciate your help' nghĩa là gì?", listOf("Rất cảm kích, trân trọng", "Yêu cầu thêm", "Kiểm tra lại", "Phân công việc"), "Rất cảm kích, trân trọng", "'Appreciate' bày tỏ lòng biết ơn chuyên nghiệp.", 2, 3),
        Quiz("gq_adults_2_3_4", "lesson_adults_2_3", "grammar_quick", "Điền giới từ: 'Keep me updated ___ your progress.'", "Điền giới từ: 'Keep me updated ___ your progress.'", listOf("on", "to", "for", "at"), "on", "'keep someone updated on + việc gì'.", 2, 4),
        Quiz("gq_adults_2_3_5", "lesson_adults_2_3", "grammar_quick", "Từ 'Workload' nghĩa là gì?", "Từ 'Workload' nghĩa là gì?", listOf("Khối lượng công việc", "Giờ tăng ca", "Hạn chót", "Tài liệu"), "Khối lượng công việc", "'Workload' là lượng công việc phải xử lý.", 2, 5),

        // 3_1
        Quiz("gq_adults_3_1_1", "lesson_adults_3_1", "grammar_quick", "Từ 'Regarding' ở đầu email công việc dùng để làm gì?", "Từ 'Regarding' ở đầu email công việc dùng để làm gì?", listOf("Giới thiệu chủ đề email (Về việc...)", "Chào tạm biệt", "Đính kèm tệp", "Chuyển tiếp thư"), "Giới thiệu chủ đề email (Về việc...)", "'I am writing regarding...' nghĩa là tôi viết về việc...", 2, 1),
        Quiz("gq_adults_3_1_2", "lesson_adults_3_1", "grammar_quick", "Từ 'Attachment' trong email nghĩa là gì?", "Từ 'Attachment' trong email nghĩa là gì?", listOf("Tệp đính kèm", "Dòng tiêu đề", "Chữ ký", "Hộp thư đến"), "Tệp đính kèm", "'Attachment' là tệp tin đính kèm.", 2, 2),
        Quiz("gq_adults_3_1_3", "lesson_adults_3_1", "grammar_quick", "Lời chào kết thư nào trang trọng nhất trong tiếng Anh?", "Lời chào kết thư nào trang trọng nhất trong tiếng Anh?", listOf("Sincerely,", "Bye bye,", "See ya,", "Take care,"), "Sincerely,", "'Sincerely,' hoặc 'Best regards,' là kết thư chuẩn công sở.", 2, 3),
        Quiz("gq_adults_3_1_4", "lesson_adults_3_1", "grammar_quick", "Động từ 'Forward' trong email nghĩa là gì?", "Động từ 'Forward' trong email nghĩa là gì?", listOf("Chuyển tiếp email cho người khác", "Xóa email", "Lưu bản nháp", "Trả lời người gửi"), "Chuyển tiếp email cho người khác", "'Forward' là chuyển tiếp thư.", 2, 4),
        Quiz("gq_adults_3_1_5", "lesson_adults_3_1", "grammar_quick", "Cụm 'Subject line' nghĩa là gì?", "Cụm 'Subject line' nghĩa là gì?", listOf("Dòng tiêu đề email", "Nội dung chính", "Chữ ký cuối thư", "Địa chỉ người nhận"), "Dòng tiêu đề email", "'Subject line' là tiêu đề thư.", 2, 5),

        // 3_2
        Quiz("gq_adults_3_2_1", "lesson_adults_3_2", "grammar_quick", "Cụm 'Annual leave' nghĩa là gì?", "Cụm 'Annual leave' nghĩa là gì?", listOf("Nghỉ phép năm", "Nghỉ ốm", "Làm thêm giờ", "Bàn giao việc"), "Nghỉ phép năm", "'Annual leave' là ngày phép năm có lương.", 2, 1),
        Quiz("gq_adults_3_2_2", "lesson_adults_3_2", "grammar_quick", "Cụm 'Hand over' trước khi nghỉ phép nghĩa là gì?", "Cụm 'Hand over' trước khi nghỉ phép nghĩa là gì?", listOf("Bàn giao công việc cho người khác", "Xin phê duyệt", "Cài đặt email", "Quay lại văn phòng"), "Bàn giao công việc cho người khác", "'Hand over tasks' là bàn giao đầu việc.", 2, 2),
        Quiz("gq_adults_3_2_3", "lesson_adults_3_2", "grammar_quick", "Cụm 'In advance' trong 'Thank you in advance' nghĩa là gì?", "Cụm 'In advance' trong 'Thank you in advance' nghĩa là gì?", listOf("Trước (cảm ơn trước)", "Muộn hơn", "Khẩn cấp", "Thay thế"), "Trước (cảm ơn trước)", "'Thank you in advance' nghĩa là cảm ơn trước.", 2, 3),
        Quiz("gq_adults_3_2_4", "lesson_adults_3_2", "grammar_quick", "Tính từ 'Reachable' nghĩa là gì?", "Tính từ 'Reachable' nghĩa là gì?", listOf("Có thể liên hệ được", "Đã nghỉ việc", "Rất bận rộn", "Không phản hồi"), "Có thể liên hệ được", "'reachable by phone' là có thể gọi điện liên hệ được.", 2, 4),
        Quiz("gq_adults_3_2_5", "lesson_adults_3_2", "grammar_quick", "Động từ 'Approve' nghĩa là gì?", "Động từ 'Approve' nghĩa là gì?", listOf("Phê duyệt, chấp thuận", "Từ chối", "Nhắc nhở", "Bàn giao"), "Phê duyệt, chấp thuận", "'Approve' là duyệt yêu cầu.", 2, 5),

        // 3_3
        Quiz("gq_adults_3_3_1", "lesson_adults_3_3", "grammar_quick", "Sau 'I look forward to' ta dùng dạng nào?", "Sau 'I look forward to' ta dùng dạng nào?", listOf("V-ing hoặc Danh từ (hearing / your reply)", "Động từ nguyên mẫu", "Quá khứ đơn", "Tính từ"), "V-ing hoặc Danh từ (hearing / your reply)", "'to' ở đây là giới từ nên đi với V-ing: 'look forward to hearing from you'.", 2, 1),
        Quiz("gq_adults_3_3_2", "lesson_adults_3_3", "grammar_quick", "Động từ 'Clarify' nghĩa là gì?", "Động từ 'Clarify' nghĩa là gì?", listOf("Làm rõ thông tin", "Xác nhận đã nhận", "Đính kèm tệp", "Từ chối lịch hẹn"), "Làm rõ thông tin", "'Clarify' là giải thích/làm rõ thêm.", 2, 2),
        Quiz("gq_adults_3_3_3", "lesson_adults_3_3", "grammar_quick", "Cụm 'Follow up' trong email công việc nghĩa là gì?", "Cụm 'Follow up' trong email công việc nghĩa là gì?", listOf("Hỏi thăm lại tiến độ / nhắc lại vấn đề trước đó", "Hủy bỏ dự án", "Xin nghỉ phép", "Chào đón nhân viên mới"), "Hỏi thăm lại tiến độ / nhắc lại vấn đề trước đó", "'Follow up' là theo dõi tiếp một vấn đề đã trao đổi.", 2, 3),
        Quiz("gq_adults_3_3_4", "lesson_adults_3_3", "grammar_quick", "Cụm 'As soon as possible' viết tắt là ASAP nghĩa là gì?", "Cụm 'As soon as possible' viết tắt là ASAP nghĩa là gì?", listOf("Càng sớm càng tốt", "Cuối tuần sau", "Trước giờ trưa", "Đúng tiến độ"), "Càng sớm càng tốt", "'As soon as possible' là sớm nhất có thể.", 2, 4),
        Quiz("gq_adults_3_3_5", "lesson_adults_3_3", "grammar_quick", "Từ 'Prompt' trong 'prompt response' nghĩa là gì?", "Từ 'Prompt' trong 'prompt response' nghĩa là gì?", listOf("Nhanh chóng, kịp thời", "Chậm trễ", "Dài dòng", "Bí mật"), "Nhanh chóng, kịp thời", "'prompt response' là phản hồi nhanh chóng.", 2, 5)
    )

    val listenings: List<Listening> by lazy {
        buildListeningsFromVocab(vocabularies, "l_adults", "intermediate")
    }

    val pronunciations: List<Pronunciation> = listOf(
        // Unit 1
        Pronunciation("p_adults_1_1_1", "lesson_adults_1_1", "colleague", "/ˈkɑːliːɡ/", "", 80, "Nhấn trọng âm âm đầu trong 'colleague'.", 1),
        Pronunciation("p_adults_1_1_2", "lesson_adults_1_1", "department", "/dɪˈpɑːrtmənt/", "", 80, "Nhấn trọng âm ở âm tiết thứ hai của 'department'.", 2),
        Pronunciation("p_adults_1_1_3", "lesson_adults_1_1", "professional", "/prəˈfeʃənl/", "", 80, "Phát âm rõ âm /ʃ/ ở giữa từ 'professional'.", 3),

        Pronunciation("p_adults_1_2_1", "lesson_adults_1_2", "responsible", "/rɪˈspɑːnsəbl/", "", 80, "Nhấn trọng âm ở âm tiết thứ hai của 'responsible'.", 1),
        Pronunciation("p_adults_1_2_2", "lesson_adults_1_2", "collaborate", "/kəˈlæbəreɪt/", "", 80, "Nhấn trọng âm ở âm tiết thứ hai của 'collaborate'.", 2),
        Pronunciation("p_adults_1_2_3", "lesson_adults_1_2", "headquarters", "/ˈhedkwɔːrtərz/", "", 80, "Phát âm rõ cụm 'headquarters'.", 3),

        Pronunciation("p_adults_1_3_1", "lesson_adults_1_3", "commute", "/kəˈmjuːt/", "", 80, "Nhấn trọng âm ở âm tiết thứ hai của 'commute'.", 1),
        Pronunciation("p_adults_1_3_2", "lesson_adults_1_3", "weather", "/ˈweðər/", "", 80, "Chú ý âm /ð/ ở giữa từ 'weather'.", 2),
        Pronunciation("p_adults_1_3_3", "lesson_adults_1_3", "traffic", "/ˈtræfɪk/", "", 80, "Nghe và lặp lại từ 'traffic'.", 3),

        // Unit 2
        Pronunciation("p_adults_2_1_1", "lesson_adults_2_1", "priority", "/praɪˈɔːrəti/", "", 80, "Nhấn trọng âm ở âm tiết thứ hai của 'priority'.", 1),
        Pronunciation("p_adults_2_1_2", "lesson_adults_2_1", "workspace", "/ˈwɜːrkspeɪs/", "", 80, "Phát âm rõ âm cuối /s/ trong 'workspace'.", 2),
        Pronunciation("p_adults_2_1_3", "lesson_adults_2_1", "overtime", "/ˈoʊvərtaɪm/", "", 80, "Nghe và lặp lại từ 'overtime'.", 3),

        Pronunciation("p_adults_2_2_1", "lesson_adults_2_2", "deadline", "/ˈdedlaɪn/", "", 80, "Nhấn trọng âm vào âm tiết đầu của 'deadline'.", 1),
        Pronunciation("p_adults_2_2_2", "lesson_adults_2_2", "postpone", "/poʊstˈpoʊn/", "", 80, "Nhấn trọng âm ở âm tiết thứ hai của 'postpone'.", 2),
        Pronunciation("p_adults_2_2_3", "lesson_adults_2_2", "reschedule", "/ˌriːˈskedʒuːl/", "", 80, "Phát âm rõ âm /sk/ trong 'reschedule'.", 3),

        Pronunciation("p_adults_2_3_1", "lesson_adults_2_3", "assign", "/əˈsaɪn/", "", 80, "Nhấn trọng âm ở âm tiết thứ hai của 'assign'.", 1),
        Pronunciation("p_adults_2_3_2", "lesson_adults_2_3", "workload", "/ˈwɜːrkloʊd/", "", 80, "Phát âm rõ âm cuối /d/ trong 'workload'.", 2),
        Pronunciation("p_adults_2_3_3", "lesson_adults_2_3", "appreciate", "/əˈpriːʃieɪt/", "", 80, "Nhấn trọng âm ở âm tiết thứ hai của 'appreciate'.", 3),

        // Unit 3
        Pronunciation("p_adults_3_1_1", "lesson_adults_3_1", "recipient", "/rɪˈsɪpiənt/", "", 80, "Nhấn trọng âm ở âm tiết thứ hai của 'recipient'.", 1),
        Pronunciation("p_adults_3_1_2", "lesson_adults_3_1", "attachment", "/əˈtætʃmənt/", "", 80, "Phát âm rõ âm /tʃ/ trong 'attachment'.", 2),
        Pronunciation("p_adults_3_1_3", "lesson_adults_3_1", "sincerely", "/sɪnˈsɪrli/", "", 80, "Nghe và lặp lại từ 'sincerely'.", 3),

        Pronunciation("p_adults_3_2_1", "lesson_adults_3_2", "annual", "/ˈænjuəl/", "", 80, "Nhấn trọng âm ở âm tiết đầu của 'annual'.", 1),
        Pronunciation("p_adults_3_2_2", "lesson_adults_3_2", "approve", "/əˈpruːv/", "", 80, "Phát âm rõ âm cuối /v/ trong 'approve'.", 2),
        Pronunciation("p_adults_3_2_3", "lesson_adults_3_2", "reachable", "/ˈriːtʃəbl/", "", 80, "Kéo dài nguyên âm /iː/ trong 'reachable'.", 3),

        Pronunciation("p_adults_3_3_1", "lesson_adults_3_3", "confirm", "/kənˈfɜːrm/", "", 80, "Nhấn trọng âm ở âm tiết thứ hai của 'confirm'.", 1),
        Pronunciation("p_adults_3_3_2", "lesson_adults_3_3", "acknowledge", "/əkˈnɑːlɪdʒ/", "", 80, "Chú ý âm 'k' câm trước 'n' trong 'acknowledge'.", 2),
        Pronunciation("p_adults_3_3_3", "lesson_adults_3_3", "clarify", "/ˈklærəfaɪ/", "", 80, "Nhấn trọng âm âm tiết đầu của 'clarify'.", 3)
    )

    val quizzes: List<Quiz> = listOf(
        // lesson_adults_1_1
        Quiz("q_adults_1_1_1", "lesson_adults_1_1", "multiple_choice", "Từ 'Colleague' nghĩa là gì?", "Từ 'Colleague' nghĩa là gì?", listOf("Đồng nghiệp", "Khách hàng", "Quản lý", "Lễ tân"), "Đồng nghiệp", "'Colleague' là đồng nghiệp.", 2, 1),
        Quiz("q_adults_1_1_2", "lesson_adults_1_1", "multiple_choice", "Từ 'Department' nghĩa là gì?", "Từ 'Department' nghĩa là gì?", listOf("Phòng ban", "Chi nhánh", "Danh thiếp", "Cuộc họp"), "Phòng ban", "'Department' là phòng ban trong công ty.", 2, 2),
        Quiz("q_adults_1_1_3", "lesson_adults_1_1", "multiple_choice", "Từ 'Supervisor' chỉ ai?", "Từ 'Supervisor' chỉ ai?", listOf("Người giám sát / quản lý trực tiếp", "Nhân viên mới", "Khách hàng", "Lễ tân"), "Người giám sát / quản lý trực tiếp", "'Supervisor' là người giám sát trực tiếp.", 2, 3),
        Quiz("q_adults_1_1_4", "lesson_adults_1_1", "multiple_choice", "Từ 'Client' nghĩa là gì?", "Từ 'Client' nghĩa là gì?", listOf("Khách hàng", "Đồng nghiệp", "Thư ký", "Kỹ sư"), "Khách hàng", "'Client' là khách hàng sử dụng dịch vụ chuyên nghiệp.", 2, 4),
        Quiz("q_adults_1_1_5", "lesson_adults_1_1", "multiple_choice", "Tính từ 'Professional' nghĩa là gì?", "Tính từ 'Professional' nghĩa là gì?", listOf("Chuyên nghiệp", "Thân mật", "Vội vã", "Khẩn cấp"), "Chuyên nghiệp", "'Professional' nghĩa là chuyên nghiệp.", 2, 5),
        Quiz("q_adults_1_1_6", "lesson_adults_1_1", "multiple_choice", "Từ 'Handshake' nghĩa là gì?", "Từ 'Handshake' nghĩa là gì?", listOf("Cái bắt tay", "Nụ cười", "Danh thiếp", "Lời chào"), "Cái bắt tay", "'Handshake' là cái bắt tay.", 2, 6),
        Quiz("q_adults_1_1_7", "lesson_adults_1_1", "multiple_choice", "Cụm 'Business card' nghĩa là gì?", "Cụm 'Business card' nghĩa là gì?", listOf("Danh thiếp", "Thẻ tín dụng", "Thẻ chấm công", "Hồ sơ"), "Danh thiếp", "'Business card' là danh thiếp.", 2, 7),
        Quiz("q_adults_1_1_8", "lesson_adults_1_1", "multiple_choice", "Từ 'Receptionist' nghĩa là gì?", "Từ 'Receptionist' nghĩa là gì?", listOf("Nhân viên lễ tân", "Quản lý dự án", "Khách hàng", "Trưởng phòng"), "Nhân viên lễ tân", "'Receptionist' là nhân viên lễ tân.", 2, 8),
        Quiz("q_adults_1_1_9", "lesson_adults_1_1", "multiple_choice", "Câu nào dùng để chào đón nhân viên mới?", "Câu nào dùng để chào đón nhân viên mới?", listOf("Welcome aboard!", "Ask for approval.", "Pleased to meet.", "Have a handshake."), "Welcome aboard!", "'Welcome aboard!' chào mừng nhân viên mới gia nhập.", 2, 9),
        Quiz("q_adults_1_1_10", "lesson_adults_1_1", "multiple_choice", "Điền giới từ: 'Which department do you work ___?'", "Điền giới từ: 'Which department do you work ___?'", listOf("in", "on", "under", "between"), "in", "Làm việc trong phòng ban dùng 'work in'.", 2, 10),
        Quiz("q_adults_1_1_11", "lesson_adults_1_1", "multiple_choice", "Điền từ: 'We have a meeting with a key ___ today.'", "Điền từ: 'We have a meeting with a key ___ today.'", listOf("client", "handshake", "card", "tone"), "client", "'key client' là khách hàng quan trọng.", 2, 11),
        Quiz("q_adults_1_1_12", "lesson_adults_1_1", "multiple_choice", "Câu nào hỏi lịch sự để trao danh thiếp?", "Câu nào hỏi lịch sự để trao danh thiếp?", listOf("May I give you my business card?", "Take my business card.", "Where is your handshake?", "Give me your card."), "May I give you my business card?", "'May I...?' diễn đạt sự lịch sự.", 2, 12),
        Quiz("q_adults_1_1_13", "lesson_adults_1_1", "multiple_choice", "Dịch câu: 'Một cái bắt tay chắc chắn thể hiện sự tự tin.'", "Dịch câu: 'Một cái bắt tay chắc chắn thể hiện sự tự tin.'", listOf("A firm handshake shows confidence.", "Maintain a professional tone.", "Welcome aboard our team.", "Ask your supervisor for approval."), "A firm handshake shows confidence.", "'firm handshake' là cái bắt tay chắc chắn.", 2, 13),
        Quiz("q_adults_1_1_14", "lesson_adults_1_1", "multiple_choice", "Cụm 'Pleased to meet you' đồng nghĩa trang trọng với câu nào?", "Cụm 'Pleased to meet you' đồng nghĩa trang trọng với câu nào?", listOf("Nice to meet you", "See you later", "Take care", "Excuse me"), "Nice to meet you", "Cả hai đều là 'Rất vui/hân hạnh được gặp bạn'.", 2, 14),
        Quiz("q_adults_1_1_15", "lesson_adults_1_1", "multiple_choice", "Câu 'Ask your supervisor for approval.' nghĩa là gì?", "Câu 'Ask your supervisor for approval.' nghĩa là gì?", listOf("Hãy xin phê duyệt từ quản lý trực tiếp.", "Hãy chào đón đồng nghiệp mới.", "Hãy giữ thái độ chuyên nghiệp.", "Hãy gặp khách hàng quan trọng."), "Hãy xin phê duyệt từ quản lý trực tiếp.", "'approval' nghĩa là sự phê duyệt.", 2, 15),

        // lesson_adults_1_2
        Quiz("q_adults_1_2_1", "lesson_adults_1_2", "multiple_choice", "Từ 'Position' trong công việc nghĩa là gì?", "Từ 'Position' trong công việc nghĩa là gì?", listOf("Vị trí, chức vụ", "Chi nhánh", "Trụ sở chính", "Khối lượng việc"), "Vị trí, chức vụ", "'Position' là vị trí công việc.", 2, 1),
        Quiz("q_adults_1_2_2", "lesson_adults_1_2", "multiple_choice", "Cụm 'Responsible for' nghĩa là gì?", "Cụm 'Responsible for' nghĩa là gì?", listOf("Chịu trách nhiệm về", "Báo cáo cho", "Phối hợp với", "Làm việc từ xa"), "Chịu trách nhiệm về", "'be responsible for' nghĩa là chịu trách nhiệm về.", 2, 2),
        Quiz("q_adults_1_2_3", "lesson_adults_1_2", "multiple_choice", "Cụm 'In charge of' nghĩa là gì?", "Cụm 'In charge of' nghĩa là gì?", listOf("Phụ trách, đứng đầu", "Làm thuê cho", "Xin nghỉ phép", "Đi công tác"), "Phụ trách, đứng đầu", "'be in charge of' nghĩa là phụ trách.", 2, 3),
        Quiz("q_adults_1_2_4", "lesson_adults_1_2", "multiple_choice", "Từ 'Branch' của một công ty nghĩa là gì?", "Từ 'Branch' của một công ty nghĩa là gì?", listOf("Chi nhánh", "Trụ sở chính", "Phòng họp", "Chức danh"), "Chi nhánh", "'Branch' là chi nhánh.", 2, 4),
        Quiz("q_adults_1_2_5", "lesson_adults_1_2", "multiple_choice", "Từ 'Headquarters' nghĩa là gì?", "Từ 'Headquarters' nghĩa là gì?", listOf("Trụ sở chính", "Chi nhánh", "Văn phòng tại nhà", "Nhà máy"), "Trụ sở chính", "'Headquarters' là trụ sở chính.", 2, 5),
        Quiz("q_adults_1_2_6", "lesson_adults_1_2", "multiple_choice", "Động từ 'Manage' nghĩa là gì?", "Động từ 'Manage' nghĩa là gì?", listOf("Quản lý", "Cộng tác", "Báo cáo", "Ứng tuyển"), "Quản lý", "'Manage' là quản lý, điều hành.", 2, 6),
        Quiz("q_adults_1_2_7", "lesson_adults_1_2", "multiple_choice", "Động từ 'Collaborate' nghĩa là gì?", "Động từ 'Collaborate' nghĩa là gì?", listOf("Phối hợp, cộng tác", "Sa thải", "Trì hoãn", "Cạnh tranh"), "Phối hợp, cộng tác", "'Collaborate' là phối hợp làm việc cùng nhau.", 2, 7),
        Quiz("q_adults_1_2_8", "lesson_adults_1_2", "multiple_choice", "Tính từ 'Remote' trong công việc nghĩa là gì?", "Tính từ 'Remote' trong công việc nghĩa là gì?", listOf("Làm việc từ xa", "Toàn thời gian", "Bán thời gian", "Làm thêm giờ"), "Làm việc từ xa", "'Remote work' là làm việc từ xa.", 2, 8),
        Quiz("q_adults_1_2_9", "lesson_adults_1_2", "multiple_choice", "Điền giới từ đúng: 'I am responsible ___ customer support.'", "Điền giới từ đúng: 'I am responsible ___ customer support.'", listOf("for", "of", "to", "with"), "for", "'responsible for' là cụm cố định.", 2, 9),
        Quiz("q_adults_1_2_10", "lesson_adults_1_2", "multiple_choice", "Điền giới từ đúng: 'I report ___ the sales director.'", "Điền giới từ đúng: 'I report ___ the sales director.'", listOf("to", "for", "of", "in"), "to", "'report to + cấp trên'.", 2, 10),
        Quiz("q_adults_1_2_11", "lesson_adults_1_2", "multiple_choice", "Điền giới từ đúng: 'We collaborate closely ___ the design team.'", "Điền giới từ đúng: 'We collaborate closely ___ the design team.'", listOf("with", "of", "at", "under"), "with", "'collaborate with' nghĩa là phối hợp với.", 2, 11),
        Quiz("q_adults_1_2_12", "lesson_adults_1_2", "multiple_choice", "Điền giới từ đúng: 'She is in charge ___ the marketing team.'", "Điền giới từ đúng: 'She is in charge ___ the marketing team.'", listOf("of", "to", "for", "on"), "of", "'in charge of' là cụm cố định.", 2, 12),
        Quiz("q_adults_1_2_13", "lesson_adults_1_2", "multiple_choice", "Dịch câu: 'Vị trí hiện tại của bạn là gì?'", "Dịch câu: 'Vị trí hiện tại của bạn là gì?'", listOf("What is your current position?", "Where is the headquarters?", "Who do you report to?", "Do you work full-time?"), "What is your current position?", "'current position' là vị trí hiện tại.", 2, 13),
        Quiz("q_adults_1_2_14", "lesson_adults_1_2", "multiple_choice", "Cụm 'Full-time' nghĩa là gì?", "Cụm 'Full-time' nghĩa là gì?", listOf("Toàn thời gian", "Bán thời gian", "Làm ca đêm", "Nghỉ phép"), "Toàn thời gian", "'Full-time' là làm toàn thời gian.", 2, 14),
        Quiz("q_adults_1_2_15", "lesson_adults_1_2", "multiple_choice", "Câu 'He manages a team of ten developers.' nghĩa là gì?", "Câu 'He manages a team of ten developers.' nghĩa là gì?", listOf("Anh ấy quản lý một nhóm mười lập trình viên.", "Anh ấy báo cáo cho giám đốc.", "Công ty có chi nhánh ở Đà Nẵng.", "Tôi làm việc từ xa hai lần một tuần."), "Anh ấy quản lý một nhóm mười lập trình viên.", "'developers' là các lập trình viên.", 2, 15),

        // lesson_adults_1_3
        Quiz("q_adults_1_3_1", "lesson_adults_1_3", "multiple_choice", "Cụm 'Small talk' nghĩa là gì?", "Cụm 'Small talk' nghĩa là gì?", listOf("Trò chuyện xã giao", "Bài thuyết trình ngắn", "Cuộc họp khẩn", "Báo cáo nhanh"), "Trò chuyện xã giao", "'Small talk' là nói chuyện xã giao tạo thiện cảm.", 2, 1),
        Quiz("q_adults_1_3_2", "lesson_adults_1_3", "multiple_choice", "Từ 'Commute' nghĩa là gì?", "Từ 'Commute' nghĩa là gì?", listOf("Quãng đường / việc đi lại đi làm", "Giờ nghỉ cà phê", "Bữa trưa văn phòng", "Tình hình thời tiết"), "Quãng đường / việc đi lại đi làm", "'Commute' chỉ việc đi làm hằng ngày.", 2, 2),
        Quiz("q_adults_1_3_3", "lesson_adults_1_3", "multiple_choice", "Cụm 'Coffee break' nghĩa là gì?", "Cụm 'Coffee break' nghĩa là gì?", listOf("Giờ nghỉ giải lao uống cà phê", "Quán cà phê gần công ty", "Cuộc họp đầu tuần", "Giờ tan làm"), "Giờ nghỉ giải lao uống cà phê", "'Coffee break' là giờ nghỉ ngắn uống cà phê.", 2, 3),
        Quiz("q_adults_1_3_4", "lesson_adults_1_3", "multiple_choice", "Cụm 'Catch up' trong ngữ cảnh đồng nghiệp nghĩa là gì?", "Cụm 'Catch up' trong ngữ cảnh đồng nghiệp nghĩa là gì?", listOf("Hàn huyên, cập nhật chuyện công việc/cuộc sống", "Chạy bộ cùng nhau", "Hoàn thành deadline", "Gửi email xác nhận"), "Hàn huyên, cập nhật chuyện công việc/cuộc sống", "'Let's catch up' là cùng trò chuyện hỏi thăm.", 2, 4),
        Quiz("q_adults_1_3_5", "lesson_adults_1_3", "multiple_choice", "Cụm 'Keep in touch' nghĩa là gì?", "Cụm 'Keep in touch' nghĩa là gì?", listOf("Giữ liên lạc", "Gặp mặt trực tiếp", "Nghỉ cuối tuần", "Chờ đợi"), "Giữ liên lạc", "'Keep in touch' nghĩa là giữ liên lạc.", 2, 5),
        Quiz("q_adults_1_3_6", "lesson_adults_1_3", "multiple_choice", "Từ 'Traffic' nghĩa là gì?", "Từ 'Traffic' nghĩa là gì?", listOf("Giao thông", "Thời tiết", "Hội thảo", "Văn phòng"), "Giao thông", "'Traffic' là giao thông.", 2, 6),
        Quiz("q_adults_1_3_7", "lesson_adults_1_3", "multiple_choice", "Từ 'Weather' nghĩa là gì?", "Từ 'Weather' nghĩa là gì?", listOf("Thời tiết", "Kế hoạch", "Cuối tuần", "Cuộc gọi"), "Thời tiết", "'Weather' là thời tiết.", 2, 7),
        Quiz("q_adults_1_3_8", "lesson_adults_1_3", "multiple_choice", "Cụm 'Have a good weekend!' nói khi nào?", "Cụm 'Have a good weekend!' nói khi nào?", listOf("Chiều thứ Sáu khi chuẩn bị nghỉ cuối tuần", "Sáng thứ Hai khi chấm công", "Khi mới gặp khách hàng", "Khi đang họp"), "Chiều thứ Sáu khi chuẩn bị nghỉ cuối tuần", "Chúc đồng nghiệp cuối tuần vui vẻ.", 2, 8),
        Quiz("q_adults_1_3_9", "lesson_adults_1_3", "multiple_choice", "Hoàn thành câu hỏi đuôi: 'The weather is lovely today, ___?'", "Hoàn thành câu hỏi đuôi: 'The weather is lovely today, ___?'", listOf("isn't it", "is it", "doesn't it", "wasn't it"), "isn't it", "Vế trước dùng 'is' khẳng định -> câu hỏi đuôi 'isn't it'.", 2, 9),
        Quiz("q_adults_1_3_10", "lesson_adults_1_3", "multiple_choice", "Điền giới từ: 'Let's catch up ___ lunch sometime.'", "Điền giới từ: 'Let's catch up ___ lunch sometime.'", listOf("over", "in", "under", "between"), "over", "Cụm tự nhiên: 'catch up over lunch / coffee' (trò chuyện trong lúc ăn trưa/uống cà phê).", 2, 10),
        Quiz("q_adults_1_3_11", "lesson_adults_1_3", "multiple_choice", "Khi kết thúc cuộc trò chuyện xã giao để vào họp, câu nào lịch sự?", "Khi kết thúc cuộc trò chuyện xã giao để vào họp, câu nào lịch sự?", listOf("Excuse me, I need to join a call now.", "Go away, I am busy.", "No more small talk.", "Stop talking now."), "Excuse me, I need to join a call now.", "Dùng 'Excuse me' để xin phép rút lui lịch sự.", 2, 11),
        Quiz("q_adults_1_3_12", "lesson_adults_1_3", "multiple_choice", "Dịch câu: 'Sáng nay giao thông rất đông đúc.'", "Dịch câu: 'Sáng nay giao thông rất đông đúc.'", listOf("The traffic was heavy this morning.", "The weather is lovely today.", "How is your morning commute?", "Do you have weekend plans?"), "The traffic was heavy this morning.", "'heavy traffic' nghĩa là giao thông đông đúc/kẹt xe.", 2, 12),
        Quiz("q_adults_1_3_13", "lesson_adults_1_3", "multiple_choice", "Điền từ: 'Let's keep in ___ after the workshop.'", "Điền từ: 'Let's keep in ___ after the workshop.'", listOf("touch", "break", "talk", "plan"), "touch", "Cụm cố định: 'keep in touch'.", 2, 13),
        Quiz("q_adults_1_3_14", "lesson_adults_1_3", "multiple_choice", "Chủ đề nào phù hợp nhất cho 'small talk' công sở?", "Chủ đề nào phù hợp nhất cho 'small talk' công sở?", listOf("Thời tiết, đường đi làm, kế hoạch cuối tuần", "Mức lương riêng tư", "Chuyện gia đình nhạy cảm", "Tranh luận chính trị gay gắt"), "Thời tiết, đường đi làm, kế hoạch cuối tuần", "Các chủ đề nhẹ nhàng, tích cực giúp kết nối tốt.", 2, 14),
        Quiz("q_adults_1_3_15", "lesson_adults_1_3", "multiple_choice", "Câu 'Do you have any weekend plans?' hỏi về điều gì?", "Câu 'Do you have any weekend plans?' hỏi về điều gì?", listOf("Dự định vào cuối tuần", "Lịch họp thứ Hai", "Tình trạng giao thông", "Phòng ban làm việc"), "Dự định vào cuối tuần", "'weekend plans' là kế hoạch cuối tuần.", 2, 15),

        // lesson_adults_2_1
        Quiz("q_adults_2_1_1", "lesson_adults_2_1", "multiple_choice", "Từ 'Shift' trong công việc nghĩa là gì?", "Từ 'Shift' trong công việc nghĩa là gì?", listOf("Ca làm việc", "Hộp thư đến", "Kế hoạch", "Phòng họp"), "Ca làm việc", "'Shift' là ca làm việc (morning shift, night shift).", 2, 1),
        Quiz("q_adults_2_1_2", "lesson_adults_2_1", "multiple_choice", "Từ 'Inbox' là gì?", "Từ 'Inbox' là gì?", listOf("Hộp thư đến", "Tệp đính kèm", "Danh sách việc", "Không gian làm việc"), "Hộp thư đến", "'Inbox' là hộp thư đến.", 2, 2),
        Quiz("q_adults_2_1_3", "lesson_adults_2_1", "multiple_choice", "Cụm 'To-do list' nghĩa là gì?", "Cụm 'To-do list' nghĩa là gì?", listOf("Danh sách việc cần làm", "Bảng chấm công", "Lịch nghỉ phép", "Danh sách nhân viên"), "Danh sách việc cần làm", "'To-do list' liệt kê các việc cần hoàn thành.", 2, 3),
        Quiz("q_adults_2_1_4", "lesson_adults_2_1", "multiple_choice", "Từ 'Priority' nghĩa là gì?", "Từ 'Priority' nghĩa là gì?", listOf("Sự ưu tiên", "Sự trì hoãn", "Thời gian rảnh", "Sự hỗ trợ"), "Sự ưu tiên", "'Priority' là mức độ ưu tiên.", 2, 4),
        Quiz("q_adults_2_1_5", "lesson_adults_2_1", "multiple_choice", "Từ 'Workspace' nghĩa là gì?", "Từ 'Workspace' nghĩa là gì?", listOf("Không gian / góc làm việc", "Giờ nghỉ trưa", "Báo cáo tuần", "Ca làm thêm"), "Không gian / góc làm việc", "'Workspace' là khu vực làm việc của bạn.", 2, 5),
        Quiz("q_adults_2_1_6", "lesson_adults_2_1", "multiple_choice", "Động từ 'Focus' nghĩa là gì?", "Động từ 'Focus' nghĩa là gì?", listOf("Tập trung", "Kết thúc", "Nghỉ ngơi", "Chấm công"), "Tập trung", "'Focus' là tập trung.", 2, 6),
        Quiz("q_adults_2_1_7", "lesson_adults_2_1", "multiple_choice", "Từ 'Overtime' nghĩa là gì?", "Từ 'Overtime' nghĩa là gì?", listOf("Làm thêm giờ", "Đi làm muộn", "Nghỉ phép", "Làm từ xa"), "Làm thêm giờ", "'Overtime' là thời gian làm thêm ngoài giờ.", 2, 7),
        Quiz("q_adults_2_1_8", "lesson_adults_2_1", "multiple_choice", "Cụm 'Wrap up' nghĩa là gì?", "Cụm 'Wrap up' nghĩa là gì?", listOf("Kết thúc, hoàn tất công việc", "Mở đầu cuộc họp", "Kiểm tra email", "Tạo danh sách mới"), "Kết thúc, hoàn tất công việc", "'Wrap up' nghĩa là tổng kết/kết thúc.", 2, 8),
        Quiz("q_adults_2_1_9", "lesson_adults_2_1", "multiple_choice", "Điền giới từ: 'I need quiet time to focus ___ this report.'", "Điền giới từ: 'I need quiet time to focus ___ this report.'", listOf("on", "in", "to", "with"), "on", "'focus on' là tập trung vào việc gì.", 2, 9),
        Quiz("q_adults_2_1_10", "lesson_adults_2_1", "multiple_choice", "Điền từ: 'Remember to check ___ before nine.' (chấm công)", "Điền từ: 'Remember to check ___ before nine.' (chấm công)", listOf("in", "out", "up", "over"), "in", "'check in' là chấm công / điểm danh đầu giờ.", 2, 10),
        Quiz("q_adults_2_1_11", "lesson_adults_2_1", "multiple_choice", "Cụm 'first thing in the morning' nghĩa là gì?", "Cụm 'first thing in the morning' nghĩa là gì?", listOf("Việc làm đầu tiên vào buổi sáng", "Cuối buổi sáng", "Trước giờ ăn trưa", "Cuối ngày"), "Việc làm đầu tiên vào buổi sáng", "Diễn tả hành động làm ngay khi bắt đầu buổi sáng.", 2, 11),
        Quiz("q_adults_2_1_12", "lesson_adults_2_1", "multiple_choice", "Dịch câu: 'Hãy hoàn thành nhiệm vụ ưu tiên hàng đầu trước.'", "Dịch câu: 'Hãy hoàn thành nhiệm vụ ưu tiên hàng đầu trước.'", listOf("Finish the top priority task first.", "Take a short break at three.", "Check your inbox first.", "Keep your workspace clean."), "Finish the top priority task first.", "'top priority task' là nhiệm vụ ưu tiên hàng đầu.", 2, 12),
        Quiz("q_adults_2_1_13", "lesson_adults_2_1", "multiple_choice", "Câu 'We rarely work overtime on Fridays.' nghĩa là gì?", "Câu 'We rarely work overtime on Fridays.' nghĩa là gì?", listOf("Chúng tôi hiếm khi làm thêm giờ vào thứ Sáu.", "Chúng tôi luôn tăng ca vào thứ Sáu.", "Ca sáng bắt đầu lúc tám giờ.", "Hãy nghỉ giải lao ngắn lúc ba giờ."), "Chúng tôi hiếm khi làm thêm giờ vào thứ Sáu.", "'rarely' nghĩa là hiếm khi.", 2, 13),
        Quiz("q_adults_2_1_14", "lesson_adults_2_1", "multiple_choice", "Điền từ: 'Take a short ___ at three.' (giải lao)", "Điền từ: 'Take a short ___ at three.' (giải lao)", listOf("break", "shift", "inbox", "list"), "break", "'take a short break' là nghỉ giải lao ngắn.", 2, 14),
        Quiz("q_adults_2_1_15", "lesson_adults_2_1", "multiple_choice", "Cụm 'clean and organized' dùng để mô tả góc làm việc thế nào?", "Cụm 'clean and organized' dùng để mô tả góc làm việc thế nào?", listOf("Sạch sẽ và ngăn nắp", "Ồn ào và bừa bộn", "Rất bận rộn", "Làm việc từ xa"), "Sạch sẽ và ngăn nắp", "'organized' nghĩa là ngăn nắp, có tổ chức.", 2, 15),

        // lesson_adults_2_2
        Quiz("q_adults_2_2_1", "lesson_adults_2_2", "multiple_choice", "Từ 'Deadline' nghĩa là gì?", "Từ 'Deadline' nghĩa là gì?", listOf("Hạn chót", "Giờ họp", "Bảng chấm công", "Lời nhắc"), "Hạn chót", "'Deadline' là thời hạn cuối cùng phải hoàn thành.", 2, 1),
        Quiz("q_adults_2_2_2", "lesson_adults_2_2", "multiple_choice", "Cụm 'On schedule' nghĩa là gì?", "Cụm 'On schedule' nghĩa là gì?", listOf("Đúng tiến độ", "Trễ tiến độ", "Hủy bỏ", "Khẩn cấp"), "Đúng tiến độ", "'On schedule' là đúng lịch trình/tiến độ.", 2, 2),
        Quiz("q_adults_2_2_3", "lesson_adults_2_2", "multiple_choice", "Cụm 'Behind schedule' nghĩa là gì?", "Cụm 'Behind schedule' nghĩa là gì?", listOf("Chậm tiến độ", "Vượt tiến độ", "Đúng hạn", "Rảnh rỗi"), "Chậm tiến độ", "'Behind schedule' là bị chậm so với kế hoạch.", 2, 3),
        Quiz("q_adults_2_2_4", "lesson_adults_2_2", "multiple_choice", "Tính từ 'Urgent' nghĩa là gì?", "Tính từ 'Urgent' nghĩa là gì?", listOf("Khẩn cấp, gấp", "Không quan trọng", "Chậm rãi", "Đều đặn"), "Khẩn cấp, gấp", "'Urgent' là khẩn cấp.", 2, 4),
        Quiz("q_adults_2_2_5", "lesson_adults_2_2", "multiple_choice", "Động từ 'Postpone' nghĩa là gì?", "Động từ 'Postpone' nghĩa là gì?", listOf("Trì hoãn, dời lại", "Nộp bài", "Hoàn thành", "Gia hạn"), "Trì hoãn, dời lại", "'Postpone' là hoãn lại sang lúc khác.", 2, 5),
        Quiz("q_adults_2_2_6", "lesson_adults_2_2", "multiple_choice", "Động từ 'Extend' nghĩa là gì?", "Động từ 'Extend' nghĩa là gì?", listOf("Gia hạn, kéo dài", "Rút ngắn", "Nộp lên", "Từ chối"), "Gia hạn, kéo dài", "'Extend the deadline' là gia hạn deadline.", 2, 6),
        Quiz("q_adults_2_2_7", "lesson_adults_2_2", "multiple_choice", "Động từ 'Submit' nghĩa là gì?", "Động từ 'Submit' nghĩa là gì?", listOf("Nộp, gửi lên", "Nhắc nhở", "Đổi lịch", "Trì hoãn"), "Nộp, gửi lên", "'Submit' là nộp báo cáo/tài liệu.", 2, 7),
        Quiz("q_adults_2_2_8", "lesson_adults_2_2", "multiple_choice", "Từ 'Reminder' nghĩa là gì?", "Từ 'Reminder' nghĩa là gì?", listOf("Lời nhắc nhở", "Hạn chót", "Lịch trình", "Khối lượng việc"), "Lời nhắc nhở", "'Reminder' là lời nhắc.", 2, 8),
        Quiz("q_adults_2_2_9", "lesson_adults_2_2", "multiple_choice", "Động từ 'Reschedule' nghĩa là gì?", "Động từ 'Reschedule' nghĩa là gì?", listOf("Đổi lịch sang thời điểm khác", "Hủy hoàn toàn", "Nộp đúng hạn", "Chấm công"), "Đổi lịch sang thời điểm khác", "'Reschedule' là sắp xếp lại lịch.", 2, 9),
        Quiz("q_adults_2_2_10", "lesson_adults_2_2", "multiple_choice", "Điền giới từ chỉ hạn chót: 'Submit your timesheet ___ noon.'", "Điền giới từ chỉ hạn chót: 'Submit your timesheet ___ noon.'", listOf("by", "in", "between", "after"), "by", "'by + mốc giờ' nghĩa là trước hoặc chậm nhất vào lúc đó.", 2, 10),
        Quiz("q_adults_2_2_11", "lesson_adults_2_2", "multiple_choice", "Điền giới từ: 'Can we extend the deadline ___ two days?'", "Điền giới từ: 'Can we extend the deadline ___ two days?'", listOf("by", "on", "at", "with"), "by", "'extend ... by + khoảng thời gian' (gia hạn thêm bao lâu).", 2, 11),
        Quiz("q_adults_2_2_12", "lesson_adults_2_2", "multiple_choice", "Điền giới từ: 'Let's reschedule the review ___ Thursday.'", "Điền giới từ: 'Let's reschedule the review ___ Thursday.'", listOf("to", "by", "from", "of"), "to", "'reschedule A to B' là dời sang ngày B.", 2, 12),
        Quiz("q_adults_2_2_13", "lesson_adults_2_2", "multiple_choice", "Câu 'Are you available at two p.m.?' hỏi điều gì?", "Câu 'Are you available at two p.m.?' hỏi điều gì?", listOf("2 giờ chiều bạn có rảnh/tiện họp không?", "2 giờ chiều có phải hạn chót không?", "Bạn có nộp báo cáo chưa?", "Bạn có muốn đổi lịch không?"), "2 giờ chiều bạn có rảnh/tiện họp không?", "'available' là rảnh / có thể tham gia.", 2, 13),
        Quiz("q_adults_2_2_14", "lesson_adults_2_2", "multiple_choice", "Dịch câu: 'Chúng tôi phải dời ngày ra mắt sản phẩm.'", "Dịch câu: 'Chúng tôi phải dời ngày ra mắt sản phẩm.'", listOf("We had to postpone the launch date.", "Everything is right on schedule.", "Set a calendar reminder.", "Please handle this urgent request."), "We had to postpone the launch date.", "'launch date' là ngày ra mắt.", 2, 14),
        Quiz("q_adults_2_2_15", "lesson_adults_2_2", "multiple_choice", "Từ 'Timesheet' là gì trong công ty?", "Từ 'Timesheet' là gì trong công ty?", listOf("Bảng chấm công / ghi giờ làm", "Thẻ ra vào", "Email nhắc nhở", "Bản hợp đồng"), "Bảng chấm công / ghi giờ làm", "'Timesheet' dùng để ghi nhận giờ làm việc.", 2, 15),

        // lesson_adults_2_3
        Quiz("q_adults_2_3_1", "lesson_adults_2_3", "multiple_choice", "Động từ 'Assign' nghĩa là gì?", "Động từ 'Assign' nghĩa là gì?", listOf("Giao việc, phân công", "Kiểm tra", "Từ chối", "Báo cáo"), "Giao việc, phân công", "'Assign a task' là giao nhiệm vụ.", 2, 1),
        Quiz("q_adults_2_3_2", "lesson_adults_2_3", "multiple_choice", "Từ 'Task' nghĩa là gì?", "Từ 'Task' nghĩa là gì?", listOf("Nhiệm vụ, đầu việc", "Khối lượng", "Lời cảm ơn", "Cuộc gọi"), "Nhiệm vụ, đầu việc", "'Task' là đầu việc cần thực hiện.", 2, 2),
        Quiz("q_adults_2_3_3", "lesson_adults_2_3", "multiple_choice", "Động từ 'Handle' trong công việc nghĩa là gì?", "Động từ 'Handle' trong công việc nghĩa là gì?", listOf("Xử lý, đảm nhận", "Phớt lờ", "Dời lịch", "Nghỉ phép"), "Xử lý, đảm nhận", "'Handle' là xử lý / phụ trách giải quyết.", 2, 3),
        Quiz("q_adults_2_3_4", "lesson_adults_2_3", "multiple_choice", "Động từ 'Assist' nghĩa là gì?", "Động từ 'Assist' nghĩa là gì?", listOf("Hỗ trợ, giúp đỡ", "Phản đối", "Chỉ đạo", "Chấm công"), "Hỗ trợ, giúp đỡ", "'Assist' mang nghĩa hỗ trợ (trang trọng hơn help).", 2, 4),
        Quiz("q_adults_2_3_5", "lesson_adults_2_3", "multiple_choice", "Cụm 'Cover for' đồng nghiệp nghĩa là gì?", "Cụm 'Cover for' đồng nghiệp nghĩa là gì?", listOf("Làm thay, trực thay khi họ vắng", "Kiểm tra lỗi của họ", "Phê bình họ", "Ngồi cạnh họ"), "Làm thay, trực thay khi họ vắng", "'Cover for someone' là làm thay ca/phần việc giúp ai đó.", 2, 5),
        Quiz("q_adults_2_3_6", "lesson_adults_2_3", "multiple_choice", "Từ 'Workload' nghĩa là gì?", "Từ 'Workload' nghĩa là gì?", listOf("Khối lượng công việc", "Hạn chót", "Phần thưởng", "Chức vụ"), "Khối lượng công việc", "'Workload' là khối lượng công việc.", 2, 6),
        Quiz("q_adults_2_3_7", "lesson_adults_2_3", "multiple_choice", "Động từ 'Double-check' nghĩa là gì?", "Động từ 'Double-check' nghĩa là gì?", listOf("Kiểm tra kỹ lại", "Làm gấp đôi", "Gửi hai lần", "Hỏi hai người"), "Kiểm tra kỹ lại", "'Double-check' là kiểm tra lại cho chắc chắn không sai sót.", 2, 7),
        Quiz("q_adults_2_3_8", "lesson_adults_2_3", "multiple_choice", "Động từ 'Update' nghĩa là gì?", "Động từ 'Update' nghĩa là gì?", listOf("Cập nhật", "Xóa bỏ", "Hoãn lại", "Phân tích"), "Cập nhật", "'Update' là cập nhật thông tin mới nhất.", 2, 8),
        Quiz("q_adults_2_3_9", "lesson_adults_2_3", "multiple_choice", "Điền giới từ: 'The manager assigned this task ___ me.'", "Điền giới từ: 'The manager assigned this task ___ me.'", listOf("to", "for", "with", "on"), "to", "'assign something to someone'.", 2, 9),
        Quiz("q_adults_2_3_10", "lesson_adults_2_3", "multiple_choice", "Điền giới từ: 'Could you assist me ___ these slides?'", "Điền giới từ: 'Could you assist me ___ these slides?'", listOf("with", "to", "for", "at"), "with", "'assist someone with something'.", 2, 10),
        Quiz("q_adults_2_3_11", "lesson_adults_2_3", "multiple_choice", "Điền giới từ: 'Keep me updated ___ your progress.'", "Điền giới từ: 'Keep me updated ___ your progress.'", listOf("on", "to", "with", "under"), "on", "'keep someone updated on...'.", 2, 11),
        Quiz("q_adults_2_3_12", "lesson_adults_2_3", "multiple_choice", "Câu nào bày tỏ lòng cảm kích lịch sự với đồng nghiệp?", "Câu nào bày tỏ lòng cảm kích lịch sự với đồng nghiệp?", listOf("I really appreciate your help today.", "Break big tasks into steps.", "Handle the client presentation.", "Double-check the numbers."), "I really appreciate your help today.", "'appreciate your help' rất lịch sự và chuyên nghiệp.", 2, 12),
        Quiz("q_adults_2_3_13", "lesson_adults_2_3", "multiple_choice", "Dịch câu: 'Vui lòng kiểm tra kỹ các con số trước khi gửi.'", "Dịch câu: 'Vui lòng kiểm tra kỹ các con số trước khi gửi.'", listOf("Please double-check the numbers before sending.", "Please balance the team's workload.", "Can you cover for me on Friday?", "Keep me updated on your progress."), "Please double-check the numbers before sending.", "'before sending' là trước khi gửi.", 2, 13),
        Quiz("q_adults_2_3_14", "lesson_adults_2_3", "multiple_choice", "Câu 'Break big tasks into smaller steps.' khuyên điều gì?", "Câu 'Break big tasks into smaller steps.' khuyên điều gì?", listOf("Chia việc lớn thành các bước nhỏ", "Giao hết việc cho người khác", "Làm thêm giờ mỗi tối", "Trì hoãn đến thứ Sáu"), "Chia việc lớn thành các bước nhỏ", "'smaller steps' là các bước nhỏ hơn.", 2, 14),
        Quiz("q_adults_2_3_15", "lesson_adults_2_3", "multiple_choice", "Từ 'Support' trong 'Thank you for your quick support' nghĩa là gì?", "Từ 'Support' trong 'Thank you for your quick support' nghĩa là gì?", listOf("Sự hỗ trợ", "Sự trì hoãn", "Bản báo cáo", "Sự đồng ý"), "Sự hỗ trợ", "'Support' là sự hỗ trợ.", 2, 15),

        // lesson_adults_3_1
        Quiz("q_adults_3_1_1", "lesson_adults_3_1", "multiple_choice", "Cụm 'Subject line' trong email là gì?", "Cụm 'Subject line' trong email là gì?", listOf("Dòng tiêu đề email", "Địa chỉ email", "Tệp đính kèm", "Lời chào"), "Dòng tiêu đề email", "'Subject line' là tiêu đề thư.", 2, 1),
        Quiz("q_adults_3_1_2", "lesson_adults_3_1", "multiple_choice", "Từ 'Recipient' nghĩa là gì?", "Từ 'Recipient' nghĩa là gì?", listOf("Người nhận", "Người gửi", "Chữ ký", "Bản nháp"), "Người nhận", "'Recipient' là người nhận thư.", 2, 2),
        Quiz("q_adults_3_1_3", "lesson_adults_3_1", "multiple_choice", "Từ 'Attachment' nghĩa là gì?", "Từ 'Attachment' nghĩa là gì?", listOf("Tệp đính kèm", "Tiêu đề", "Phản hồi", "Hóa đơn"), "Tệp đính kèm", "'Attachment' là tệp tin gửi kèm.", 2, 3),
        Quiz("q_adults_3_1_4", "lesson_adults_3_1", "multiple_choice", "Từ 'Regarding' dùng để làm gì?", "Từ 'Regarding' dùng để làm gì?", listOf("Nêu chủ đề: 'Về việc / liên quan đến'", "Xin lỗi khi mắc lỗi", "Chúc cuối tuần vui vẻ", "Chuyển tiếp email"), "Nêu chủ đề: 'Về việc / liên quan đến'", "'Regarding' = About (trang trọng).", 2, 4),
        Quiz("q_adults_3_1_5", "lesson_adults_3_1", "multiple_choice", "Từ 'Sincerely' đặt ở đâu trong email?", "Từ 'Sincerely' đặt ở đâu trong email?", listOf("Cuối email, trước tên người gửi", "Ở dòng tiêu đề", "Ở đầu câu mở bài", "Trong phần tệp đính kèm"), "Cuối email, trước tên người gửi", "'Sincerely' là lời kết thư trang trọng.", 2, 5),
        Quiz("q_adults_3_1_6", "lesson_adults_3_1", "multiple_choice", "Động từ 'Forward' trong email có nghĩa là gì?", "Động từ 'Forward' trong email có nghĩa là gì?", listOf("Chuyển tiếp email", "Trả lời email", "Xóa email", "Tải tệp xuống"), "Chuyển tiếp email", "'Forward' là chuyển tiếp thư cho người khác.", 2, 6),
        Quiz("q_adults_3_1_7", "lesson_adults_3_1", "multiple_choice", "Từ 'Document' nghĩa là gì?", "Từ 'Document' nghĩa là gì?", listOf("Tài liệu", "Chữ ký", "Hộp thư", "Tiêu đề"), "Tài liệu", "'Document' là văn bản, tài liệu.", 2, 7),
        Quiz("q_adults_3_1_8", "lesson_adults_3_1", "multiple_choice", "Từ 'Signature' trong email là gì?", "Từ 'Signature' trong email là gì?", listOf("Chữ ký cuối email", "Tệp đính kèm", "Người nhận", "Tiêu đề"), "Chữ ký cuối email", "'Signature' chứa tên, chức vụ, liên hệ ở cuối thư.", 2, 8),
        Quiz("q_adults_3_1_9", "lesson_adults_3_1", "multiple_choice", "Chọn câu thông báo có tệp đính kèm chuẩn công sở:", "Chọn câu thông báo có tệp đính kèm chuẩn công sở:", listOf("Please find the report in the attachment.", "See the report in here.", "I put report with mail.", "Look report attachment."), "Please find the report in the attachment.", "Đây là mẫu câu rất chuẩn trong email thương mại.", 2, 9),
        Quiz("q_adults_3_1_10", "lesson_adults_3_1", "multiple_choice", "Khi muốn trả lời tất cả những người có mặt trong chuỗi email, ta nhấn nút nào?", "Khi muốn trả lời tất cả những người có mặt trong chuỗi email, ta nhấn nút nào?", listOf("Reply All", "Forward", "Delete", "Subject"), "Reply All", "'Reply All' gửi phản hồi tới mọi người nhận.", 2, 10),
        Quiz("q_adults_3_1_11", "lesson_adults_3_1", "multiple_choice", "Điền giới từ: 'Please forward this email ___ the HR team.'", "Điền giới từ: 'Please forward this email ___ the HR team.'", listOf("to", "for", "at", "with"), "to", "'forward something to someone'.", 2, 11),
        Quiz("q_adults_3_1_12", "lesson_adults_3_1", "multiple_choice", "Cụm 'Best regards,' có nghĩa là gì?", "Cụm 'Best regards,' có nghĩa là gì?", listOf("Trân trọng (kết thư lịch sự, thân thiện)", "Chúc ngủ ngon", "Làm ơn phản hồi gấp", "Tôi rất xin lỗi"), "Trân trọng (kết thư lịch sự, thân thiện)", "'Best regards' là câu kết email phổ biến nhất.", 2, 12),
        Quiz("q_adults_3_1_13", "lesson_adults_3_1", "multiple_choice", "Dịch câu: 'Tôi viết thư này về việc hóa đơn tháng.'", "Dịch câu: 'Tôi viết thư này về việc hóa đơn tháng.'", listOf("I am writing regarding the monthly invoice.", "Please check the recipient address.", "Include your phone number in signature.", "Write a clear subject line."), "I am writing regarding the monthly invoice.", "'monthly invoice' là hóa đơn hàng tháng.", 2, 13),
        Quiz("q_adults_3_1_14", "lesson_adults_3_1", "multiple_choice", "Một 'Subject line' tốt cần đảm bảo điều gì?", "Một 'Subject line' tốt cần đảm bảo điều gì?", listOf("Ngắn gọn và rõ ràng (clear and short)", "Dài nhiều đoạn văn", "Không cần viết gì", "Chỉ ghi dấu chấm"), "Ngắn gọn và rõ ràng (clear and short)", "Tiêu đề ngắn gọn giúp người nhận nắm nội dung ngay.", 2, 14),
        Quiz("q_adults_3_1_15", "lesson_adults_3_1", "multiple_choice", "Câu 'The signed document is ready for review.' nghĩa là gì?", "Câu 'The signed document is ready for review.' nghĩa là gì?", listOf("Tài liệu đã ký sẵn sàng để xem xét.", "Tệp đính kèm bị lỗi.", "Vui lòng chuyển tiếp thư cho nhân sự.", "Kiểm tra lại địa chỉ người nhận."), "Tài liệu đã ký sẵn sàng để xem xét.", "'signed document' là tài liệu đã được ký.", 2, 15),

        // lesson_adults_3_2
        Quiz("q_adults_3_2_1", "lesson_adults_3_2", "multiple_choice", "Cụm 'Annual leave' nghĩa là gì?", "Cụm 'Annual leave' nghĩa là gì?", listOf("Nghỉ phép năm", "Nghỉ ốm", "Nghỉ lễ", "Làm việc từ xa"), "Nghỉ phép năm", "'Annual leave' là nghỉ phép năm.", 2, 1),
        Quiz("q_adults_3_2_2", "lesson_adults_3_2", "multiple_choice", "Cụm 'Sick leave' nghĩa là gì?", "Cụm 'Sick leave' nghĩa là gì?", listOf("Nghỉ ốm", "Nghỉ phép năm", "Nghỉ trưa", "Nghỉ cuối tuần"), "Nghỉ ốm", "'Sick leave' là nghỉ vì lý do sức khỏe/ốm.", 2, 2),
        Quiz("q_adults_3_2_3", "lesson_adults_3_2", "multiple_choice", "Cụm 'Day off' nghĩa là gì?", "Cụm 'Day off' nghĩa là gì?", listOf("Ngày nghỉ", "Ngày làm việc", "Hạn chót", "Ca sáng"), "Ngày nghỉ", "'a day off' là một ngày nghỉ.", 2, 3),
        Quiz("q_adults_3_2_4", "lesson_adults_3_2", "multiple_choice", "Cụm 'Out of office' nghĩa là gì?", "Cụm 'Out of office' nghĩa là gì?", listOf("Vắng mặt tại văn phòng", "Đang ở phòng họp", "Làm thêm giờ", "Quay lại làm việc"), "Vắng mặt tại văn phòng", "'Out of office' dùng để báo mình không ở văn phòng.", 2, 4),
        Quiz("q_adults_3_2_5", "lesson_adults_3_2", "multiple_choice", "Động từ 'Approve' nghĩa là gì?", "Động từ 'Approve' nghĩa là gì?", listOf("Phê duyệt", "Từ chối", "Bàn giao", "Thông báo"), "Phê duyệt", "'Approve' là chấp thuận, phê duyệt.", 2, 5),
        Quiz("q_adults_3_2_6", "lesson_adults_3_2", "multiple_choice", "Cụm động từ 'Hand over' nghĩa là gì?", "Cụm động từ 'Hand over' nghĩa là gì?", listOf("Bàn giao công việc", "Xin nghỉ phép", "Giơ tay phát biểu", "Nộp báo cáo"), "Bàn giao công việc", "'Hand over tasks' là bàn giao việc.", 2, 6),
        Quiz("q_adults_3_2_7", "lesson_adults_3_2", "multiple_choice", "Từ 'Notice' trong 'give two days' notice' nghĩa là gì?", "Từ 'Notice' trong 'give two days' notice' nghĩa là gì?", listOf("Sự báo trước, thông báo trước", "Tờ giấy ghi chú", "Lịch họp", "Chữ ký"), "Sự báo trước, thông báo trước", "'give notice' là thông báo trước cho quản lý.", 2, 7),
        Quiz("q_adults_3_2_8", "lesson_adults_3_2", "multiple_choice", "Động từ 'Return' nghĩa là gì?", "Động từ 'Return' nghĩa là gì?", listOf("Quay trở lại", "Rời đi", "Bàn giao", "Phê duyệt"), "Quay trở lại", "'Return to work' là quay lại làm việc.", 2, 8),
        Quiz("q_adults_3_2_9", "lesson_adults_3_2", "multiple_choice", "Câu nào xin nghỉ phép lịch sự nhất?", "Câu nào xin nghỉ phép lịch sự nhất?", listOf("I would like to request two days of annual leave.", "I will not come tomorrow.", "Give me two days off.", "I am out of office now."), "I would like to request two days of annual leave.", "'I would like to request...' rất trang trọng và lịch sự.", 2, 9),
        Quiz("q_adults_3_2_10", "lesson_adults_3_2", "multiple_choice", "Điền giới từ: 'I will be reachable ___ phone for emergencies.'", "Điền giới từ: 'I will be reachable ___ phone for emergencies.'", listOf("by", "in", "under", "between"), "by", "'reachable by phone' là liên lạc được qua điện thoại.", 2, 10),
        Quiz("q_adults_3_2_11", "lesson_adults_3_2", "multiple_choice", "Điền từ: 'Thank you ___ advance for understanding.'", "Điền từ: 'Thank you ___ advance for understanding.'", listOf("in", "on", "at", "to"), "in", "Cụm cố định: 'in advance' (trước).", 2, 11),
        Quiz("q_adults_3_2_12", "lesson_adults_3_2", "multiple_choice", "Điền giới từ: 'I will return ___ work on Monday.'", "Điền giới từ: 'I will return ___ work on Monday.'", listOf("to", "for", "at", "in"), "to", "'return to work' là trở lại làm việc.", 2, 12),
        Quiz("q_adults_3_2_13", "lesson_adults_3_2", "multiple_choice", "Dịch câu: 'Tôi sẽ bàn giao công việc trước khi nghỉ.'", "Dịch câu: 'Tôi sẽ bàn giao công việc trước khi nghỉ.'", listOf("I will hand over my tasks before leaving.", "My manager approved my request.", "He is taking sick leave today.", "Set an out-of-office reply."), "I will hand over my tasks before leaving.", "'before leaving' là trước khi rời đi/nghỉ.", 2, 13),
        Quiz("q_adults_3_2_14", "lesson_adults_3_2", "multiple_choice", "Câu 'Set an out-of-office reply before your trip.' khuyên làm gì?", "Câu 'Set an out-of-office reply before your trip.' khuyên làm gì?", listOf("Cài đặt thư trả lời tự động báo vắng mặt", "Đặt vé máy bay sớm", "Xin nghỉ ốm", "Kiểm tra tệp đính kèm"), "Cài đặt thư trả lời tự động báo vắng mặt", "'out-of-office reply' giúp người gửi email biết bạn đang nghỉ.", 2, 14),
        Quiz("q_adults_3_2_15", "lesson_adults_3_2", "multiple_choice", "Từ 'Emergencies' có nghĩa là gì?", "Từ 'Emergencies' có nghĩa là gì?", listOf("Các trường hợp khẩn cấp", "Các kỳ nghỉ năm", "Các buổi họp", "Các tài liệu"), "Các trường hợp khẩn cấp", "'Emergency' là tình huống khẩn cấp.", 2, 15),

        // lesson_adults_3_3
        Quiz("q_adults_3_3_1", "lesson_adults_3_3", "multiple_choice", "Cụm 'Follow up' nghĩa là gì?", "Cụm 'Follow up' nghĩa là gì?", listOf("Theo dõi, hỏi lại tiến độ", "Từ bỏ", "Chuyển tiếp", "Bàn giao"), "Theo dõi, hỏi lại tiến độ", "'Follow up' là theo sát, nhắc lại một việc trước đó.", 2, 1),
        Quiz("q_adults_3_3_2", "lesson_adults_3_3", "multiple_choice", "Động từ 'Confirm' nghĩa là gì?", "Động từ 'Confirm' nghĩa là gì?", listOf("Xác nhận", "Làm rõ", "Từ chối", "Lên lịch"), "Xác nhận", "'Confirm' là xác nhận.", 2, 2),
        Quiz("q_adults_3_3_3", "lesson_adults_3_3", "multiple_choice", "Động từ 'Acknowledge' nghĩa là gì?", "Động từ 'Acknowledge' nghĩa là gì?", listOf("Xác nhận đã nhận / ghi nhận", "Gửi đi", "Gia hạn", "Báo cáo"), "Xác nhận đã nhận / ghi nhận", "'Acknowledge receipt' là báo đã nhận được thư/tài liệu.", 2, 3),
        Quiz("q_adults_3_3_4", "lesson_adults_3_3", "multiple_choice", "Động từ 'Clarify' nghĩa là gì?", "Động từ 'Clarify' nghĩa là gì?", listOf("Làm rõ", "Phê duyệt", "Hoãn lại", "Gửi kèm"), "Làm rõ", "'Clarify' là làm cho rõ ràng hơn.", 2, 4),
        Quiz("q_adults_3_3_5", "lesson_adults_3_3", "multiple_choice", "Cụm 'Look forward to' nghĩa là gì?", "Cụm 'Look forward to' nghĩa là gì?", listOf("Mong đợi, mong chờ", "Nhìn lại quá khứ", "Tìm kiếm", "Chú ý tới"), "Mong đợi, mong chờ", "'Look forward to' là mong chờ điều gì đó.", 2, 5),
        Quiz("q_adults_3_3_6", "lesson_adults_3_3", "multiple_choice", "Cụm 'Gentle reminder' nghĩa là gì?", "Cụm 'Gentle reminder' nghĩa là gì?", listOf("Lời nhắc nhẹ nhàng", "Cảnh báo nghiêm trọng", "Yêu cầu khẩn cấp", "Chữ ký điện tử"), "Lời nhắc nhẹ nhàng", "'Gentle reminder' giúp nhắc việc khéo léo, lịch sự.", 2, 6),
        Quiz("q_adults_3_3_7", "lesson_adults_3_3", "multiple_choice", "Tính từ 'Enclosed' nghĩa là gì?", "Tính từ 'Enclosed' nghĩa là gì?", listOf("Được gửi kèm theo", "Bị đóng cửa", "Bị hoãn", "Rất nhanh"), "Được gửi kèm theo", "'Enclosed contract' là hợp đồng gửi kèm.", 2, 7),
        Quiz("q_adults_3_3_8", "lesson_adults_3_3", "multiple_choice", "Tính từ 'Prompt' trong 'prompt response' nghĩa là gì?", "Tính từ 'Prompt' trong 'prompt response' nghĩa là gì?", listOf("Nhanh chóng, kịp thời", "Chậm trễ", "Khó hiểu", "Bất ngờ"), "Nhanh chóng, kịp thời", "'Prompt' nghĩa là nhanh chóng, đúng lúc.", 2, 8),
        Quiz("q_adults_3_3_9", "lesson_adults_3_3", "multiple_choice", "Chọn câu đúng ngữ pháp:", "Chọn câu đúng ngữ pháp:", listOf("I look forward to hearing from you.", "I look forward to hear from you.", "I looking forward to hear from you.", "I look forward hear from you."), "I look forward to hearing from you.", "Sau 'look forward to' luôn dùng V-ing.", 2, 9),
        Quiz("q_adults_3_3_10", "lesson_adults_3_3", "multiple_choice", "Điền giới từ: 'I am writing to follow up ___ my email.'", "Điền giới từ: 'I am writing to follow up ___ my email.'", listOf("on", "in", "at", "under"), "on", "'follow up on + sự việc/email'.", 2, 10),
        Quiz("q_adults_3_3_11", "lesson_adults_3_3", "multiple_choice", "Cụm 'As soon as possible' có nghĩa là gì?", "Cụm 'As soon as possible' có nghĩa là gì?", listOf("Càng sớm càng tốt", "Vào tuần sau", "Nếu bạn thích", "Khi có thời gian"), "Càng sớm càng tốt", "Tương đương với từ viết tắt ASAP.", 2, 11),
        Quiz("q_adults_3_3_12", "lesson_adults_3_3", "multiple_choice", "Khi chưa hiểu rõ một yêu cầu của khách hàng, bạn hỏi câu nào?", "Khi chưa hiểu rõ một yêu cầu của khách hàng, bạn hỏi câu nào?", listOf("Could you clarify the second requirement?", "Here is a gentle reminder.", "Please review the enclosed file.", "Thank you for your prompt reply."), "Could you clarify the second requirement?", "'clarify' dùng khi muốn hỏi cho rõ.", 2, 12),
        Quiz("q_adults_3_3_13", "lesson_adults_3_3", "multiple_choice", "Dịch câu: 'Vui lòng xác nhận xem 10 giờ ngày mai có tiện không.'", "Dịch câu: 'Vui lòng xác nhận xem 10 giờ ngày mai có tiện không.'", listOf("Please confirm if tomorrow at ten works.", "Please reply as soon as possible.", "Let's schedule a quick call.", "Kindly acknowledge receipt of this file."), "Please confirm if tomorrow at ten works.", "'works' ở đây nghĩa là thuận tiện/phù hợp.", 2, 13),
        Quiz("q_adults_3_3_14", "lesson_adults_3_3", "multiple_choice", "Câu 'Let's schedule a quick call this week.' nghĩa là gì?", "Câu 'Let's schedule a quick call this week.' nghĩa là gì?", listOf("Hãy lên lịch một cuộc gọi nhanh trong tuần này.", "Hãy gửi lại tệp đính kèm.", "Cảm ơn phản hồi kịp thời của bạn.", "Vui lòng xem hợp đồng đính kèm."), "Hãy lên lịch một cuộc gọi nhanh trong tuần này.", "'schedule a quick call' là đặt lịch gọi trao đổi nhanh.", 2, 14),
        Quiz("q_adults_3_3_15", "lesson_adults_3_3", "multiple_choice", "Cụm 'Kindly acknowledge receipt of this file.' dùng để yêu cầu gì?", "Cụm 'Kindly acknowledge receipt of this file.' dùng để yêu cầu gì?", listOf("Xác nhận đã nhận được tệp tin", "Gửi tệp tin mới", "Xóa tệp tin cũ", "In tệp tin ra giấy"), "Xác nhận đã nhận được tệp tin", "'acknowledge receipt' là xác nhận đã nhận.", 2, 15)
    )
}
