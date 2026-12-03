package com.example.mystudyapp.data.seed

import com.example.mystudyapp.data.model.Grammar
import com.example.mystudyapp.data.model.Listening
import com.example.mystudyapp.data.model.Pronunciation
import com.example.mystudyapp.data.model.Quiz
import com.example.mystudyapp.data.model.Vocabulary

object BeginnerUnits7To8Data {

    val vocabularies: List<Vocabulary> = listOf(
        // lesson_b1_7_1: Rooms in a House
        Vocabulary("v_b1_7_1_1", "lesson_b1_7_1", "House", "ngôi nhà", "ngôi nhà", "noun", "My house has a small garden.", "Nhà tôi có một khu vườn nhỏ.", "Nhà tôi có một khu vườn nhỏ.", "", "/haʊs/", 1),
        Vocabulary("v_b1_7_1_2", "lesson_b1_7_1", "Apartment", "căn hộ", "căn hộ", "noun", "They live in a modern apartment.", "Họ sống trong một căn hộ hiện đại.", "Họ sống trong một căn hộ hiện đại.", "", "/əˈpɑːrtmənt/", 2),
        Vocabulary("v_b1_7_1_3", "lesson_b1_7_1", "Living room", "phòng khách", "phòng khách", "noun", "The living room is bright and airy.", "Phòng khách rất sáng và thoáng.", "Phòng khách rất sáng và thoáng.", "", "/ˈlɪvɪŋ ruːm/", 3),
        Vocabulary("v_b1_7_1_4", "lesson_b1_7_1", "Bedroom", "phòng ngủ", "phòng ngủ", "noun", "My bedroom is on the second floor.", "Phòng ngủ của tôi ở tầng hai.", "Phòng ngủ của tôi ở tầng hai.", "", "/ˈbedruːm/", 4),
        Vocabulary("v_b1_7_1_5", "lesson_b1_7_1", "Kitchen", "nhà bếp", "nhà bếp", "noun", "She is cooking in the kitchen.", "Cô ấy đang nấu ăn trong nhà bếp.", "Cô ấy đang nấu ăn trong nhà bếp.", "", "/ˈkɪtʃɪn/", 5),
        Vocabulary("v_b1_7_1_6", "lesson_b1_7_1", "Bathroom", "phòng tắm", "phòng tắm", "noun", "The bathroom is clean and tidy.", "Phòng tắm rất sạch sẽ và gọn gàng.", "Phòng tắm rất sạch sẽ và gọn gàng.", "", "/ˈbæθruːm/", 6),
        Vocabulary("v_b1_7_1_7", "lesson_b1_7_1", "Balcony", "ban công", "ban công", "noun", "We grow flowers on the balcony.", "Chúng tôi trồng hoa trên ban công.", "Chúng tôi trồng hoa trên ban công.", "", "/ˈbælkəni/", 7),
        Vocabulary("v_b1_7_1_8", "lesson_b1_7_1", "Garden", "khu vườn", "khu vườn", "noun", "The kids play in the garden.", "Lũ trẻ chơi đùa trong khu vườn.", "Lũ trẻ chơi đùa trong khu vườn.", "", "/ˈɡɑːrdn/", 8),
        Vocabulary("v_b1_7_1_9", "lesson_b1_7_1", "Floor", "tầng, sàn nhà", "tầng, sàn nhà", "noun", "Our office is on the third floor.", "Văn phòng của chúng tôi ở tầng ba.", "Văn phòng của chúng tôi ở tầng ba.", "", "/flɔːr/", 9),
        Vocabulary("v_b1_7_1_10", "lesson_b1_7_1", "Quiet", "yên tĩnh", "yên tĩnh", "adjective", "This neighborhood is very quiet.", "Khu phố này rất yên tĩnh.", "Khu phố này rất yên tĩnh.", "", "/ˈkwaɪət/", 10),

        // lesson_b1_7_2: Furniture & Objects
        Vocabulary("v_b1_7_2_1", "lesson_b1_7_2", "Sofa", "ghế sofa", "ghế sofa", "noun", "There is a big sofa in the living room.", "Có một chiếc ghế sofa lớn trong phòng khách.", "Có một chiếc ghế sofa lớn trong phòng khách.", "", "/ˈsoʊfə/", 1),
        Vocabulary("v_b1_7_2_2", "lesson_b1_7_2", "Bed", "cái giường", "cái giường", "noun", "The bed is very comfortable.", "Chiếc giường rất êm ái.", "Chiếc giường rất êm ái.", "", "/bed/", 2),
        Vocabulary("v_b1_7_2_3", "lesson_b1_7_2", "Desk", "bàn làm việc / bàn học", "bàn làm việc / bàn học", "noun", "My laptop is on the desk.", "Máy tính xách tay của tôi ở trên bàn làm việc.", "Máy tính xách tay của tôi ở trên bàn làm việc.", "", "/desk/", 3),
        Vocabulary("v_b1_7_2_4", "lesson_b1_7_2", "Chair", "cái ghế", "cái ghế", "noun", "There are four chairs around the table.", "Có bốn chiếc ghế quanh bàn.", "Có bốn chiếc ghế quanh bàn.", "", "/tʃer/", 4),
        Vocabulary("v_b1_7_2_5", "lesson_b1_7_2", "Lamp", "cái đèn", "cái đèn", "noun", "Turn on the lamp, please.", "Làm ơn bật đèn lên giúp tôi.", "Làm ơn bật đèn lên giúp tôi.", "", "/læmp/", 5),
        Vocabulary("v_b1_7_2_6", "lesson_b1_7_2", "Fridge", "tủ lạnh", "tủ lạnh", "noun", "Put the milk in the fridge.", "Hãy cất sữa vào tủ lạnh.", "Hãy cất sữa vào tủ lạnh.", "", "/frɪdʒ/", 6),
        Vocabulary("v_b1_7_2_7", "lesson_b1_7_2", "Mirror", "cái gương", "cái gương", "noun", "There is a mirror on the wall.", "Có một cái gương trên tường.", "Có một cái gương trên tường.", "", "/ˈmɪrər/", 7),
        Vocabulary("v_b1_7_2_8", "lesson_b1_7_2", "Window", "cửa sổ", "cửa sổ", "noun", "Open the window for fresh air.", "Mở cửa sổ ra cho thoáng khí nhé.", "Mở cửa sổ ra cho thoáng khí nhé.", "", "/ˈwɪndoʊ/", 8),
        Vocabulary("v_b1_7_2_9", "lesson_b1_7_2", "Clock", "đồng hồ treo tường", "đồng hồ treo tường", "noun", "The clock shows nine o'clock.", "Đồng hồ chỉ chín giờ đúng.", "Đồng hồ chỉ chín giờ đúng.", "", "/klɑːk/", 9),
        Vocabulary("v_b1_7_2_10", "lesson_b1_7_2", "Bookshelf", "kệ sách", "kệ sách", "noun", "There are many books on the bookshelf.", "Có rất nhiều sách trên kệ sách.", "Có rất nhiều sách trên kệ sách.", "", "/ˈbʊkʃelf/", 10),

        // lesson_b1_7_3: In the Neighborhood
        Vocabulary("v_b1_7_3_1", "lesson_b1_7_3", "Neighborhood", "khu phố, vùng lân cận", "khu phố, vùng lân cận", "noun", "I love my friendly neighborhood.", "Tôi yêu khu phố thân thiện của mình.", "Tôi yêu khu phố thân thiện của mình.", "", "/ˈneɪbərhʊd/", 1),
        Vocabulary("v_b1_7_3_2", "lesson_b1_7_3", "Park", "công viên", "công viên", "noun", "People walk in the park every morning.", "Mọi người đi dạo trong công viên mỗi sáng.", "Mọi người đi dạo trong công viên mỗi sáng.", "", "/pɑːrk/", 2),
        Vocabulary("v_b1_7_3_3", "lesson_b1_7_3", "Supermarket", "siêu thị", "siêu thị", "noun", "The supermarket closes at ten.", "Siêu thị đóng cửa lúc mười giờ.", "Siêu thị đóng cửa lúc mười giờ.", "", "/ˈsuːpərmɑːrkɪt/", 3),
        Vocabulary("v_b1_7_3_4", "lesson_b1_7_3", "Library", "thư viện", "thư viện", "noun", "Students borrow books from the library.", "Học sinh mượn sách từ thư viện.", "Học sinh mượn sách từ thư viện.", "", "/ˈlaɪbreri/", 4),
        Vocabulary("v_b1_7_3_5", "lesson_b1_7_3", "Hospital", "bệnh viện", "bệnh viện", "noun", "The hospital is near the main road.", "Bệnh viện nằm gần con đường chính.", "Bệnh viện nằm gần con đường chính.", "", "/ˈhɑːspɪtl/", 5),
        Vocabulary("v_b1_7_3_6", "lesson_b1_7_3", "Bank", "ngân hàng", "ngân hàng", "noun", "I need to visit the bank today.", "Hôm nay tôi cần đến ngân hàng.", "Hôm nay tôi cần đến ngân hàng.", "", "/bæŋk/", 6),
        Vocabulary("v_b1_7_3_7", "lesson_b1_7_3", "Pharmacy", "hiệu thuốc", "hiệu thuốc", "noun", "There is a pharmacy across the street.", "Có một hiệu thuốc ở bên kia đường.", "Có một hiệu thuốc ở bên kia đường.", "", "/ˈfɑːrməsi/", 7),
        Vocabulary("v_b1_7_3_8", "lesson_b1_7_3", "Bus stop", "trạm xe buýt", "trạm xe buýt", "noun", "Wait for me at the bus stop.", "Đợi tôi ở trạm xe buýt nhé.", "Đợi tôi ở trạm xe buýt nhé.", "", "/bʌs stɑːp/", 8),
        Vocabulary("v_b1_7_3_9", "lesson_b1_7_3", "Safe", "an toàn", "an toàn", "adjective", "This street is clean and safe.", "Con đường này sạch sẽ và an toàn.", "Con đường này sạch sẽ và an toàn.", "", "/seɪf/", 9),
        Vocabulary("v_b1_7_3_10", "lesson_b1_7_3", "Convenient", "thuận tiện", "thuận tiện", "adjective", "Living near a market is convenient.", "Sống gần chợ thật thuận tiện.", "Sống gần chợ thật thuận tiện.", "", "/kənˈviːniənt/", 10),

        // lesson_b1_8_1: Prepositions of Place
        Vocabulary("v_b1_8_1_1", "lesson_b1_8_1", "Next to", "bên cạnh", "bên cạnh", "preposition", "The bank is next to the post office.", "Ngân hàng nằm bên cạnh bưu điện.", "Ngân hàng nằm bên cạnh bưu điện.", "", "/nekst tuː/", 1),
        Vocabulary("v_b1_8_1_2", "lesson_b1_8_1", "In front of", "ở phía trước", "ở phía trước", "preposition", "A tree stands in front of my house.", "Một cái cây đứng trước nhà tôi.", "Một cái cây đứng trước nhà tôi.", "", "/ɪn frʌnt ʌv/", 2),
        Vocabulary("v_b1_8_1_3", "lesson_b1_8_1", "Behind", "ở phía sau", "ở phía sau", "preposition", "The parking lot is behind the mall.", "Bãi đỗ xe ở phía sau trung tâm thương mại.", "Bãi đỗ xe ở phía sau trung tâm thương mại.", "", "/bɪˈhaɪnd/", 3),
        Vocabulary("v_b1_8_1_4", "lesson_b1_8_1", "Between", "ở giữa (hai vật)", "ở giữa (hai vật)", "preposition", "The cafe is between the bank and the bakery.", "Quán cà phê nằm giữa ngân hàng và tiệm bánh.", "Quán cà phê nằm giữa ngân hàng và tiệm bánh.", "", "/bɪˈtwiːn/", 4),
        Vocabulary("v_b1_8_1_5", "lesson_b1_8_1", "Opposite", "đối diện", "đối diện", "preposition", "The school is opposite the park.", "Trường học nằm đối diện công viên.", "Trường học nằm đối diện công viên.", "", "/ˈɑːpəzɪt/", 5),
        Vocabulary("v_b1_8_1_6", "lesson_b1_8_1", "Near", "gần", "gần", "preposition", "Is there a pharmacy near here?", "Có hiệu thuốc nào gần đây không?", "Có hiệu thuốc nào gần đây không?", "", "/nɪr/", 6),
        Vocabulary("v_b1_8_1_7", "lesson_b1_8_1", "Far from", "xa", "xa", "preposition", "My office is far from my home.", "Văn phòng của tôi xa nhà.", "Văn phòng của tôi xa nhà.", "", "/fɑːr frʌm/", 7),
        Vocabulary("v_b1_8_1_8", "lesson_b1_8_1", "On the corner", "ở góc đường", "ở góc đường", "phrase", "The bakery is on the corner.", "Tiệm bánh ở ngay góc đường.", "Tiệm bánh ở ngay góc đường.", "", "/ɑːn ðə ˈkɔːrnər/", 8),
        Vocabulary("v_b1_8_1_9", "lesson_b1_8_1", "Across from", "bên kia đường / đối diện", "bên kia đường / đối diện", "preposition", "The bookstore is across from the cinema.", "Hiệu sách nằm đối diện rạp chiếu phim.", "Hiệu sách nằm đối diện rạp chiếu phim.", "", "/əˈkrɔːs frʌm/", 9),
        Vocabulary("v_b1_8_1_10", "lesson_b1_8_1", "Inside", "bên trong", "bên trong", "preposition", "Wait inside the building, please.", "Vui lòng đợi bên trong tòa nhà.", "Vui lòng đợi bên trong tòa nhà.", "", "/ˌɪnˈsaɪd/", 10),

        // lesson_b1_8_2: Asking for Directions
        Vocabulary("v_b1_8_2_1", "lesson_b1_8_2", "Excuse me", "xin lỗi (khi hỏi đường)", "xin lỗi (khi hỏi đường)", "phrase", "Excuse me, where is the station?", "Xin lỗi, nhà ga ở đâu vậy ạ?", "Xin lỗi, nhà ga ở đâu vậy ạ?", "", "/ɪkˈskjuːz miː/", 1),
        Vocabulary("v_b1_8_2_2", "lesson_b1_8_2", "Lost", "bị lạc đường", "bị lạc đường", "adjective", "I think I am lost.", "Tôi nghĩ mình bị lạc đường rồi.", "Tôi nghĩ mình bị lạc đường rồi.", "", "/lɔːst/", 2),
        Vocabulary("v_b1_8_2_3", "lesson_b1_8_2", "Way", "đường đi, lối đi", "đường đi, lối đi", "noun", "Could you tell me the way to the museum?", "Bạn chỉ giúp tôi đường đến bảo tàng được không?", "Bạn chỉ giúp tôi đường đến bảo tàng được không?", "", "/weɪ/", 3),
        Vocabulary("v_b1_8_2_4", "lesson_b1_8_2", "Map", "bản đồ", "bản đồ", "noun", "Let me check the map on my phone.", "Để tôi xem bản đồ trên điện thoại.", "Để tôi xem bản đồ trên điện thoại.", "", "/mæp/", 4),
        Vocabulary("v_b1_8_2_5", "lesson_b1_8_2", "How far", "bao xa", "bao xa", "phrase", "How far is it from here?", "Từ đây đến đó bao xa?", "Từ đây đến đó bao xa?", "", "/haʊ fɑːr/", 5),
        Vocabulary("v_b1_8_2_6", "lesson_b1_8_2", "Station", "nhà ga, trạm", "nhà ga, trạm", "noun", "How do I get to the train station?", "Làm thế nào để đến nhà ga xe lửa?", "Làm thế nào để đến nhà ga xe lửa?", "", "/ˈsteɪʃn/", 6),
        Vocabulary("v_b1_8_2_7", "lesson_b1_8_2", "Street", "con đường, phố", "con đường, phố", "noun", "What is the name of this street?", "Con phố này tên là gì?", "Con phố này tên là gì?", "", "/striːt/", 7),
        Vocabulary("v_b1_8_2_8", "lesson_b1_8_2", "Bridge", "cây cầu", "cây cầu", "noun", "Cross the bridge to reach the market.", "Qua cầu là đến chợ.", "Qua cầu là đến chợ.", "", "/brɪdʒ/", 8),
        Vocabulary("v_b1_8_2_9", "lesson_b1_8_2", "On foot", "đi bộ", "đi bộ", "phrase", "Can I go there on foot?", "Tôi có thể đi bộ đến đó được không?", "Tôi có thể đi bộ đến đó được không?", "", "/ɑːn fʊt/", 9),
        Vocabulary("v_b1_8_2_10", "lesson_b1_8_2", "Take", "mất (bao lâu)", "mất (bao lâu)", "verb", "It takes ten minutes to walk there.", "Đi bộ đến đó mất mười phút.", "Đi bộ đến đó mất mười phút.", "", "/teɪk/", 10),

        // lesson_b1_8_3: Giving Simple Directions
        Vocabulary("v_b1_8_3_1", "lesson_b1_8_3", "Go straight", "đi thẳng", "đi thẳng", "phrase", "Go straight ahead for two blocks.", "Đi thẳng về phía trước hai dãy nhà.", "Đi thẳng về phía trước hai dãy nhà.", "", "/ɡoʊ streɪt/", 1),
        Vocabulary("v_b1_8_3_2", "lesson_b1_8_3", "Turn left", "rẽ trái", "rẽ trái", "phrase", "Turn left at the traffic lights.", "Rẽ trái ở chỗ đèn giao thông.", "Rẽ trái ở chỗ đèn giao thông.", "", "/tɜːrn left/", 2),
        Vocabulary("v_b1_8_3_3", "lesson_b1_8_3", "Turn right", "rẽ phải", "rẽ phải", "phrase", "Turn right onto Main Street.", "Rẽ phải vào đường Main.", "Rẽ phải vào đường Main.", "", "/tɜːrn raɪt/", 3),
        Vocabulary("v_b1_8_3_4", "lesson_b1_8_3", "Cross", "băng qua", "băng qua", "verb", "Cross the street carefully.", "Băng qua đường cẩn thận nhé.", "Băng qua đường cẩn thận nhé.", "", "/krɔːs/", 4),
        Vocabulary("v_b1_8_3_5", "lesson_b1_8_3", "Traffic lights", "đèn giao thông", "đèn giao thông", "noun", "Stop at the red traffic lights.", "Dừng lại ở đèn giao thông màu đỏ.", "Dừng lại ở đèn giao thông màu đỏ.", "", "/ˈtræfɪk laɪts/", 5),
        Vocabulary("v_b1_8_3_6", "lesson_b1_8_3", "Block", "dãy nhà", "dãy nhà", "noun", "Walk past three blocks.", "Đi qua ba dãy nhà.", "Đi qua ba dãy nhà.", "", "/blɑːk/", 6),
        Vocabulary("v_b1_8_3_7", "lesson_b1_8_3", "Go past", "đi ngang qua", "đi ngang qua", "phrase", "Go past the post office and stop.", "Đi ngang qua bưu điện rồi dừng lại.", "Đi ngang qua bưu điện rồi dừng lại.", "", "/ɡoʊ pæst/", 7),
        Vocabulary("v_b1_8_3_8", "lesson_b1_8_3", "On your left", "ở bên trái bạn", "ở bên trái bạn", "phrase", "The bank will be on your left.", "Ngân hàng sẽ ở phía bên trái của bạn.", "Ngân hàng sẽ ở phía bên trái của bạn.", "", "/ɑːn jʊr left/", 8),
        Vocabulary("v_b1_8_3_9", "lesson_b1_8_3", "On your right", "ở bên phải bạn", "ở bên phải bạn", "phrase", "You will see the park on your right.", "Bạn sẽ thấy công viên ở bên phải.", "Bạn sẽ thấy công viên ở bên phải.", "", "/ɑːn jʊr raɪt/", 9),
        Vocabulary("v_b1_8_3_10", "lesson_b1_8_3", "Intersection", "ngã tư, giao lộ", "ngã tư, giao lộ", "noun", "Turn right at the next intersection.", "Rẽ phải ở ngã tư tiếp theo.", "Rẽ phải ở ngã tư tiếp theo.", "", "/ˌɪntərˈsekʃn/", 10)
    )

    val grammars: List<Grammar> = listOf(
        Grammar(
            id = "g_b1_7_1_1",
            lessonId = "lesson_b1_7_1",
            title = "Prepositions for Rooms & Floors",
            titleVi = "Giới từ chỉ phòng và số tầng (in / on)",
            explanation = "Use 'in' for rooms and 'on' for floors or balconies.",
            explanationVi = "1. GIỚI TỪ VỚI PHÒNG VÀ KHÔNG GIAN KÍN:\n- Dùng 'in': in the living room, in the kitchen, in the garden.\n\n2. GIỚI TỪ VỚI TẦNG LẦU:\n- Dùng 'on': on the first floor, on the second floor, on the balcony.\n\n3. PHÂN BIỆT HOUSE & APARTMENT:\n- Live in a house (sống trong nhà riêng) / Live in an apartment (sống ở căn hộ).",
            examples = listOf("She is cooking in the kitchen.", "My bedroom is on the second floor.", "We grow flowers on the balcony."),
            examplesVi = listOf("Cô ấy đang nấu ăn trong nhà bếp.", "Phòng ngủ của tôi ở tầng hai.", "Chúng tôi trồng hoa trên ban công."),
            order = 1
        ),
        Grammar(
            id = "g_b1_7_2_1",
            lessonId = "lesson_b1_7_2",
            title = "Using 'There is' and 'There are'",
            titleVi = "Cấu trúc 'There is' và 'There are' (Có...)",
            explanation = "Describe what exists in a room using 'There is' (singular) and 'There are' (plural).",
            explanationVi = "1. THERE IS (Có 1 vật / danh từ không đếm được):\n- There is + a/an + Danh từ số ít.\n- VD: There is a big sofa in the living room.\n\n2. THERE ARE (Có từ 2 vật trở lên):\n- There are + số lượng / many + Danh từ số nhiều.\n- VD: There are four chairs around the table.\n\n3. CÂU HỎI:\n- Is there a mirror? / Are there any books?",
            examples = listOf("There is a big sofa in the living room.", "There are four chairs around the table.", "There are many books on the bookshelf."),
            examplesVi = listOf("Có một chiếc ghế sofa lớn trong phòng khách.", "Có bốn chiếc ghế quanh bàn.", "Có rất nhiều sách trên kệ sách."),
            order = 1
        ),
        Grammar(
            id = "g_b1_7_3_1",
            lessonId = "lesson_b1_7_3",
            title = "Asking About Neighborhood Facilities",
            titleVi = "Hỏi và mô tả tiện ích trong khu phố",
            explanation = "Use 'Is there... near here?' and adjectives to describe your area.",
            explanationVi = "1. HỎI TIỆN ÍCH XUNG QUANH:\n- Is there a supermarket near here? -> Yes, there is. / No, there isn't.\n\n2. MÔ TẢ KHU PHỐ:\n- S + is + Tính từ (quiet, safe, convenient, friendly).\n- Living near a park is very convenient.",
            examples = listOf("Is there a pharmacy near here?", "This street is clean and safe.", "Living near a market is convenient."),
            examplesVi = listOf("Có hiệu thuốc nào gần đây không?", "Con đường này sạch sẽ và an toàn.", "Sống gần chợ thật thuận tiện."),
            order = 1
        ),
        Grammar(
            id = "g_b1_8_1_1",
            lessonId = "lesson_b1_8_1",
            title = "Prepositions of Place",
            titleVi = "Giới từ chỉ vị trí (Next to, Between, Opposite)",
            explanation = "Describe exact locations of buildings relative to one another.",
            explanationVi = "1. MỘT SỐ GIỚI TỪ QUAN TRỌNG:\n- next to: ngay bên cạnh\n- opposite / across from: đối diện\n- between A and B: nằm giữa A và B\n- in front of (phía trước) <-> behind (phía sau)\n\n2. MẪU CÂU:\n- The [Địa điểm A] is + [Giới từ] + the [Địa điểm B].",
            examples = listOf("The bank is next to the post office.", "The cafe is between the bank and the bakery.", "The school is opposite the park."),
            examplesVi = listOf("Ngân hàng nằm bên cạnh bưu điện.", "Quán cà phê nằm giữa ngân hàng và tiệm bánh.", "Trường học nằm đối diện công viên."),
            order = 1
        ),
        Grammar(
            id = "g_b1_8_2_1",
            lessonId = "lesson_b1_8_2",
            title = "Polite Ways to Ask for Directions",
            titleVi = "Các mẫu câu hỏi đường lịch sự",
            explanation = "Start with 'Excuse me' and use polite question structures.",
            explanationVi = "1. MỞ ĐẦU LỊCH SỰ:\n- Excuse me, ... (Xin lỗi cho hỏi...)\n\n2. MẪU CÂU HỎI ĐƯỜNG:\n- Where is the [địa điểm]?\n- How do I get to the [địa điểm]?\n- Could you tell me the way to the [địa điểm]?\n\n3. HỎI KHOẢNG CÁCH & THỜI GIAN:\n- How far is it from here? -> It takes ten minutes on foot.",
            examples = listOf("Excuse me, where is the train station?", "Could you tell me the way to the museum?", "It takes ten minutes to walk there."),
            examplesVi = listOf("Xin lỗi, nhà ga xe lửa ở đâu vậy ạ?", "Bạn chỉ giúp tôi đường đến bảo tàng được không?", "Đi bộ đến đó mất mười phút."),
            order = 1
        ),
        Grammar(
            id = "g_b1_8_3_1",
            lessonId = "lesson_b1_8_3",
            title = "Imperatives for Giving Directions",
            titleVi = "Câu mệnh lệnh khi chỉ đường",
            explanation = "Use bare infinitive verbs to give clear step-by-step directions.",
            explanationVi = "1. DÙNG ĐỘNG TỪ NGUYÊN MẪU ĐỨNG ĐẦU CÂU:\n- Go straight ahead (Đi thẳng).\n- Turn left / Turn right at the traffic lights (Rẽ trái / phải ở đèn giao thông).\n- Cross the street / Go past the bank (Băng qua đường / Đi qua ngân hàng).\n\n2. CHỈ VỊ TRÍ CUỐI CÙNG:\n- It will be on your left / on your right.",
            examples = listOf("Go straight ahead for two blocks.", "Turn left at the traffic lights.", "The bank will be on your left."),
            examplesVi = listOf("Đi thẳng về phía trước hai dãy nhà.", "Rẽ trái ở chỗ đèn giao thông.", "Ngân hàng sẽ ở phía bên trái của bạn."),
            order = 1
        )
    )

    val grammarQuickQuizzes: List<Quiz> = listOf(
        // lesson_b1_7_1
        Quiz("gq_b1_7_1_1", "lesson_b1_7_1", "grammar_quick", "Giới từ nào đi với tầng lầu: 'My bedroom is ___ the second floor.'", "Giới từ nào đi với tầng lầu: 'My bedroom is ___ the second floor.'", listOf("on", "in", "at", "under"), "on", "Với tầng nhà dùng giới từ 'on'.", 2, 1),
        Quiz("gq_b1_7_1_2", "lesson_b1_7_1", "grammar_quick", "Giới từ nào đi với phòng: 'She is cooking ___ the kitchen.'", "Giới từ nào đi với phòng: 'She is cooking ___ the kitchen.'", listOf("in", "on", "to", "from"), "in", "Ở trong phòng dùng giới từ 'in'.", 2, 2),
        Quiz("gq_b1_7_1_3", "lesson_b1_7_1", "grammar_quick", "Từ 'Apartment' nghĩa là gì?", "Từ 'Apartment' nghĩa là gì?", listOf("Căn hộ", "Nhà vườn", "Ban công", "Phòng khách"), "Căn hộ", "'Apartment' là căn hộ chung cư.", 2, 3),
        Quiz("gq_b1_7_1_4", "lesson_b1_7_1", "grammar_quick", "Từ 'Balcony' nghĩa là gì?", "Từ 'Balcony' nghĩa là gì?", listOf("Ban công", "Phòng tắm", "Sàn nhà", "Khu vườn"), "Ban công", "'Balcony' là ban công.", 2, 4),
        Quiz("gq_b1_7_1_5", "lesson_b1_7_1", "grammar_quick", "Từ 'Quiet' có nghĩa là gì?", "Từ 'Quiet' có nghĩa là gì?", listOf("Yên tĩnh", "Ồn ào", "Rộng lớn", "Hiện đại"), "Yên tĩnh", "'Quiet' nghĩa là yên tĩnh.", 2, 5),

        // lesson_b1_7_2
        Quiz("gq_b1_7_2_1", "lesson_b1_7_2", "grammar_quick", "Điền cụm từ đúng: '___ a big sofa in the living room.'", "Điền cụm từ đúng: '___ a big sofa in the living room.'", listOf("There is", "There are", "They are", "It have"), "There is", "'a big sofa' là danh từ số ít nên dùng 'There is'.", 2, 1),
        Quiz("gq_b1_7_2_2", "lesson_b1_7_2", "grammar_quick", "Điền cụm từ đúng: '___ four chairs around the table.'", "Điền cụm từ đúng: '___ four chairs around the table.'", listOf("There are", "There is", "This is", "That is"), "There are", "'four chairs' là số nhiều nên dùng 'There are'.", 2, 2),
        Quiz("gq_b1_7_2_3", "lesson_b1_7_2", "grammar_quick", "Từ 'Fridge' nghĩa là gì?", "Từ 'Fridge' nghĩa là gì?", listOf("Tủ lạnh", "Cái đèn", "Cái gương", "Kệ sách"), "Tủ lạnh", "'Fridge' (refrigerator) là tủ lạnh.", 2, 3),
        Quiz("gq_b1_7_2_4", "lesson_b1_7_2", "grammar_quick", "Từ 'Bookshelf' là đồ vật gì?", "Từ 'Bookshelf' là đồ vật gì?", listOf("Kệ sách", "Bàn học", "Cửa sổ", "Ghế sofa"), "Kệ sách", "'Bookshelf' là giá/kệ sách.", 2, 4),
        Quiz("gq_b1_7_2_5", "lesson_b1_7_2", "grammar_quick", "Từ 'Mirror' có nghĩa là gì?", "Từ 'Mirror' có nghĩa là gì?", listOf("Cái gương", "Đồng hồ", "Cửa sổ", "Cái giường"), "Cái gương", "'Mirror' là cái gương soi.", 2, 5),

        // lesson_b1_7_3
        Quiz("gq_b1_7_3_1", "lesson_b1_7_3", "grammar_quick", "Câu nào hỏi về tiện ích gần đây?", "Câu nào hỏi về tiện ích gần đây?", listOf("Is there a pharmacy near here?", "Are there pharmacy here?", "Where is your name?", "How much is the park?"), "Is there a pharmacy near here?", "'Is there a ... near here?' dùng để hỏi có địa điểm nào gần đây không.", 2, 1),
        Quiz("gq_b1_7_3_2", "lesson_b1_7_3", "grammar_quick", "Từ 'Pharmacy' có nghĩa là gì?", "Từ 'Pharmacy' có nghĩa là gì?", listOf("Hiệu thuốc", "Bệnh viện", "Ngân hàng", "Thư viện"), "Hiệu thuốc", "'Pharmacy' là nhà thuốc / hiệu thuốc.", 2, 2),
        Quiz("gq_b1_7_3_3", "lesson_b1_7_3", "grammar_quick", "Từ 'Convenient' có nghĩa là gì?", "Từ 'Convenient' có nghĩa là gì?", listOf("Thuận tiện", "An toàn", "Yên tĩnh", "Nguy hiểm"), "Thuận tiện", "'Convenient' là thuận tiện, tiện lợi.", 2, 3),
        Quiz("gq_b1_7_3_4", "lesson_b1_7_3", "grammar_quick", "Nơi học sinh đến mượn sách là đâu?", "Nơi học sinh đến mượn sách là đâu?", listOf("Library", "Bank", "Bus stop", "Supermarket"), "Library", "'Library' là thư viện.", 2, 4),
        Quiz("gq_b1_7_3_5", "lesson_b1_7_3", "grammar_quick", "Cụm 'Bus stop' nghĩa là gì?", "Cụm 'Bus stop' nghĩa là gì?", listOf("Trạm xe buýt", "Nhà ga tàu", "Sân bay", "Bãi đỗ xe"), "Trạm xe buýt", "'Bus stop' là điểm dừng xe buýt.", 2, 5),

        // lesson_b1_8_1
        Quiz("gq_b1_8_1_1", "lesson_b1_8_1", "grammar_quick", "Giới từ nào đi với cặp '___ A and B'?", "Giới từ nào đi với cặp '___ A and B'?", listOf("between", "next to", "behind", "opposite"), "between", "'between A and B' nghĩa là ở giữa A và B.", 2, 1),
        Quiz("gq_b1_8_1_2", "lesson_b1_8_1", "grammar_quick", "Từ 'Opposite' có nghĩa là gì?", "Từ 'Opposite' có nghĩa là gì?", listOf("Đối diện", "Bên cạnh", "Phía sau", "Bên trong"), "Đối diện", "'Opposite' nghĩa là đối diện.", 2, 2),
        Quiz("gq_b1_8_1_3", "lesson_b1_8_1", "grammar_quick", "Từ trái nghĩa với 'In front of' (phía trước) là gì?", "Từ trái nghĩa với 'In front of' (phía trước) là gì?", listOf("Behind", "Next to", "Near", "Inside"), "Behind", "'Behind' nghĩa là ở phía sau.", 2, 3),
        Quiz("gq_b1_8_1_4", "lesson_b1_8_1", "grammar_quick", "Cụm 'On the corner' nghĩa là gì?", "Cụm 'On the corner' nghĩa là gì?", listOf("Ở góc đường", "Ở cuối đường", "Trên cầu", "Bên trong tòa nhà"), "Ở góc đường", "'On the corner' nghĩa là ở góc phố/góc đường.", 2, 4),
        Quiz("gq_b1_8_1_5", "lesson_b1_8_1", "grammar_quick", "Từ 'Next to' có nghĩa là gì?", "Từ 'Next to' có nghĩa là gì?", listOf("Bên cạnh", "Ở giữa", "Xa cách", "Phía trên"), "Bên cạnh", "'Next to' là ngay bên cạnh.", 2, 5),

        // lesson_b1_8_2
        Quiz("gq_b1_8_2_1", "lesson_b1_8_2", "grammar_quick", "Khi mở đầu câu hỏi đường với người lạ, ta nên nói gì trước?", "Khi mở đầu câu hỏi đường với người lạ, ta nên nói gì trước?", listOf("Excuse me,", "Goodbye,", "You're welcome,", "See you,"), "Excuse me,", "'Excuse me' là lời xin phép lịch sự khi bắt chuyện hỏi đường.", 2, 1),
        Quiz("gq_b1_8_2_2", "lesson_b1_8_2", "grammar_quick", "Câu nào hỏi khoảng cách bao xa?", "Câu nào hỏi khoảng cách bao xa?", listOf("How far is it from here?", "How much is it?", "How old is it?", "What time is it?"), "How far is it from here?", "'How far' dùng để hỏi khoảng cách.", 2, 2),
        Quiz("gq_b1_8_2_3", "lesson_b1_8_2", "grammar_quick", "Cụm 'On foot' nghĩa là di chuyển bằng cách nào?", "Cụm 'On foot' nghĩa là di chuyển bằng cách nào?", listOf("Đi bộ", "Đi xe buýt", "Đi tàu hỏa", "Đi máy bay"), "Đi bộ", "'On foot' nghĩa là đi bộ.", 2, 3),
        Quiz("gq_b1_8_2_4", "lesson_b1_8_2", "grammar_quick", "Điền động từ đúng: 'It ___ ten minutes to walk there.'", "Điền động từ đúng: 'It ___ ten minutes to walk there.'", listOf("takes", "take", "walks", "goes"), "takes", "Cấu trúc 'It takes + thời gian + to V'.", 2, 4),
        Quiz("gq_b1_8_2_5", "lesson_b1_8_2", "grammar_quick", "Từ 'Lost' trong 'I am lost' nghĩa là gì?", "Từ 'Lost' trong 'I am lost' nghĩa là gì?", listOf("Bị lạc đường", "Bị muộn", "Bị mệt", "Đang vội"), "Bị lạc đường", "'I am lost' nghĩa là tôi bị lạc đường.", 2, 5),

        // lesson_b1_8_3
        Quiz("gq_b1_8_3_1", "lesson_b1_8_3", "grammar_quick", "Câu chỉ đường dùng dạng động từ nào?", "Câu chỉ đường dùng dạng động từ nào?", listOf("Động từ nguyên mẫu (Go, Turn, Cross)", "V-ing", "Quá khứ đơn", "Thêm 'to' trước động từ"), "Động từ nguyên mẫu (Go, Turn, Cross)", "Câu mệnh lệnh chỉ đường bắt đầu bằng động từ nguyên mẫu.", 2, 1),
        Quiz("gq_b1_8_3_2", "lesson_b1_8_3", "grammar_quick", "Cụm 'Turn left' nghĩa là gì?", "Cụm 'Turn left' nghĩa là gì?", listOf("Rẽ trái", "Rẽ phải", "Đi thẳng", "Quay lại"), "Rẽ trái", "'Turn left' là rẽ trái.", 2, 2),
        Quiz("gq_b1_8_3_3", "lesson_b1_8_3", "grammar_quick", "Cụm 'Go straight' nghĩa là gì?", "Cụm 'Go straight' nghĩa là gì?", listOf("Đi thẳng", "Băng qua đường", "Rẽ phải", "Dừng lại"), "Đi thẳng", "'Go straight' là đi thẳng.", 2, 3),
        Quiz("gq_b1_8_3_4", "lesson_b1_8_3", "grammar_quick", "Từ 'Traffic lights' có nghĩa là gì?", "Từ 'Traffic lights' có nghĩa là gì?", listOf("Đèn giao thông", "Ngã tư", "Cây cầu", "Dãy nhà"), "Đèn giao thông", "'Traffic lights' là đèn tín hiệu giao thông.", 2, 4),
        Quiz("gq_b1_8_3_5", "lesson_b1_8_3", "grammar_quick", "Cụm 'On your right' có nghĩa là gì?", "Cụm 'On your right' có nghĩa là gì?", listOf("Ở bên phải bạn", "Ở bên trái bạn", "Ở phía sau bạn", "Ở góc đường"), "Ở bên phải bạn", "'On your right' là ở phía bên phải của bạn.", 2, 5)
    )

    val listenings: List<Listening> by lazy {
        buildListeningsFromVocab(vocabularies, "l_b1", "beginner")
    }

    val pronunciations: List<Pronunciation> = listOf(
        // Unit 7
        Pronunciation("p_b1_7_1_1", "lesson_b1_7_1", "apartment", "/əˈpɑːrtmənt/", "", 80, "Nhấn trọng âm ở âm tiết thứ hai của 'apartment'.", 1),
        Pronunciation("p_b1_7_1_2", "lesson_b1_7_1", "kitchen", "/ˈkɪtʃɪn/", "", 80, "Phát âm rõ âm /tʃ/ trong 'kitchen'.", 2),
        Pronunciation("p_b1_7_1_3", "lesson_b1_7_1", "quiet", "/ˈkwaɪət/", "", 80, "Nghe và lặp lại từ 'quiet'.", 3),

        Pronunciation("p_b1_7_2_1", "lesson_b1_7_2", "sofa", "/ˈsoʊfə/", "", 80, "Nghe và lặp lại từ 'sofa'.", 1),
        Pronunciation("p_b1_7_2_2", "lesson_b1_7_2", "fridge", "/frɪdʒ/", "", 80, "Phát âm âm cuối /dʒ/ trong 'fridge'.", 2),
        Pronunciation("p_b1_7_2_3", "lesson_b1_7_2", "window", "/ˈwɪndoʊ/", "", 80, "Nghe và lặp lại từ 'window'.", 3),

        Pronunciation("p_b1_7_3_1", "lesson_b1_7_3", "neighborhood", "/ˈneɪbərhʊd/", "", 80, "Nhấn trọng âm vào âm tiết đầu của 'neighborhood'.", 1),
        Pronunciation("p_b1_7_3_2", "lesson_b1_7_3", "library", "/ˈlaɪbreri/", "", 80, "Phát âm đầy đủ các âm tiết của 'library'.", 2),
        Pronunciation("p_b1_7_3_3", "lesson_b1_7_3", "convenient", "/kənˈviːniənt/", "", 80, "Nhấn trọng âm ở âm tiết thứ hai của 'convenient'.", 3),

        // Unit 8
        Pronunciation("p_b1_8_1_1", "lesson_b1_8_1", "opposite", "/ˈɑːpəzɪt/", "", 80, "Nhấn trọng âm âm đầu trong 'opposite'.", 1),
        Pronunciation("p_b1_8_1_2", "lesson_b1_8_1", "between", "/bɪˈtwiːn/", "", 80, "Kéo dài nguyên âm /iː/ ở âm tiết thứ hai của 'between'.", 2),
        Pronunciation("p_b1_8_1_3", "lesson_b1_8_1", "behind", "/bɪˈhaɪnd/", "", 80, "Nghe và lặp lại từ 'behind'.", 3),

        Pronunciation("p_b1_8_2_1", "lesson_b1_8_2", "excuse me", "/ɪkˈskjuːz miː/", "", 80, "Phát âm tự nhiên cụm 'Excuse me'.", 1),
        Pronunciation("p_b1_8_2_2", "lesson_b1_8_2", "station", "/ˈsteɪʃn/", "", 80, "Chú ý âm /ʃn/ ở cuối từ 'station'.", 2),
        Pronunciation("p_b1_8_2_3", "lesson_b1_8_2", "bridge", "/brɪdʒ/", "", 80, "Phát âm rõ âm cuối /dʒ/ trong 'bridge'.", 3),

        Pronunciation("p_b1_8_3_1", "lesson_b1_8_3", "straight", "/streɪt/", "", 80, "Phát âm cụm phụ âm đầu /str/ và nguyên âm /eɪ/ trong 'straight'.", 1),
        Pronunciation("p_b1_8_3_2", "lesson_b1_8_3", "traffic", "/ˈtræfɪk/", "", 80, "Nghe và lặp lại từ 'traffic'.", 2),
        Pronunciation("p_b1_8_3_3", "lesson_b1_8_3", "intersection", "/ˌɪntərˈsekʃn/", "", 80, "Nhấn trọng âm chính ở âm tiết thứ ba của 'intersection'.", 3)
    )

    val quizzes: List<Quiz> = listOf(
        // lesson_b1_7_1
        Quiz("q_b1_7_1_1", "lesson_b1_7_1", "multiple_choice", "Từ 'Living room' nghĩa là gì?", "Từ 'Living room' nghĩa là gì?", listOf("Phòng khách", "Phòng ngủ", "Nhà bếp", "Phòng tắm"), "Phòng khách", "'Living room' là phòng khách.", 2, 1),
        Quiz("q_b1_7_1_2", "lesson_b1_7_1", "multiple_choice", "Từ 'Bedroom' là phòng nào?", "Từ 'Bedroom' là phòng nào?", listOf("Phòng ngủ", "Phòng khách", "Ban công", "Nhà bếp"), "Phòng ngủ", "'Bedroom' là phòng ngủ.", 2, 2),
        Quiz("q_b1_7_1_3", "lesson_b1_7_1", "multiple_choice", "Từ 'Kitchen' có nghĩa là gì?", "Từ 'Kitchen' có nghĩa là gì?", listOf("Nhà bếp", "Phòng tắm", "Khu vườn", "Căn hộ"), "Nhà bếp", "'Kitchen' là nhà bếp.", 2, 3),
        Quiz("q_b1_7_1_4", "lesson_b1_7_1", "multiple_choice", "Từ 'Bathroom' nghĩa tiếng Việt là gì?", "Từ 'Bathroom' nghĩa tiếng Việt là gì?", listOf("Phòng tắm", "Phòng ngủ", "Phòng khách", "Tầng lầu"), "Phòng tắm", "'Bathroom' là phòng tắm.", 2, 4),
        Quiz("q_b1_7_1_5", "lesson_b1_7_1", "multiple_choice", "Từ 'Apartment' nghĩa là gì?", "Từ 'Apartment' nghĩa là gì?", listOf("Căn hộ", "Ngôi nhà riêng", "Khu vườn", "Ban công"), "Căn hộ", "'Apartment' là căn hộ.", 2, 5),
        Quiz("q_b1_7_1_6", "lesson_b1_7_1", "multiple_choice", "Từ 'Balcony' nghĩa là gì?", "Từ 'Balcony' nghĩa là gì?", listOf("Ban công", "Sàn nhà", "Cửa sổ", "Khu phố"), "Ban công", "'Balcony' là ban công.", 2, 6),
        Quiz("q_b1_7_1_7", "lesson_b1_7_1", "multiple_choice", "Từ 'Garden' nghĩa là gì?", "Từ 'Garden' nghĩa là gì?", listOf("Khu vườn", "Nhà bếp", "Phòng khách", "Tầng hai"), "Khu vườn", "'Garden' là khu vườn.", 2, 7),
        Quiz("q_b1_7_1_8", "lesson_b1_7_1", "multiple_choice", "Từ 'Quiet' có nghĩa là gì?", "Từ 'Quiet' có nghĩa là gì?", listOf("Yên tĩnh", "Đông đúc", "Gọn gàng", "Sáng sủa"), "Yên tĩnh", "'Quiet' là yên tĩnh.", 2, 8),
        Quiz("q_b1_7_1_9", "lesson_b1_7_1", "multiple_choice", "Điền giới từ: 'She is cooking ___ the kitchen.'", "Điền giới từ: 'She is cooking ___ the kitchen.'", listOf("in", "on", "at", "to"), "in", "Trong phòng dùng giới từ 'in'.", 2, 9),
        Quiz("q_b1_7_1_10", "lesson_b1_7_1", "multiple_choice", "Điền giới từ: 'Our office is ___ the third floor.'", "Điền giới từ: 'Our office is ___ the third floor.'", listOf("on", "in", "at", "under"), "on", "Chỉ tầng lầu dùng giới từ 'on'.", 2, 10),
        Quiz("q_b1_7_1_11", "lesson_b1_7_1", "multiple_choice", "Điền giới từ: 'We grow flowers ___ the balcony.'", "Điền giới từ: 'We grow flowers ___ the balcony.'", listOf("on", "at", "to", "for"), "on", "Trên ban công dùng 'on the balcony'.", 2, 11),
        Quiz("q_b1_7_1_12", "lesson_b1_7_1", "multiple_choice", "Điền mạo từ đúng: 'They live in ___ modern apartment.'", "Điền mạo từ đúng: 'They live in ___ modern apartment.'", listOf("a", "an", "on", "at"), "a", "Trước 'modern' (bắt đầu bằng /m/) dùng 'a'.", 2, 12),
        Quiz("q_b1_7_1_13", "lesson_b1_7_1", "multiple_choice", "Dịch câu: 'Nhà tôi có một khu vườn nhỏ.'", "Dịch câu: 'Nhà tôi có một khu vườn nhỏ.'", listOf("My house has a small garden.", "My apartment is quiet.", "The living room is bright.", "The kids play on the floor."), "My house has a small garden.", "'a small garden' là một khu vườn nhỏ.", 2, 13),
        Quiz("q_b1_7_1_14", "lesson_b1_7_1", "multiple_choice", "Câu 'The bathroom is clean and tidy.' nghĩa là gì?", "Câu 'The bathroom is clean and tidy.' nghĩa là gì?", listOf("Phòng tắm sạch sẽ và gọn gàng.", "Phòng ngủ ở tầng hai.", "Phòng khách rộng và sáng.", "Khu phố rất yên tĩnh."), "Phòng tắm sạch sẽ và gọn gàng.", "'clean and tidy' là sạch sẽ và gọn gàng.", 2, 14),
        Quiz("q_b1_7_1_15", "lesson_b1_7_1", "multiple_choice", "Từ 'Floor' ngoài nghĩa 'sàn nhà' còn có nghĩa là gì?", "Từ 'Floor' ngoài nghĩa 'sàn nhà' còn có nghĩa là gì?", listOf("Tầng lầu", "Mái nhà", "Cửa ra vào", "Ban công"), "Tầng lầu", "'the second floor' là tầng hai.", 2, 15),

        // lesson_b1_7_2
        Quiz("q_b1_7_2_1", "lesson_b1_7_2", "multiple_choice", "Từ 'Sofa' có nghĩa là gì?", "Từ 'Sofa' có nghĩa là gì?", listOf("Ghế sofa", "Cái bàn", "Cái giường", "Cái đèn"), "Ghế sofa", "'Sofa' là ghế sô-pha.", 2, 1),
        Quiz("q_b1_7_2_2", "lesson_b1_7_2", "multiple_choice", "Từ 'Desk' dùng để chỉ đồ vật nào?", "Từ 'Desk' dùng để chỉ đồ vật nào?", listOf("Bàn làm việc / bàn học", "Ghế tựa", "Tủ lạnh", "Đồng hồ"), "Bàn làm việc / bàn học", "'Desk' là bàn học hoặc bàn làm việc.", 2, 2),
        Quiz("q_b1_7_2_3", "lesson_b1_7_2", "multiple_choice", "Từ 'Lamp' có nghĩa là gì?", "Từ 'Lamp' có nghĩa là gì?", listOf("Cái đèn", "Cái gương", "Cửa sổ", "Cái giường"), "Cái đèn", "'Lamp' là cái đèn.", 2, 3),
        Quiz("q_b1_7_2_4", "lesson_b1_7_2", "multiple_choice", "Từ 'Fridge' là thiết bị nào trong bếp?", "Từ 'Fridge' là thiết bị nào trong bếp?", listOf("Tủ lạnh", "Bếp ga", "Lò vi sóng", "Chậu rửa"), "Tủ lạnh", "'Fridge' là tủ lạnh.", 2, 4),
        Quiz("q_b1_7_2_5", "lesson_b1_7_2", "multiple_choice", "Từ 'Mirror' có nghĩa là gì?", "Từ 'Mirror' có nghĩa là gì?", listOf("Cái gương", "Cái đồng hồ", "Kệ sách", "Cái ghế"), "Cái gương", "'Mirror' là cái gương.", 2, 5),
        Quiz("q_b1_7_2_6", "lesson_b1_7_2", "multiple_choice", "Từ 'Window' nghĩa tiếng Việt là gì?", "Từ 'Window' nghĩa tiếng Việt là gì?", listOf("Cửa sổ", "Cửa chính", "Bức tường", "Sàn nhà"), "Cửa sổ", "'Window' là cửa sổ.", 2, 6),
        Quiz("q_b1_7_2_7", "lesson_b1_7_2", "multiple_choice", "Từ 'Clock' nghĩa là gì?", "Từ 'Clock' nghĩa là gì?", listOf("Đồng hồ", "Đèn bàn", "Tủ lạnh", "Giường ngủ"), "Đồng hồ", "'Clock' là đồng hồ (treo tường / để bàn).", 2, 7),
        Quiz("q_b1_7_2_8", "lesson_b1_7_2", "multiple_choice", "Từ 'Bookshelf' nghĩa là gì?", "Từ 'Bookshelf' nghĩa là gì?", listOf("Kệ sách", "Bàn học", "Ghế gỗ", "Bức tranh"), "Kệ sách", "'Bookshelf' là giá/kệ đựng sách.", 2, 8),
        Quiz("q_b1_7_2_9", "lesson_b1_7_2", "multiple_choice", "Điền cấu trúc đúng: '___ a mirror on the wall.'", "Điền cấu trúc đúng: '___ a mirror on the wall.'", listOf("There is", "There are", "These are", "It are"), "There is", "'a mirror' số ít nên dùng 'There is'.", 2, 9),
        Quiz("q_b1_7_2_10", "lesson_b1_7_2", "multiple_choice", "Điền cấu trúc đúng: '___ many books on the bookshelf.'", "Điền cấu trúc đúng: '___ many books on the bookshelf.'", listOf("There are", "There is", "That is", "It is"), "There are", "'many books' số nhiều nên dùng 'There are'.", 2, 10),
        Quiz("q_b1_7_2_11", "lesson_b1_7_2", "multiple_choice", "Điền giới từ đúng: 'My laptop is ___ the desk.'", "Điền giới từ đúng: 'My laptop is ___ the desk.'", listOf("on", "in", "between", "under"), "on", "Đặt trên mặt bàn dùng 'on the desk'.", 2, 11),
        Quiz("q_b1_7_2_12", "lesson_b1_7_2", "multiple_choice", "Điền giới từ đúng: 'Put the milk ___ the fridge.'", "Điền giới từ đúng: 'Put the milk ___ the fridge.'", listOf("in", "on", "at", "behind"), "in", "Đặt vào bên trong tủ lạnh dùng 'in'.", 2, 12),
        Quiz("q_b1_7_2_13", "lesson_b1_7_2", "multiple_choice", "Dịch câu: 'Làm ơn bật đèn lên giúp tôi.'", "Dịch câu: 'Làm ơn bật đèn lên giúp tôi.'", listOf("Turn on the lamp, please.", "Open the window, please.", "Put the milk in the fridge.", "The bed is comfortable."), "Turn on the lamp, please.", "'Turn on' nghĩa là bật (thiết bị điện).", 2, 13),
        Quiz("q_b1_7_2_14", "lesson_b1_7_2", "multiple_choice", "Dịch câu: 'Có bốn chiếc ghế quanh bàn.'", "Dịch câu: 'Có bốn chiếc ghế quanh bàn.'", listOf("There are four chairs around the table.", "There is a chair on the table.", "There are four sofas in the room.", "The clock shows nine o'clock."), "There are four chairs around the table.", "'around the table' là xung quanh bàn.", 2, 14),
        Quiz("q_b1_7_2_15", "lesson_b1_7_2", "multiple_choice", "Câu 'Open the window for fresh air.' nghĩa là gì?", "Câu 'Open the window for fresh air.' nghĩa là gì?", listOf("Mở cửa sổ ra cho thoáng khí nhé.", "Đóng cửa sổ lại kẻo lạnh.", "Bật đèn bàn lên để đọc sách.", "Cất sữa vào trong tủ lạnh."), "Mở cửa sổ ra cho thoáng khí nhé.", "'fresh air' là không khí trong lành, thoáng mát.", 2, 15),

        // lesson_b1_7_3
        Quiz("q_b1_7_3_1", "lesson_b1_7_3", "multiple_choice", "Từ 'Park' nghĩa là gì?", "Từ 'Park' nghĩa là gì?", listOf("Công viên", "Siêu thị", "Ngân hàng", "Bệnh viện"), "Công viên", "'Park' là công viên.", 2, 1),
        Quiz("q_b1_7_3_2", "lesson_b1_7_3", "multiple_choice", "Từ 'Supermarket' nghĩa là gì?", "Từ 'Supermarket' nghĩa là gì?", listOf("Siêu thị", "Hiệu thuốc", "Thư viện", "Trạm xe buýt"), "Siêu thị", "'Supermarket' là siêu thị.", 2, 2),
        Quiz("q_b1_7_3_3", "lesson_b1_7_3", "multiple_choice", "Từ 'Library' nghĩa là gì?", "Từ 'Library' nghĩa là gì?", listOf("Thư viện", "Nhà sách", "Ngân hàng", "Công viên"), "Thư viện", "'Library' là thư viện.", 2, 3),
        Quiz("q_b1_7_3_4", "lesson_b1_7_3", "multiple_choice", "Từ 'Hospital' là nơi nào?", "Từ 'Hospital' là nơi nào?", listOf("Bệnh viện", "Hiệu thuốc", "Trường học", "Bưu điện"), "Bệnh viện", "'Hospital' là bệnh viện.", 2, 4),
        Quiz("q_b1_7_3_5", "lesson_b1_7_3", "multiple_choice", "Từ 'Bank' có nghĩa là gì?", "Từ 'Bank' có nghĩa là gì?", listOf("Ngân hàng", "Siêu thị", "Công viên", "Nhà ga"), "Ngân hàng", "'Bank' là ngân hàng.", 2, 5),
        Quiz("q_b1_7_3_6", "lesson_b1_7_3", "multiple_choice", "Từ 'Pharmacy' có nghĩa là gì?", "Từ 'Pharmacy' có nghĩa là gì?", listOf("Hiệu thuốc", "Bệnh viện", "Siêu thị", "Nhà hàng"), "Hiệu thuốc", "'Pharmacy' là hiệu thuốc.", 2, 6),
        Quiz("q_b1_7_3_7", "lesson_b1_7_3", "multiple_choice", "Tính từ 'Safe' có nghĩa là gì?", "Tính từ 'Safe' có nghĩa là gì?", listOf("An toàn", "Thuận tiện", "Đông đúc", "Đắt đỏ"), "An toàn", "'Safe' là an toàn.", 2, 7),
        Quiz("q_b1_7_3_8", "lesson_b1_7_3", "multiple_choice", "Tính từ 'Convenient' có nghĩa là gì?", "Tính từ 'Convenient' có nghĩa là gì?", listOf("Thuận tiện", "Xa xôi", "Ồn ào", "Nguy hiểm"), "Thuận tiện", "'Convenient' là thuận tiện.", 2, 8),
        Quiz("q_b1_7_3_9", "lesson_b1_7_3", "multiple_choice", "Chọn câu hỏi đúng ngữ pháp:", "Chọn câu hỏi đúng ngữ pháp:", listOf("Is there a pharmacy near here?", "Are there a pharmacy near here?", "Is there pharmacies near here?", "Does there a pharmacy?"), "Is there a pharmacy near here?", "'a pharmacy' là số ít nên hỏi bằng 'Is there...'.", 2, 9),
        Quiz("q_b1_7_3_10", "lesson_b1_7_3", "multiple_choice", "Điền giới từ: 'Wait for me ___ the bus stop.'", "Điền giới từ: 'Wait for me ___ the bus stop.'", listOf("at", "in", "between", "under"), "at", "Đứng chờ tại một điểm dừng dùng 'at the bus stop'.", 2, 10),
        Quiz("q_b1_7_3_11", "lesson_b1_7_3", "multiple_choice", "Điền động từ đúng: 'The supermarket ___ at ten.'", "Điền động từ đúng: 'The supermarket ___ at ten.'", listOf("closes", "close", "closing", "are close"), "closes", "'The supermarket' số ít nên 'close' thêm 's'.", 2, 11),
        Quiz("q_b1_7_3_12", "lesson_b1_7_3", "multiple_choice", "Điền từ đúng: 'Students borrow books from the ___.'", "Điền từ đúng: 'Students borrow books from the ___.'", listOf("library", "bank", "hospital", "pharmacy"), "library", "Mượn sách tại thư viện (library).", 2, 12),
        Quiz("q_b1_7_3_13", "lesson_b1_7_3", "multiple_choice", "Dịch câu: 'Sống gần chợ thật thuận tiện.'", "Dịch câu: 'Sống gần chợ thật thuận tiện.'", listOf("Living near a market is convenient.", "This street is clean and safe.", "I love my neighborhood.", "Wait at the bus stop."), "Living near a market is convenient.", "'Living near...' là việc sống gần đâu đó.", 2, 13),
        Quiz("q_b1_7_3_14", "lesson_b1_7_3", "multiple_choice", "Câu 'There is a pharmacy across the street.' nghĩa là gì?", "Câu 'There is a pharmacy across the street.' nghĩa là gì?", listOf("Có một hiệu thuốc ở bên kia đường.", "Có một ngân hàng ngay góc phố.", "Siêu thị đóng cửa lúc mười giờ.", "Bệnh viện nằm gần công viên."), "Có một hiệu thuốc ở bên kia đường.", "'across the street' là ở phía bên kia đường.", 2, 14),
        Quiz("q_b1_7_3_15", "lesson_b1_7_3", "multiple_choice", "Trả lời khẳng định cho 'Is there a bank near here?':", "Trả lời khẳng định cho 'Is there a bank near here?':", listOf("Yes, there is.", "Yes, there are.", "Yes, it have.", "Yes, they are."), "Yes, there is.", "Hỏi 'Is there' thì đáp 'Yes, there is.'.", 2, 15),

        // lesson_b1_8_1
        Quiz("q_b1_8_1_1", "lesson_b1_8_1", "multiple_choice", "Cụm từ 'Next to' nghĩa là gì?", "Cụm từ 'Next to' nghĩa là gì?", listOf("Bên cạnh", "Đối diện", "Phía sau", "Ở giữa"), "Bên cạnh", "'Next to' là ở ngay bên cạnh.", 2, 1),
        Quiz("q_b1_8_1_2", "lesson_b1_8_1", "multiple_choice", "Cụm từ 'In front of' nghĩa là gì?", "Cụm từ 'In front of' nghĩa là gì?", listOf("Ở phía trước", "Ở phía sau", "Ở bên trong", "Ở góc đường"), "Ở phía trước", "'In front of' là ở phía trước.", 2, 2),
        Quiz("q_b1_8_1_3", "lesson_b1_8_1", "multiple_choice", "Từ 'Behind' nghĩa là gì?", "Từ 'Behind' nghĩa là gì?", listOf("Ở phía sau", "Ở phía trước", "Đối diện", "Bên cạnh"), "Ở phía sau", "'Behind' là ở phía sau.", 2, 3),
        Quiz("q_b1_8_1_4", "lesson_b1_8_1", "multiple_choice", "Từ 'Between' dùng để chỉ vị trí nào?", "Từ 'Between' dùng để chỉ vị trí nào?", listOf("Ở giữa hai vật/địa điểm", "Ở bên ngoài", "Ở xa", "Ở góc đường"), "Ở giữa hai vật/địa điểm", "'Between' là ở giữa.", 2, 4),
        Quiz("q_b1_8_1_5", "lesson_b1_8_1", "multiple_choice", "Từ 'Opposite' có nghĩa tương đương với cụm nào?", "Từ 'Opposite' có nghĩa tương đương với cụm nào?", listOf("Across from", "Next to", "Behind", "Inside"), "Across from", "'Opposite' và 'Across from' đều nghĩa là đối diện.", 2, 5),
        Quiz("q_b1_8_1_6", "lesson_b1_8_1", "multiple_choice", "Từ 'Near' trái nghĩa với cụm nào?", "Từ 'Near' trái nghĩa với cụm nào?", listOf("Far from", "Next to", "Inside", "In front of"), "Far from", "'Near' (gần) trái nghĩa với 'Far from' (xa).", 2, 6),
        Quiz("q_b1_8_1_7", "lesson_b1_8_1", "multiple_choice", "Từ 'Inside' nghĩa là gì?", "Từ 'Inside' nghĩa là gì?", listOf("Bên trong", "Bên ngoài", "Bên cạnh", "Đối diện"), "Bên trong", "'Inside' là bên trong.", 2, 7),
        Quiz("q_b1_8_1_8", "lesson_b1_8_1", "multiple_choice", "Cụm từ 'On the corner' nghĩa là gì?", "Cụm từ 'On the corner' nghĩa là gì?", listOf("Ở góc đường", "Ở phía sau", "Ở giữa", "Đi thẳng"), "Ở góc đường", "'On the corner' là ở góc phố/góc đường.", 2, 8),
        Quiz("q_b1_8_1_9", "lesson_b1_8_1", "multiple_choice", "Điền từ: 'The cafe is ___ the bank and the bakery.'", "Điền từ: 'The cafe is ___ the bank and the bakery.'", listOf("between", "next to", "opposite", "behind"), "between", "Cấu trúc 'between A and B'.", 2, 9),
        Quiz("q_b1_8_1_10", "lesson_b1_8_1", "multiple_choice", "Điền giới từ: 'My office is far ___ my home.'", "Điền giới từ: 'My office is far ___ my home.'", listOf("from", "to", "at", "in"), "from", "Cụm cố định là 'far from'.", 2, 10),
        Quiz("q_b1_8_1_11", "lesson_b1_8_1", "multiple_choice", "Điền từ: 'The bank is next ___ the post office.'", "Điền từ: 'The bank is next ___ the post office.'", listOf("to", "from", "of", "at"), "to", "Cụm đúng là 'next to'.", 2, 11),
        Quiz("q_b1_8_1_12", "lesson_b1_8_1", "multiple_choice", "Điền từ: 'A tree stands in front ___ my house.'", "Điền từ: 'A tree stands in front ___ my house.'", listOf("of", "to", "from", "on"), "of", "Cụm đúng là 'in front of'.", 2, 12),
        Quiz("q_b1_8_1_13", "lesson_b1_8_1", "multiple_choice", "Dịch câu: 'Trường học nằm đối diện công viên.'", "Dịch câu: 'Trường học nằm đối diện công viên.'", listOf("The school is opposite the park.", "The school is behind the park.", "The school is next to the park.", "The school is inside the park."), "The school is opposite the park.", "'opposite' là đối diện.", 2, 13),
        Quiz("q_b1_8_1_14", "lesson_b1_8_1", "multiple_choice", "Câu 'Wait inside the building, please.' nghĩa là gì?", "Câu 'Wait inside the building, please.' nghĩa là gì?", listOf("Vui lòng đợi bên trong tòa nhà.", "Đợi ở góc đường nhé.", "Tòa nhà đối diện rạp chiếu phim.", "Nhà ga ở gần hiệu sách."), "Vui lòng đợi bên trong tòa nhà.", "'inside the building' là bên trong tòa nhà.", 2, 14),
        Quiz("q_b1_8_1_15", "lesson_b1_8_1", "multiple_choice", "Câu nào hỏi xem gần đây có hiệu thuốc không?", "Câu nào hỏi xem gần đây có hiệu thuốc không?", listOf("Is there a pharmacy near here?", "Where is the corner?", "Is the bakery far?", "What is behind the mall?"), "Is there a pharmacy near here?", "Sử dụng 'near here' để hỏi gần vị trí hiện tại.", 2, 15),

        // lesson_b1_8_2
        Quiz("q_b1_8_2_1", "lesson_b1_8_2", "multiple_choice", "Cụm 'Excuse me' dùng khi nào?", "Cụm 'Excuse me' dùng khi nào?", listOf("Khi muốn mở lời hỏi thăm/hỏi đường lịch sự", "Khi chào tạm biệt", "Khi từ chối giúp đỡ", "Khi trả lời cảm ơn"), "Khi muốn mở lời hỏi thăm/hỏi đường lịch sự", "'Excuse me' giúp thu hút sự chú ý một cách lịch sự.", 2, 1),
        Quiz("q_b1_8_2_2", "lesson_b1_8_2", "multiple_choice", "Từ 'Lost' trong 'I am lost' nghĩa là gì?", "Từ 'Lost' trong 'I am lost' nghĩa là gì?", listOf("Bị lạc đường", "Tìm thấy", "Đi nhanh", "Đúng giờ"), "Bị lạc đường", "'be lost' là bị lạc đường.", 2, 2),
        Quiz("q_b1_8_2_3", "lesson_b1_8_2", "multiple_choice", "Từ 'Way' trong 'the way to the museum' nghĩa là gì?", "Từ 'Way' trong 'the way to the museum' nghĩa là gì?", listOf("Đường đi, lối đi", "Tấm vé", "Bản đồ", "Thời gian"), "Đường đi, lối đi", "'the way to...' là đường đi tới đâu.", 2, 3),
        Quiz("q_b1_8_2_4", "lesson_b1_8_2", "multiple_choice", "Từ 'Map' nghĩa là gì?", "Từ 'Map' nghĩa là gì?", listOf("Bản đồ", "Cây cầu", "Nhà ga", "Con đường"), "Bản đồ", "'Map' là bản đồ.", 2, 4),
        Quiz("q_b1_8_2_5", "lesson_b1_8_2", "multiple_choice", "Từ 'Bridge' nghĩa tiếng Việt là gì?", "Từ 'Bridge' nghĩa tiếng Việt là gì?", listOf("Cây cầu", "Con phố", "Nhà ga", "Ngã tư"), "Cây cầu", "'Bridge' là cây cầu.", 2, 5),
        Quiz("q_b1_8_2_6", "lesson_b1_8_2", "multiple_choice", "Từ 'Station' nghĩa là gì?", "Từ 'Station' nghĩa là gì?", listOf("Nhà ga, trạm", "Bảo tàng", "Bệnh viện", "Bưu điện"), "Nhà ga, trạm", "'Station' là nhà ga / trạm.", 2, 6),
        Quiz("q_b1_8_2_7", "lesson_b1_8_2", "multiple_choice", "Cụm 'On foot' có nghĩa là gì?", "Cụm 'On foot' có nghĩa là gì?", listOf("Đi bộ", "Đi xe đạp", "Đi taxi", "Đi tàu"), "Đi bộ", "'On foot' là đi bộ.", 2, 7),
        Quiz("q_b1_8_2_8", "lesson_b1_8_2", "multiple_choice", "Cụm 'How far' dùng để hỏi gì?", "Cụm 'How far' dùng để hỏi gì?", listOf("Bao xa (khoảng cách)", "Bao nhiêu tiền", "Mấy giờ", "Bao nhiêu tuổi"), "Bao xa (khoảng cách)", "'How far' dùng để hỏi khoảng cách.", 2, 8),
        Quiz("q_b1_8_2_9", "lesson_b1_8_2", "multiple_choice", "Hoàn thành câu: 'How ___ I get to the train station?'", "Hoàn thành câu: 'How ___ I get to the train station?'", listOf("do", "am", "is", "are"), "do", "Động từ thường 'get' đi với 'I' dùng trợ động từ 'do'.", 2, 9),
        Quiz("q_b1_8_2_10", "lesson_b1_8_2", "multiple_choice", "Điền từ đúng: 'It ___ ten minutes to walk there.'", "Điền từ đúng: 'It ___ ten minutes to walk there.'", listOf("takes", "take", "is", "has"), "takes", "Cấu trúc 'It takes + khoảng thời gian + to V'.", 2, 10),
        Quiz("q_b1_8_2_11", "lesson_b1_8_2", "multiple_choice", "Điền giới từ: 'Can I go there ___ foot?'", "Điền giới từ: 'Can I go there ___ foot?'", listOf("on", "by", "in", "at"), "on", "Đi bộ luôn dùng 'on foot' (không dùng by foot).", 2, 11),
        Quiz("q_b1_8_2_12", "lesson_b1_8_2", "multiple_choice", "Điền giới từ: 'Could you tell me the way ___ the museum?'", "Điền giới từ: 'Could you tell me the way ___ the museum?'", listOf("to", "in", "on", "from"), "to", "'the way to + địa điểm'.", 2, 12),
        Quiz("q_b1_8_2_13", "lesson_b1_8_2", "multiple_choice", "Dịch câu: 'Để tôi xem bản đồ trên điện thoại.'", "Dịch câu: 'Để tôi xem bản đồ trên điện thoại.'", listOf("Let me check the map on my phone.", "Cross the bridge to the market.", "Excuse me, where is the street?", "I think I am lost."), "Let me check the map on my phone.", "'check the map' là kiểm tra bản đồ.", 2, 13),
        Quiz("q_b1_8_2_14", "lesson_b1_8_2", "multiple_choice", "Câu 'What is the name of this street?' hỏi về điều gì?", "Câu 'What is the name of this street?' hỏi về điều gì?", listOf("Tên của con phố này", "Chiều dài của cây cầu", "Giờ tàu chạy", "Giá vé xe buýt"), "Tên của con phố này", "'name of this street' là tên con phố này.", 2, 14),
        Quiz("q_b1_8_2_15", "lesson_b1_8_2", "multiple_choice", "Câu 'Cross the bridge to reach the market.' nghĩa là gì?", "Câu 'Cross the bridge to reach the market.' nghĩa là gì?", listOf("Qua cầu là đến chợ.", "Đi bộ đến nhà ga mất mười phút.", "Từ đây đến bảo tàng bao xa?", "Xin lỗi, tôi bị lạc đường."), "Qua cầu là đến chợ.", "'Cross the bridge' là băng qua cầu.", 2, 15),

        // lesson_b1_8_3
        Quiz("q_b1_8_3_1", "lesson_b1_8_3", "multiple_choice", "Cụm 'Go straight' nghĩa là gì?", "Cụm 'Go straight' nghĩa là gì?", listOf("Đi thẳng", "Rẽ trái", "Rẽ phải", "Dừng lại"), "Đi thẳng", "'Go straight' là đi thẳng.", 2, 1),
        Quiz("q_b1_8_3_2", "lesson_b1_8_3", "multiple_choice", "Cụm 'Turn left' nghĩa là gì?", "Cụm 'Turn left' nghĩa là gì?", listOf("Rẽ trái", "Rẽ phải", "Đi qua", "Băng qua"), "Rẽ trái", "'Turn left' là rẽ trái.", 2, 2),
        Quiz("q_b1_8_3_3", "lesson_b1_8_3", "multiple_choice", "Cụm 'Turn right' nghĩa là gì?", "Cụm 'Turn right' nghĩa là gì?", listOf("Rẽ phải", "Rẽ trái", "Đi thẳng", "Quay đầu"), "Rẽ phải", "'Turn right' là rẽ phải.", 2, 3),
        Quiz("q_b1_8_3_4", "lesson_b1_8_3", "multiple_choice", "Động từ 'Cross' nghĩa là gì?", "Động từ 'Cross' nghĩa là gì?", listOf("Băng qua", "Rẽ vào", "Dừng ở", "Đi dọc theo"), "Băng qua", "'Cross the street' là băng qua đường.", 2, 4),
        Quiz("q_b1_8_3_5", "lesson_b1_8_3", "multiple_choice", "Cụm 'Traffic lights' nghĩa là gì?", "Cụm 'Traffic lights' nghĩa là gì?", listOf("Đèn giao thông", "Biển báo", "Vỉa hè", "Bùng binh"), "Đèn giao thông", "'Traffic lights' là đèn giao thông.", 2, 5),
        Quiz("q_b1_8_3_6", "lesson_b1_8_3", "multiple_choice", "Từ 'Intersection' nghĩa là gì?", "Từ 'Intersection' nghĩa là gì?", listOf("Ngã tư, giao lộ", "Dãy nhà", "Cây cầu", "Bãi đỗ xe"), "Ngã tư, giao lộ", "'Intersection' là nơi hai đường giao nhau (ngã tư).", 2, 6),
        Quiz("q_b1_8_3_7", "lesson_b1_8_3", "multiple_choice", "Cụm 'Go past' có nghĩa là gì?", "Cụm 'Go past' có nghĩa là gì?", listOf("Đi ngang qua", "Rẽ trái tại", "Đứng chờ ở", "Quay lại"), "Đi ngang qua", "'Go past' là đi vượt qua/ngang qua địa điểm nào đó.", 2, 7),
        Quiz("q_b1_8_3_8", "lesson_b1_8_3", "multiple_choice", "Từ 'Block' khi chỉ đường nghĩa là gì?", "Từ 'Block' khi chỉ đường nghĩa là gì?", listOf("Dãy nhà / khu nhà", "Ngọn đèn", "Cây cầu", "Con hẻm"), "Dãy nhà / khu nhà", "'two blocks' nghĩa là hai dãy nhà.", 2, 8),
        Quiz("q_b1_8_3_9", "lesson_b1_8_3", "multiple_choice", "Chọn câu chỉ đường đúng ngữ pháp:", "Chọn câu chỉ đường đúng ngữ pháp:", listOf("Turn left at the traffic lights.", "Turning left at the traffic lights.", "You turning left at the lights.", "To turn left at traffic lights."), "Turn left at the traffic lights.", "Câu mệnh lệnh dùng động từ nguyên mẫu đứng đầu câu.", 2, 9),
        Quiz("q_b1_8_3_10", "lesson_b1_8_3", "multiple_choice", "Điền giới từ: 'The bank will be ___ your left.'", "Điền giới từ: 'The bank will be ___ your left.'", listOf("on", "in", "at", "to"), "on", "Cụm cố định: 'on your left / on your right'.", 2, 10),
        Quiz("q_b1_8_3_11", "lesson_b1_8_3", "multiple_choice", "Điền từ: '___ the street carefully.' (Băng qua)", "Điền từ: '___ the street carefully.' (Băng qua)", listOf("Cross", "Turn", "Past", "Right"), "Cross", "'Cross the street' nghĩa là sang đường.", 2, 11),
        Quiz("q_b1_8_3_12", "lesson_b1_8_3", "multiple_choice", "Điền từ: 'Walk past three ___.' (dãy nhà)", "Điền từ: 'Walk past three ___.' (dãy nhà)", listOf("blocks", "lights", "lefts", "straights"), "blocks", "'three blocks' là ba dãy nhà.", 2, 12),
        Quiz("q_b1_8_3_13", "lesson_b1_8_3", "multiple_choice", "Dịch câu: 'Rẽ phải ở ngã tư tiếp theo.'", "Dịch câu: 'Rẽ phải ở ngã tư tiếp theo.'", listOf("Turn right at the next intersection.", "Turn left at the traffic lights.", "Go straight ahead for two blocks.", "Go past the post office."), "Turn right at the next intersection.", "'next intersection' là ngã tư tiếp theo.", 2, 13),
        Quiz("q_b1_8_3_14", "lesson_b1_8_3", "multiple_choice", "Dịch câu: 'Bạn sẽ thấy công viên ở bên phải.'", "Dịch câu: 'Bạn sẽ thấy công viên ở bên phải.'", listOf("You will see the park on your right.", "The bank will be on your left.", "Stop at the red traffic lights.", "Walk past three blocks."), "You will see the park on your right.", "'on your right' là ở phía bên phải bạn.", 2, 14),
        Quiz("q_b1_8_3_15", "lesson_b1_8_3", "multiple_choice", "Khi thấy đèn giao thông màu đỏ, câu chỉ dẫn nào đúng?", "Khi thấy đèn giao thông màu đỏ, câu chỉ dẫn nào đúng?", listOf("Stop at the red traffic lights.", "Cross the street fast.", "Turn right without looking.", "Go past the intersection."), "Stop at the red traffic lights.", "Đèn đỏ phải dừng lại (stop).", 2, 15)
    )
}
