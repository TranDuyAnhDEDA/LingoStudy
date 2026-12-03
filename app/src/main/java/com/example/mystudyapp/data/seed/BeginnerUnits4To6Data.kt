package com.example.mystudyapp.data.seed

import com.example.mystudyapp.data.model.Grammar
import com.example.mystudyapp.data.model.Listening
import com.example.mystudyapp.data.model.Pronunciation
import com.example.mystudyapp.data.model.Quiz
import com.example.mystudyapp.data.model.Vocabulary

object BeginnerUnits4To6Data {

    val vocabularies: List<Vocabulary> = listOf(
        // lesson_b1_4_1: Telling Time & Days
        Vocabulary("v_b1_4_1_1", "lesson_b1_4_1", "O'clock", "giờ đúng", "giờ đúng", "adverb", "It is seven o'clock now.", "Bây giờ là bảy giờ đúng.", "Bây giờ là bảy giờ đúng.", "", "/əˈklɑːk/", 1),
        Vocabulary("v_b1_4_1_2", "lesson_b1_4_1", "Half past", "giờ rưỡi", "giờ rưỡi", "phrase", "The class starts at half past eight.", "Lớp học bắt đầu lúc tám giờ rưỡi.", "Lớp học bắt đầu lúc tám giờ rưỡi.", "", "/hæf pæst/", 2),
        Vocabulary("v_b1_4_1_3", "lesson_b1_4_1", "Quarter", "mười lăm phút (1/4 giờ)", "mười lăm phút (1/4 giờ)", "noun", "It is a quarter past nine.", "Bây giờ là chín giờ mười lăm.", "Bây giờ là chín giờ mười lăm.", "", "/ˈkwɔːrtər/", 3),
        Vocabulary("v_b1_4_1_4", "lesson_b1_4_1", "Minute", "phút", "phút", "noun", "Wait five minutes, please.", "Xin vui lòng đợi năm phút.", "Xin vui lòng đợi năm phút.", "", "/ˈmɪnɪt/", 4),
        Vocabulary("v_b1_4_1_5", "lesson_b1_4_1", "Monday", "thứ Hai", "thứ Hai", "noun", "We have an English class on Monday.", "Chúng tôi có tiết tiếng Anh vào thứ Hai.", "Chúng tôi có tiết tiếng Anh vào thứ Hai.", "", "/ˈmʌndeɪ/", 5),
        Vocabulary("v_b1_4_1_6", "lesson_b1_4_1", "Wednesday", "thứ Tư", "thứ Tư", "noun", "I go swimming on Wednesday.", "Tôi đi bơi vào thứ Tư.", "Tôi đi bơi vào thứ Tư.", "", "/ˈwenzdeɪ/", 6),
        Vocabulary("v_b1_4_1_7", "lesson_b1_4_1", "Friday", "thứ Sáu", "thứ Sáu", "noun", "Friday is my favorite workday.", "Thứ Sáu là ngày làm việc yêu thích của tôi.", "Thứ Sáu là ngày làm việc yêu thích của tôi.", "", "/ˈfraɪdeɪ/", 7),
        Vocabulary("v_b1_4_1_8", "lesson_b1_4_1", "Weekend", "cuối tuần", "cuối tuần", "noun", "I relax with family on the weekend.", "Tôi thư giãn cùng gia đình vào cuối tuần.", "Tôi thư giãn cùng gia đình vào cuối tuần.", "", "/ˈwiːkend/", 8),
        Vocabulary("v_b1_4_1_9", "lesson_b1_4_1", "Early", "sớm", "sớm", "adverb", "I always arrive early.", "Tôi luôn đến sớm.", "Tôi luôn đến sớm.", "", "/ˈɜːrli/", 9),
        Vocabulary("v_b1_4_1_10", "lesson_b1_4_1", "Late", "muộn, trễ", "muộn, trễ", "adverb", "Don't be late for school.", "Đừng đi học muộn nhé.", "Đừng đi học muộn nhé.", "", "/leɪt/", 10),

        // lesson_b1_4_2: Morning & Evening Habits
        Vocabulary("v_b1_4_2_1", "lesson_b1_4_2", "Wake up", "thức dậy", "thức dậy", "phrase", "I wake up at six o'clock.", "Tôi thức dậy lúc sáu giờ.", "Tôi thức dậy lúc sáu giờ.", "", "/weɪk ʌp/", 1),
        Vocabulary("v_b1_4_2_2", "lesson_b1_4_2", "Brush teeth", "đánh răng", "đánh răng", "phrase", "I brush my teeth after breakfast.", "Tôi đánh răng sau bữa sáng.", "Tôi đánh răng sau bữa sáng.", "", "/brʌʃ tiːθ/", 2),
        Vocabulary("v_b1_4_2_3", "lesson_b1_4_2", "Take a shower", "tắm vòi sen", "tắm vòi sen", "phrase", "He takes a shower every morning.", "Anh ấy tắm vòi sen mỗi sáng.", "Anh ấy tắm vòi sen mỗi sáng.", "", "/teɪk ə ˈʃaʊər/", 3),
        Vocabulary("v_b1_4_2_4", "lesson_b1_4_2", "Have breakfast", "ăn sáng", "ăn sáng", "phrase", "We have breakfast at seven.", "Chúng tôi ăn sáng lúc bảy giờ.", "Chúng tôi ăn sáng lúc bảy giờ.", "", "/hæv ˈbrekfəst/", 4),
        Vocabulary("v_b1_4_2_5", "lesson_b1_4_2", "Go to work", "đi làm", "đi làm", "phrase", "She goes to work by bus.", "Cô ấy đi làm bằng xe buýt.", "Cô ấy đi làm bằng xe buýt.", "", "/ɡoʊ tuː wɜːrk/", 5),
        Vocabulary("v_b1_4_2_6", "lesson_b1_4_2", "Have lunch", "ăn trưa", "ăn trưa", "phrase", "I have lunch at noon.", "Tôi ăn trưa lúc mười hai giờ trưa.", "Tôi ăn trưa lúc mười hai giờ trưa.", "", "/hæv lʌntʃ/", 6),
        Vocabulary("v_b1_4_2_7", "lesson_b1_4_2", "Go home", "về nhà", "về nhà", "phrase", "I go home at five thirty.", "Tôi về nhà lúc năm giờ rưỡi.", "Tôi về nhà lúc năm giờ rưỡi.", "", "/ɡoʊ hoʊm/", 7),
        Vocabulary("v_b1_4_2_8", "lesson_b1_4_2", "Cook dinner", "nấu bữa tối", "nấu bữa tối", "phrase", "My mother cooks dinner at six.", "Mẹ tôi nấu bữa tối lúc sáu giờ.", "Mẹ tôi nấu bữa tối lúc sáu giờ.", "", "/kʊk ˈdɪnər/", 8),
        Vocabulary("v_b1_4_2_9", "lesson_b1_4_2", "Watch TV", "xem tivi", "xem tivi", "phrase", "They watch TV together in the evening.", "Họ xem tivi cùng nhau vào buổi tối.", "Họ xem tivi cùng nhau vào buổi tối.", "", "/wɑːtʃ ˌtiːˈviː/", 9),
        Vocabulary("v_b1_4_2_10", "lesson_b1_4_2", "Go to bed", "đi ngủ", "đi ngủ", "phrase", "I go to bed at ten thirty.", "Tôi đi ngủ lúc mười giờ rưỡi.", "Tôi đi ngủ lúc mười giờ rưỡi.", "", "/ɡoʊ tuː bed/", 10),

        // lesson_b1_4_3: Schedules & Frequency
        Vocabulary("v_b1_4_3_1", "lesson_b1_4_3", "Always", "luôn luôn", "luôn luôn", "adverb", "I always drink water in the morning.", "Tôi luôn uống nước vào buổi sáng.", "Tôi luôn uống nước vào buổi sáng.", "", "/ˈɔːlweɪz/", 1),
        Vocabulary("v_b1_4_3_2", "lesson_b1_4_3", "Usually", "thường xuyên", "thường xuyên", "adverb", "She usually walks to school.", "Cô ấy thường đi bộ đến trường.", "Cô ấy thường đi bộ đến trường.", "", "/ˈjuːʒuəli/", 2),
        Vocabulary("v_b1_4_3_3", "lesson_b1_4_3", "Often", "hay, thường", "hay, thường", "adverb", "We often study at the library.", "Chúng tôi hay học ở thư viện.", "Chúng tôi hay học ở thư viện.", "", "/ˈɔːfn/", 3),
        Vocabulary("v_b1_4_3_4", "lesson_b1_4_3", "Sometimes", "thỉnh thoảng", "thỉnh thoảng", "adverb", "Sometimes I eat out with friends.", "Thỉnh thoảng tôi đi ăn ngoài với bạn bè.", "Thỉnh thoảng tôi đi ăn ngoài với bạn bè.", "", "/ˈsʌmtaɪmz/", 4),
        Vocabulary("v_b1_4_3_5", "lesson_b1_4_3", "Rarely", "hiếm khi", "hiếm khi", "adverb", "He rarely drinks coffee at night.", "Anh ấy hiếm khi uống cà phê vào ban đêm.", "Anh ấy hiếm khi uống cà phê vào ban đêm.", "", "/ˈrerli/", 5),
        Vocabulary("v_b1_4_3_6", "lesson_b1_4_3", "Never", "không bao giờ", "không bao giờ", "adverb", "I never skip breakfast.", "Tôi không bao giờ bỏ bữa sáng.", "Tôi không bao giờ bỏ bữa sáng.", "", "/ˈnevər/", 6),
        Vocabulary("v_b1_4_3_7", "lesson_b1_4_3", "Schedule", "lịch trình", "lịch trình", "noun", "My schedule is very full today.", "Lịch trình của tôi hôm nay rất kín.", "Lịch trình của tôi hôm nay rất kín.", "", "/ˈskedʒuːl/", 7),
        Vocabulary("v_b1_4_3_8", "lesson_b1_4_3", "Every day", "mỗi ngày", "mỗi ngày", "phrase", "I practice English every day.", "Tôi luyện tập tiếng Anh mỗi ngày.", "Tôi luyện tập tiếng Anh mỗi ngày.", "", "/ˈevri deɪ/", 8),
        Vocabulary("v_b1_4_3_9", "lesson_b1_4_3", "Once a week", "một lần một tuần", "một lần một tuần", "phrase", "We clean the house once a week.", "Chúng tôi dọn nhà một lần một tuần.", "Chúng tôi dọn nhà một lần một tuần.", "", "/wʌns ə wiːk/", 9),
        Vocabulary("v_b1_4_3_10", "lesson_b1_4_3", "Exercise", "tập thể dục", "tập thể dục", "verb", "He exercises three times a week.", "Anh ấy tập thể dục ba lần một tuần.", "Anh ấy tập thể dục ba lần một tuần.", "", "/ˈeksərsaɪz/", 10),

        // lesson_b1_5_1: Food & Drink Basics
        Vocabulary("v_b1_5_1_1", "lesson_b1_5_1", "Rice", "cơm, gạo", "cơm, gạo", "noun", "Vietnamese people eat rice every day.", "Người Việt Nam ăn cơm mỗi ngày.", "Người Việt Nam ăn cơm mỗi ngày.", "", "/raɪs/", 1),
        Vocabulary("v_b1_5_1_2", "lesson_b1_5_1", "Bread", "bánh mì", "bánh mì", "noun", "I buy fresh bread every morning.", "Tôi mua bánh mì tươi mỗi sáng.", "Tôi mua bánh mì tươi mỗi sáng.", "", "/bred/", 2),
        Vocabulary("v_b1_5_1_3", "lesson_b1_5_1", "Noodles", "mì, phở, bún", "mì, phở, bún", "noun", "Beef noodles are delicious.", "Phở bò rất ngon.", "Phở bò rất ngon.", "", "/ˈnuːdlz/", 3),
        Vocabulary("v_b1_5_1_4", "lesson_b1_5_1", "Chicken", "thịt gà", "thịt gà", "noun", "We have roast chicken for dinner.", "Chúng tôi ăn gà quay cho bữa tối.", "Chúng tôi ăn gà quay cho bữa tối.", "", "/ˈtʃɪkɪn/", 4),
        Vocabulary("v_b1_5_1_5", "lesson_b1_5_1", "Fish", "cá", "cá", "noun", "Fresh fish is good for health.", "Cá tươi rất tốt cho sức khỏe.", "Cá tươi rất tốt cho sức khỏe.", "", "/fɪʃ/", 5),
        Vocabulary("v_b1_5_1_6", "lesson_b1_5_1", "Vegetables", "rau củ", "rau củ", "noun", "Eat more green vegetables.", "Hãy ăn nhiều rau xanh hơn.", "Hãy ăn nhiều rau xanh hơn.", "", "/ˈvedʒtəblz/", 6),
        Vocabulary("v_b1_5_1_7", "lesson_b1_5_1", "Fruit", "trái cây", "trái cây", "noun", "Oranges and apples are healthy fruit.", "Cam và táo là những loại trái cây tốt cho sức khỏe.", "Cam và táo là những loại trái cây tốt cho sức khỏe.", "", "/fruːt/", 7),
        Vocabulary("v_b1_5_1_8", "lesson_b1_5_1", "Water", "nước lọc", "nước lọc", "noun", "Please drink enough water.", "Hãy uống đủ nước nhé.", "Hãy uống đủ nước nhé.", "", "/ˈwɔːtər/", 8),
        Vocabulary("v_b1_5_1_9", "lesson_b1_5_1", "Coffee", "cà phê", "cà phê", "noun", "I drink a cup of coffee at work.", "Tôi uống một ly cà phê ở chỗ làm.", "Tôi uống một ly cà phê ở chỗ làm.", "", "/ˈkɔːfi/", 9),
        Vocabulary("v_b1_5_1_10", "lesson_b1_5_1", "Juice", "nước ép", "nước ép", "noun", "She likes fresh orange juice.", "Cô ấy thích nước cam ép tươi.", "Cô ấy thích nước cam ép tươi.", "", "/dʒuːs/", 10),

        // lesson_b1_5_2: Ordering at a Cafe
        Vocabulary("v_b1_5_2_1", "lesson_b1_5_2", "Menu", "thực đơn", "thực đơn", "noun", "Could I see the menu, please?", "Cho tôi xem thực đơn được không?", "Cho tôi xem thực đơn được không?", "", "/ˈmenjuː/", 1),
        Vocabulary("v_b1_5_2_2", "lesson_b1_5_2", "Order", "gọi món", "gọi món", "verb", "Are you ready to order?", "Quý khách đã sẵn sàng gọi món chưa?", "Quý khách đã sẵn sàng gọi món chưa?", "", "/ˈɔːrdər/", 2),
        Vocabulary("v_b1_5_2_3", "lesson_b1_5_2", "Waiter", "nhân viên phục vụ", "nhân viên phục vụ", "noun", "The waiter is very polite.", "Nhân viên phục vụ rất lịch sự.", "Nhân viên phục vụ rất lịch sự.", "", "/ˈweɪtər/", 3),
        Vocabulary("v_b1_5_2_4", "lesson_b1_5_2", "I'd like", "tôi muốn (lịch sự)", "tôi muốn (lịch sự)", "phrase", "I'd like an iced coffee, please.", "Cho tôi một ly cà phê đá nhé.", "Cho tôi một ly cà phê đá nhé.", "", "/aɪd laɪk/", 4),
        Vocabulary("v_b1_5_2_5", "lesson_b1_5_2", "Iced", "có đá", "có đá", "adjective", "Do you want hot or iced tea?", "Bạn muốn trà nóng hay trà đá?", "Bạn muốn trà nóng hay trà đá?", "", "/aɪst/", 5),
        Vocabulary("v_b1_5_2_6", "lesson_b1_5_2", "Less sugar", "ít đường", "ít đường", "phrase", "Can I have milk tea with less sugar?", "Cho tôi trà sữa ít đường được không?", "Cho tôi trà sữa ít đường được không?", "", "/les ˈʃʊɡər/", 6),
        Vocabulary("v_b1_5_2_7", "lesson_b1_5_2", "Take away", "mang đi", "mang đi", "phrase", "Is it for here or to take away?", "Bạn dùng tại quán hay mang đi?", "Bạn dùng tại quán hay mang đi?", "", "/teɪk əˈweɪ/", 7),
        Vocabulary("v_b1_5_2_8", "lesson_b1_5_2", "Bill", "hóa đơn", "hóa đơn", "noun", "Could we have the bill, please?", "Cho chúng tôi xin hóa đơn nhé?", "Cho chúng tôi xin hóa đơn nhé?", "", "/bɪl/", 8),
        Vocabulary("v_b1_5_2_9", "lesson_b1_5_2", "Delicious", "ngon miệng", "ngon miệng", "adjective", "This cake is really delicious.", "Chiếc bánh này thật sự rất ngon.", "Chiếc bánh này thật sự rất ngon.", "", "/dɪˈlɪʃəs/", 9),
        Vocabulary("v_b1_5_2_10", "lesson_b1_5_2", "Table", "cái bàn", "cái bàn", "noun", "A table for two, please.", "Cho tôi một bàn hai người nhé.", "Cho tôi một bàn hai người nhé.", "", "/ˈteɪbl/", 10),

        // lesson_b1_5_3: Likes & Preferences
        Vocabulary("v_b1_5_3_1", "lesson_b1_5_3", "Like", "thích", "thích", "verb", "I like green tea.", "Tôi thích trà xanh.", "Tôi thích trà xanh.", "", "/laɪk/", 1),
        Vocabulary("v_b1_5_3_2", "lesson_b1_5_3", "Love", "yêu thích", "yêu thích", "verb", "I love eating seafood.", "Tôi rất thích ăn hải sản.", "Tôi rất thích ăn hải sản.", "", "/lʌv/", 2),
        Vocabulary("v_b1_5_3_3", "lesson_b1_5_3", "Prefer", "thích hơn", "thích hơn", "verb", "I prefer tea to coffee.", "Tôi thích trà hơn cà phê.", "Tôi thích trà hơn cà phê.", "", "/prɪˈfɜːr/", 3),
        Vocabulary("v_b1_5_3_4", "lesson_b1_5_3", "Dislike", "không thích", "không thích", "verb", "I dislike very spicy food.", "Tôi không thích đồ ăn quá cay.", "Tôi không thích đồ ăn quá cay.", "", "/dɪsˈlaɪk/", 4),
        Vocabulary("v_b1_5_3_5", "lesson_b1_5_3", "Sweet", "ngọt", "ngọt", "adjective", "This mango is very sweet.", "Quả xoài này rất ngọt.", "Quả xoài này rất ngọt.", "", "/swiːt/", 5),
        Vocabulary("v_b1_5_3_6", "lesson_b1_5_3", "Spicy", "cay", "cay", "adjective", "Thai food is often spicy.", "Đồ ăn Thái thường cay.", "Đồ ăn Thái thường cay.", "", "/ˈspaɪsi/", 6),
        Vocabulary("v_b1_5_3_7", "lesson_b1_5_3", "Salty", "mặn", "mặn", "adjective", "The soup is a little salty.", "Món súp hơi mặn một chút.", "Món súp hơi mặn một chút.", "", "/ˈsɔːlti/", 7),
        Vocabulary("v_b1_5_3_8", "lesson_b1_5_3", "Sour", "chua", "chua", "adjective", "Lemons taste sour.", "Chanh có vị chua.", "Chanh có vị chua.", "", "/ˈsaʊər/", 8),
        Vocabulary("v_b1_5_3_9", "lesson_b1_5_3", "Favorite", "yêu thích nhất", "yêu thích nhất", "adjective", "Pho is my favorite dish.", "Phở là món ăn yêu thích nhất của tôi.", "Phở là món ăn yêu thích nhất của tôi.", "", "/ˈfeɪvərɪt/", 9),
        Vocabulary("v_b1_5_3_10", "lesson_b1_5_3", "Hungry", "đói bụng", "đói bụng", "adjective", "I am hungry. Let's eat!", "Tôi đói rồi. Đi ăn thôi!", "Tôi đói rồi. Đi ăn thôi!", "", "/ˈhʌŋɡri/", 10),

        // lesson_b1_6_1: Clothes & Colors
        Vocabulary("v_b1_6_1_1", "lesson_b1_6_1", "Shirt", "áo sơ mi", "áo sơ mi", "noun", "He wears a white shirt to work.", "Anh ấy mặc áo sơ mi trắng đi làm.", "Anh ấy mặc áo sơ mi trắng đi làm.", "", "/ʃɜːrt/", 1),
        Vocabulary("v_b1_6_1_2", "lesson_b1_6_1", "T-shirt", "áo thun", "áo thun", "noun", "This blue T-shirt is soft.", "Chiếc áo thun xanh dương này rất mềm.", "Chiếc áo thun xanh dương này rất mềm.", "", "/ˈtiː ʃɜːrt/", 2),
        Vocabulary("v_b1_6_1_3", "lesson_b1_6_1", "Jeans", "quần jean", "quần jean", "noun", "I wear jeans on weekends.", "Tôi mặc quần jean vào cuối tuần.", "Tôi mặc quần jean vào cuối tuần.", "", "/dʒiːnz/", 3),
        Vocabulary("v_b1_6_1_4", "lesson_b1_6_1", "Dress", "váy liền", "váy liền", "noun", "She bought a red dress.", "Cô ấy đã mua một chiếc váy đỏ.", "Cô ấy đã mua một chiếc váy đỏ.", "", "/dres/", 4),
        Vocabulary("v_b1_6_1_5", "lesson_b1_6_1", "Jacket", "áo khoác", "áo khoác", "noun", "Put on your jacket, it is cold.", "Mặc áo khoác vào đi, trời lạnh đấy.", "Mặc áo khoác vào đi, trời lạnh đấy.", "", "/ˈdʒækɪt/", 5),
        Vocabulary("v_b1_6_1_6", "lesson_b1_6_1", "Shoes", "giày", "giày", "noun", "My black shoes are comfortable.", "Đôi giày đen của tôi rất êm.", "Đôi giày đen của tôi rất êm.", "", "/ʃuːz/", 6),
        Vocabulary("v_b1_6_1_7", "lesson_b1_6_1", "Hat", "mũ, nón", "mũ, nón", "noun", "Wear a hat in the sun.", "Hãy đội mũ khi ra nắng.", "Hãy đội mũ khi ra nắng.", "", "/hæt/", 7),
        Vocabulary("v_b1_6_1_8", "lesson_b1_6_1", "Wear", "mặc, đội, mang", "mặc, đội, mang", "verb", "What do you wear to school?", "Bạn mặc gì khi đi học?", "Bạn mặc gì khi đi học?", "", "/wer/", 8),
        Vocabulary("v_b1_6_1_9", "lesson_b1_6_1", "Light", "sáng màu, nhạt", "sáng màu, nhạt", "adjective", "I like light blue colors.", "Tôi thích màu xanh dương nhạt.", "Tôi thích màu xanh dương nhạt.", "", "/laɪt/", 9),
        Vocabulary("v_b1_6_1_10", "lesson_b1_6_1", "Dark", "tối màu, đậm", "tối màu, đậm", "adjective", "He prefers dark green jackets.", "Anh ấy thích áo khoác xanh lá đậm hơn.", "Anh ấy thích áo khoác xanh lá đậm hơn.", "", "/dɑːrk/", 10),

        // lesson_b1_6_2: Asking 'How Much Is This?'
        Vocabulary("v_b1_6_2_1", "lesson_b1_6_2", "Price", "giá cả", "giá cả", "noun", "The price of this bag is fair.", "Giá của chiếc túi này hợp lý.", "Giá của chiếc túi này hợp lý.", "", "/praɪs/", 1),
        Vocabulary("v_b1_6_2_2", "lesson_b1_6_2", "How much", "bao nhiêu tiền", "bao nhiêu tiền", "phrase", "How much is this shirt?", "Chiếc áo sơ mi này bao nhiêu tiền?", "Chiếc áo sơ mi này bao nhiêu tiền?", "", "/haʊ mʌtʃ/", 2),
        Vocabulary("v_b1_6_2_3", "lesson_b1_6_2", "Cheap", "rẻ", "rẻ", "adjective", "These socks are very cheap.", "Những đôi tất này rất rẻ.", "Những đôi tất này rất rẻ.", "", "/tʃiːp/", 3),
        Vocabulary("v_b1_6_2_4", "lesson_b1_6_2", "Expensive", "đắt tiền", "đắt tiền", "adjective", "That watch is too expensive.", "Chiếc đồng hồ đó đắt quá.", "Chiếc đồng hồ đó đắt quá.", "", "/ɪkˈspensɪv/", 4),
        Vocabulary("v_b1_6_2_5", "lesson_b1_6_2", "Discount", "giảm giá", "giảm giá", "noun", "There is a twenty percent discount today.", "Hôm nay đang có giảm giá hai mươi phần trăm.", "Hôm nay đang có giảm giá hai mươi phần trăm.", "", "/ˈdɪskaʊnt/", 5),
        Vocabulary("v_b1_6_2_6", "lesson_b1_6_2", "Sale", "đợt giảm giá", "đợt giảm giá", "noun", "These shoes are on sale.", "Đôi giày này đang được giảm giá.", "Đôi giày này đang được giảm giá.", "", "/seɪl/", 6),
        Vocabulary("v_b1_6_2_7", "lesson_b1_6_2", "Cost", "có giá là", "có giá là", "verb", "How much does it cost?", "Cái này có giá bao nhiêu?", "Cái này có giá bao nhiêu?", "", "/kɔːst/", 7),
        Vocabulary("v_b1_6_2_8", "lesson_b1_6_2", "Dollar", "đô la", "đô la", "noun", "This hat costs ten dollars.", "Chiếc mũ này giá mười đô la.", "Chiếc mũ này giá mười đô la.", "", "/ˈdɑːlər/", 8),
        Vocabulary("v_b1_6_2_9", "lesson_b1_6_2", "Customer", "khách hàng", "khách hàng", "noun", "The store helps every customer kindly.", "Cửa hàng hỗ trợ mọi khách hàng rất nhiệt tình.", "Cửa hàng hỗ trợ mọi khách hàng rất nhiệt tình.", "", "/ˈkʌstəmər/", 9),
        Vocabulary("v_b1_6_2_10", "lesson_b1_6_2", "Buy", "mua", "mua", "verb", "I want to buy a new coat.", "Tôi muốn mua một chiếc áo khoác mới.", "Tôi muốn mua một chiếc áo khoác mới.", "", "/baɪ/", 10),

        // lesson_b1_6_3: Paying & Sizes
        Vocabulary("v_b1_6_3_1", "lesson_b1_6_3", "Size", "kích cỡ", "kích cỡ", "noun", "What size do you wear?", "Bạn mặc cỡ nào?", "Bạn mặc cỡ nào?", "", "/saɪz/", 1),
        Vocabulary("v_b1_6_3_2", "lesson_b1_6_3", "Small", "nhỏ (cỡ S)", "nhỏ (cỡ S)", "adjective", "Do you have this in small?", "Bạn có cái này cỡ nhỏ không?", "Bạn có cái này cỡ nhỏ không?", "", "/smɔːl/", 2),
        Vocabulary("v_b1_6_3_3", "lesson_b1_6_3", "Medium", "vừa (cỡ M)", "vừa (cỡ M)", "adjective", "I usually wear medium.", "Tôi thường mặc cỡ vừa.", "Tôi thường mặc cỡ vừa.", "", "/ˈmiːdiəm/", 3),
        Vocabulary("v_b1_6_3_4", "lesson_b1_6_3", "Large", "lớn (cỡ L)", "lớn (cỡ L)", "adjective", "This jacket is too large for me.", "Chiếc áo khoác này hơi rộng so với tôi.", "Chiếc áo khoác này hơi rộng so với tôi.", "", "/lɑːrdʒ/", 4),
        Vocabulary("v_b1_6_3_5", "lesson_b1_6_3", "Try on", "mặc thử", "mặc thử", "phrase", "Can I try on these jeans?", "Tôi mặc thử chiếc quần jean này được không?", "Tôi mặc thử chiếc quần jean này được không?", "", "/traɪ ɑːn/", 5),
        Vocabulary("v_b1_6_3_6", "lesson_b1_6_3", "Fit", "vừa vặn", "vừa vặn", "verb", "The shirt fits me very well.", "Chiếc áo sơ mi vừa vặn với tôi.", "Chiếc áo sơ mi vừa vặn với tôi.", "", "/fɪt/", 6),
        Vocabulary("v_b1_6_3_7", "lesson_b1_6_3", "Pay", "thanh toán, trả tiền", "thanh toán, trả tiền", "verb", "Where can I pay for this?", "Tôi có thể thanh toán món này ở đâu?", "Tôi có thể thanh toán món này ở đâu?", "", "/peɪ/", 7),
        Vocabulary("v_b1_6_3_8", "lesson_b1_6_3", "Cash", "tiền mặt", "tiền mặt", "noun", "I will pay in cash.", "Tôi sẽ trả bằng tiền mặt.", "Tôi sẽ trả bằng tiền mặt.", "", "/kæʃ/", 8),
        Vocabulary("v_b1_6_3_9", "lesson_b1_6_3", "Credit card", "thẻ tín dụng", "thẻ tín dụng", "noun", "Do you accept credit cards?", "Quán có nhận thẻ tín dụng không?", "Quán có nhận thẻ tín dụng không?", "", "/ˈkredɪt kɑːrd/", 9),
        Vocabulary("v_b1_6_3_10", "lesson_b1_6_3", "Receipt", "biên lai, hóa đơn", "biên lai, hóa đơn", "noun", "Here is your receipt, thank you!", "Đây là hóa đơn của quý khách, cảm ơn!", "Đây là hóa đơn của quý khách, cảm ơn!", "", "/rɪˈsiːt/", 10)
    )

    val grammars: List<Grammar> = listOf(
        Grammar(
            id = "g_b1_4_1_1",
            lessonId = "lesson_b1_4_1",
            title = "Telling Time & Prepositions of Time",
            titleVi = "Cách nói giờ và Giới từ chỉ thời gian (at / on)",
            explanation = "Learn how to tell time and pair prepositions with hours and days.",
            explanationVi = "1. HỎI VÀ NÓI GIỜ:\n- What time is it? -> It is + [giờ] + o'clock. (VD: It is 7 o'clock.)\n- Giờ rưỡi: half past + [giờ] (VD: half past eight = 8:30).\n- Giờ hơn 15 phút: a quarter past + [giờ].\n\n2. GIỚI TỪ THỜI GIAN:\n- 'at' + giờ cụ thể: at 7 o'clock, at half past eight.\n- 'on' + thứ trong tuần / ngày cụ thể: on Monday, on Friday, on the weekend.",
            examples = listOf("It is seven o'clock now.", "The class starts at half past eight.", "I go swimming on Wednesday."),
            examplesVi = listOf("Bây giờ là bảy giờ đúng.", "Lớp học bắt đầu lúc tám giờ rưỡi.", "Tôi đi bơi vào thứ Tư."),
            order = 1
        ),
        Grammar(
            id = "g_b1_4_2_1",
            lessonId = "lesson_b1_4_2",
            title = "Simple Present Tense for Daily Routines",
            titleVi = "Thì Hiện tại đơn cho thói quen hằng ngày",
            explanation = "Use the Simple Present to talk about regular daily actions.",
            explanationVi = "1. CẤU TRÚC KHẲNG ĐỊNH:\n- I / You / We / They + V nguyên mẫu: I wake up at 6.\n- He / She / It + V-s/es: He takes a shower. She goes to work.\n\n2. QUY TẮC THÊM -ES:\n- Động từ tận cùng bằng o, s, ch, sh, x thêm -es: go -> goes, brush -> brushes, watch -> watches.\n- Động từ have -> has.",
            examples = listOf("I wake up at six o'clock.", "She goes to work by bus.", "My mother cooks dinner at six."),
            examplesVi = listOf("Tôi thức dậy lúc sáu giờ.", "Cô ấy đi làm bằng xe buýt.", "Mẹ tôi nấu bữa tối lúc sáu giờ."),
            order = 1
        ),
        Grammar(
            id = "g_b1_4_3_1",
            lessonId = "lesson_b1_4_3",
            title = "Adverbs of Frequency",
            titleVi = "Trạng từ chỉ tần suất (Always, Usually, Never)",
            explanation = "Place frequency adverbs correctly before main verbs or after 'to be'.",
            explanationVi = "1. MỨC ĐỘ TẦN SUẤT:\n- always (100%) > usually (80%) > often (60%) > sometimes (40%) > rarely (15%) > never (0%).\n\n2. VỊ TRÍ TRONG CÂU:\n- Đứng TRƯỚC động từ thường: I always drink water. He rarely drinks coffee.\n- Đứng SAU động từ 'to be': She is always early.\n\n3. CỤM TỪ CHỈ TẦN SUẤT:\n- every day, once a week, three times a week thường đặt ở cuối câu.",
            examples = listOf("I always drink water in the morning.", "She is usually on time.", "He exercises three times a week."),
            examplesVi = listOf("Tôi luôn uống nước vào buổi sáng.", "Cô ấy thường đúng giờ.", "Anh ấy tập thể dục ba lần một tuần."),
            order = 1
        ),
        Grammar(
            id = "g_b1_5_1_1",
            lessonId = "lesson_b1_5_1",
            title = "Countable vs. Uncountable Food Nouns",
            titleVi = "Danh từ đếm được và không đếm được với Đồ ăn",
            explanation = "Distinguish countable foods from uncountable foods like rice and water.",
            explanationVi = "1. DANH TỪ KHÔNG ĐẾM ĐƯỢC:\n- rice, bread, water, coffee, juice, chicken (thịt), fish (thịt cá).\n- Không thêm 's', không dùng 'a/an' trực tiếp. Dùng đơn vị đo: a cup of coffee, a glass of water.\n\n2. DANH TỪ ĐẾM ĐƯỢC SỐ NHIỀU:\n- apples, oranges, vegetables, noodles (thường dùng dạng số nhiều).",
            examples = listOf("I drink a cup of coffee.", "We eat rice and vegetables.", "She likes fresh orange juice."),
            examplesVi = listOf("Tôi uống một ly cà phê.", "Chúng tôi ăn cơm và rau củ.", "Cô ấy thích nước cam ép tươi."),
            order = 1
        ),
        Grammar(
            id = "g_b1_5_2_1",
            lessonId = "lesson_b1_5_2",
            title = "Polite Ordering with 'I'd like...' and 'Could I have...'",
            titleVi = "Gọi món lịch sự tại quán ăn, quán Cafe",
            explanation = "Use polite phrases instead of direct commands when ordering.",
            explanationVi = "1. GỌI ĐỒ ĂN / THỨC UỐNG:\n- I'd like + [món], please. (Tôi muốn gọi...)\n- Can I have / Could I have + [món], please? (Cho tôi... được không?)\n\n2. XIN THỰC ĐƠN & HÓA ĐƠN:\n- Could I see the menu, please?\n- Could we have the bill, please?\n\n3. TÙY CHỌN MÓN:\n- with less sugar (ít đường), hot or iced (nóng hay đá), for here or to take away (dùng tại chỗ hay mang đi).",
            examples = listOf("I'd like an iced coffee, please.", "Can I have milk tea with less sugar?", "Could we have the bill, please?"),
            examplesVi = listOf("Cho tôi một ly cà phê đá nhé.", "Cho tôi trà sữa ít đường được không?", "Cho chúng tôi xin hóa đơn nhé?"),
            order = 1
        ),
        Grammar(
            id = "g_b1_5_3_1",
            lessonId = "lesson_b1_5_3",
            title = "Expressing Likes, Dislikes & Preferences",
            titleVi = "Diễn đạt sở thích với Like, Love, Prefer",
            explanation = "Use 'like/love/dislike + Noun/V-ing' and 'prefer A to B'.",
            explanationVi = "1. NÓI VỀ SỞ THÍCH:\n- S + like / love / dislike + Danh từ hoặc V-ing.\n- VD: I love eating seafood. I dislike spicy food.\n\n2. NÓI THÍCH CÁI GÌ HƠN CÁI GÌ:\n- S + prefer + A + to + B.\n- VD: I prefer tea to coffee. (Tôi thích trà hơn cà phê.)",
            examples = listOf("I love eating seafood.", "I prefer tea to coffee.", "Pho is my favorite dish."),
            examplesVi = listOf("Tôi rất thích ăn hải sản.", "Tôi thích trà hơn cà phê.", "Phở là món ăn yêu thích nhất của tôi."),
            order = 1
        ),
        Grammar(
            id = "g_b1_6_1_1",
            lessonId = "lesson_b1_6_1",
            title = "Singular vs. Plural Clothing Items",
            titleVi = "Trang phục số ít và danh từ luôn ở số nhiều",
            explanation = "Note items that come in pairs like jeans and shoes.",
            explanationVi = "1. TRANG PHỤC SỐ ÍT:\n- a shirt, a T-shirt, a dress, a jacket, a hat -> dùng 'is' / 'this'.\n\n2. TRANG PHỤC DẠNG ĐÔI (LUÔN SỐ NHIỀU):\n- jeans (quần jean), shoes (đôi giày), glasses (kính) -> dùng 'are' / 'these'.\n- VD: My black shoes are comfortable.",
            examples = listOf("This blue T-shirt is soft.", "My black shoes are comfortable.", "He prefers dark green jackets."),
            examplesVi = listOf("Chiếc áo thun xanh dương này rất mềm.", "Đôi giày đen của tôi rất êm.", "Anh ấy thích áo khoác xanh lá đậm hơn."),
            order = 1
        ),
        Grammar(
            id = "g_b1_6_2_1",
            lessonId = "lesson_b1_6_2",
            title = "Asking Prices: 'How much is / are...?'",
            titleVi = "Cách hỏi giá: 'How much is / are...?'",
            explanation = "Match 'is/are' or 'does it cost' with singular or plural items.",
            explanationVi = "1. HỎI GIÁ VẬT SỐ ÍT:\n- How much is this shirt? -> It is twenty dollars.\n- How much does it cost? -> It costs ten dollars.\n\n2. HỎI GIÁ VẬT SỐ NHIỀU:\n- How much are these shoes? -> They are thirty dollars.\n\n3. GIẢM GIÁ:\n- on sale (đang giảm giá), a 20% discount (giảm giá 20%).",
            examples = listOf("How much is this shirt?", "How much are these jeans?", "These shoes are on sale."),
            examplesVi = listOf("Chiếc áo sơ mi này bao nhiêu tiền?", "Chiếc quần jean này bao nhiêu tiền?", "Đôi giày này đang được giảm giá."),
            order = 1
        ),
        Grammar(
            id = "g_b1_6_3_1",
            lessonId = "lesson_b1_6_3",
            title = "Asking for Sizes & Payment Methods",
            titleVi = "Hỏi kích cỡ, mặc thử và thanh toán",
            explanation = "Use polite questions when shopping for clothes and paying at checkout.",
            explanationVi = "1. HỎI KÍCH CỠ & MẶC THỬ:\n- What size do you wear? (Bạn mặc cỡ nào?) -> Small (S), Medium (M), Large (L).\n- Do you have this in medium? (Bạn có mẫu này cỡ M không?)\n- Can I try on these jeans? (Tôi mặc thử được không?)\n\n2. THANH TOÁN:\n- pay in cash (trả tiền mặt), pay by credit card (trả bằng thẻ).\n- Here is your receipt. (Đây là hóa đơn của bạn.)",
            examples = listOf("Do you have this in small?", "Can I try on these jeans?", "I will pay in cash."),
            examplesVi = listOf("Bạn có cái này cỡ nhỏ không?", "Tôi mặc thử chiếc quần jean này được không?", "Tôi sẽ trả bằng tiền mặt."),
            order = 1
        )
    )

    val grammarQuickQuizzes: List<Quiz> = listOf(
        // lesson_b1_4_1
        Quiz("gq_b1_4_1_1", "lesson_b1_4_1", "grammar_quick", "Giới từ nào đứng trước giờ cụ thể: '___ half past eight'?", "Giới từ nào đứng trước giờ cụ thể: '___ half past eight'?", listOf("at", "on", "in", "to"), "at", "Trước giờ cụ thể luôn dùng giới từ 'at'.", 2, 1),
        Quiz("gq_b1_4_1_2", "lesson_b1_4_1", "grammar_quick", "Giới từ nào đứng trước thứ trong tuần: '___ Monday'?", "Giới từ nào đứng trước thứ trong tuần: '___ Monday'?", listOf("on", "at", "by", "from"), "on", "Trước thứ trong tuần dùng giới từ 'on'.", 2, 2),
        Quiz("gq_b1_4_1_3", "lesson_b1_4_1", "grammar_quick", "'Half past eight' là mấy giờ?", "'Half past eight' là mấy giờ?", listOf("8 giờ 30", "7 giờ 30", "8 giờ 15", "8 giờ đúng"), "8 giờ 30", "'half past' là giờ rưỡi (30 phút).", 2, 3),
        Quiz("gq_b1_4_1_4", "lesson_b1_4_1", "grammar_quick", "'A quarter past nine' là mấy giờ?", "'A quarter past nine' là mấy giờ?", listOf("9 giờ 15", "9 giờ 30", "8 giờ 45", "9 giờ đúng"), "9 giờ 15", "'a quarter' là 15 phút.", 2, 4),
        Quiz("gq_b1_4_1_5", "lesson_b1_4_1", "grammar_quick", "Từ 'Weekend' có nghĩa là gì?", "Từ 'Weekend' có nghĩa là gì?", listOf("Cuối tuần", "Thứ Hai", "Buổi sáng", "Giờ nghỉ trưa"), "Cuối tuần", "'Weekend' là hai ngày cuối tuần.", 2, 5),

        // lesson_b1_4_2
        Quiz("gq_b1_4_2_1", "lesson_b1_4_2", "grammar_quick", "Chọn động từ đúng: 'She ___ to work by bus.'", "Chọn động từ đúng: 'She ___ to work by bus.'", listOf("goes", "go", "going", "is go"), "goes", "Chủ ngữ 'She' nên động từ 'go' thêm 'es' thành 'goes'.", 2, 1),
        Quiz("gq_b1_4_2_2", "lesson_b1_4_2", "grammar_quick", "Chọn động từ đúng: 'He ___ a shower every morning.'", "Chọn động từ đúng: 'He ___ a shower every morning.'", listOf("takes", "take", "taking", "are take"), "takes", "Chủ ngữ 'He' nên dùng 'takes'.", 2, 2),
        Quiz("gq_b1_4_2_3", "lesson_b1_4_2", "grammar_quick", "Chọn động từ đúng: 'I ___ up at six o'clock.'", "Chọn động từ đúng: 'I ___ up at six o'clock.'", listOf("wake", "wakes", "waking", "am wake"), "wake", "Chủ ngữ 'I' dùng động từ nguyên mẫu 'wake'.", 2, 3),
        Quiz("gq_b1_4_2_4", "lesson_b1_4_2", "grammar_quick", "Cụm từ 'Go to bed' nghĩa là gì?", "Cụm từ 'Go to bed' nghĩa là gì?", listOf("Đi ngủ", "Thức dậy", "Ăn sáng", "Về nhà"), "Đi ngủ", "'Go to bed' nghĩa là đi ngủ.", 2, 4),
        Quiz("gq_b1_4_2_5", "lesson_b1_4_2", "grammar_quick", "Cụm từ 'Have lunch' nghĩa là gì?", "Cụm từ 'Have lunch' nghĩa là gì?", listOf("Ăn trưa", "Ăn sáng", "Ăn tối", "Nấu ăn"), "Ăn trưa", "'Have lunch' là ăn bữa trưa.", 2, 5),

        // lesson_b1_4_3
        Quiz("gq_b1_4_3_1", "lesson_b1_4_3", "grammar_quick", "Trạng từ nào chỉ mức độ 0% (không bao giờ)?", "Trạng từ nào chỉ mức độ 0% (không bao giờ)?", listOf("never", "always", "usually", "often"), "never", "'never' nghĩa là không bao giờ.", 2, 1),
        Quiz("gq_b1_4_3_2", "lesson_b1_4_3", "grammar_quick", "Chọn vị trí đúng của trạng từ tần suất:", "Chọn vị trí đúng của trạng từ tần suất:", listOf("I always drink water.", "I drink always water.", "Always I drink water.", "I drink water alwaysly."), "I always drink water.", "Trạng từ tần suất đứng trước động từ thường.", 2, 2),
        Quiz("gq_b1_4_3_3", "lesson_b1_4_3", "grammar_quick", "Chọn câu đúng với động từ 'to be':", "Chọn câu đúng với động từ 'to be':", listOf("She is usually early.", "She usually is early.", "She are usually early.", "She is early usuallyly."), "She is usually early.", "Trạng từ tần suất đứng sau động từ 'to be'.", 2, 3),
        Quiz("gq_b1_4_3_4", "lesson_b1_4_3", "grammar_quick", "Cụm từ 'Once a week' nghĩa là gì?", "Cụm từ 'Once a week' nghĩa là gì?", listOf("Một lần một tuần", "Mỗi ngày", "Hai lần một năm", "Thỉnh thoảng"), "Một lần một tuần", "'Once a week' là 1 lần/tuần.", 2, 4),
        Quiz("gq_b1_4_3_5", "lesson_b1_4_3", "grammar_quick", "Từ 'Rarely' có nghĩa là gì?", "Từ 'Rarely' có nghĩa là gì?", listOf("Hiếm khi", "Luôn luôn", "Thường xuyên", "Mỗi ngày"), "Hiếm khi", "'Rarely' nghĩa là hiếm khi.", 2, 5),

        // lesson_b1_5_1
        Quiz("gq_b1_5_1_1", "lesson_b1_5_1", "grammar_quick", "Danh từ nào là danh từ không đếm được?", "Danh từ nào là danh từ không đếm được?", listOf("water", "apple", "orange", "egg"), "water", "'water' là chất lỏng không đếm trực tiếp được.", 2, 1),
        Quiz("gq_b1_5_1_2", "lesson_b1_5_1", "grammar_quick", "Cụm từ đúng để nói 'một ly cà phê' là gì?", "Cụm từ đúng để nói 'một ly cà phê' là gì?", listOf("a cup of coffee", "a coffee cup of", "one coffees", "a coffees"), "a cup of coffee", "Dùng đơn vị đếm 'a cup of' cho coffee.", 2, 2),
        Quiz("gq_b1_5_1_3", "lesson_b1_5_1", "grammar_quick", "Từ 'Vegetables' nghĩa là gì?", "Từ 'Vegetables' nghĩa là gì?", listOf("Rau củ", "Trái cây", "Thịt gà", "Bánh mì"), "Rau củ", "'Vegetables' là rau củ.", 2, 3),
        Quiz("gq_b1_5_1_4", "lesson_b1_5_1", "grammar_quick", "Từ 'Noodles' nghĩa tiếng Việt là gì?", "Từ 'Noodles' nghĩa tiếng Việt là gì?", listOf("Mì, phở, bún", "Cơm", "Bánh mì", "Nước ép"), "Mì, phở, bún", "'Noodles' chỉ các món mì, bún, phở.", 2, 4),
        Quiz("gq_b1_5_1_5", "lesson_b1_5_1", "grammar_quick", "Chọn câu đúng:", "Chọn câu đúng:", listOf("We eat rice every day.", "We eat rices every day.", "We eat a rice every day.", "We eats rice every day."), "We eat rice every day.", "'rice' không đếm được nên không thêm 's' hoặc 'a'.", 2, 5),

        // lesson_b1_5_2
        Quiz("gq_b1_5_2_1", "lesson_b1_5_2", "grammar_quick", "Cụm từ nào dùng để gọi món một cách lịch sự?", "Cụm từ nào dùng để gọi món một cách lịch sự?", listOf("I'd like an iced coffee, please.", "Give me coffee now.", "Coffee to me.", "I want you make coffee."), "I'd like an iced coffee, please.", "'I'd like..., please' là cách gọi món rất lịch sự.", 2, 1),
        Quiz("gq_b1_5_2_2", "lesson_b1_5_2", "grammar_quick", "Khi muốn xin thanh toán, bạn nói gì với nhân viên?", "Khi muốn xin thanh toán, bạn nói gì với nhân viên?", listOf("Could we have the bill, please?", "Could I see the menu?", "Are you ready to order?", "A table for two."), "Could we have the bill, please?", "'bill' là hóa đơn thanh toán.", 2, 2),
        Quiz("gq_b1_5_2_3", "lesson_b1_5_2", "grammar_quick", "Cụm 'Take away' trong quán cà phê nghĩa là gì?", "Cụm 'Take away' trong quán cà phê nghĩa là gì?", listOf("Mang đi", "Uống tại quán", "Ít đường", "Thêm đá"), "Mang đi", "'Take away' nghĩa là mua mang đi.", 2, 3),
        Quiz("gq_b1_5_2_4", "lesson_b1_5_2", "grammar_quick", "Cụm 'Less sugar' nghĩa là gì?", "Cụm 'Less sugar' nghĩa là gì?", listOf("Ít đường", "Nhiều đá", "Không sữa", "Rất ngọt"), "Ít đường", "'Less sugar' nghĩa là ít đường.", 2, 4),
        Quiz("gq_b1_5_2_5", "lesson_b1_5_2", "grammar_quick", "Khi muốn xem danh sách món ăn, bạn hỏi xin thứ gì?", "Khi muốn xem danh sách món ăn, bạn hỏi xin thứ gì?", listOf("the menu", "the bill", "the waiter", "the table"), "the menu", "'menu' là thực đơn.", 2, 5),

        // lesson_b1_5_3
        Quiz("gq_b1_5_3_1", "lesson_b1_5_3", "grammar_quick", "Cấu trúc đúng để nói thích A hơn B:", "Cấu trúc đúng để nói thích A hơn B:", listOf("I prefer tea to coffee.", "I prefer tea than coffee.", "I like tea than coffee.", "I love tea to coffee."), "I prefer tea to coffee.", "Cấu trúc chuẩn là 'prefer A to B'.", 2, 1),
        Quiz("gq_b1_5_3_2", "lesson_b1_5_3", "grammar_quick", "Sau động từ 'love' khi nói sở thích làm gì ta dùng dạng nào?", "Sau động từ 'love' khi nói sở thích làm gì ta dùng dạng nào?", listOf("V-ing (eating)", "V-ed (ate)", "To be", "Tính từ"), "V-ing (eating)", "'love + V-ing' diễn tả sở thích.", 2, 2),
        Quiz("gq_b1_5_3_3", "lesson_b1_5_3", "grammar_quick", "Từ 'Spicy' chỉ vị gì?", "Từ 'Spicy' chỉ vị gì?", listOf("Cay", "Ngọt", "Chua", "Mặn"), "Cay", "'Spicy' nghĩa là cay.", 2, 3),
        Quiz("gq_b1_5_3_4", "lesson_b1_5_3", "grammar_quick", "Từ 'Sour' chỉ vị gì?", "Từ 'Sour' chỉ vị gì?", listOf("Chua", "Mặn", "Ngọt", "Cay"), "Chua", "'Sour' nghĩa là chua.", 2, 4),
        Quiz("gq_b1_5_3_5", "lesson_b1_5_3", "grammar_quick", "Từ 'Favorite' có nghĩa là gì?", "Từ 'Favorite' có nghĩa là gì?", listOf("Yêu thích nhất", "Không thích", "Đói bụng", "Ngon miệng"), "Yêu thích nhất", "'Favorite' nghĩa là yêu thích nhất.", 2, 5),

        // lesson_b1_6_1
        Quiz("gq_b1_6_1_1", "lesson_b1_6_1", "grammar_quick", "Chọn động từ to be đúng: 'My black shoes ___ comfortable.'", "Chọn động từ to be đúng: 'My black shoes ___ comfortable.'", listOf("are", "is", "am", "be"), "are", "'shoes' là danh từ số nhiều nên dùng 'are'.", 2, 1),
        Quiz("gq_b1_6_1_2", "lesson_b1_6_1", "grammar_quick", "Chọn từ chỉ định đúng: '___ blue T-shirt is soft.'", "Chọn từ chỉ định đúng: '___ blue T-shirt is soft.'", listOf("This", "These", "Those", "They"), "This", "'T-shirt' là số ít nên dùng 'This'.", 2, 2),
        Quiz("gq_b1_6_1_3", "lesson_b1_6_1", "grammar_quick", "Từ nào luôn dùng ở dạng số nhiều (kết thúc bằng s)?", "Từ nào luôn dùng ở dạng số nhiều (kết thúc bằng s)?", listOf("Jeans", "Shirt", "Jacket", "Dress"), "Jeans", "'Jeans' luôn dùng ở dạng số nhiều.", 2, 3),
        Quiz("gq_b1_6_1_4", "lesson_b1_6_1", "grammar_quick", "Từ 'Light blue' nghĩa là màu gì?", "Từ 'Light blue' nghĩa là màu gì?", listOf("Xanh dương nhạt", "Xanh dương đậm", "Xanh lá đậm", "Đen tuyền"), "Xanh dương nhạt", "'light' trước màu sắc nghĩa là nhạt / sáng màu.", 2, 4),
        Quiz("gq_b1_6_1_5", "lesson_b1_6_1", "grammar_quick", "Động từ 'Wear' nghĩa là gì?", "Động từ 'Wear' nghĩa là gì?", listOf("Mặc, đội, mang", "Mua sắm", "Thanh toán", "Giảm giá"), "Mặc, đội, mang", "'Wear' dùng cho quần áo, giày dép, mũ, kính.", 2, 5),

        // lesson_b1_6_2
        Quiz("gq_b1_6_2_1", "lesson_b1_6_2", "grammar_quick", "Câu hỏi giá cho một chiếc áo sơ mi (số ít):", "Câu hỏi giá cho một chiếc áo sơ mi (số ít):", listOf("How much is this shirt?", "How much are this shirt?", "How many is this shirt?", "What much is this shirt?"), "How much is this shirt?", "Hỏi giá vật số ít dùng 'How much is...'.", 2, 1),
        Quiz("gq_b1_6_2_2", "lesson_b1_6_2", "grammar_quick", "Câu hỏi giá cho đôi giày (số nhiều):", "Câu hỏi giá cho đôi giày (số nhiều):", listOf("How much are these shoes?", "How much is these shoes?", "How much cost shoes?", "How many are shoes?"), "How much are these shoes?", "Hỏi giá vật số nhiều dùng 'How much are...'.", 2, 2),
        Quiz("gq_b1_6_2_3", "lesson_b1_6_2", "grammar_quick", "Từ trái nghĩa với 'Cheap' (rẻ) là gì?", "Từ trái nghĩa với 'Cheap' (rẻ) là gì?", listOf("Expensive", "Discount", "Fair", "Small"), "Expensive", "'Expensive' nghĩa là đắt đỏ.", 2, 3),
        Quiz("gq_b1_6_2_4", "lesson_b1_6_2", "grammar_quick", "Cụm 'On sale' có nghĩa là gì?", "Cụm 'On sale' có nghĩa là gì?", listOf("Đang được giảm giá", "Hết hàng", "Rất đắt", "Miễn phí"), "Đang được giảm giá", "'On sale' nghĩa là đang bán giảm giá.", 2, 4),
        Quiz("gq_b1_6_2_5", "lesson_b1_6_2", "grammar_quick", "Điền từ đúng: 'How much ___ it cost?'", "Điền từ đúng: 'How much ___ it cost?'", listOf("does", "is", "are", "do"), "does", "Với động từ thường 'cost' và chủ ngữ 'it', mượn trợ động từ 'does'.", 2, 5),

        // lesson_b1_6_3
        Quiz("gq_b1_6_3_1", "lesson_b1_6_3", "grammar_quick", "Khi muốn mặc thử quần áo, bạn nói gì?", "Khi muốn mặc thử quần áo, bạn nói gì?", listOf("Can I try on these jeans?", "Can I pay in cash?", "Here is your receipt.", "What size is it?"), "Can I try on these jeans?", "'try on' nghĩa là mặc thử đồ.", 2, 1),
        Quiz("gq_b1_6_3_2", "lesson_b1_6_3", "grammar_quick", "Cụm 'Pay in cash' nghĩa là gì?", "Cụm 'Pay in cash' nghĩa là gì?", listOf("Trả bằng tiền mặt", "Trả bằng thẻ tín dụng", "Nhận hóa đơn", "Đổi kích cỡ"), "Trả bằng tiền mặt", "'cash' là tiền mặt.", 2, 2),
        Quiz("gq_b1_6_3_3", "lesson_b1_6_3", "grammar_quick", "Cỡ 'Medium' tương ứng với chữ viết tắt nào?", "Cỡ 'Medium' tương ứng với chữ viết tắt nào?", listOf("Cỡ M (vừa)", "Cỡ S (nhỏ)", "Cỡ L (lớn)", "Cỡ XL (rất lớn)"), "Cỡ M (vừa)", "'Medium' là cỡ vừa (M).", 2, 3),
        Quiz("gq_b1_6_3_4", "lesson_b1_6_3", "grammar_quick", "Động từ 'Fit' khi thử đồ có nghĩa là gì?", "Động từ 'Fit' khi thử đồ có nghĩa là gì?", listOf("Vừa vặn", "Quá rộng", "Quá đắt", "Giảm giá"), "Vừa vặn", "'The shirt fits me well' nghĩa là áo vừa vặn với tôi.", 2, 4),
        Quiz("gq_b1_6_3_5", "lesson_b1_6_3", "grammar_quick", "Từ 'Receipt' nghĩa là gì?", "Từ 'Receipt' nghĩa là gì?", listOf("Biên lai, hóa đơn mua hàng", "Thẻ tín dụng", "Tiền mặt", "Túi xách"), "Biên lai, hóa đơn mua hàng", "'Receipt' là biên lai thanh toán.", 2, 5)
    )

    val listenings: List<Listening> by lazy {
        buildListeningsFromVocab(vocabularies, "l_b1", "beginner")
    }

    val pronunciations: List<Pronunciation> = listOf(
        // Unit 4
        Pronunciation("p_b1_4_1_1", "lesson_b1_4_1", "quarter", "/ˈkwɔːrtər/", "", 80, "Phát âm rõ âm /kw/ ở đầu từ 'quarter'.", 1),
        Pronunciation("p_b1_4_1_2", "lesson_b1_4_1", "Wednesday", "/ˈwenzdeɪ/", "", 80, "Lưu ý chữ 'd' đầu tiên bị câm khi đọc 'Wednesday'.", 2),
        Pronunciation("p_b1_4_1_3", "lesson_b1_4_1", "weekend", "/ˈwiːkend/", "", 80, "Nghe và lặp lại từ 'weekend'.", 3),

        Pronunciation("p_b1_4_2_1", "lesson_b1_4_2", "breakfast", "/ˈbrekfəst/", "", 80, "Chú ý nguyên âm ngắn /e/ trong âm đầu của 'breakfast'.", 1),
        Pronunciation("p_b1_4_2_2", "lesson_b1_4_2", "shower", "/ˈʃaʊər/", "", 80, "Phát âm âm /ʃ/ nhẹ nhàng trong 'shower'.", 2),
        Pronunciation("p_b1_4_2_3", "lesson_b1_4_2", "dinner", "/ˈdɪnər/", "", 80, "Nghe và lặp lại từ 'dinner'.", 3),

        Pronunciation("p_b1_4_3_1", "lesson_b1_4_3", "usually", "/ˈjuːʒuəli/", "", 80, "Phát âm rõ âm /ʒ/ ở giữa từ 'usually'.", 1),
        Pronunciation("p_b1_4_3_2", "lesson_b1_4_3", "schedule", "/ˈskedʒuːl/", "", 80, "Nghe và lặp lại từ 'schedule'.", 2),
        Pronunciation("p_b1_4_3_3", "lesson_b1_4_3", "exercise", "/ˈeksərsaɪz/", "", 80, "Nhấn trọng âm vào âm tiết đầu của 'exercise'.", 3),

        // Unit 5
        Pronunciation("p_b1_5_1_1", "lesson_b1_5_1", "vegetables", "/ˈvedʒtəblz/", "", 80, "Từ 'vegetables' thường đọc gọn thành 3 âm tiết.", 1),
        Pronunciation("p_b1_5_1_2", "lesson_b1_5_1", "noodles", "/ˈnuːdlz/", "", 80, "Kéo dài nguyên âm /uː/ trong 'noodles'.", 2),
        Pronunciation("p_b1_5_1_3", "lesson_b1_5_1", "coffee", "/ˈkɔːfi/", "", 80, "Nghe và lặp lại từ 'coffee'.", 3),

        Pronunciation("p_b1_5_2_1", "lesson_b1_5_2", "menu", "/ˈmenjuː/", "", 80, "Nhấn trọng âm âm đầu của từ 'menu'.", 1),
        Pronunciation("p_b1_5_2_2", "lesson_b1_5_2", "delicious", "/dɪˈlɪʃəs/", "", 80, "Nhấn trọng âm ở âm tiết thứ hai của 'delicious'.", 2),
        Pronunciation("p_b1_5_2_3", "lesson_b1_5_2", "waiter", "/ˈweɪtər/", "", 80, "Nghe và lặp lại từ 'waiter'.", 3),

        Pronunciation("p_b1_5_3_1", "lesson_b1_5_3", "prefer", "/prɪˈfɜːr/", "", 80, "Nhấn trọng âm vào âm tiết thứ hai của 'prefer'.", 1),
        Pronunciation("p_b1_5_3_2", "lesson_b1_5_3", "spicy", "/ˈspaɪsi/", "", 80, "Phát âm rõ cụm phụ âm đầu /sp/ trong 'spicy'.", 2),
        Pronunciation("p_b1_5_3_3", "lesson_b1_5_3", "favorite", "/ˈfeɪvərɪt/", "", 80, "Nghe và lặp lại từ 'favorite'.", 3),

        // Unit 6
        Pronunciation("p_b1_6_1_1", "lesson_b1_6_1", "shirt", "/ʃɜːrt/", "", 80, "Phát âm tròn môi âm /ʃ/ đầu từ 'shirt'.", 1),
        Pronunciation("p_b1_6_1_2", "lesson_b1_6_1", "jacket", "/ˈdʒækɪt/", "", 80, "Nghe và lặp lại từ 'jacket'.", 2),
        Pronunciation("p_b1_6_1_3", "lesson_b1_6_1", "shoes", "/ʃuːz/", "", 80, "Phát âm âm /z/ cuối từ 'shoes'.", 3),

        Pronunciation("p_b1_6_2_1", "lesson_b1_6_2", "expensive", "/ɪkˈspensɪv/", "", 80, "Nhấn trọng âm ở âm tiết thứ hai của 'expensive'.", 1),
        Pronunciation("p_b1_6_2_2", "lesson_b1_6_2", "discount", "/ˈdɪskaʊnt/", "", 80, "Nghe và lặp lại từ 'discount'.", 2),
        Pronunciation("p_b1_6_2_3", "lesson_b1_6_2", "customer", "/ˈkʌstəmər/", "", 80, "Nhấn trọng âm vào âm tiết đầu của 'customer'.", 3),

        Pronunciation("p_b1_6_3_1", "lesson_b1_6_3", "medium", "/ˈmiːdiəm/", "", 80, "Nghe và lặp lại từ 'medium'.", 1),
        Pronunciation("p_b1_6_3_2", "lesson_b1_6_3", "receipt", "/rɪˈsiːt/", "", 80, "Chú ý chữ 'p' bị câm khi phát âm 'receipt'.", 2),
        Pronunciation("p_b1_6_3_3", "lesson_b1_6_3", "credit card", "/ˈkredɪt kɑːrd/", "", 80, "Phát âm rõ cụm 'credit card'.", 3)
    )

    val quizzes: List<Quiz> = listOf(
        // lesson_b1_4_1
        Quiz("q_b1_4_1_1", "lesson_b1_4_1", "multiple_choice", "Từ 'O'clock' dùng để chỉ điều gì?", "Từ 'O'clock' dùng để chỉ điều gì?", listOf("Giờ đúng", "Giờ rưỡi", "Phút", "Cuối tuần"), "Giờ đúng", "'O'clock' dùng khi nói giờ tròn (vd: 7 o'clock).", 2, 1),
        Quiz("q_b1_4_1_2", "lesson_b1_4_1", "multiple_choice", "'Half past eight' là mấy giờ?", "'Half past eight' là mấy giờ?", listOf("8:30", "8:15", "8:00", "7:30"), "8:30", "'Half past' nghĩa là giờ rưỡi.", 2, 2),
        Quiz("q_b1_4_1_3", "lesson_b1_4_1", "multiple_choice", "Từ 'Quarter' chỉ bao nhiêu phút?", "Từ 'Quarter' chỉ bao nhiêu phút?", listOf("15 phút", "30 phút", "45 phút", "60 phút"), "15 phút", "'A quarter' tương ứng 1/4 giờ = 15 phút.", 2, 3),
        Quiz("q_b1_4_1_4", "lesson_b1_4_1", "multiple_choice", "Từ 'Monday' là thứ mấy?", "Từ 'Monday' là thứ mấy?", listOf("Thứ Hai", "Thứ Tư", "Thứ Sáu", "Chủ Nhật"), "Thứ Hai", "'Monday' là thứ Hai.", 2, 4),
        Quiz("q_b1_4_1_5", "lesson_b1_4_1", "multiple_choice", "Từ 'Wednesday' là thứ mấy?", "Từ 'Wednesday' là thứ mấy?", listOf("Thứ Tư", "Thứ Ba", "Thứ Năm", "Thứ Sáu"), "Thứ Tư", "'Wednesday' là thứ Tư.", 2, 5),
        Quiz("q_b1_4_1_6", "lesson_b1_4_1", "multiple_choice", "Từ 'Friday' là thứ mấy?", "Từ 'Friday' là thứ mấy?", listOf("Thứ Sáu", "Thứ Bảy", "Thứ Hai", "Thứ Năm"), "Thứ Sáu", "'Friday' là thứ Sáu.", 2, 6),
        Quiz("q_b1_4_1_7", "lesson_b1_4_1", "multiple_choice", "Từ 'Early' có nghĩa là gì?", "Từ 'Early' có nghĩa là gì?", listOf("Sớm", "Muộn", "Đúng giờ", "Nhanh"), "Sớm", "'Early' nghĩa là sớm.", 2, 7),
        Quiz("q_b1_4_1_8", "lesson_b1_4_1", "multiple_choice", "Từ 'Late' trái nghĩa với từ nào?", "Từ 'Late' trái nghĩa với từ nào?", listOf("Early", "Minute", "Weekend", "Quarter"), "Early", "'Late' (muộn) trái nghĩa với 'Early' (sớm).", 2, 8),
        Quiz("q_b1_4_1_9", "lesson_b1_4_1", "multiple_choice", "Điền giới từ đúng: 'The class starts ___ eight o'clock.'", "Điền giới từ đúng: 'The class starts ___ eight o'clock.'", listOf("at", "on", "in", "to"), "at", "Dùng 'at' trước giờ cụ thể.", 2, 9),
        Quiz("q_b1_4_1_10", "lesson_b1_4_1", "multiple_choice", "Điền giới từ đúng: 'I go swimming ___ Wednesday.'", "Điền giới từ đúng: 'I go swimming ___ Wednesday.'", listOf("on", "at", "in", "for"), "on", "Dùng 'on' trước các thứ trong tuần.", 2, 10),
        Quiz("q_b1_4_1_11", "lesson_b1_4_1", "multiple_choice", "Câu nào dùng để hỏi giờ?", "Câu nào dùng để hỏi giờ?", listOf("What time is it?", "What day is it?", "Where are you?", "How old is it?"), "What time is it?", "'What time is it?' nghĩa là 'Mấy giờ rồi?'.", 2, 11),
        Quiz("q_b1_4_1_12", "lesson_b1_4_1", "multiple_choice", "Điền từ: 'Wait five ___, please.'", "Điền từ: 'Wait five ___, please.'", listOf("minutes", "weeks", "Mondays", "weekends"), "minutes", "'five minutes' nghĩa là năm phút.", 2, 12),
        Quiz("q_b1_4_1_13", "lesson_b1_4_1", "multiple_choice", "Dịch câu: 'Đừng đi học muộn nhé.'", "Dịch câu: 'Đừng đi học muộn nhé.'", listOf("Don't be late for school.", "Always arrive early.", "It is seven o'clock.", "Wait five minutes."), "Don't be late for school.", "'be late for...' nghĩa là bị trễ.", 2, 13),
        Quiz("q_b1_4_1_14", "lesson_b1_4_1", "multiple_choice", "9:15 đọc bằng tiếng Anh là gì?", "9:15 đọc bằng tiếng Anh là gì?", listOf("a quarter past nine", "half past nine", "nine o'clock", "a quarter past eight"), "a quarter past nine", "9:15 là 'a quarter past nine'.", 2, 14),
        Quiz("q_b1_4_1_15", "lesson_b1_4_1", "multiple_choice", "Câu 'I relax with family on the weekend.' nghĩa là gì?", "Câu 'I relax with family on the weekend.' nghĩa là gì?", listOf("Tôi thư giãn cùng gia đình vào cuối tuần.", "Tôi đi làm vào thứ Sáu.", "Tôi luôn đến sớm.", "Lớp học bắt đầu lúc tám giờ rưỡi."), "Tôi thư giãn cùng gia đình vào cuối tuần.", "'weekend' nghĩa là cuối tuần.", 2, 15),

        // lesson_b1_4_2
        Quiz("q_b1_4_2_1", "lesson_b1_4_2", "multiple_choice", "Cụm từ 'Wake up' nghĩa là gì?", "Cụm từ 'Wake up' nghĩa là gì?", listOf("Thức dậy", "Đi ngủ", "Đánh răng", "Về nhà"), "Thức dậy", "'Wake up' là thức dậy.", 2, 1),
        Quiz("q_b1_4_2_2", "lesson_b1_4_2", "multiple_choice", "Cụm từ 'Brush teeth' nghĩa là gì?", "Cụm từ 'Brush teeth' nghĩa là gì?", listOf("Đánh răng", "Tắm vòi sen", "Ăn sáng", "Xem tivi"), "Đánh răng", "'Brush teeth' nghĩa là đánh răng.", 2, 2),
        Quiz("q_b1_4_2_3", "lesson_b1_4_2", "multiple_choice", "Cụm từ 'Take a shower' nghĩa là gì?", "Cụm từ 'Take a shower' nghĩa là gì?", listOf("Tắm vòi sen", "Ăn trưa", "Đi làm", "Nấu bữa tối"), "Tắm vòi sen", "'Take a shower' là tắm vòi hoa sen.", 2, 3),
        Quiz("q_b1_4_2_4", "lesson_b1_4_2", "multiple_choice", "Cụm từ 'Have breakfast' nghĩa là gì?", "Cụm từ 'Have breakfast' nghĩa là gì?", listOf("Ăn sáng", "Ăn trưa", "Ăn tối", "Uống cà phê"), "Ăn sáng", "'Have breakfast' là ăn sáng.", 2, 4),
        Quiz("q_b1_4_2_5", "lesson_b1_4_2", "multiple_choice", "Cụm từ 'Go to work' nghĩa là gì?", "Cụm từ 'Go to work' nghĩa là gì?", listOf("Đi làm", "Về nhà", "Đi ngủ", "Đi học"), "Đi làm", "'Go to work' là đi làm.", 2, 5),
        Quiz("q_b1_4_2_6", "lesson_b1_4_2", "multiple_choice", "Cụm từ 'Cook dinner' nghĩa là gì?", "Cụm từ 'Cook dinner' nghĩa là gì?", listOf("Nấu bữa tối", "Ăn trưa", "Xem tivi", "Đánh răng"), "Nấu bữa tối", "'Cook dinner' là nấu bữa tối.", 2, 6),
        Quiz("q_b1_4_2_7", "lesson_b1_4_2", "multiple_choice", "Cụm từ 'Go home' nghĩa là gì?", "Cụm từ 'Go home' nghĩa là gì?", listOf("Về nhà", "Đi làm", "Thức dậy", "Đi ngủ"), "Về nhà", "'Go home' là về nhà.", 2, 7),
        Quiz("q_b1_4_2_8", "lesson_b1_4_2", "multiple_choice", "Cụm từ 'Watch TV' nghĩa là gì?", "Cụm từ 'Watch TV' nghĩa là gì?", listOf("Xem tivi", "Đọc sách", "Nghe nhạc", "Nấu ăn"), "Xem tivi", "'Watch TV' là xem truyền hình.", 2, 8),
        Quiz("q_b1_4_2_9", "lesson_b1_4_2", "multiple_choice", "Chia động từ đúng: 'He ___ a shower every morning.'", "Chia động từ đúng: 'He ___ a shower every morning.'", listOf("takes", "take", "taking", "took"), "takes", "Chủ ngữ 'He' ở hiện tại đơn thêm 's'.", 2, 9),
        Quiz("q_b1_4_2_10", "lesson_b1_4_2", "multiple_choice", "Chia động từ đúng: 'She ___ to work by bus.'", "Chia động từ đúng: 'She ___ to work by bus.'", listOf("goes", "go", "going", "is go"), "goes", "Động từ 'go' kết thúc bằng 'o' nên thêm 'es' với 'She'.", 2, 10),
        Quiz("q_b1_4_2_11", "lesson_b1_4_2", "multiple_choice", "Chia động từ đúng: 'My mother ___ dinner at six.'", "Chia động từ đúng: 'My mother ___ dinner at six.'", listOf("cooks", "cook", "cooking", "are cook"), "cooks", "'My mother' là số ít nên dùng 'cooks'.", 2, 11),
        Quiz("q_b1_4_2_12", "lesson_b1_4_2", "multiple_choice", "Chia động từ đúng: 'We ___ breakfast at seven.'", "Chia động từ đúng: 'We ___ breakfast at seven.'", listOf("have", "has", "having", "are have"), "have", "Chủ ngữ 'We' dùng 'have'.", 2, 12),
        Quiz("q_b1_4_2_13", "lesson_b1_4_2", "multiple_choice", "Điền giới từ: 'They watch TV ___ the evening.'", "Điền giới từ: 'They watch TV ___ the evening.'", listOf("in", "at", "on", "to"), "in", "Buổi trong ngày dùng 'in the morning / afternoon / evening'.", 2, 13),
        Quiz("q_b1_4_2_14", "lesson_b1_4_2", "multiple_choice", "Dịch câu: 'Tôi đi ngủ lúc 10 giờ rưỡi.'", "Dịch câu: 'Tôi đi ngủ lúc 10 giờ rưỡi.'", listOf("I go to bed at ten thirty.", "I wake up at ten thirty.", "I go home at ten thirty.", "I have lunch at ten thirty."), "I go to bed at ten thirty.", "'go to bed' là đi ngủ.", 2, 14),
        Quiz("q_b1_4_2_15", "lesson_b1_4_2", "multiple_choice", "Hoạt động nào thường diễn ra đầu tiên vào buổi sáng?", "Hoạt động nào thường diễn ra đầu tiên vào buổi sáng?", listOf("Wake up", "Cook dinner", "Go to bed", "Have lunch"), "Wake up", "Buổi sáng thức dậy (wake up) là việc đầu tiên.", 2, 15),

        // lesson_b1_4_3
        Quiz("q_b1_4_3_1", "lesson_b1_4_3", "multiple_choice", "Từ 'Always' có nghĩa là gì?", "Từ 'Always' có nghĩa là gì?", listOf("Luôn luôn", "Thỉnh thoảng", "Hiếm khi", "Không bao giờ"), "Luôn luôn", "'Always' là luôn luôn (100%).", 2, 1),
        Quiz("q_b1_4_3_2", "lesson_b1_4_3", "multiple_choice", "Từ 'Usually' nghĩa tiếng Việt là gì?", "Từ 'Usually' nghĩa tiếng Việt là gì?", listOf("Thường xuyên", "Không bao giờ", "Hiếm khi", "Một lần"), "Thường xuyên", "'Usually' nghĩa là thường xuyên.", 2, 2),
        Quiz("q_b1_4_3_3", "lesson_b1_4_3", "multiple_choice", "Từ 'Sometimes' nghĩa là gì?", "Từ 'Sometimes' nghĩa là gì?", listOf("Thỉnh thoảng", "Luôn luôn", "Mỗi ngày", "Không bao giờ"), "Thỉnh thoảng", "'Sometimes' là thỉnh thoảng.", 2, 3),
        Quiz("q_b1_4_3_4", "lesson_b1_4_3", "multiple_choice", "Từ 'Rarely' có nghĩa là gì?", "Từ 'Rarely' có nghĩa là gì?", listOf("Hiếm khi", "Thường xuyên", "Luôn luôn", "Hàng tuần"), "Hiếm khi", "'Rarely' nghĩa là hiếm khi.", 2, 4),
        Quiz("q_b1_4_3_5", "lesson_b1_4_3", "multiple_choice", "Từ 'Never' có nghĩa là gì?", "Từ 'Never' có nghĩa là gì?", listOf("Không bao giờ", "Thỉnh thoảng", "Hay làm", "Luôn luôn"), "Không bao giờ", "'Never' nghĩa là không bao giờ.", 2, 5),
        Quiz("q_b1_4_3_6", "lesson_b1_4_3", "multiple_choice", "Từ 'Schedule' có nghĩa là gì?", "Từ 'Schedule' có nghĩa là gì?", listOf("Lịch trình", "Bài tập", "Bữa sáng", "Thư viện"), "Lịch trình", "'Schedule' nghĩa là lịch trình, thời gian biểu.", 2, 6),
        Quiz("q_b1_4_3_7", "lesson_b1_4_3", "multiple_choice", "Động từ 'Exercise' nghĩa là gì?", "Động từ 'Exercise' nghĩa là gì?", listOf("Tập thể dục", "Đi ngủ", "Ăn tối", "Làm việc"), "Tập thể dục", "'Exercise' là tập thể dục.", 2, 7),
        Quiz("q_b1_4_3_8", "lesson_b1_4_3", "multiple_choice", "Cụm từ 'Every day' nghĩa là gì?", "Cụm từ 'Every day' nghĩa là gì?", listOf("Mỗi ngày", "Một lần một tuần", "Cuối tuần", "Tháng sau"), "Mỗi ngày", "'Every day' nghĩa là mỗi ngày, hằng ngày.", 2, 8),
        Quiz("q_b1_4_3_9", "lesson_b1_4_3", "multiple_choice", "Chọn câu có vị trí trạng từ tần suất đúng:", "Chọn câu có vị trí trạng từ tần suất đúng:", listOf("She usually walks to school.", "She walks usually to school.", "Usually she walks school.", "She to school usually walks."), "She usually walks to school.", "Trạng từ tần suất đứng trước động từ thường 'walks'.", 2, 9),
        Quiz("q_b1_4_3_10", "lesson_b1_4_3", "multiple_choice", "Chọn câu đúng với động từ 'to be':", "Chọn câu đúng với động từ 'to be':", listOf("He is always on time.", "He always is on time.", "He are always on time.", "He is on always time."), "He is always on time.", "Trạng từ tần suất đứng sau 'is/am/are'.", 2, 10),
        Quiz("q_b1_4_3_11", "lesson_b1_4_3", "multiple_choice", "Sắp xếp mức độ giảm dần đúng:", "Sắp xếp mức độ giảm dần đúng:", listOf("always > usually > sometimes > never", "never > rarely > always > often", "sometimes > always > never > usually", "often > always > never > rarely"), "always > usually > sometimes > never", "Từ 100% đến 0%: always -> usually -> sometimes -> never.", 2, 11),
        Quiz("q_b1_4_3_12", "lesson_b1_4_3", "multiple_choice", "Cụm 'Three times a week' có nghĩa là gì?", "Cụm 'Three times a week' có nghĩa là gì?", listOf("Ba lần một tuần", "Ba ngày một tháng", "Ba giờ mỗi ngày", "Một lần ba tuần"), "Ba lần một tuần", "'three times a week' nghĩa là 3 lần một tuần.", 2, 12),
        Quiz("q_b1_4_3_13", "lesson_b1_4_3", "multiple_choice", "Dịch câu: 'Tôi không bao giờ bỏ bữa sáng.'", "Dịch câu: 'Tôi không bao giờ bỏ bữa sáng.'", listOf("I never skip breakfast.", "I always eat breakfast.", "I rarely drink coffee.", "I usually skip breakfast."), "I never skip breakfast.", "'skip breakfast' là bỏ bữa sáng.", 2, 13),
        Quiz("q_b1_4_3_14", "lesson_b1_4_3", "multiple_choice", "Điền từ đúng: 'We ___ study at the library.' (hay, thường)", "Điền từ đúng: 'We ___ study at the library.' (hay, thường)", listOf("often", "never", "rarely", "once"), "often", "'often' nghĩa là hay, thường.", 2, 14),
        Quiz("q_b1_4_3_15", "lesson_b1_4_3", "multiple_choice", "Câu 'My schedule is very full today.' nghĩa là gì?", "Câu 'My schedule is very full today.' nghĩa là gì?", listOf("Lịch trình của tôi hôm nay rất kín.", "Hôm nay tôi rất rảnh rỗi.", "Tôi tập thể dục mỗi sáng.", "Chúng tôi dọn nhà mỗi tuần."), "Lịch trình của tôi hôm nay rất kín.", "'schedule is full' là lịch trình bận rộn, kín lịch.", 2, 15),

        // lesson_b1_5_1
        Quiz("q_b1_5_1_1", "lesson_b1_5_1", "multiple_choice", "Từ 'Rice' nghĩa là gì?", "Từ 'Rice' nghĩa là gì?", listOf("Cơm, gạo", "Bánh mì", "Mì sợi", "Thịt gà"), "Cơm, gạo", "'Rice' là cơm hoặc gạo.", 2, 1),
        Quiz("q_b1_5_1_2", "lesson_b1_5_1", "multiple_choice", "Từ 'Bread' nghĩa tiếng Việt là gì?", "Từ 'Bread' nghĩa tiếng Việt là gì?", listOf("Bánh mì", "Nước ép", "Trái cây", "Rau củ"), "Bánh mì", "'Bread' là bánh mì.", 2, 2),
        Quiz("q_b1_5_1_3", "lesson_b1_5_1", "multiple_choice", "Từ 'Chicken' là món ăn nào?", "Từ 'Chicken' là món ăn nào?", listOf("Thịt gà", "Cá", "Trứng", "Phở bò"), "Thịt gà", "'Chicken' là thịt gà.", 2, 3),
        Quiz("q_b1_5_1_4", "lesson_b1_5_1", "multiple_choice", "Từ 'Fish' có nghĩa là gì?", "Từ 'Fish' có nghĩa là gì?", listOf("Cá", "Gà", "Cơm", "Nước"), "Cá", "'Fish' là cá.", 2, 4),
        Quiz("q_b1_5_1_5", "lesson_b1_5_1", "multiple_choice", "Từ 'Vegetables' nghĩa là gì?", "Từ 'Vegetables' nghĩa là gì?", listOf("Rau củ", "Trái cây", "Đồ uống", "Bánh ngọt"), "Rau củ", "'Vegetables' là rau củ.", 2, 5),
        Quiz("q_b1_5_1_6", "lesson_b1_5_1", "multiple_choice", "Từ 'Fruit' có nghĩa là gì?", "Từ 'Fruit' có nghĩa là gì?", listOf("Trái cây", "Rau xanh", "Cơm trắng", "Nước lọc"), "Trái cây", "'Fruit' là trái cây, hoa quả.", 2, 6),
        Quiz("q_b1_5_1_7", "lesson_b1_5_1", "multiple_choice", "Từ 'Juice' nghĩa là gì?", "Từ 'Juice' nghĩa là gì?", listOf("Nước ép", "Cà phê", "Sữa tươi", "Trà đá"), "Nước ép", "'Juice' là nước ép trái cây.", 2, 7),
        Quiz("q_b1_5_1_8", "lesson_b1_5_1", "multiple_choice", "Từ 'Noodles' có nghĩa là gì?", "Từ 'Noodles' có nghĩa là gì?", listOf("Mì, phở, bún", "Bánh mì", "Thịt gà", "Cà phê"), "Mì, phở, bún", "'Noodles' là các món sợi như mì, bún, phở.", 2, 8),
        Quiz("q_b1_5_1_9", "lesson_b1_5_1", "multiple_choice", "Danh từ nào KHÔNG đếm trực tiếp được?", "Danh từ nào KHÔNG đếm trực tiếp được?", listOf("Water", "Apple", "Banana", "Egg"), "Water", "'Water' là danh từ không đếm được.", 2, 9),
        Quiz("q_b1_5_1_10", "lesson_b1_5_1", "multiple_choice", "Chọn cụm từ đúng:", "Chọn cụm từ đúng:", listOf("a cup of coffee", "a coffee", "one coffees", "many coffee"), "a cup of coffee", "Dùng 'a cup of' để đếm ly cà phê.", 2, 10),
        Quiz("q_b1_5_1_11", "lesson_b1_5_1", "multiple_choice", "Chọn câu đúng ngữ pháp:", "Chọn câu đúng ngữ pháp:", listOf("Eat more green vegetables.", "Eat more green vegetable.", "Eats more green vegetables.", "Eat a vegetables."), "Eat more green vegetables.", "Danh từ đếm được số nhiều 'vegetables' không dùng với 'a'.", 2, 11),
        Quiz("q_b1_5_1_12", "lesson_b1_5_1", "multiple_choice", "Điền từ đúng: 'She likes fresh orange ___.'", "Điền từ đúng: 'She likes fresh orange ___.'", listOf("juice", "bread", "rice", "chicken"), "juice", "'orange juice' là nước cam ép.", 2, 12),
        Quiz("q_b1_5_1_13", "lesson_b1_5_1", "multiple_choice", "Dịch câu: 'Cá tươi rất tốt cho sức khỏe.'", "Dịch câu: 'Cá tươi rất tốt cho sức khỏe.'", listOf("Fresh fish is good for health.", "Roast chicken is delicious.", "Drink enough water.", "I buy fresh bread."), "Fresh fish is good for health.", "'fish' là danh từ không đếm được ở đây nên đi với 'is'.", 2, 13),
        Quiz("q_b1_5_1_14", "lesson_b1_5_1", "multiple_choice", "Điền từ: 'Please drink enough ___.' (nước)", "Điền từ: 'Please drink enough ___.' (nước)", listOf("water", "noodles", "rice", "bread"), "water", "'drink water' nghĩa là uống nước.", 2, 14),
        Quiz("q_b1_5_1_15", "lesson_b1_5_1", "multiple_choice", "Câu 'Beef noodles are delicious.' nghĩa là gì?", "Câu 'Beef noodles are delicious.' nghĩa là gì?", listOf("Phở bò rất ngon.", "Thịt gà nướng rất ngon.", "Bánh mì buổi sáng rất tươi.", "Cam và táo rất tốt cho sức khỏe."), "Phở bò rất ngon.", "'beef noodles' thường chỉ phở bò hoặc mì bò.", 2, 15),

        // lesson_b1_5_2
        Quiz("q_b1_5_2_1", "lesson_b1_5_2", "multiple_choice", "Từ 'Menu' nghĩa là gì?", "Từ 'Menu' nghĩa là gì?", listOf("Thực đơn", "Hóa đơn", "Cái bàn", "Quán cà phê"), "Thực đơn", "'Menu' là thực đơn.", 2, 1),
        Quiz("q_b1_5_2_2", "lesson_b1_5_2", "multiple_choice", "Từ 'Bill' trong nhà hàng nghĩa là gì?", "Từ 'Bill' trong nhà hàng nghĩa là gì?", listOf("Hóa đơn", "Thực đơn", "Món tráng miệng", "Cà phê đá"), "Hóa đơn", "'Bill' là hóa đơn thanh toán.", 2, 2),
        Quiz("q_b1_5_2_3", "lesson_b1_5_2", "multiple_choice", "Từ 'Waiter' chỉ ai?", "Từ 'Waiter' chỉ ai?", listOf("Nhân viên phục vụ", "Đầu bếp", "Khách hàng", "Thu ngân"), "Nhân viên phục vụ", "'Waiter' là nhân viên phục vụ bàn.", 2, 3),
        Quiz("q_b1_5_2_4", "lesson_b1_5_2", "multiple_choice", "Động từ 'Order' trong quán ăn nghĩa là gì?", "Động từ 'Order' trong quán ăn nghĩa là gì?", listOf("Gọi món", "Nấu ăn", "Rửa chén", "Tính tiền"), "Gọi món", "'Order' nghĩa là gọi món.", 2, 4),
        Quiz("q_b1_5_2_5", "lesson_b1_5_2", "multiple_choice", "Từ 'Iced' trong 'iced tea' nghĩa là gì?", "Từ 'Iced' trong 'iced tea' nghĩa là gì?", listOf("Có đá", "Nóng", "Ngọt", "Không đường"), "Có đá", "'Iced tea' là trà đá.", 2, 5),
        Quiz("q_b1_5_2_6", "lesson_b1_5_2", "multiple_choice", "Cụm từ 'Less sugar' nghĩa là gì?", "Cụm từ 'Less sugar' nghĩa là gì?", listOf("Ít đường", "Nhiều đường", "Ít đá", "Không đá"), "Ít đường", "'Less sugar' là ít đường.", 2, 6),
        Quiz("q_b1_5_2_7", "lesson_b1_5_2", "multiple_choice", "Cụm 'Take away' có nghĩa là gì?", "Cụm 'Take away' có nghĩa là gì?", listOf("Mang đi", "Ăn tại chỗ", "Đặt bàn", "Thanh toán thẻ"), "Mang đi", "'Take away' là mang đồ ăn/uống đi.", 2, 7),
        Quiz("q_b1_5_2_8", "lesson_b1_5_2", "multiple_choice", "Tính từ 'Delicious' nghĩa là gì?", "Tính từ 'Delicious' nghĩa là gì?", listOf("Ngon miệng", "Đắt tiền", "Chua", "Cay"), "Ngon miệng", "'Delicious' là rất ngon.", 2, 8),
        Quiz("q_b1_5_2_9", "lesson_b1_5_2", "multiple_choice", "Câu nào lịch sự nhất để gọi một ly cà phê đá?", "Câu nào lịch sự nhất để gọi một ly cà phê đá?", listOf("I'd like an iced coffee, please.", "Give me iced coffee.", "Iced coffee now.", "Want iced coffee."), "I'd like an iced coffee, please.", "'I'd like..., please' là mẫu câu gọi món lịch sự.", 2, 9),
        Quiz("q_b1_5_2_10", "lesson_b1_5_2", "multiple_choice", "Khi muốn đặt bàn cho 2 người, bạn nói gì?", "Khi muốn đặt bàn cho 2 người, bạn nói gì?", listOf("A table for two, please.", "A menu for two, please.", "A bill for two, please.", "Two waiters, please."), "A table for two, please.", "'A table for + số người' dùng khi vào quán.", 2, 10),
        Quiz("q_b1_5_2_11", "lesson_b1_5_2", "multiple_choice", "Câu 'Are you ready to order?' do ai hỏi?", "Câu 'Are you ready to order?' do ai hỏi?", listOf("Nhân viên phục vụ hỏi khách", "Khách hỏi đầu bếp", "Khách hỏi tính tiền", "Bạn bè hỏi tuổi nhau"), "Nhân viên phục vụ hỏi khách", "Phục vụ hỏi khách đã sẵn sàng gọi món chưa.", 2, 11),
        Quiz("q_b1_5_2_12", "lesson_b1_5_2", "multiple_choice", "Câu nào dùng để xin thực đơn?", "Câu nào dùng để xin thực đơn?", listOf("Could I see the menu, please?", "Could we have the bill, please?", "Is it to take away?", "This cake is delicious."), "Could I see the menu, please?", "'Could I see the menu, please?' là câu xin thực đơn.", 2, 12),
        Quiz("q_b1_5_2_13", "lesson_b1_5_2", "multiple_choice", "Khi muốn tính tiền, bạn nói gì?", "Khi muốn tính tiền, bạn nói gì?", listOf("Could we have the bill, please?", "Could I see the menu?", "I'd like less sugar.", "A table for two."), "Could we have the bill, please?", "Dùng 'Could we have the bill, please?' để xin hóa đơn.", 2, 13),
        Quiz("q_b1_5_2_14", "lesson_b1_5_2", "multiple_choice", "Câu hỏi 'For here or to take away?' có nghĩa là gì?", "Câu hỏi 'For here or to take away?' có nghĩa là gì?", listOf("Dùng tại quán hay mang đi?", "Trà nóng hay trà đá?", "Ít đường hay nhiều đường?", "Trả tiền mặt hay thẻ?"), "Dùng tại quán hay mang đi?", "Nhân viên hỏi khách dùng tại chỗ hay mang về.", 2, 14),
        Quiz("q_b1_5_2_15", "lesson_b1_5_2", "multiple_choice", "Dịch câu: 'Chiếc bánh này thật sự rất ngon.'", "Dịch câu: 'Chiếc bánh này thật sự rất ngon.'", listOf("This cake is really delicious.", "This coffee is iced.", "The waiter is polite.", "Here is the menu."), "This cake is really delicious.", "'really delicious' là thật sự rất ngon.", 2, 15),

        // lesson_b1_5_3
        Quiz("q_b1_5_3_1", "lesson_b1_5_3", "multiple_choice", "Động từ 'Prefer' nghĩa là gì?", "Động từ 'Prefer' nghĩa là gì?", listOf("Thích hơn", "Ghét", "Nấu ăn", "Gọi món"), "Thích hơn", "'Prefer' nghĩa là thích cái gì hơn.", 2, 1),
        Quiz("q_b1_5_3_2", "lesson_b1_5_3", "multiple_choice", "Động từ 'Dislike' nghĩa là gì?", "Động từ 'Dislike' nghĩa là gì?", listOf("Không thích", "Rất yêu thích", "Thích hơn", "Đói bụng"), "Không thích", "'Dislike' là không thích.", 2, 2),
        Quiz("q_b1_5_3_3", "lesson_b1_5_3", "multiple_choice", "Tính từ 'Sweet' có nghĩa là gì?", "Tính từ 'Sweet' có nghĩa là gì?", listOf("Ngọt", "Chua", "Cay", "Mặn"), "Ngọt", "'Sweet' là ngọt.", 2, 3),
        Quiz("q_b1_5_3_4", "lesson_b1_5_3", "multiple_choice", "Tính từ 'Spicy' có nghĩa là gì?", "Tính từ 'Spicy' có nghĩa là gì?", listOf("Cay", "Ngọt", "Chua", "Mặn"), "Cay", "'Spicy' là cay.", 2, 4),
        Quiz("q_b1_5_3_5", "lesson_b1_5_3", "multiple_choice", "Tính từ 'Salty' chỉ vị gì?", "Tính từ 'Salty' chỉ vị gì?", listOf("Mặn", "Chua", "Ngọt", "Đắng"), "Mặn", "'Salty' nghĩa là mặn.", 2, 5),
        Quiz("q_b1_5_3_6", "lesson_b1_5_3", "multiple_choice", "Tính từ 'Sour' chỉ vị gì?", "Tính từ 'Sour' chỉ vị gì?", listOf("Chua", "Mặn", "Cay", "Ngọt"), "Chua", "'Sour' nghĩa là chua.", 2, 6),
        Quiz("q_b1_5_3_7", "lesson_b1_5_3", "multiple_choice", "Tính từ 'Favorite' nghĩa là gì?", "Tính từ 'Favorite' nghĩa là gì?", listOf("Yêu thích nhất", "Bình thường", "Đói bụng", "Cay nồng"), "Yêu thích nhất", "'Favorite' là yêu thích nhất.", 2, 7),
        Quiz("q_b1_5_3_8", "lesson_b1_5_3", "multiple_choice", "Tính từ 'Hungry' nghĩa là gì?", "Tính từ 'Hungry' nghĩa là gì?", listOf("Đói bụng", "No bụng", "Khát nước", "Buồn ngủ"), "Đói bụng", "'Hungry' là đói bụng.", 2, 8),
        Quiz("q_b1_5_3_9", "lesson_b1_5_3", "multiple_choice", "Chọn giới từ đúng: 'I prefer tea ___ coffee.'", "Chọn giới từ đúng: 'I prefer tea ___ coffee.'", listOf("to", "than", "for", "with"), "to", "Cấu trúc 'prefer A to B' dùng giới từ 'to'.", 2, 9),
        Quiz("q_b1_5_3_10", "lesson_b1_5_3", "multiple_choice", "Điền dạng động từ đúng: 'I love ___ seafood.'", "Điền dạng động từ đúng: 'I love ___ seafood.'", listOf("eating", "eat", "eats", "ate"), "eating", "Sau 'love' dùng V-ing để chỉ sở thích.", 2, 10),
        Quiz("q_b1_5_3_11", "lesson_b1_5_3", "multiple_choice", "Điền từ: 'Lemons taste ___.' (vị chua)", "Điền từ: 'Lemons taste ___.' (vị chua)", listOf("sour", "sweet", "salty", "spicy"), "sour", "Chanh có vị chua (sour).", 2, 11),
        Quiz("q_b1_5_3_12", "lesson_b1_5_3", "multiple_choice", "Điền từ: 'The soup is a little ___.' (hơi mặn)", "Điền từ: 'The soup is a little ___.' (hơi mặn)", listOf("salty", "sweet", "hungry", "favorite"), "salty", "'salty' nghĩa là mặn.", 2, 12),
        Quiz("q_b1_5_3_13", "lesson_b1_5_3", "multiple_choice", "Dịch câu: 'Phở là món ăn yêu thích nhất của tôi.'", "Dịch câu: 'Phở là món ăn yêu thích nhất của tôi.'", listOf("Pho is my favorite dish.", "Pho is very spicy.", "I dislike pho.", "I am hungry for pho."), "Pho is my favorite dish.", "'my favorite dish' là món ăn yêu thích nhất của tôi.", 2, 13),
        Quiz("q_b1_5_3_14", "lesson_b1_5_3", "multiple_choice", "Dịch câu: 'Tôi không thích đồ ăn quá cay.'", "Dịch câu: 'Tôi không thích đồ ăn quá cay.'", listOf("I dislike very spicy food.", "I love sweet mangoes.", "I prefer tea to coffee.", "I am hungry now."), "I dislike very spicy food.", "'very spicy food' là đồ ăn rất cay.", 2, 14),
        Quiz("q_b1_5_3_15", "lesson_b1_5_3", "multiple_choice", "Khi bạn thấy đói và rủ bạn bè đi ăn, bạn nói gì?", "Khi bạn thấy đói và rủ bạn bè đi ăn, bạn nói gì?", listOf("I am hungry. Let's eat!", "This mango is sweet.", "I like green tea.", "The soup is salty."), "I am hungry. Let's eat!", "'I am hungry. Let's eat!' nghĩa là 'Tôi đói rồi. Đi ăn thôi!'.", 2, 15),

        // lesson_b1_6_1
        Quiz("q_b1_6_1_1", "lesson_b1_6_1", "multiple_choice", "Từ 'Shirt' là trang phục nào?", "Từ 'Shirt' là trang phục nào?", listOf("Áo sơ mi", "Áo thun", "Quần jean", "Váy liền"), "Áo sơ mi", "'Shirt' là áo sơ mi.", 2, 1),
        Quiz("q_b1_6_1_2", "lesson_b1_6_1", "multiple_choice", "Từ 'T-shirt' nghĩa là gì?", "Từ 'T-shirt' nghĩa là gì?", listOf("Áo thun", "Áo khoác", "Áo sơ mi", "Cái mũ"), "Áo thun", "'T-shirt' là áo phông / áo thun.", 2, 2),
        Quiz("q_b1_6_1_3", "lesson_b1_6_1", "multiple_choice", "Từ 'Dress' nghĩa là gì?", "Từ 'Dress' nghĩa là gì?", listOf("Váy liền", "Áo khoác", "Đôi giày", "Quần jean"), "Váy liền", "'Dress' là váy liền thân.", 2, 3),
        Quiz("q_b1_6_1_4", "lesson_b1_6_1", "multiple_choice", "Từ 'Jacket' nghĩa tiếng Việt là gì?", "Từ 'Jacket' nghĩa tiếng Việt là gì?", listOf("Áo khoác", "Áo thun", "Quần tây", "Giày thể thao"), "Áo khoác", "'Jacket' là áo khoác.", 2, 4),
        Quiz("q_b1_6_1_5", "lesson_b1_6_1", "multiple_choice", "Từ 'Shoes' nghĩa là gì?", "Từ 'Shoes' nghĩa là gì?", listOf("Đôi giày", "Cái mũ", "Quần jean", "Áo sơ mi"), "Đôi giày", "'Shoes' là giày.", 2, 5),
        Quiz("q_b1_6_1_6", "lesson_b1_6_1", "multiple_choice", "Từ 'Hat' nghĩa là gì?", "Từ 'Hat' nghĩa là gì?", listOf("Mũ, nón", "Áo khoác", "Váy", "Giày"), "Mũ, nón", "'Hat' là cái mũ.", 2, 6),
        Quiz("q_b1_6_1_7", "lesson_b1_6_1", "multiple_choice", "Từ 'Light' khi đi trước tên màu sắc nghĩa là gì?", "Từ 'Light' khi đi trước tên màu sắc nghĩa là gì?", listOf("Sáng màu, nhạt", "Tối màu, đậm", "Rất nhỏ", "Rất rộng"), "Sáng màu, nhạt", "'Light + màu' nghĩa là màu nhạt (vd: light blue).", 2, 7),
        Quiz("q_b1_6_1_8", "lesson_b1_6_1", "multiple_choice", "Từ 'Dark' khi đi trước tên màu sắc nghĩa là gì?", "Từ 'Dark' khi đi trước tên màu sắc nghĩa là gì?", listOf("Tối màu, đậm", "Nhạt màu", "Mềm mại", "Thoải mái"), "Tối màu, đậm", "'Dark + màu' nghĩa là màu đậm (vd: dark green).", 2, 8),
        Quiz("q_b1_6_1_9", "lesson_b1_6_1", "multiple_choice", "Chọn động từ to be đúng: 'My black shoes ___ comfortable.'", "Chọn động từ to be đúng: 'My black shoes ___ comfortable.'", listOf("are", "is", "am", "was"), "are", "'shoes' ở dạng số nhiều nên dùng 'are'.", 2, 9),
        Quiz("q_b1_6_1_10", "lesson_b1_6_1", "multiple_choice", "Chọn động từ đúng: 'He ___ a white shirt to work.'", "Chọn động từ đúng: 'He ___ a white shirt to work.'", listOf("wears", "wear", "wearing", "is wear"), "wears", "Chủ ngữ 'He' ở hiện tại đơn nên dùng 'wears'.", 2, 10),
        Quiz("q_b1_6_1_11", "lesson_b1_6_1", "multiple_choice", "Điền từ đúng: 'Wear a ___ in the sun.'", "Điền từ đúng: 'Wear a ___ in the sun.'", listOf("hat", "shoes", "jeans", "dress"), "hat", "Sau mạo từ 'a' dùng danh từ số ít 'hat'.", 2, 11),
        Quiz("q_b1_6_1_12", "lesson_b1_6_1", "multiple_choice", "Câu nào dùng từ chỉ định đúng?", "Câu nào dùng từ chỉ định đúng?", listOf("This blue T-shirt is soft.", "These blue T-shirt is soft.", "This shoes are black.", "Those jacket is green."), "This blue T-shirt is soft.", "'This' đi với danh từ số ít 'T-shirt'.", 2, 12),
        Quiz("q_b1_6_1_13", "lesson_b1_6_1", "multiple_choice", "Dịch câu: 'Mặc áo khoác vào đi, trời lạnh đấy.'", "Dịch câu: 'Mặc áo khoác vào đi, trời lạnh đấy.'", listOf("Put on your jacket, it is cold.", "Take off your hat, it is hot.", "I wear jeans on weekends.", "She bought a red dress."), "Put on your jacket, it is cold.", "'Put on' nghĩa là mặc vào.", 2, 13),
        Quiz("q_b1_6_1_14", "lesson_b1_6_1", "multiple_choice", "Dịch cụm từ 'áo khoác xanh lá đậm':", "Dịch cụm từ 'áo khoác xanh lá đậm':", listOf("dark green jacket", "light green jacket", "dark blue shirt", "light red dress"), "dark green jacket", "'dark green' là xanh lá đậm.", 2, 14),
        Quiz("q_b1_6_1_15", "lesson_b1_6_1", "multiple_choice", "Câu 'What do you wear to school?' hỏi về điều gì?", "Câu 'What do you wear to school?' hỏi về điều gì?", listOf("Bạn mặc gì khi đi học?", "Bạn mua quần áo ở đâu?", "Áo của bạn giá bao nhiêu?", "Bạn thích màu nào?"), "Bạn mặc gì khi đi học?", "'wear' là mặc.", 2, 15),

        // lesson_b1_6_2
        Quiz("q_b1_6_2_1", "lesson_b1_6_2", "multiple_choice", "Từ 'Price' nghĩa là gì?", "Từ 'Price' nghĩa là gì?", listOf("Giá cả", "Kích cỡ", "Khách hàng", "Biên lai"), "Giá cả", "'Price' là giá bán.", 2, 1),
        Quiz("q_b1_6_2_2", "lesson_b1_6_2", "multiple_choice", "Từ 'Cheap' nghĩa là gì?", "Từ 'Cheap' nghĩa là gì?", listOf("Rẻ", "Đắt", "Mới", "Đẹp"), "Rẻ", "'Cheap' nghĩa là rẻ.", 2, 2),
        Quiz("q_b1_6_2_3", "lesson_b1_6_2", "multiple_choice", "Từ 'Expensive' nghĩa là gì?", "Từ 'Expensive' nghĩa là gì?", listOf("Đắt tiền", "Giá rẻ", "Giảm giá", "Miễn phí"), "Đắt tiền", "'Expensive' là đắt tiền.", 2, 3),
        Quiz("q_b1_6_2_4", "lesson_b1_6_2", "multiple_choice", "Từ 'Discount' nghĩa là gì?", "Từ 'Discount' nghĩa là gì?", listOf("Giảm giá", "Thuế", "Tiền thối", "Hóa đơn"), "Giảm giá", "'Discount' là sự giảm giá, chiết khấu.", 2, 4),
        Quiz("q_b1_6_2_5", "lesson_b1_6_2", "multiple_choice", "Từ 'Customer' nghĩa là gì?", "Từ 'Customer' nghĩa là gì?", listOf("Khách hàng", "Nhân viên", "Quản lý", "Tài xế"), "Khách hàng", "'Customer' là khách hàng.", 2, 5),
        Quiz("q_b1_6_2_6", "lesson_b1_6_2", "multiple_choice", "Động từ 'Buy' nghĩa là gì?", "Động từ 'Buy' nghĩa là gì?", listOf("Mua", "Bán", "Mặc", "Hỏi"), "Mua", "'Buy' là mua.", 2, 6),
        Quiz("q_b1_6_2_7", "lesson_b1_6_2", "multiple_choice", "Động từ 'Cost' nghĩa là gì?", "Động từ 'Cost' nghĩa là gì?", listOf("Có giá là", "Giảm giá", "Mặc thử", "Thanh toán"), "Có giá là", "'Cost' diễn tả giá tiền của món đồ.", 2, 7),
        Quiz("q_b1_6_2_8", "lesson_b1_6_2", "multiple_choice", "Cụm từ 'On sale' nghĩa là gì?", "Cụm từ 'On sale' nghĩa là gì?", listOf("Đang giảm giá", "Quá đắt", "Hết cỡ", "Mới về"), "Đang giảm giá", "'On sale' là đang bán khuyến mãi/giảm giá.", 2, 8),
        Quiz("q_b1_6_2_9", "lesson_b1_6_2", "multiple_choice", "Câu hỏi giá chuẩn cho một chiếc áo:", "Câu hỏi giá chuẩn cho một chiếc áo:", listOf("How much is this shirt?", "How many is this shirt?", "How much are this shirt?", "What price this shirt?"), "How much is this shirt?", "Dùng 'How much is' với danh từ số ít.", 2, 9),
        Quiz("q_b1_6_2_10", "lesson_b1_6_2", "multiple_choice", "Câu hỏi giá đúng cho đôi giày (số nhiều):", "Câu hỏi giá đúng cho đôi giày (số nhiều):", listOf("How much are these shoes?", "How much is these shoes?", "How much does shoes?", "How many are these shoes?"), "How much are these shoes?", "Dùng 'How much are' với danh từ số nhiều.", 2, 10),
        Quiz("q_b1_6_2_11", "lesson_b1_6_2", "multiple_choice", "Điền trợ động từ đúng: 'How much ___ it cost?'", "Điền trợ động từ đúng: 'How much ___ it cost?'", listOf("does", "do", "is", "are"), "does", "Chủ ngữ 'it' + động từ thường 'cost' cần trợ động từ 'does'.", 2, 11),
        Quiz("q_b1_6_2_12", "lesson_b1_6_2", "multiple_choice", "Chia động từ đúng: 'This hat ___ ten dollars.'", "Chia động từ đúng: 'This hat ___ ten dollars.'", listOf("costs", "cost", "costing", "are cost"), "costs", "'This hat' số ít nên 'cost' thêm 's'.", 2, 12),
        Quiz("q_b1_6_2_13", "lesson_b1_6_2", "multiple_choice", "Dịch câu: 'Chiếc đồng hồ đó đắt quá.'", "Dịch câu: 'Chiếc đồng hồ đó đắt quá.'", listOf("That watch is too expensive.", "These socks are very cheap.", "The price is fair.", "I want to buy a coat."), "That watch is too expensive.", "'too expensive' nghĩa là quá đắt.", 2, 13),
        Quiz("q_b1_6_2_14", "lesson_b1_6_2", "multiple_choice", "Dịch câu: 'Hôm nay đang có giảm giá 20%.'", "Dịch câu: 'Hôm nay đang có giảm giá 20%.'", listOf("There is a twenty percent discount today.", "The shoes cost twenty dollars.", "I buy a new coat today.", "The customer is happy."), "There is a twenty percent discount today.", "'twenty percent discount' là giảm giá 20%.", 2, 14),
        Quiz("q_b1_6_2_15", "lesson_b1_6_2", "multiple_choice", "Điền từ: 'I want to ___ a new coat.' (mua)", "Điền từ: 'I want to ___ a new coat.' (mua)", listOf("buy", "cost", "sale", "price"), "buy", "'want to buy' là muốn mua.", 2, 15),

        // lesson_b1_6_3
        Quiz("q_b1_6_3_1", "lesson_b1_6_3", "multiple_choice", "Từ 'Size' có nghĩa là gì?", "Từ 'Size' có nghĩa là gì?", listOf("Kích cỡ", "Màu sắc", "Giá tiền", "Hóa đơn"), "Kích cỡ", "'Size' là kích cỡ quần áo, giày dép.", 2, 1),
        Quiz("q_b1_6_3_2", "lesson_b1_6_3", "multiple_choice", "Từ 'Small' chỉ cỡ nào?", "Từ 'Small' chỉ cỡ nào?", listOf("Nhỏ (cỡ S)", "Vừa (cỡ M)", "Lớn (cỡ L)", "Rất lớn"), "Nhỏ (cỡ S)", "'Small' là cỡ nhỏ.", 2, 2),
        Quiz("q_b1_6_3_3", "lesson_b1_6_3", "multiple_choice", "Từ 'Medium' chỉ cỡ nào?", "Từ 'Medium' chỉ cỡ nào?", listOf("Vừa (cỡ M)", "Nhỏ (cỡ S)", "Lớn (cỡ L)", "Quá nhỏ"), "Vừa (cỡ M)", "'Medium' là cỡ trung bình / vừa.", 2, 3),
        Quiz("q_b1_6_3_4", "lesson_b1_6_3", "multiple_choice", "Từ 'Large' chỉ cỡ nào?", "Từ 'Large' chỉ cỡ nào?", listOf("Lớn (cỡ L)", "Nhỏ (cỡ S)", "Vừa (cỡ M)", "Siêu nhỏ"), "Lớn (cỡ L)", "'Large' là cỡ lớn.", 2, 4),
        Quiz("q_b1_6_3_5", "lesson_b1_6_3", "multiple_choice", "Cụm động từ 'Try on' nghĩa là gì?", "Cụm động từ 'Try on' nghĩa là gì?", listOf("Mặc thử", "Trả tiền", "Đổi hàng", "Gói quà"), "Mặc thử", "'Try on' nghĩa là mặc thử đồ.", 2, 5),
        Quiz("q_b1_6_3_6", "lesson_b1_6_3", "multiple_choice", "Động từ 'Fit' nghĩa là gì?", "Động từ 'Fit' nghĩa là gì?", listOf("Vừa vặn", "Rộng thùng thình", "Chật chội", "Giảm giá"), "Vừa vặn", "'Fit' nghĩa là vừa vặn.", 2, 6),
        Quiz("q_b1_6_3_7", "lesson_b1_6_3", "multiple_choice", "Từ 'Cash' nghĩa là gì?", "Từ 'Cash' nghĩa là gì?", listOf("Tiền mặt", "Thẻ tín dụng", "Biên lai", "Túi giấy"), "Tiền mặt", "'Cash' là tiền mặt.", 2, 7),
        Quiz("q_b1_6_3_8", "lesson_b1_6_3", "multiple_choice", "Cụm từ 'Credit card' nghĩa là gì?", "Cụm từ 'Credit card' nghĩa là gì?", listOf("Thẻ tín dụng", "Tiền mặt", "Hóa đơn", "Mã giảm giá"), "Thẻ tín dụng", "'Credit card' là thẻ tín dụng.", 2, 8),
        Quiz("q_b1_6_3_9", "lesson_b1_6_3", "multiple_choice", "Điền giới từ đúng: 'I will pay ___ cash.'", "Điền giới từ đúng: 'I will pay ___ cash.'", listOf("in", "on", "at", "for"), "in", "Trả bằng tiền mặt dùng cụm 'pay in cash'.", 2, 9),
        Quiz("q_b1_6_3_10", "lesson_b1_6_3", "multiple_choice", "Câu nào dùng để hỏi nhân viên xem có cỡ nhỏ không?", "Câu nào dùng để hỏi nhân viên xem có cỡ nhỏ không?", listOf("Do you have this in small?", "Do you pay in small?", "Is this a receipt?", "What is your name?"), "Do you have this in small?", "'Do you have this in + [size]?' dùng khi hỏi cỡ.", 2, 10),
        Quiz("q_b1_6_3_11", "lesson_b1_6_3", "multiple_choice", "Câu nào hỏi nơi thanh toán?", "Câu nào hỏi nơi thanh toán?", listOf("Where can I pay for this?", "What size do you wear?", "Can I try it on?", "Does it fit you?"), "Where can I pay for this?", "'pay for this' là trả tiền cho món này.", 2, 11),
        Quiz("q_b1_6_3_12", "lesson_b1_6_3", "multiple_choice", "Chia động từ đúng: 'The shirt ___ me very well.'", "Chia động từ đúng: 'The shirt ___ me very well.'", listOf("fits", "fit", "fitting", "are fit"), "fits", "'The shirt' số ít nên động từ 'fit' thêm 's'.", 2, 12),
        Quiz("q_b1_6_3_13", "lesson_b1_6_3", "multiple_choice", "Dịch câu: 'Quán có nhận thẻ tín dụng không?'", "Dịch câu: 'Quán có nhận thẻ tín dụng không?'", listOf("Do you accept credit cards?", "Do you have this in medium?", "Can I try on these jeans?", "Here is your receipt."), "Do you accept credit cards?", "'accept credit cards' nghĩa là chấp nhận thanh toán thẻ tín dụng.", 2, 13),
        Quiz("q_b1_6_3_14", "lesson_b1_6_3", "multiple_choice", "Câu 'This jacket is too large for me.' nghĩa là gì?", "Câu 'This jacket is too large for me.' nghĩa là gì?", listOf("Chiếc áo khoác này quá rộng so với tôi.", "Chiếc áo khoác này rất vừa vặn.", "Chiếc áo khoác này quá đắt.", "Tôi muốn trả bằng tiền mặt."), "Chiếc áo khoác này quá rộng so với tôi.", "'too large' là quá rộng/lớn.", 2, 14),
        Quiz("q_b1_6_3_15", "lesson_b1_6_3", "multiple_choice", "Khi thu ngân nói 'Here is your receipt!', họ đang đưa gì cho bạn?", "Khi thu ngân nói 'Here is your receipt!', họ đang đưa gì cho bạn?", listOf("Biên lai / hóa đơn thanh toán", "Thẻ tín dụng", "Áo cỡ M", "Tiền mặt"), "Biên lai / hóa đơn thanh toán", "'receipt' là biên lai mua hàng.", 2, 15)
    )
}
