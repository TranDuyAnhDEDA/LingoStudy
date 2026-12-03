package com.example.mystudyapp.data.seed

import com.example.mystudyapp.data.model.Grammar
import com.example.mystudyapp.data.model.LearningProgram
import com.example.mystudyapp.data.model.Lesson
import com.example.mystudyapp.data.model.Level
import com.example.mystudyapp.data.model.Listening
import com.example.mystudyapp.data.model.Pronunciation
import com.example.mystudyapp.data.model.Quiz
import com.example.mystudyapp.data.model.Unit
import com.example.mystudyapp.data.model.Vocabulary

object AdultsCurriculumData {

    val program = LearningProgram(
        id = "program_adults",
        title = "English for Adults",
        titleVi = "Tiếng Anh cho người đi làm",
        description = "Practical 10-unit workplace English covering emails, online meetings, teamwork, presentations, interviews, customer support, and negotiations.",
        descriptionVi = "Chương trình 10 bài học thực chiến cho người đi làm: viết email, họp trực tuyến, làm việc nhóm, thuyết trình, phỏng vấn, chăm sóc khách hàng và đàm phán.",
        targetAudience = "Adult Professionals & University Students",
        targetAudienceVi = "Người đi làm & Sinh viên",
        learningObjectives = listOf(
            "Communicate professionally in daily office interactions and emails",
            "Lead and participate confidently in online meetings and presentations",
            "Handle job interviews, customer inquiries, and negotiations smoothly",
            "Build cross-cultural workplace fluency"
        ),
        learningObjectivesVi = listOf(
            "Giao tiếp chuyên nghiệp trong công việc hằng ngày và email công sở",
            "Tự tin tham gia họp trực tuyến, thảo luận nhóm và thuyết trình",
            "Xử lý trôi chảy phỏng vấn xin việc, chăm sóc khách hàng và đàm phán",
            "Phát triển phản xạ tiếng Anh đa văn hóa nơi làm việc"
        ),
        order = 3,
        isPublished = true,
        iconEmoji = "💼",
        levelIds = listOf("level_adults_1"),
        isAvailable = true
    )

    val level = Level(
        id = "level_adults_1",
        programId = "program_adults",
        name = "Workplace English: Professional Communication",
        nameVi = "Giao tiếp Công sở Chuyên nghiệp",
        description = "Master essential workplace English across 10 practical business communication units.",
        descriptionVi = "Thành thạo tiếng Anh công sở thiết yếu qua 10 Unit thực tế từ chào hỏi, email, họp nhóm đến phỏng vấn và đàm phán.",
        order = 1,
        xpRequired = 200
    )

    val units = listOf(
        Unit(
            id = "unit_adults_1",
            levelId = "level_adults_1",
            programId = "program_adults",
            title = "Unit 1: Workplace Greetings & Networking",
            titleVi = "Bài 1: Chào hỏi & Giao tiếp Công sở",
            description = "Greet colleagues and clients professionally, introduce your role, and make smooth small talk.",
            descriptionVi = "Chào hỏi đồng nghiệp và đối tác chuyên nghiệp, giới thiệu vai trò công việc và trò chuyện xã giao tự nhiên.",
            order = 1,
            learningObjectives = listOf("Greet colleagues and clients", "Describe job roles and teams", "Make polite workplace small talk"),
            learningObjectivesVi = listOf("Chào hỏi đồng nghiệp và khách hàng", "Giới thiệu chức vụ và phòng ban", "Trò chuyện xã giao nơi công sở"),
            estimatedMinutes = 24
        ),
        Unit(
            id = "unit_adults_2",
            levelId = "level_adults_1",
            programId = "program_adults",
            title = "Unit 2: Daily Office & Schedules",
            titleVi = "Bài 2: Công việc Hàng ngày & Thời hạn",
            description = "Manage daily office routines, track deadlines, and ask teammates for support.",
            descriptionVi = "Quản lý lịch làm việc hằng ngày, theo dõi deadline và phối hợp phân công đầu việc hiệu quả.",
            order = 2,
            learningObjectives = listOf("Describe office routines", "Discuss deadlines and schedules", "Delegate and ask for help politely"),
            learningObjectivesVi = listOf("Mô tả lịch làm việc văn phòng", "Trao đổi về deadline và tiến độ", "Phân công và nhờ hỗ trợ lịch sự"),
            estimatedMinutes = 24
        ),
        Unit(
            id = "unit_adults_3",
            levelId = "level_adults_1",
            programId = "program_adults",
            title = "Unit 3: Professional Emails & Messages",
            titleVi = "Bài 3: Email & Tin nhắn Chuyên nghiệp",
            description = "Write clear business emails, request leave properly, and send polite follow-ups.",
            descriptionVi = "Viết email công việc chuẩn mực, xin nghỉ phép có bàn giao và gửi thư nhắc tiến độ khéo léo.",
            order = 3,
            learningObjectives = listOf("Structure formal business emails", "Write leave requests and handovers", "Follow up and confirm politely"),
            learningObjectivesVi = listOf("Viết email công việc đúng cấu trúc", "Xin nghỉ phép và bàn giao rõ ràng", "Theo dõi và xác nhận tiến độ"),
            estimatedMinutes = 24
        ),
        Unit(
            id = "unit_adults_4",
            levelId = "level_adults_1",
            programId = "program_adults",
            title = "Unit 4: Phone Calls & Online Meetings",
            titleVi = "Bài 4: Điện thoại & Họp Trực tuyến",
            description = "Handle business phone calls, run Zoom/Teams meetings, and fix audio/video glitches.",
            descriptionVi = "Nghe gọi điện thoại công việc, điều phối họp Zoom/Teams và xử lý sự cố kết nối chuyên nghiệp.",
            order = 4,
            learningObjectives = listOf("Handle business phone calls", "Participate in online meetings", "Report and fix technical issues"),
            learningObjectivesVi = listOf("Giao tiếp chuyên nghiệp qua điện thoại", "Tham gia và điều phối họp trực tuyến", "Xử lý sự cố kỹ thuật khi họp"),
            estimatedMinutes = 24
        ),
        Unit(
            id = "unit_adults_5",
            levelId = "level_adults_1",
            programId = "program_adults",
            title = "Unit 5: Teamwork & Collaboration",
            titleVi = "Bài 5: Làm việc Nhóm & Phản biện",
            description = "Share ideas, agree or disagree tactfully, and give constructive feedback.",
            descriptionVi = "Trình bày quan điểm, đồng tình hoặc phản biện lịch sự và đưa ra góp ý mang tính xây dựng.",
            order = 5,
            learningObjectives = listOf("Express opinions and suggestions", "Disagree politely in meetings", "Give and receive constructive feedback"),
            learningObjectivesVi = listOf("Đưa ra ý kiến và đề xuất", "Phản biện khéo léo nơi công sở", "Đưa và nhận phản hồi tích cực"),
            estimatedMinutes = 24
        ),
        Unit(
            id = "unit_adults_6",
            levelId = "level_adults_1",
            programId = "program_adults",
            title = "Unit 6: Presentations & Reporting",
            titleVi = "Bài 6: Thuyết trình & Báo cáo Số liệu",
            description = "Open presentations clearly, describe charts and trends, and lead Q&A sessions.",
            descriptionVi = "Mở đầu thuyết trình thu hút, mô tả biểu đồ số liệu và tự tin dẫn dắt phần hỏi đáp Q&A.",
            order = 6,
            learningObjectives = listOf("Structure and signpost talks", "Describe data trends accurately", "Summarize and handle Q&A"),
            learningObjectivesVi = listOf("Mở đầu và dẫn dắt bài thuyết trình", "Mô tả số liệu và xu hướng tăng giảm", "Tóm tắt kết bài và trả lời Q&A"),
            estimatedMinutes = 24
        ),
        Unit(
            id = "unit_adults_7",
            levelId = "level_adults_1",
            programId = "program_adults",
            title = "Unit 7: Job Interviews & Career",
            titleVi = "Bài 7: Phỏng vấn & Phát triển Sự nghiệp",
            description = "Present work experience, frame strengths and weaknesses, and discuss job offers.",
            descriptionVi = "Trình bày kinh nghiệm làm việc, trả lời điểm mạnh/yếu khéo léo và trao đổi về thư mời việc.",
            order = 7,
            learningObjectives = listOf("Present resume and achievements", "Frame strengths and career goals", "Ask interview questions and accept offers"),
            learningObjectivesVi = listOf("Giới thiệu kinh nghiệm và thành tích", "Nêu điểm mạnh, điểm yếu và mục tiêu", "Đặt câu hỏi và phản hồi thư mời việc"),
            estimatedMinutes = 24
        ),
        Unit(
            id = "unit_adults_8",
            levelId = "level_adults_1",
            programId = "program_adults",
            title = "Unit 8: Customer Service & Problem Solving",
            titleVi = "Bài 8: Chăm sóc Khách hàng & Giải quyết Vấn đề",
            description = "Handle customer inquiries, apologize with empathy, and propose effective solutions.",
            descriptionVi = "Tiếp nhận yêu cầu khách hàng, xin lỗi đầy thấu hiểu và đưa ra giải pháp xử lý nhanh chóng.",
            order = 8,
            learningObjectives = listOf("Assist customer inquiries", "Apologize and show empathy", "Offer refunds, replacements, and follow-up"),
            learningObjectivesVi = listOf("Hỗ trợ thắc mắc của khách hàng", "Xin lỗi chuyên nghiệp và đồng cảm", "Đề xuất giải pháp và theo dõi xử lý"),
            estimatedMinutes = 24
        ),
        Unit(
            id = "unit_adults_9",
            levelId = "level_adults_1",
            programId = "program_adults",
            title = "Unit 9: Negotiations & Business Travel",
            titleVi = "Bài 9: Đàm phán & Công tác Đối ngoại",
            description = "Negotiate contract terms, manage business travel logistics, and host visiting partners.",
            descriptionVi = "Thương lượng điều khoản báo giá, sắp xếp lịch trình công tác và đón tiếp đối tác chuyên nghiệp.",
            order = 9,
            learningObjectives = listOf("Negotiate pricing and contract terms", "Manage business travel and expenses", "Host partners and build networks"),
            learningObjectivesVi = listOf("Đàm phán giá cả và điều khoản", "Thu xếp chuyến công tác và hoàn ứng", "Đón tiếp đối tác và kết nối kinh doanh"),
            estimatedMinutes = 24
        ),
        Unit(
            id = "unit_adults_10",
            levelId = "level_adults_1",
            programId = "program_adults",
            title = "Unit 10: Workplace Mastery & Review",
            titleVi = "Bài 10: Làm chủ Công sở & Tổng kết",
            description = "Navigate cross-cultural teams, handle urgent situations calmly, and review key workplace skills.",
            descriptionVi = "Giao tiếp đa văn hóa tinh tế, xử lý tình huống khẩn cấp bình tĩnh và tổng kết toàn bộ khóa học.",
            order = 10,
            learningObjectives = listOf("Communicate across diverse cultures", "Manage urgent workplace incidents", "Consolidate professional English fluency"),
            learningObjectivesVi = listOf("Giao tiếp trong môi trường đa văn hóa", "Xử lý tình huống khẩn cấp hiệu quả", "Tổng kết và tự tin giao tiếp công sở"),
            estimatedMinutes = 24
        )
    )

    val lessons = listOf(
        // Unit 1
        Lesson("lesson_adults_1_1", "unit_adults_1", "program_adults", "Workplace Greetings & Etiquette", "Chào hỏi & Phép lịch sự Công sở", "Greet colleagues, supervisors, and clients professionally.", "Chào hỏi đồng nghiệp, quản lý và khách hàng đúng mực chuyên nghiệp.", 1, 8, 30),
        Lesson("lesson_adults_1_2", "unit_adults_1", "program_adults", "Introducing Your Role & Team", "Giới thiệu Vai trò & Phòng ban", "Explain your job responsibilities, department, and reporting line.", "Giới thiệu vị trí, trách nhiệm công việc và bộ phận của bạn.", 2, 8, 30),
        Lesson("lesson_adults_1_3", "unit_adults_1", "program_adults", "Small Talk with Colleagues", "Trò chuyện Xã giao cùng Đồng nghiệp", "Build friendly workplace rapport during breaks and casual chats.", "Xây dựng kết nối thân thiện với đồng nghiệp trong giờ nghỉ.", 3, 8, 30),

        // Unit 2
        Lesson("lesson_adults_2_1", "unit_adults_2", "program_adults", "Daily Office Routines", "Thói quen Làm việc Văn phòng", "Talk about shifts, inbox checks, priorities, and wrapping up your day.", "Mô tả lịch trình làm việc hằng ngày, kiểm tra hộp thư và ưu tiên đầu việc.", 1, 8, 30),
        Lesson("lesson_adults_2_2", "unit_adults_2", "program_adults", "Deadlines & Time Management", "Quản lý Deadline & Tiến độ", "Discuss schedules, urgent tasks, extensions, and rescheduling.", "Trao đổi về hạn chót, việc gấp, gia hạn và đổi lịch họp.", 2, 8, 30),
        Lesson("lesson_adults_2_3", "unit_adults_2", "program_adults", "Delegating & Asking for Help", "Phân công & Nhờ Hỗ trợ Công việc", "Assign tasks clearly, offer backup, and express appreciation.", "Phân công đầu việc rõ ràng, nhờ đồng nghiệp trực thay và cảm ơn.", 3, 8, 30),

        // Unit 3
        Lesson("lesson_adults_3_1", "unit_adults_3", "program_adults", "Writing Professional Emails", "Viết Email Công việc Chuẩn mực", "Use clear subject lines, attachments, and formal email closings.", "Sử dụng tiêu đề rõ ràng, tệp đính kèm và lời kết thư chuyên nghiệp.", 1, 8, 30),
        Lesson("lesson_adults_3_2", "unit_adults_3", "program_adults", "Requesting Leave & Changes", "Xin Nghỉ phép & Bàn giao", "Request annual or sick leave and share clear handover details.", "Viết thư xin nghỉ phép, cài đặt trả lời tự động và bàn giao công việc.", 2, 8, 30),
        Lesson("lesson_adults_3_3", "unit_adults_3", "program_adults", "Follow-Ups & Confirmations", "Nhắc Tiến độ & Xác nhận Email", "Send polite follow-ups, ask for clarification, and confirm meetings.", "Gửi lời nhắc nhẹ nhàng, hỏi làm rõ yêu cầu và xác nhận lịch.", 3, 8, 30),

        // Unit 4
        Lesson("lesson_adults_4_1", "unit_adults_4", "program_adults", "Business Phone Calls", "Giao tiếp qua Điện thoại Công sở", "Answer calls, transfer lines, and take or leave clear messages.", "Nghe máy, chuyển máy nội bộ và ghi lại lời nhắn chính xác.", 1, 8, 30),
        Lesson("lesson_adults_4_2", "unit_adults_4", "program_adults", "Online Meetings (Zoom/Teams)", "Họp Trực tuyến (Zoom/Teams)", "Follow meeting agendas, manage mute/screen sharing, and track action items.", "Theo dõi agenda, thao tác mic/màn hình và chốt đầu việc khi họp.", 2, 8, 30),
        Lesson("lesson_adults_4_3", "unit_adults_4", "program_adults", "Handling Tech Issues", "Xử lý Sự cố Kỹ thuật khi Họp", "Report audio echoes, frozen screens, and reconnect smoothly.", "Thông báo lỗi mạng, đứng hình, vọng tiếng và kết nối lại trôi chảy.", 3, 8, 30),

        // Unit 5
        Lesson("lesson_adults_5_1", "unit_adults_5", "program_adults", "Expressing Opinions", "Đưa ra Ý kiến & Đề xuất", "Share perspectives, weigh benefits and drawbacks, and propose ideas.", "Nêu quan điểm, phân tích lợi ích/hạn chế và đề xuất phương án.", 1, 8, 30),
        Lesson("lesson_adults_5_2", "unit_adults_5", "program_adults", "Agreeing & Disagreeing Politely", "Đồng ý & Phản biện Lịch sự", "Show agreement, raise concerns tactfully, and reach consensus.", "Bày tỏ đồng thuận, nêu băn khoăn khéo léo và tìm điểm chung.", 2, 8, 30),
        Lesson("lesson_adults_5_3", "unit_adults_5", "program_adults", "Giving & Receiving Feedback", "Đưa và Nhận Góp ý Tích cực", "Deliver constructive feedback and respond openly to comments.", "Góp ý mang tính xây dựng và tiếp thu phản hồi cầu thị.", 3, 8, 30),

        // Unit 6
        Lesson("lesson_adults_6_1", "unit_adults_6", "program_adults", "Opening & Structuring Presentations", "Mở đầu & Dẫn dắt Thuyết trình", "Introduce topics, outlines, and transition smoothly between slides.", "Giới thiệu chủ đề, dàn ý và chuyển tiếp mượt mà giữa các phần.", 1, 8, 30),
        Lesson("lesson_adults_6_2", "unit_adults_6", "program_adults", "Describing Data & Trends", "Mô tả Số liệu & Biểu đồ", "Report increases, decreases, peaks, and revenue comparisons.", "Trình bày tăng trưởng, sụt giảm, đạt đỉnh và so sánh doanh thu.", 2, 8, 30),
        Lesson("lesson_adults_6_3", "unit_adults_6", "program_adults", "Summarizing & Q&A", "Tóm tắt & Xử lý Phần Hỏi đáp", "Deliver key takeaways, wrap up, and answer audience questions.", "Đúc kết điểm cốt lõi, khép lại bài nói và trả lời câu hỏi Q&A.", 3, 8, 30),

        // Unit 7
        Lesson("lesson_adults_7_1", "unit_adults_7", "program_adults", "Talking About Experience & Resume", "Nói về Kinh nghiệm & CV", "Highlight qualifications, internships, and measurable achievements.", "Trình bày bằng cấp, kỳ thực tập và thành tích nổi bật trong CV.", 1, 8, 30),
        Lesson("lesson_adults_7_2", "unit_adults_7", "program_adults", "Strengths, Weaknesses & Goals", "Điểm mạnh, Điểm yếu & Mục tiêu", "Describe professional traits, handle weaknesses positively, and share goals.", "Nêu thế mạnh, cách khắc phục điểm yếu và định hướng nghề nghiệp.", 2, 8, 30),
        Lesson("lesson_adults_7_3", "unit_adults_7", "program_adults", "Interview Questions & Offers", "Đặt Câu hỏi & Nhận Thư mời việc", "Ask about team culture, discuss salary/probation, and accept job offers.", "Hỏi về văn hóa đội ngũ, chế độ thử việc và phản hồi thư mời việc.", 3, 8, 30),

        // Unit 8
        Lesson("lesson_adults_8_1", "unit_adults_8", "program_adults", "Handling Customer Inquiries", "Tiếp nhận Yêu cầu Khách hàng", "Verify orders, explain return policies, warranties, and delivery times.", "Xác minh đơn hàng, giải thích chính sách đổi trả, bảo hành và giao hàng.", 1, 8, 30),
        Lesson("lesson_adults_8_2", "unit_adults_8", "program_adults", "Professional Apologies & Empathy", "Xin lỗi Chuyên nghiệp & Thấu hiểu", "De-escalate complaints calmly with sincere apologies and empathy.", "Xoa dịu phàn nàn bình tĩnh bằng lời xin lỗi chân thành và đồng cảm.", 2, 8, 30),
        Lesson("lesson_adults_8_3", "unit_adults_8", "program_adults", "Proposing Solutions & Follow-Up", "Đề xuất Giải pháp & Theo dõi Xử lý", "Offer refunds, replacements, compensations, and timely updates.", "Đưa ra phương án hoàn tiền, đổi mới, bù đắp và theo dõi xử lý.", 3, 8, 30),

        // Unit 9
        Lesson("lesson_adults_9_1", "unit_adults_9", "program_adults", "Negotiating Terms & Pricing", "Đàm phán Điều khoản & Giá cả", "Discuss quotes, budgets, discounts, and mutually beneficial deals.", "Trao đổi báo giá, ngân sách, chiết khấu để chốt thỏa thuận đôi bên.", 1, 8, 30),
        Lesson("lesson_adults_9_2", "unit_adults_9", "program_adults", "Business Travel Logistics", "Sắp xếp Chuyến công tác", "Manage flight itineraries, hotel bookings, conferences, and expenses.", "Quản lý lịch trình bay, chỗ ở, hội nghị và hoàn ứng công tác phí.", 2, 8, 30),
        Lesson("lesson_adults_9_3", "unit_adults_9", "program_adults", "Hosting Partners & Networking", "Đón tiếp Đối tác & Kết nối", "Welcome visiting partners, give office tours, and build business ties.", "Tiếp đón đối tác, dẫn tham quan văn phòng và mở rộng quan hệ.", 3, 8, 30),

        // Unit 10
        Lesson("lesson_adults_10_1", "unit_adults_10", "program_adults", "Cross-Cultural Communication", "Giao tiếp Đa văn hóa Công sở", "Adapt communication styles and respect customs across global teams.", "Điều chỉnh phong cách giao tiếp và tôn trọng văn hóa đồng nghiệp quốc tế.", 1, 8, 30),
        Lesson("lesson_adults_10_2", "unit_adults_10", "program_adults", "Handling Urgent Situations", "Xử lý Tình huống Khẩn cấp", "Stay calm, notify stakeholders, execute backup plans, and restore service.", "Giữ bình tĩnh, thông báo kịp thời và phối hợp khắc phục sự cố khẩn.", 2, 8, 30),
        Lesson("lesson_adults_10_3", "unit_adults_10", "program_adults", "Workplace Mastery & Review", "Tổng kết Tiếng Anh Công sở", "Consolidate workplace fluency, leadership skills, and daily confidence.", "Tổng hợp kiến thức công sở và củng cố sự tự tin giao tiếp lâu dài.", 3, 8, 30)
    )

    val vocabularies: List<Vocabulary> by lazy {
        AdultsUnits1To3Data.vocabularies +
            AdultsUnits4To6Data.vocabularies +
            AdultsUnits7To8Data.vocabularies +
            AdultsUnits9To10Data.vocabularies
    }

    val grammars: List<Grammar> by lazy {
        AdultsUnits1To3Data.grammars +
            AdultsUnits4To6Data.grammars +
            AdultsUnits7To8Data.grammars +
            AdultsUnits9To10Data.grammars
    }

    val grammarQuickQuizzes: List<Quiz> by lazy {
        AdultsUnits1To3Data.grammarQuickQuizzes +
            AdultsUnits4To6Data.grammarQuickQuizzes +
            AdultsUnits7To8Data.grammarQuickQuizzes +
            AdultsUnits9To10Data.grammarQuickQuizzes
    }

    val listenings: List<Listening> by lazy {
        AdultsUnits1To3Data.listenings +
            AdultsUnits4To6Data.listenings +
            AdultsUnits7To8Data.listenings +
            AdultsUnits9To10Data.listenings
    }

    val pronunciations: List<Pronunciation> by lazy {
        AdultsUnits1To3Data.pronunciations +
            AdultsUnits4To6Data.pronunciations +
            AdultsUnits7To8Data.pronunciations +
            AdultsUnits9To10Data.pronunciations
    }

    val quizzes: List<Quiz> by lazy {
        AdultsUnits1To3Data.quizzes +
            AdultsUnits4To6Data.quizzes +
            AdultsUnits7To8Data.quizzes +
            AdultsUnits9To10Data.quizzes
    }
}
