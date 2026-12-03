package com.example.mystudyapp.data.seed

import com.example.mystudyapp.data.model.Grammar
import com.example.mystudyapp.data.model.Listening
import com.example.mystudyapp.data.model.Pronunciation
import com.example.mystudyapp.data.model.Quiz
import com.example.mystudyapp.data.model.Vocabulary

object BeginnerUnits1To3Data {

    val vocabularies: List<Vocabulary> = listOf(
        // lesson_b1_1_2: Introducing Yourself
        Vocabulary("v_b1_1_2_1", "lesson_b1_1_2", "Name", "tên", "tên", "noun", "My name is Minh.", "Tên tôi là Minh.", "Tên tôi là Minh.", "", "/neɪm/", 1),
        Vocabulary("v_b1_1_2_2", "lesson_b1_1_2", "First name", "tên riêng", "tên riêng", "noun", "My first name is Lan.", "Tên riêng của tôi là Lan.", "Tên riêng của tôi là Lan.", "", "/ˈfɜːrst neɪm/", 2),
        Vocabulary("v_b1_1_2_3", "lesson_b1_1_2", "Last name", "họ", "họ", "noun", "Her last name is Nguyen.", "Họ của cô ấy là Nguyễn.", "Họ của cô ấy là Nguyễn.", "", "/ˈlæst neɪm/", 3),
        Vocabulary("v_b1_1_2_4", "lesson_b1_1_2", "Age", "tuổi", "tuổi", "noun", "Please write your age here.", "Vui lòng ghi tuổi của bạn vào đây.", "Vui lòng ghi tuổi của bạn vào đây.", "", "/eɪdʒ/", 4),
        Vocabulary("v_b1_1_2_5", "lesson_b1_1_2", "Years old", "tuổi (đơn vị)", "tuổi (đơn vị)", "phrase", "I am twenty-two years old.", "Tôi hai mươi hai tuổi.", "Tôi hai mươi hai tuổi.", "", "/jɪrz oʊld/", 5),
        Vocabulary("v_b1_1_2_6", "lesson_b1_1_2", "Introduce", "giới thiệu", "giới thiệu", "verb", "Let me introduce myself.", "Để tôi tự giới thiệu về mình.", "Để tôi tự giới thiệu về mình.", "", "/ˌɪntrəˈduːs/", 6),
        Vocabulary("v_b1_1_2_7", "lesson_b1_1_2", "Live", "sống", "sống", "verb", "I live in Ho Chi Minh City.", "Tôi sống ở Thành phố Hồ Chí Minh.", "Tôi sống ở Thành phố Hồ Chí Minh.", "", "/lɪv/", 7),
        Vocabulary("v_b1_1_2_8", "lesson_b1_1_2", "Student", "sinh viên, học sinh", "sinh viên, học sinh", "noun", "I am a university student.", "Tôi là sinh viên đại học.", "Tôi là sinh viên đại học.", "", "/ˈstuːdnt/", 8),
        Vocabulary("v_b1_1_2_9", "lesson_b1_1_2", "Hobby", "sở thích", "sở thích", "noun", "My hobby is reading books.", "Sở thích của tôi là đọc sách.", "Sở thích của tôi là đọc sách.", "", "/ˈhɑːbi/", 9),
        Vocabulary("v_b1_1_2_10", "lesson_b1_1_2", "Glad", "vui mừng", "vui mừng", "adjective", "I am glad to meet you.", "Tôi rất vui mừng được gặp bạn.", "Tôi rất vui mừng được gặp bạn.", "", "/ɡlæd/", 10),

        // lesson_b1_1_3: Asking 'How Are You?'
        Vocabulary("v_b1_1_3_1", "lesson_b1_1_3", "Well", "khỏe, tốt", "khỏe, tốt", "adjective", "I am doing very well today.", "Hôm nay tôi rất khỏe.", "Hôm nay tôi rất khỏe.", "", "/wel/", 1),
        Vocabulary("v_b1_1_3_2", "lesson_b1_1_3", "Great", "tuyệt vời", "tuyệt vời", "adjective", "I feel great after resting.", "Tôi cảm thấy tuyệt vời sau khi nghỉ ngơi.", "Tôi cảm thấy tuyệt vời sau khi nghỉ ngơi.", "", "/ɡreɪt/", 2),
        Vocabulary("v_b1_1_3_3", "lesson_b1_1_3", "Not bad", "không tệ, cũng ổn", "không tệ, cũng ổn", "phrase", "Not bad, thanks for asking.", "Cũng ổn, cảm ơn đã hỏi thăm.", "Cũng ổn, cảm ơn đã hỏi thăm.", "", "/nɑːt bæd/", 3),
        Vocabulary("v_b1_1_3_4", "lesson_b1_1_3", "Tired", "mệt mỏi", "mệt mỏi", "adjective", "I am a bit tired today.", "Hôm nay tôi hơi mệt một chút.", "Hôm nay tôi hơi mệt một chút.", "", "/ˈtaɪərd/", 4),
        Vocabulary("v_b1_1_3_5", "lesson_b1_1_3", "Busy", "bận rộn", "bận rộn", "adjective", "She is very busy this week.", "Tuần này cô ấy rất bận.", "Tuần này cô ấy rất bận.", "", "/ˈbɪzi/", 5),
        Vocabulary("v_b1_1_3_6", "lesson_b1_1_3", "Happy", "vui vẻ", "vui vẻ", "adjective", "We are happy to see you.", "Chúng tôi rất vui khi gặp bạn.", "Chúng tôi rất vui khi gặp bạn.", "", "/ˈhæpi/", 6),
        Vocabulary("v_b1_1_3_7", "lesson_b1_1_3", "Thanks", "cảm ơn", "cảm ơn", "noun", "Thanks a lot for your help.", "Cảm ơn rất nhiều vì sự giúp đỡ của bạn.", "Cảm ơn rất nhiều vì sự giúp đỡ của bạn.", "", "/θæŋks/", 7),
        Vocabulary("v_b1_1_3_8", "lesson_b1_1_3", "You're welcome", "không có chi", "không có chi", "phrase", "You're welcome! Anytime.", "Không có chi! Bất cứ lúc nào.", "Không có chi! Bất cứ lúc nào.", "", "/jʊr ˈwelkəm/", 8),
        Vocabulary("v_b1_1_3_9", "lesson_b1_1_3", "How's it going?", "dạo này sao rồi?", "dạo này sao rồi?", "phrase", "Hey Tom, how's it going?", "Chào Tom, dạo này sao rồi?", "Chào Tom, dạo này sao rồi?", "", "/haʊz ɪt ˈɡoʊɪŋ/", 9),
        Vocabulary("v_b1_1_3_10", "lesson_b1_1_3", "Take care", "bảo trọng, giữ gìn sức khỏe", "bảo trọng, giữ gìn sức khỏe", "phrase", "See you soon, take care!", "Hẹn sớm gặp lại, giữ gìn sức khỏe nhé!", "Hẹn sớm gặp lại, giữ gìn sức khỏe nhé!", "", "/teɪk ker/", 10),

        // lesson_b1_2_1: Where Are You From?
        Vocabulary("v_b1_2_1_1", "lesson_b1_2_1", "Country", "quốc gia, đất nước", "quốc gia, đất nước", "noun", "Vietnam is a beautiful country.", "Việt Nam là một đất nước xinh đẹp.", "Việt Nam là một đất nước xinh đẹp.", "", "/ˈkʌntri/", 1),
        Vocabulary("v_b1_2_1_2", "lesson_b1_2_1", "Nationality", "quốc tịch", "quốc tịch", "noun", "What is your nationality?", "Quốc tịch của bạn là gì?", "Quốc tịch của bạn là gì?", "", "/ˌnæʃəˈnæləti/", 2),
        Vocabulary("v_b1_2_1_3", "lesson_b1_2_1", "City", "thành phố", "thành phố", "noun", "Hanoi is a historic city.", "Hà Nội là một thành phố lịch sử.", "Hà Nội là một thành phố lịch sử.", "", "/ˈsɪti/", 3),
        Vocabulary("v_b1_2_1_4", "lesson_b1_2_1", "Hometown", "quê hương", "quê hương", "noun", "My hometown is Da Nang.", "Quê hương của tôi là Đà Nẵng.", "Quê hương của tôi là Đà Nẵng.", "", "/ˈhoʊmtaʊn/", 4),
        Vocabulary("v_b1_2_1_5", "lesson_b1_2_1", "Vietnam", "nước Việt Nam", "nước Việt Nam", "noun", "I come from Vietnam.", "Tôi đến từ Việt Nam.", "Tôi đến từ Việt Nam.", "", "/ˌviːetˈnɑːm/", 5),
        Vocabulary("v_b1_2_1_6", "lesson_b1_2_1", "Vietnamese", "người Việt / tiếng Việt", "người Việt / tiếng Việt", "adjective", "I am Vietnamese.", "Tôi là người Việt Nam.", "Tôi là người Việt Nam.", "", "/ˌviːetnəˈmiːz/", 6),
        Vocabulary("v_b1_2_1_7", "lesson_b1_2_1", "Japan", "nước Nhật Bản", "nước Nhật Bản", "noun", "Kenji is from Japan.", "Kenji đến từ Nhật Bản.", "Kenji đến từ Nhật Bản.", "", "/dʒəˈpæn/", 7),
        Vocabulary("v_b1_2_1_8", "lesson_b1_2_1", "Japanese", "người Nhật / tiếng Nhật", "người Nhật / tiếng Nhật", "adjective", "She speaks Japanese very well.", "Cô ấy nói tiếng Nhật rất giỏi.", "Cô ấy nói tiếng Nhật rất giỏi.", "", "/ˌdʒæpəˈniːz/", 8),
        Vocabulary("v_b1_2_1_9", "lesson_b1_2_1", "Language", "ngôn ngữ", "ngôn ngữ", "noun", "English is an international language.", "Tiếng Anh là một ngôn ngữ quốc tế.", "Tiếng Anh là một ngôn ngữ quốc tế.", "", "/ˈlæŋɡwɪdʒ/", 9),
        Vocabulary("v_b1_2_1_10", "lesson_b1_2_1", "Speak", "nói (ngôn ngữ)", "nói (ngôn ngữ)", "verb", "I speak English and Vietnamese.", "Tôi nói tiếng Anh và tiếng Việt.", "Tôi nói tiếng Anh và tiếng Việt.", "", "/spiːk/", 10),

        // lesson_b1_2_2: Jobs & Occupations
        Vocabulary("v_b1_2_2_1", "lesson_b1_2_2", "Job", "công việc, nghề nghiệp", "công việc, nghề nghiệp", "noun", "I love my new job.", "Tôi yêu công việc mới của mình.", "Tôi yêu công việc mới của mình.", "", "/dʒɑːb/", 1),
        Vocabulary("v_b1_2_2_2", "lesson_b1_2_2", "Teacher", "giáo viên", "giáo viên", "noun", "My sister is an English teacher.", "Chị tôi là giáo viên tiếng Anh.", "Chị tôi là giáo viên tiếng Anh.", "", "/ˈtiːtʃər/", 2),
        Vocabulary("v_b1_2_2_3", "lesson_b1_2_2", "Doctor", "bác sĩ", "bác sĩ", "noun", "The doctor works at a hospital.", "Bác sĩ làm việc tại bệnh viện.", "Bác sĩ làm việc tại bệnh viện.", "", "/ˈdɑːktər/", 3),
        Vocabulary("v_b1_2_2_4", "lesson_b1_2_2", "Engineer", "kỹ sư", "kỹ sư", "noun", "He is a software engineer.", "Anh ấy là kỹ sư phần mềm.", "Anh ấy là kỹ sư phần mềm.", "", "/ˌendʒɪˈnɪr/", 4),
        Vocabulary("v_b1_2_2_5", "lesson_b1_2_2", "Nurse", "y tá", "y tá", "noun", "The nurse is very kind.", "Cô y tá rất tốt bụng.", "Cô y tá rất tốt bụng.", "", "/nɜːrs/", 5),
        Vocabulary("v_b1_2_2_6", "lesson_b1_2_2", "Office worker", "nhân viên văn phòng", "nhân viên văn phòng", "noun", "She is an office worker downtown.", "Cô ấy là nhân viên văn phòng ở trung tâm.", "Cô ấy là nhân viên văn phòng ở trung tâm.", "", "/ˈɔːfɪs ˈwɜːrkər/", 6),
        Vocabulary("v_b1_2_2_7", "lesson_b1_2_2", "Chef", "đầu bếp", "đầu bếp", "noun", "The chef cooks delicious food.", "Đầu bếp nấu những món ăn rất ngon.", "Đầu bếp nấu những món ăn rất ngon.", "", "/ʃef/", 7),
        Vocabulary("v_b1_2_2_8", "lesson_b1_2_2", "Driver", "tài xế", "tài xế", "noun", "My uncle is a bus driver.", "Chú tôi là tài xế xe buýt.", "Chú tôi là tài xế xe buýt.", "", "/ˈdraɪvər/", 8),
        Vocabulary("v_b1_2_2_9", "lesson_b1_2_2", "Company", "công ty", "công ty", "noun", "He works for a tech company.", "Anh ấy làm việc cho một công ty công nghệ.", "Anh ấy làm việc cho một công ty công nghệ.", "", "/ˈkʌmpəni/", 9),
        Vocabulary("v_b1_2_2_10", "lesson_b1_2_2", "Work", "làm việc", "làm việc", "verb", "I work from Monday to Friday.", "Tôi làm việc từ thứ Hai đến thứ Sáu.", "Tôi làm việc từ thứ Hai đến thứ Sáu.", "", "/wɜːrk/", 10),

        // lesson_b1_2_3: Contact Details & Numbers
        Vocabulary("v_b1_2_3_1", "lesson_b1_2_3", "Phone number", "số điện thoại", "số điện thoại", "noun", "What is your phone number?", "Số điện thoại của bạn là gì?", "Số điện thoại của bạn là gì?", "", "/foʊn ˈnʌmbər/", 1),
        Vocabulary("v_b1_2_3_2", "lesson_b1_2_3", "Email", "thư điện tử", "thư điện tử", "noun", "Please send me an email.", "Vui lòng gửi cho tôi một email.", "Vui lòng gửi cho tôi một email.", "", "/ˈiːmeɪl/", 2),
        Vocabulary("v_b1_2_3_3", "lesson_b1_2_3", "Address", "địa chỉ", "địa chỉ", "noun", "Write down your home address.", "Hãy viết địa chỉ nhà của bạn ra.", "Hãy viết địa chỉ nhà của bạn ra.", "", "/ˈædres/", 3),
        Vocabulary("v_b1_2_3_4", "lesson_b1_2_3", "Zero", "số không", "số không", "number", "My number starts with zero nine.", "Số của tôi bắt đầu bằng không chín.", "Số của tôi bắt đầu bằng không chín.", "", "/ˈzɪroʊ/", 4),
        Vocabulary("v_b1_2_3_5", "lesson_b1_2_3", "Double", "gấp đôi, hai số giống nhau", "gấp đôi, hai số giống nhau", "adjective", "It is double five at the end.", "Ở cuối là hai số năm liên tiếp.", "Ở cuối là hai số năm liên tiếp.", "", "/ˈdʌbl/", 5),
        Vocabulary("v_b1_2_3_6", "lesson_b1_2_3", "Spell", "đánh vần", "đánh vần", "verb", "Could you spell your name?", "Bạn có thể đánh vần tên của bạn không?", "Bạn có thể đánh vần tên của bạn không?", "", "/spel/", 6),
        Vocabulary("v_b1_2_3_7", "lesson_b1_2_3", "At (@)", "ký tự a còng", "ký tự a còng", "preposition", "My email is lan at gmail dot com.", "Email của tôi là lan a còng gmail chấm com.", "Email của tôi là lan a còng gmail chấm com.", "", "/æt/", 7),
        Vocabulary("v_b1_2_3_8", "lesson_b1_2_3", "Dot", "dấu chấm", "dấu chấm", "noun", "Don't forget the dot before com.", "Đừng quên dấu chấm trước chữ com.", "Đừng quên dấu chấm trước chữ com.", "", "/dɑːt/", 8),
        Vocabulary("v_b1_2_3_9", "lesson_b1_2_3", "Call", "gọi điện", "gọi điện", "verb", "Call me tonight at eight.", "Tối nay gọi cho tôi lúc tám giờ nhé.", "Tối nay gọi cho tôi lúc tám giờ nhé.", "", "/kɔːl/", 9),
        Vocabulary("v_b1_2_3_10", "lesson_b1_2_3", "Message", "tin nhắn", "tin nhắn", "noun", "I got your message this morning.", "Tôi đã nhận được tin nhắn của bạn sáng nay.", "Tôi đã nhận được tin nhắn của bạn sáng nay.", "", "/ˈmesɪdʒ/", 10),

        // lesson_b1_3_1: Family Members
        Vocabulary("v_b1_3_1_1", "lesson_b1_3_1", "Family", "gia đình", "gia đình", "noun", "I have a warm family.", "Tôi có một gia đình ấm áp.", "Tôi có một gia đình ấm áp.", "", "/ˈfæməli/", 1),
        Vocabulary("v_b1_3_1_2", "lesson_b1_3_1", "Parents", "bố mẹ", "bố mẹ", "noun", "My parents live in Hue.", "Bố mẹ tôi sống ở Huế.", "Bố mẹ tôi sống ở Huế.", "", "/ˈperənts/", 2),
        Vocabulary("v_b1_3_1_3", "lesson_b1_3_1", "Father", "bố, cha", "bố, cha", "noun", "My father likes drinking tea.", "Bố tôi thích uống trà.", "Bố tôi thích uống trà.", "", "/ˈfɑːðər/", 3),
        Vocabulary("v_b1_3_1_4", "lesson_b1_3_1", "Mother", "mẹ", "mẹ", "noun", "My mother is a great cook.", "Mẹ tôi là một người nấu ăn rất ngon.", "Mẹ tôi là một người nấu ăn rất ngon.", "", "/ˈmʌðər/", 4),
        Vocabulary("v_b1_3_1_5", "lesson_b1_3_1", "Brother", "anh trai / em trai", "anh trai / em trai", "noun", "I have one younger brother.", "Tôi có một em trai.", "Tôi có một em trai.", "", "/ˈbrʌðər/", 5),
        Vocabulary("v_b1_3_1_6", "lesson_b1_3_1", "Sister", "chị gái / em gái", "chị gái / em gái", "noun", "My older sister works in a bank.", "Chị gái tôi làm việc ở ngân hàng.", "Chị gái tôi làm việc ở ngân hàng.", "", "/ˈsɪstər/", 6),
        Vocabulary("v_b1_3_1_7", "lesson_b1_3_1", "Grandfather", "ông (nội/ngoại)", "ông (nội/ngoại)", "noun", "My grandfather is seventy years old.", "Ông tôi năm nay bảy mươi tuổi.", "Ông tôi năm nay bảy mươi tuổi.", "", "/ˈɡrænfɑːðər/", 7),
        Vocabulary("v_b1_3_1_8", "lesson_b1_3_1", "Grandmother", "bà (nội/ngoại)", "bà (nội/ngoại)", "noun", "My grandmother tells lovely stories.", "Bà tôi kể những câu chuyện rất hay.", "Bà tôi kể những câu chuyện rất hay.", "", "/ˈɡrænmʌðər/", 8),
        Vocabulary("v_b1_3_1_9", "lesson_b1_3_1", "Cousin", "anh/chị/em họ", "anh/chị/em họ", "noun", "My cousin is visiting this weekend.", "Anh họ tôi sẽ đến thăm vào cuối tuần này.", "Anh họ tôi sẽ đến thăm vào cuối tuần này.", "", "/ˈkʌzn/", 9),
        Vocabulary("v_b1_3_1_10", "lesson_b1_3_1", "Only child", "con một", "con một", "phrase", "She is an only child.", "Cô ấy là con một.", "Cô ấy là con một.", "", "/ˈoʊnli tʃaɪld/", 10),

        // lesson_b1_3_2: Describing Appearance
        Vocabulary("v_b1_3_2_1", "lesson_b1_3_2", "Tall", "cao", "cao", "adjective", "My brother is very tall.", "Anh trai tôi rất cao.", "Anh trai tôi rất cao.", "", "/tɔːl/", 1),
        Vocabulary("v_b1_3_2_2", "lesson_b1_3_2", "Short", "thấp, ngắn", "thấp, ngắn", "adjective", "She has short black hair.", "Cô ấy có mái tóc đen ngắn.", "Cô ấy có mái tóc đen ngắn.", "", "/ʃɔːrt/", 2),
        Vocabulary("v_b1_3_2_3", "lesson_b1_3_2", "Slim", "mảnh khảnh, thon gọn", "mảnh khảnh, thon gọn", "adjective", "He looks slim and healthy.", "Anh ấy trông thon gọn và khỏe mạnh.", "Anh ấy trông thon gọn và khỏe mạnh.", "", "/slɪm/", 3),
        Vocabulary("v_b1_3_2_4", "lesson_b1_3_2", "Young", "trẻ", "trẻ", "adjective", "Our new manager is quite young.", "Quản lý mới của chúng tôi khá trẻ.", "Quản lý mới của chúng tôi khá trẻ.", "", "/jʌŋ/", 4),
        Vocabulary("v_b1_3_2_5", "lesson_b1_3_2", "Old", "già, lớn tuổi", "già, lớn tuổi", "adjective", "My grandpa is old but active.", "Ông tôi lớn tuổi nhưng vẫn năng động.", "Ông tôi lớn tuổi nhưng vẫn năng động.", "", "/oʊld/", 5),
        Vocabulary("v_b1_3_2_6", "lesson_b1_3_2", "Hair", "tóc", "tóc", "noun", "Her hair is long and straight.", "Tóc cô ấy dài và thẳng.", "Tóc cô ấy dài và thẳng.", "", "/her/", 6),
        Vocabulary("v_b1_3_2_7", "lesson_b1_3_2", "Eyes", "đôi mắt", "đôi mắt", "noun", "He has bright brown eyes.", "Anh ấy có đôi mắt nâu sáng.", "Anh ấy có đôi mắt nâu sáng.", "", "/aɪz/", 7),
        Vocabulary("v_b1_3_2_8", "lesson_b1_3_2", "Glasses", "kính mắt", "kính mắt", "noun", "I wear glasses when I read.", "Tôi đeo kính khi đọc sách.", "Tôi đeo kính khi đọc sách.", "", "/ˈɡlæsɪz/", 8),
        Vocabulary("v_b1_3_2_9", "lesson_b1_3_2", "Handsome", "đẹp trai", "đẹp trai", "adjective", "He looks handsome in a suit.", "Anh ấy trông rất điển trai khi mặc vest.", "Anh ấy trông rất điển trai khi mặc vest.", "", "/ˈhænsəm/", 9),
        Vocabulary("v_b1_3_2_10", "lesson_b1_3_2", "Friendly", "thân thiện", "thân thiện", "adjective", "She has a friendly smile.", "Cô ấy có nụ cười thân thiện.", "Cô ấy có nụ cười thân thiện.", "", "/ˈfrendli/", 10),

        // lesson_b1_3_3: Possessives & Relationships
        Vocabulary("v_b1_3_3_1", "lesson_b1_3_3", "My", "của tôi", "của tôi", "determiner", "This is my best friend.", "Đây là người bạn thân nhất của tôi.", "Đây là người bạn thân nhất của tôi.", "", "/maɪ/", 1),
        Vocabulary("v_b1_3_3_2", "lesson_b1_3_3", "Your", "của bạn", "của bạn", "determiner", "Is that your backpack?", "Kia có phải ba lô của bạn không?", "Kia có phải ba lô của bạn không?", "", "/jʊr/", 2),
        Vocabulary("v_b1_3_3_3", "lesson_b1_3_3", "His", "của anh ấy", "của anh ấy", "determiner", "His jacket is blue.", "Áo khoác của anh ấy màu xanh dương.", "Áo khoác của anh ấy màu xanh dương.", "", "/hɪz/", 3),
        Vocabulary("v_b1_3_3_4", "lesson_b1_3_3", "Her", "của cô ấy", "của cô ấy", "determiner", "Her brother lives in London.", "Anh trai của cô ấy sống ở Luân Đôn.", "Anh trai của cô ấy sống ở Luân Đôn.", "", "/hɜːr/", 4),
        Vocabulary("v_b1_3_3_5", "lesson_b1_3_3", "Our", "của chúng tôi", "của chúng tôi", "determiner", "Our house is near the park.", "Nhà của chúng tôi gần công viên.", "Nhà của chúng tôi gần công viên.", "", "/ˈaʊər/", 5),
        Vocabulary("v_b1_3_3_6", "lesson_b1_3_3", "Their", "của họ", "của họ", "determiner", "Their dog is very playful.", "Chú chó của họ rất nghịch ngợm.", "Chú chó của họ rất nghịch ngợm.", "", "/ðer/", 6),
        Vocabulary("v_b1_3_3_7", "lesson_b1_3_3", "Husband", "chồng", "chồng", "noun", "Her husband is an architect.", "Chồng cô ấy là một kiến trúc sư.", "Chồng cô ấy là một kiến trúc sư.", "", "/ˈhʌzbənd/", 7),
        Vocabulary("v_b1_3_3_8", "lesson_b1_3_3", "Wife", "vợ", "vợ", "noun", "His wife teaches music.", "Vợ anh ấy dạy âm nhạc.", "Vợ anh ấy dạy âm nhạc.", "", "/waɪf/", 8),
        Vocabulary("v_b1_3_3_9", "lesson_b1_3_3", "Friend", "bạn bè", "bạn bè", "noun", "Nam is my childhood friend.", "Nam là bạn thuở nhỏ của tôi.", "Nam là bạn thuở nhỏ của tôi.", "", "/frend/", 9),
        Vocabulary("v_b1_3_3_10", "lesson_b1_3_3", "Neighbor", "hàng xóm", "hàng xóm", "noun", "Our neighbor is very helpful.", "Hàng xóm của chúng tôi rất hay giúp đỡ.", "Hàng xóm của chúng tôi rất hay giúp đỡ.", "", "/ˈneɪbər/", 10)
    )

    val grammars: List<Grammar> = listOf(
        Grammar(
            id = "g_b1_1_2_1",
            lessonId = "lesson_b1_1_2",
            title = "Introducing Yourself with 'To Be'",
            titleVi = "Giới thiệu bản thân với động từ 'To Be'",
            explanation = "Use 'am / is / are' to state your name, age, and basic personal facts.",
            explanationVi = "1. GIỚI THIỆU TÊN:\n- My name is + [Tên] (Tên tôi là...)\n- I am + [Tên] / I'm + [Tên] (Tôi là...)\n\n2. NÓI TUỔI:\n- I am + [số tuổi] + years old.\n- Lưu ý: Trong tiếng Anh dùng động từ 'to be' (am/is/are) cho tuổi, KHÔNG dùng 'have'.\n\n3. NÓI NƠI Ở & NGHỀ NGHIỆP:\n- I live in + [Thành phố/Đất nước].\n- I am a/an + [Nghề nghiệp] (VD: I am a student).",
            examples = listOf("My name is Minh. I'm twenty years old.", "I live in Hanoi.", "I am a student. Glad to meet you!"),
            examplesVi = listOf("Tên tôi là Minh. Tôi hai mươi tuổi.", "Tôi sống ở Hà Nội.", "Tôi là sinh viên. Rất vui được gặp bạn!"),
            order = 1
        ),
        Grammar(
            id = "g_b1_1_3_1",
            lessonId = "lesson_b1_1_3",
            title = "Asking and Answering About Wellbeing",
            titleVi = "Hỏi thăm và trả lời về sức khỏe, cảm xúc",
            explanation = "Learn natural ways to ask how someone is and reply politely.",
            explanationVi = "1. CÁC CÁCH HỎI THĂM:\n- How are you? (Trang trọng / phổ thông)\n- How's it going? (Thân mật với bạn bè)\n\n2. CÁCH TRẢ LỜI TÍCH CỰC & TRUNG TÍNH:\n- I'm fine / I'm doing well / Great! (Rất tốt)\n- Not bad, thanks. (Cũng ổn, cảm ơn)\n- I'm a bit tired / busy. (Hơi mệt / hơi bận)\n\n3. LỊCH SỰ ĐÁP LẠI:\n- Thank you / Thanks. And you? (Cảm ơn. Còn bạn?)\n- You're welcome! (Không có chi!)",
            examples = listOf("How's it going? - Not bad, thanks!", "I am a bit tired today.", "Thank you for asking! - You're welcome."),
            examplesVi = listOf("Dạo này sao rồi? - Cũng ổn, cảm ơn!", "Hôm nay tôi hơi mệt một chút.", "Cảm ơn đã hỏi thăm! - Không có chi."),
            order = 1
        ),
        Grammar(
            id = "g_b1_2_1_1",
            lessonId = "lesson_b1_2_1",
            title = "Countries, Nationalities & 'Be From'",
            titleVi = "Cách nói Quốc gia, Quốc tịch với 'Be from'",
            explanation = "Differentiate between country nouns and nationality adjectives.",
            explanationVi = "1. HỎI NGUỒN GỐC:\n- Where are you from? (Bạn đến từ đâu?)\n- Where is he/she from? (Anh ấy/Cô ấy đến từ đâu?)\n\n2. CÁCH TRẢ LỜI:\n- S + be + from + [Tên quốc gia/thành phố]: I am from Vietnam.\n- S + be + [Quốc tịch]: I am Vietnamese. (Không dùng 'from' trước quốc tịch).\n\n3. NÓI VỀ NGÔN NGỮ:\n- I speak + [Ngôn ngữ]: I speak Vietnamese and English.",
            examples = listOf("Where are you from? - I am from Vietnam.", "He is Japanese. He is from Tokyo.", "I speak English and Vietnamese."),
            examplesVi = listOf("Bạn đến từ đâu? - Tôi đến từ Việt Nam.", "Anh ấy là người Nhật. Anh ấy đến từ Tokyo.", "Tôi nói tiếng Anh và tiếng Việt."),
            order = 1
        ),
        Grammar(
            id = "g_b1_2_2_1",
            lessonId = "lesson_b1_2_2",
            title = "Articles 'a / an' with Jobs",
            titleVi = "Mạo từ 'a / an' khi nói về nghề nghiệp",
            explanation = "Always use 'a' or 'an' before a singular job noun in English.",
            explanationVi = "1. HỎI NGHỀ NGHIỆP:\n- What do you do? / What is your job?\n\n2. QUY TẮC DÙNG 'A' VÀ 'AN':\n- Dùng 'a' trước danh từ bắt đầu bằng âm phụ âm: a teacher, a doctor, a chef.\n- Dùng 'an' trước danh từ bắt đầu bằng âm nguyên âm (u, e, o, a, i): an engineer, an office worker.\n\n3. NÓI NƠI LÀM VIỆC:\n- I work at a school / hospital.\n- He works for a tech company.",
            examples = listOf("What do you do? - I am an engineer.", "She is a doctor at a big hospital.", "My uncle works for a bus company."),
            examplesVi = listOf("Bạn làm nghề gì? - Tôi là kỹ sư.", "Cô ấy là bác sĩ ở một bệnh viện lớn.", "Chú tôi làm việc cho một công ty xe buýt."),
            order = 1
        ),
        Grammar(
            id = "g_b1_2_3_1",
            lessonId = "lesson_b1_2_3",
            title = "Reading Phone Numbers & Email Addresses",
            titleVi = "Cách đọc số điện thoại và địa chỉ Email",
            explanation = "Learn standard conventions for sharing phone numbers and emails aloud.",
            explanationVi = "1. ĐỌC SỐ ĐIỆN THOẠI:\n- Đọc từng chữ số một (0 đọc là 'zero' hoặc 'oh').\n- Hai số giống nhau liên tiếp dùng 'double': 55 -> double five.\n\n2. ĐỌC ĐỊA CHỈ EMAIL:\n- '@' đọc là 'at'.\n- '.' đọc là 'dot'.\n- VD: minh.le@gmail.com -> 'minh dot le at gmail dot com'.\n\n3. HỎI ĐÁNH VẦN:\n- How do you spell that? / Could you spell your name?",
            examples = listOf("My phone number is zero-nine-double-five.", "Her email is hoa at gmail dot com.", "Could you spell your last name, please?"),
            examplesVi = listOf("Số điện thoại của tôi là 0955.", "Email của cô ấy là hoa@gmail.com.", "Bạn có thể đánh vần họ của bạn được không?"),
            order = 1
        ),
        Grammar(
            id = "g_b1_3_1_1",
            lessonId = "lesson_b1_3_1",
            title = "Talking About Family with 'Have / Has'",
            titleVi = "Nói về thành viên gia đình với 'Have / Has'",
            explanation = "Use 'have' with I/you/we/they and 'has' with he/she/it.",
            explanationVi = "1. CHIA ĐỘNG TỪ HAVE / HAS:\n- I / You / We / They + have: I have one younger brother.\n- He / She / It + has: She has two sisters.\n\n2. HỎI SỐ LƯỢNG ANH CHỊ EM:\n- Do you have any brothers or sisters?\n- How many people are there in your family? -> There are four people in my family.\n\n3. CON MỘT:\n- I am an only child.",
            examples = listOf("There are four people in my family.", "I have one brother and one sister.", "He has a large family."),
            examplesVi = listOf("Gia đình tôi có bốn người.", "Tôi có một anh trai và một chị gái.", "Anh ấy có một gia đình lớn."),
            order = 1
        ),
        Grammar(
            id = "g_b1_3_2_1",
            lessonId = "lesson_b1_3_2",
            title = "Describing Appearance: 'Be' vs 'Have'",
            titleVi = "Mô tả ngoại hình: Phân biệt 'To Be' và 'Have'",
            explanation = "Use 'be + adjective' for height/build/personality and 'have + noun' for hair/eyes.",
            explanationVi = "1. DÙNG 'TO BE' (am/is/are) + TÍNH TỪ:\n- Chiều cao & vóc dáng: He is tall and slim.\n- Tuổi tác & tính cách: She is young and friendly.\n\n2. DÙNG 'HAVE / HAS' + CỤM DANH TỪ:\n- Tóc & mắt: She has long black hair. He has brown eyes.\n- Đeo kính: I wear glasses (hoặc He has glasses).\n\n3. TRẬT TỰ TÍNH TỪ CƠ BẢN:\n- Độ dài trước màu sắc: short black hair (KHÔNG nói black short hair).",
            examples = listOf("He is tall and handsome.", "She has short black hair and brown eyes.", "My grandmother is friendly and wears glasses."),
            examplesVi = listOf("Anh ấy cao và đẹp trai.", "Cô ấy có tóc đen ngắn và mắt nâu.", "Bà tôi thân thiện và đeo kính."),
            order = 1
        ),
        Grammar(
            id = "g_b1_3_3_1",
            lessonId = "lesson_b1_3_3",
            title = "Possessive Adjectives & Possessive 's",
            titleVi = "Tính từ sở hữu và Sở hữu cách ('s)",
            explanation = "Show ownership or family relationships clearly.",
            explanationVi = "1. TÍNH TỪ SỞ HỮU (luôn đứng trước danh từ):\n- I -> my (của tôi) | You -> your (của bạn)\n- He -> his (của anh ấy) | She -> her (của cô ấy)\n- We -> our (của chúng tôi) | They -> their (của họ)\n\n2. SỞ HỮU CÁCH ('s):\n- Thêm 's sau tên người/danh từ số ít để chỉ sự sở hữu:\n- VD: Lan's brother (anh trai của Lan), my father's car (xe của bố tôi).",
            examples = listOf("This is my best friend, Nam.", "Her husband is an architect.", "Lan's mother is a music teacher."),
            examplesVi = listOf("Đây là bạn thân của tôi, Nam.", "Chồng của cô ấy là kiến trúc sư.", "Mẹ của Lan là giáo viên âm nhạc."),
            order = 1
        )
    )

    val grammarQuickQuizzes: List<Quiz> = listOf(
        // lesson_b1_1_2
        Quiz("gq_b1_1_2_1", "lesson_b1_1_2", "grammar_quick", "Câu nào dùng để giới thiệu tuổi đúng ngữ pháp tiếng Anh?", "Câu nào dùng để giới thiệu tuổi đúng ngữ pháp tiếng Anh?", listOf("I am twenty years old.", "I have twenty years old.", "I am twenty year.", "My age have twenty."), "I am twenty years old.", "Tiếng Anh dùng động từ 'to be' (am/is/are) khi nói tuổi, không dùng 'have'.", 2, 1),
        Quiz("gq_b1_1_2_2", "lesson_b1_1_2", "grammar_quick", "Từ 'Last name' có nghĩa là gì?", "Từ 'Last name' có nghĩa là gì?", listOf("Họ", "Tên riêng", "Tên đệm", "Biệt danh"), "Họ", "'Last name' nghĩa là họ (family name), còn 'first name' là tên riêng.", 2, 2),
        Quiz("gq_b1_1_2_3", "lesson_b1_1_2", "grammar_quick", "Điền từ thích hợp: 'I ___ in Ho Chi Minh City.'", "Điền từ thích hợp: 'I ___ in Ho Chi Minh City.'", listOf("live", "name", "am", "age"), "live", "'live in + địa điểm' nghĩa là sống ở đâu đó.", 2, 3),
        Quiz("gq_b1_1_2_4", "lesson_b1_1_2", "grammar_quick", "Câu nào đúng khi giới thiệu nghề sinh viên?", "Câu nào đúng khi giới thiệu nghề sinh viên?", listOf("I am a student.", "I am student.", "I live student.", "I have a student."), "I am a student.", "Trước danh từ nghề nghiệp số ít cần có mạo từ 'a/an'.", 2, 4),
        Quiz("gq_b1_1_2_5", "lesson_b1_1_2", "grammar_quick", "Cụm từ nào dùng để xin phép tự giới thiệu bản thân?", "Cụm từ nào dùng để xin phép tự giới thiệu bản thân?", listOf("Let me introduce myself.", "See you later.", "How are you?", "What is your age?"), "Let me introduce myself.", "'Let me introduce myself' nghĩa là 'Để tôi tự giới thiệu'.", 2, 5),

        // lesson_b1_1_3
        Quiz("gq_b1_1_3_1", "lesson_b1_1_3", "grammar_quick", "Câu hỏi thân mật giữa bạn bè tương đương 'How are you?' là gì?", "Câu hỏi thân mật giữa bạn bè tương đương 'How are you?' là gì?", listOf("How's it going?", "You're welcome.", "Take care.", "Not bad."), "How's it going?", "'How's it going?' dùng để hỏi thăm bạn bè rất tự nhiên.", 2, 1),
        Quiz("gq_b1_1_3_2", "lesson_b1_1_3", "grammar_quick", "Khi ai đó nói 'Thanks!', bạn đáp lại lịch sự thế nào?", "Khi ai đó nói 'Thanks!', bạn đáp lại lịch sự thế nào?", listOf("You're welcome.", "I am tired.", "How's it going?", "Take care."), "You're welcome.", "'You're welcome' nghĩa là 'Không có chi'.", 2, 2),
        Quiz("gq_b1_1_3_3", "lesson_b1_1_3", "grammar_quick", "Cụm từ 'Not bad' mang ý nghĩa gì?", "Cụm từ 'Not bad' mang ý nghĩa gì?", listOf("Cũng ổn, không tệ", "Rất mệt mỏi", "Quá tệ", "Rất bận rộn"), "Cũng ổn, không tệ", "'Not bad' là cách trả lời khi mọi thứ bình thường, ổn thỏa.", 2, 3),
        Quiz("gq_b1_1_3_4", "lesson_b1_1_3", "grammar_quick", "Nếu hôm nay bạn cảm thấy hơi mệt, bạn nói gì?", "Nếu hôm nay bạn cảm thấy hơi mệt, bạn nói gì?", listOf("I am a bit tired.", "I feel great.", "You're welcome.", "I am very happy."), "I am a bit tired.", "'tired' có nghĩa là mệt mỏi.", 2, 4),
        Quiz("gq_b1_1_3_5", "lesson_b1_1_3", "grammar_quick", "Câu 'Take care!' dùng khi nào?", "Câu 'Take care!' dùng khi nào?", listOf("Khi chào tạm biệt và chúc giữ gìn sức khỏe", "Khi mới gặp lần đầu", "Khi hỏi tên", "Khi cảm ơn ai đó"), "Khi chào tạm biệt và chúc giữ gìn sức khỏe", "'Take care!' nghĩa là 'Bảo trọng / Giữ gìn sức khỏe nhé!'.", 2, 5),

        // lesson_b1_2_1
        Quiz("gq_b1_2_1_1", "lesson_b1_2_1", "grammar_quick", "Câu nào hỏi quê quán của người khác?", "Câu nào hỏi quê quán của người khác?", listOf("Where are you from?", "How are you?", "What is your name?", "How old are you?"), "Where are you from?", "'Where are you from?' nghĩa là 'Bạn đến từ đâu?'.", 2, 1),
        Quiz("gq_b1_2_1_2", "lesson_b1_2_1", "grammar_quick", "Câu nào đúng ngữ pháp khi nói về quốc tịch?", "Câu nào đúng ngữ pháp khi nói về quốc tịch?", listOf("I am Vietnamese.", "I am from Vietnamese.", "I from Vietnam.", "I speak Vietnam."), "I am Vietnamese.", "Trước tính từ chỉ quốc tịch không dùng giới từ 'from'.", 2, 2),
        Quiz("gq_b1_2_1_3", "lesson_b1_2_1", "grammar_quick", "Điền vào chỗ trống: 'Kenji is ___ Japan.'", "Điền vào chỗ trống: 'Kenji is ___ Japan.'", listOf("from", "at", "on", "with"), "from", "Cấu trúc 'be from + tên quốc gia' chỉ nơi xuất thân.", 2, 3),
        Quiz("gq_b1_2_1_4", "lesson_b1_2_1", "grammar_quick", "Động từ nào đi với ngôn ngữ: 'I ___ English.'", "Động từ nào đi với ngôn ngữ: 'I ___ English.'", listOf("speak", "live", "am", "from"), "speak", "'speak + ngôn ngữ' nghĩa là nói thứ tiếng nào đó.", 2, 4),
        Quiz("gq_b1_2_1_5", "lesson_b1_2_1", "grammar_quick", "Từ 'Hometown' nghĩa là gì?", "Từ 'Hometown' nghĩa là gì?", listOf("Quê hương", "Quốc tịch", "Ngôn ngữ", "Thủ đô"), "Quê hương", "'Hometown' là quê hương nơi bạn sinh ra hoặc lớn lên.", 2, 5),

        // lesson_b1_2_2
        Quiz("gq_b1_2_2_1", "lesson_b1_2_2", "grammar_quick", "Chọn câu đúng: 'He is ___ engineer.'", "Chọn câu đúng: 'He is ___ engineer.'", listOf("an", "a", "the", "from"), "an", "'engineer' bắt đầu bằng nguyên âm /e/ nên dùng 'an'.", 2, 1),
        Quiz("gq_b1_2_2_2", "lesson_b1_2_2", "grammar_quick", "Chọn mạo từ đúng: 'My sister is ___ teacher.'", "Chọn mạo từ đúng: 'My sister is ___ teacher.'", listOf("a", "an", "two", "are"), "a", "'teacher' bắt đầu bằng phụ âm /t/ nên dùng 'a'.", 2, 2),
        Quiz("gq_b1_2_2_3", "lesson_b1_2_2", "grammar_quick", "Câu hỏi nào dùng để hỏi nghề nghiệp?", "Câu hỏi nào dùng để hỏi nghề nghiệp?", listOf("What do you do?", "Where are you from?", "How are you?", "What is your city?"), "What do you do?", "'What do you do?' là câu hỏi thông dụng về nghề nghiệp.", 2, 3),
        Quiz("gq_b1_2_2_4", "lesson_b1_2_2", "grammar_quick", "Chọn từ đúng: 'She is ___ office worker.'", "Chọn từ đúng: 'She is ___ office worker.'", listOf("an", "a", "in", "at"), "an", "'office' bắt đầu bằng nguyên âm nên dùng 'an office worker'.", 2, 4),
        Quiz("gq_b1_2_2_5", "lesson_b1_2_2", "grammar_quick", "Giới từ nào đúng: 'He works ___ a tech company.'", "Giới từ nào đúng: 'He works ___ a tech company.'", listOf("for", "on", "to", "under"), "for", "'work for a company' nghĩa là làm việc cho một công ty.", 2, 5),

        // lesson_b1_2_3
        Quiz("gq_b1_2_3_1", "lesson_b1_2_3", "grammar_quick", "Trong tiếng Anh, ký tự '@' trong email đọc là gì?", "Trong tiếng Anh, ký tự '@' trong email đọc là gì?", listOf("at", "dot", "and", "zero"), "at", "Ký tự '@' trong email được đọc là 'at'.", 2, 1),
        Quiz("gq_b1_2_3_2", "lesson_b1_2_3", "grammar_quick", "Dấu chấm '.' trong địa chỉ email đọc là gì?", "Dấu chấm '.' trong địa chỉ email đọc là gì?", listOf("dot", "at", "double", "call"), "dot", "Dấu chấm trong email và website được đọc là 'dot'.", 2, 2),
        Quiz("gq_b1_2_3_3", "lesson_b1_2_3", "grammar_quick", "Số '88' khi đọc số điện thoại thường đọc là gì?", "Số '88' khi đọc số điện thoại thường đọc là gì?", listOf("double eight", "two eight", "pair eight", "eight dot eight"), "double eight", "Hai số giống nhau liền nhau đọc là 'double + số'.", 2, 3),
        Quiz("gq_b1_2_3_4", "lesson_b1_2_3", "grammar_quick", "Khi muốn nhờ ai đó đánh vần tên, bạn hỏi thế nào?", "Khi muốn nhờ ai đó đánh vần tên, bạn hỏi thế nào?", listOf("Could you spell your name?", "What is your job?", "Where do you live?", "Call me tonight."), "Could you spell your name?", "'spell' nghĩa là đánh vần từng chữ cái.", 2, 4),
        Quiz("gq_b1_2_3_5", "lesson_b1_2_3", "grammar_quick", "Số 0 trong tiếng Anh đọc là gì?", "Số 0 trong tiếng Anh đọc là gì?", listOf("zero", "double", "one", "dot"), "zero", "'zero' là số không.", 2, 5),

        // lesson_b1_3_1
        Quiz("gq_b1_3_1_1", "lesson_b1_3_1", "grammar_quick", "Chọn động từ đúng: 'She ___ two younger sisters.'", "Chọn động từ đúng: 'She ___ two younger sisters.'", listOf("has", "have", "is", "are"), "has", "Chủ ngữ ngôi thứ ba số ít 'She' đi với 'has'.", 2, 1),
        Quiz("gq_b1_3_1_2", "lesson_b1_3_1", "grammar_quick", "Chọn động từ đúng: 'I ___ one brother.'", "Chọn động từ đúng: 'I ___ one brother.'", listOf("have", "has", "am", "is"), "have", "Chủ ngữ 'I' đi với 'have'.", 2, 2),
        Quiz("gq_b1_3_1_3", "lesson_b1_3_1", "grammar_quick", "Nếu bạn không có anh chị em nào, bạn là gì?", "Nếu bạn không có anh chị em nào, bạn là gì?", listOf("an only child", "a cousin", "a parent", "a brother"), "an only child", "'only child' nghĩa là con một.", 2, 3),
        Quiz("gq_b1_3_1_4", "lesson_b1_3_1", "grammar_quick", "Từ nào chỉ cả bố và mẹ?", "Từ nào chỉ cả bố và mẹ?", listOf("Parents", "Cousin", "Grandfather", "Sister"), "Parents", "'Parents' nghĩa là bố mẹ.", 2, 4),
        Quiz("gq_b1_3_1_5", "lesson_b1_3_1", "grammar_quick", "Hoàn thành câu: 'There ___ four people in my family.'", "Hoàn thành câu: 'There ___ four people in my family.'", listOf("are", "is", "have", "has"), "are", "'four people' là số nhiều nên dùng 'There are'.", 2, 5),

        // lesson_b1_3_2
        Quiz("gq_b1_3_2_1", "lesson_b1_3_2", "grammar_quick", "Chọn câu mô tả chiều cao đúng:", "Chọn câu mô tả chiều cao đúng:", listOf("My brother is very tall.", "My brother has very tall.", "My brother have tall.", "My brother tall is."), "My brother is very tall.", "Tính từ chỉ chiều cao 'tall' đi sau động từ 'to be'.", 2, 1),
        Quiz("gq_b1_3_2_2", "lesson_b1_3_2", "grammar_quick", "Chọn động từ đúng: 'She ___ brown eyes.'", "Chọn động từ đúng: 'She ___ brown eyes.'", listOf("has", "is", "are", "have"), "has", "Dùng 'has' để nói ai đó có đôi mắt hoặc mái tóc như thế nào.", 2, 2),
        Quiz("gq_b1_3_2_3", "lesson_b1_3_2", "grammar_quick", "Trật tự tính từ nào đúng?", "Trật tự tính từ nào đúng?", listOf("short black hair", "black short hair", "hair short black", "hair black short"), "short black hair", "Tính từ chỉ độ dài (short) đứng trước màu sắc (black).", 2, 3),
        Quiz("gq_b1_3_2_4", "lesson_b1_3_2", "grammar_quick", "Động từ nào thường đi với 'glasses'?", "Động từ nào thường đi với 'glasses'?", listOf("wear", "live", "speak", "spell"), "wear", "'wear glasses' nghĩa là đeo kính.", 2, 4),
        Quiz("gq_b1_3_2_5", "lesson_b1_3_2", "grammar_quick", "Từ nào trái nghĩa với 'tall'?", "Từ nào trái nghĩa với 'tall'?", listOf("short", "slim", "young", "friendly"), "short", "'tall' là cao, trái nghĩa là 'short' (thấp).", 2, 5),

        // lesson_b1_3_3
        Quiz("gq_b1_3_3_1", "lesson_b1_3_3", "grammar_quick", "Chọn tính từ sở hữu cho 'She': '___ name is Mai.'", "Chọn tính từ sở hữu cho 'She': '___ name is Mai.'", listOf("Her", "His", "My", "Their"), "Her", "'Her' nghĩa là của cô ấy.", 2, 1),
        Quiz("gq_b1_3_3_2", "lesson_b1_3_3", "grammar_quick", "Chọn từ đúng: '___ dog is very playful.' (của họ)", "Chọn từ đúng: '___ dog is very playful.' (của họ)", listOf("Their", "Our", "His", "Your"), "Their", "'Their' nghĩa là của họ.", 2, 2),
        Quiz("gq_b1_3_3_3", "lesson_b1_3_3", "grammar_quick", "Cụm từ 'Mẹ của Lan' viết đúng là gì?", "Cụm từ 'Mẹ của Lan' viết đúng là gì?", listOf("Lan's mother", "Lan mother", "Mother's Lan", "Lans mother"), "Lan's mother", "Sở hữu cách dùng dấu nháy đơn + s ('s) sau tên người sở hữu.", 2, 3),
        Quiz("gq_b1_3_3_4", "lesson_b1_3_3", "grammar_quick", "Từ 'Our' có nghĩa là gì?", "Từ 'Our' có nghĩa là gì?", listOf("Của chúng tôi", "Của bạn", "Của anh ấy", "Của họ"), "Của chúng tôi", "'Our' là tính từ sở hữu của 'We', nghĩa là 'của chúng tôi'.", 2, 4),
        Quiz("gq_b1_3_3_5", "lesson_b1_3_3", "grammar_quick", "Từ nào có nghĩa là 'hàng xóm'?", "Từ nào có nghĩa là 'hàng xóm'?", listOf("Neighbor", "Husband", "Wife", "Cousin"), "Neighbor", "'Neighbor' là người hàng xóm.", 2, 5)
    )

    val listenings: List<Listening> by lazy {
        buildListeningsFromVocab(vocabularies, "l_b1", "beginner")
    }

    val pronunciations: List<Pronunciation> = listOf(
        // Extra 2 for lesson_b1_1_1 so it has 3 total
        Pronunciation("p_1_1_1_2", "lesson_b1_1_1", "good morning", "/ɡʊd ˈmɔːrnɪŋ/", "", 80, "Nghe và phát âm rõ cụm 'Good morning'.", 2),
        Pronunciation("p_1_1_1_3", "lesson_b1_1_1", "goodbye", "/ɡʊdˈbaɪ/", "", 80, "Nghe và nhấn đúng âm tiết hai trong từ 'goodbye'.", 3),

        // lesson_b1_1_2
        Pronunciation("p_b1_1_2_1", "lesson_b1_1_2", "introduce", "/ˌɪntrəˈduːs/", "", 80, "Nghe và nhấn trọng âm ở âm tiết cuối của 'introduce'.", 1),
        Pronunciation("p_b1_1_2_2", "lesson_b1_1_2", "student", "/ˈstuːdnt/", "", 80, "Phát âm rõ âm đầu /st/ trong từ 'student'.", 2),
        Pronunciation("p_b1_1_2_3", "lesson_b1_1_2", "hobby", "/ˈhɑːbi/", "", 80, "Nghe và lặp lại từ 'hobby'.", 3),

        // lesson_b1_1_3
        Pronunciation("p_b1_1_3_1", "lesson_b1_1_3", "great", "/ɡreɪt/", "", 80, "Phát âm nguyên âm đôi /eɪ/ rõ ràng trong 'great'.", 1),
        Pronunciation("p_b1_1_3_2", "lesson_b1_1_3", "tired", "/ˈtaɪərd/", "", 80, "Nghe và lặp lại từ 'tired'.", 2),
        Pronunciation("p_b1_1_3_3", "lesson_b1_1_3", "welcome", "/ˈwelkəm/", "", 80, "Nhấn trọng âm âm tiết đầu của từ 'welcome'.", 3),

        // lesson_b1_2_1
        Pronunciation("p_b1_2_1_1", "lesson_b1_2_1", "country", "/ˈkʌntri/", "", 80, "Nghe và phát âm rõ từ 'country'.", 1),
        Pronunciation("p_b1_2_1_2", "lesson_b1_2_1", "nationality", "/ˌnæʃəˈnæləti/", "", 80, "Chú ý trọng âm chính ở âm tiết thứ ba của 'nationality'.", 2),
        Pronunciation("p_b1_2_1_3", "lesson_b1_2_1", "language", "/ˈlæŋɡwɪdʒ/", "", 80, "Phát âm rõ âm cuối /dʒ/ trong 'language'.", 3),

        // lesson_b1_2_2
        Pronunciation("p_b1_2_2_1", "lesson_b1_2_2", "teacher", "/ˈtiːtʃər/", "", 80, "Phát âm âm /tʃ/ rõ ràng trong 'teacher'.", 1),
        Pronunciation("p_b1_2_2_2", "lesson_b1_2_2", "engineer", "/ˌendʒɪˈnɪr/", "", 80, "Nhấn trọng âm ở âm tiết cuối của 'engineer'.", 2),
        Pronunciation("p_b1_2_2_3", "lesson_b1_2_2", "company", "/ˈkʌmpəni/", "", 80, "Nghe và lặp lại từ 'company'.", 3),

        // lesson_b1_2_3
        Pronunciation("p_b1_2_3_1", "lesson_b1_2_3", "address", "/ˈædres/", "", 80, "Nghe và lặp lại từ 'address'.", 1),
        Pronunciation("p_b1_2_3_2", "lesson_b1_2_3", "double", "/ˈdʌbl/", "", 80, "Phát âm rõ âm /bl/ ở cuối từ 'double'.", 2),
        Pronunciation("p_b1_2_3_3", "lesson_b1_2_3", "message", "/ˈmesɪdʒ/", "", 80, "Phát âm âm cuối /dʒ/ trong 'message'.", 3),

        // lesson_b1_3_1
        Pronunciation("p_b1_3_1_1", "lesson_b1_3_1", "family", "/ˈfæməli/", "", 80, "Nghe và lặp lại rõ từ 'family'.", 1),
        Pronunciation("p_b1_3_1_2", "lesson_b1_3_1", "brother", "/ˈbrʌðər/", "", 80, "Chú ý âm /ð/ ở giữa từ 'brother'.", 2),
        Pronunciation("p_b1_3_1_3", "lesson_b1_3_1", "cousin", "/ˈkʌzn/", "", 80, "Phát âm nhẹ âm /z/ trong từ 'cousin'.", 3),

        // lesson_b1_3_2
        Pronunciation("p_b1_3_2_1", "lesson_b1_3_2", "tall", "/tɔːl/", "", 80, "Phát âm nguyên âm dài /ɔː/ và âm /l/ cuối trong 'tall'.", 1),
        Pronunciation("p_b1_3_2_2", "lesson_b1_3_2", "glasses", "/ˈɡlæsɪz/", "", 80, "Chú ý phát âm số nhiều /-ɪz/ trong 'glasses'.", 2),
        Pronunciation("p_b1_3_2_3", "lesson_b1_3_2", "friendly", "/ˈfrendli/", "", 80, "Nghe và lặp lại từ 'friendly'.", 3),

        // lesson_b1_3_3
        Pronunciation("p_b1_3_3_1", "lesson_b1_3_3", "husband", "/ˈhʌzbənd/", "", 80, "Phát âm rõ âm cuối /nd/ trong 'husband'.", 1),
        Pronunciation("p_b1_3_3_2", "lesson_b1_3_3", "neighbor", "/ˈneɪbər/", "", 80, "Nghe và lặp lại từ 'neighbor'.", 2),
        Pronunciation("p_b1_3_3_3", "lesson_b1_3_3", "their", "/ðer/", "", 80, "Chú ý âm đầu /ð/ khi phát âm 'their'.", 3)
    )

    val quizzes: List<Quiz> = listOf(
        // lesson_b1_1_2 (15 quizzes)
        Quiz("q_b1_1_2_1", "lesson_b1_1_2", "multiple_choice", "Từ 'Name' có nghĩa là gì?", "Từ 'Name' có nghĩa là gì?", listOf("Tên", "Tuổi", "Sở thích", "Trường học"), "Tên", "'Name' có nghĩa là 'tên'.", 2, 1),
        Quiz("q_b1_1_2_2", "lesson_b1_1_2", "multiple_choice", "Cụm từ 'First name' dùng để chỉ điều gì?", "Cụm từ 'First name' dùng để chỉ điều gì?", listOf("Tên riêng", "Họ", "Tuổi", "Địa chỉ"), "Tên riêng", "'First name' là tên riêng của bạn.", 2, 2),
        Quiz("q_b1_1_2_3", "lesson_b1_1_2", "multiple_choice", "Từ 'Last name' nghĩa tiếng Việt là gì?", "Từ 'Last name' nghĩa tiếng Việt là gì?", listOf("Họ", "Tên", "Nghề nghiệp", "Thành phố"), "Họ", "'Last name' nghĩa là họ.", 2, 3),
        Quiz("q_b1_1_2_4", "lesson_b1_1_2", "multiple_choice", "Từ nào có nghĩa là 'sở thích'?", "Từ nào có nghĩa là 'sở thích'?", listOf("Hobby", "Student", "Age", "Glad"), "Hobby", "'Hobby' là sở thích.", 2, 4),
        Quiz("q_b1_1_2_5", "lesson_b1_1_2", "multiple_choice", "Động từ 'Introduce' nghĩa là gì?", "Động từ 'Introduce' nghĩa là gì?", listOf("Giới thiệu", "Sống", "Học tập", "Đọc sách"), "Giới thiệu", "'Introduce' nghĩa là giới thiệu.", 2, 5),
        Quiz("q_b1_1_2_6", "lesson_b1_1_2", "multiple_choice", "Từ 'Student' có nghĩa là gì?", "Từ 'Student' có nghĩa là gì?", listOf("Sinh viên / học sinh", "Giáo viên", "Bạn bè", "Bác sĩ"), "Sinh viên / học sinh", "'Student' nghĩa là học sinh, sinh viên.", 2, 6),
        Quiz("q_b1_1_2_7", "lesson_b1_1_2", "multiple_choice", "Từ 'Glad' trong 'Glad to meet you' nghĩa là gì?", "Từ 'Glad' trong 'Glad to meet you' nghĩa là gì?", listOf("Vui mừng", "Buồn bã", "Mệt mỏi", "Bận rộn"), "Vui mừng", "'Glad' nghĩa là vui mừng, hài lòng.", 2, 7),
        Quiz("q_b1_1_2_8", "lesson_b1_1_2", "multiple_choice", "Động từ 'Live' có nghĩa là gì?", "Động từ 'Live' có nghĩa là gì?", listOf("Sống", "Làm việc", "Gặp gỡ", "Nói"), "Sống", "'Live' nghĩa là sinh sống.", 2, 8),
        Quiz("q_b1_1_2_9", "lesson_b1_1_2", "multiple_choice", "Câu nào đúng để nói 'Tôi 22 tuổi'?", "Câu nào đúng để nói 'Tôi 22 tuổi'?", listOf("I am 22 years old.", "I have 22 years old.", "My age is 22 years.", "I live 22 years."), "I am 22 years old.", "Cấu trúc nói tuổi là 'I am + số + years old'.", 2, 9),
        Quiz("q_b1_1_2_10", "lesson_b1_1_2", "multiple_choice", "Điền từ đúng: 'My name ___ Minh.'", "Điền từ đúng: 'My name ___ Minh.'", listOf("is", "am", "are", "live"), "is", "'My name' là ngôi thứ 3 số ít nên dùng 'is'.", 2, 10),
        Quiz("q_b1_1_2_11", "lesson_b1_1_2", "multiple_choice", "Điền giới từ đúng: 'I live ___ Hanoi.'", "Điền giới từ đúng: 'I live ___ Hanoi.'", listOf("in", "on", "to", "for"), "in", "Dùng 'live in + tên thành phố/quốc gia'.", 2, 11),
        Quiz("q_b1_1_2_12", "lesson_b1_1_2", "multiple_choice", "Câu nào đúng ngữ pháp khi nói nghề sinh viên?", "Câu nào đúng ngữ pháp khi nói nghề sinh viên?", listOf("I am a student.", "I am student.", "I have student.", "I is a student."), "I am a student.", "Cần dùng 'am' với 'I' và mạo từ 'a' trước 'student'.", 2, 12),
        Quiz("q_b1_1_2_13", "lesson_b1_1_2", "multiple_choice", "Khi muốn nói 'Để tôi tự giới thiệu', bạn nói gì?", "Khi muốn nói 'Để tôi tự giới thiệu', bạn nói gì?", listOf("Let me introduce myself.", "How are you today?", "I am a student.", "My hobby is reading."), "Let me introduce myself.", "'Let me introduce myself' là câu mở đầu giới thiệu tự nhiên.", 2, 13),
        Quiz("q_b1_1_2_14", "lesson_b1_1_2", "multiple_choice", "Dịch câu: 'Sở thích của tôi là đọc sách.'", "Dịch câu: 'Sở thích của tôi là đọc sách.'", listOf("My hobby is reading books.", "My name is reading books.", "I live in reading books.", "My age is reading books."), "My hobby is reading books.", "'My hobby is...' dùng để nói về sở thích.", 2, 14),
        Quiz("q_b1_1_2_15", "lesson_b1_1_2", "multiple_choice", "Câu 'I am glad to meet you.' dùng trong tình huống nào?", "Câu 'I am glad to meet you.' dùng trong tình huống nào?", listOf("Khi mới gặp và làm quen", "Khi đi ngủ", "Khi đang bận rộn", "Khi hỏi tuổi"), "Khi mới gặp và làm quen", "Dùng để bày tỏ niềm vui khi gặp ai đó.", 2, 15),

        // lesson_b1_1_3 (15 quizzes)
        Quiz("q_b1_1_3_1", "lesson_b1_1_3", "multiple_choice", "Từ 'Tired' có nghĩa tiếng Việt là gì?", "Từ 'Tired' có nghĩa tiếng Việt là gì?", listOf("Mệt mỏi", "Vui vẻ", "Tuyệt vời", "Khỏe mạnh"), "Mệt mỏi", "'Tired' nghĩa là mệt mỏi.", 2, 1),
        Quiz("q_b1_1_3_2", "lesson_b1_1_3", "multiple_choice", "Từ 'Busy' nghĩa là gì?", "Từ 'Busy' nghĩa là gì?", listOf("Bận rộn", "Rảnh rỗi", "Vui sướng", "Buồn chán"), "Bận rộn", "'Busy' có nghĩa là bận rộn.", 2, 2),
        Quiz("q_b1_1_3_3", "lesson_b1_1_3", "multiple_choice", "Từ 'Great' mang nghĩa nào sau đây?", "Từ 'Great' mang nghĩa nào sau đây?", listOf("Tuyệt vời", "Không tệ", "Hơi mệt", "Bận rộn"), "Tuyệt vời", "'Great' nghĩa là tuyệt vời, rất tốt.", 2, 3),
        Quiz("q_b1_1_3_4", "lesson_b1_1_3", "multiple_choice", "Cụm từ 'Not bad' có nghĩa là gì?", "Cụm từ 'Not bad' có nghĩa là gì?", listOf("Không tệ, cũng ổn", "Rất tệ", "Rất mệt", "Xin lỗi"), "Không tệ, cũng ổn", "'Not bad' nghĩa là cũng ổn, không tệ.", 2, 4),
        Quiz("q_b1_1_3_5", "lesson_b1_1_3", "multiple_choice", "Từ 'Well' khi nói về sức khỏe có nghĩa là gì?", "Từ 'Well' khi nói về sức khỏe có nghĩa là gì?", listOf("Khỏe, tốt", "Ốm yếu", "Bận rộn", "Lo lắng"), "Khỏe, tốt", "'I am doing well' nghĩa là tôi đang rất khỏe.", 2, 5),
        Quiz("q_b1_1_3_6", "lesson_b1_1_3", "multiple_choice", "Từ 'Happy' nghĩa là gì?", "Từ 'Happy' nghĩa là gì?", listOf("Vui vẻ", "Mệt mỏi", "Bận rộn", "Tức giận"), "Vui vẻ", "'Happy' nghĩa là vui vẻ, hạnh phúc.", 2, 6),
        Quiz("q_b1_1_3_7", "lesson_b1_1_3", "multiple_choice", "Cụm từ 'You're welcome' nghĩa là gì?", "Cụm từ 'You're welcome' nghĩa là gì?", listOf("Không có chi", "Cảm ơn bạn", "Xin chào", "Hẹn gặp lại"), "Không có chi", "'You're welcome' dùng để đáp lại lời cảm ơn.", 2, 7),
        Quiz("q_b1_1_3_8", "lesson_b1_1_3", "multiple_choice", "Cụm từ 'Take care' dùng để chúc điều gì?", "Cụm từ 'Take care' dùng để chúc điều gì?", listOf("Giữ gìn sức khỏe, bảo trọng", "Chúc ngủ ngon", "Chúc mừng sinh nhật", "Chúc ngon miệng"), "Giữ gìn sức khỏe, bảo trọng", "'Take care' nghĩa là bảo trọng, giữ gìn sức khỏe nhé.", 2, 8),
        Quiz("q_b1_1_3_9", "lesson_b1_1_3", "multiple_choice", "Câu hỏi thân mật 'Dạo này sao rồi?' trong tiếng Anh là gì?", "Câu hỏi thân mật 'Dạo này sao rồi?' trong tiếng Anh là gì?", listOf("How's it going?", "What is your job?", "Where are you from?", "How old are you?"), "How's it going?", "'How's it going?' dùng để hỏi thăm bạn bè thân thiết.", 2, 9),
        Quiz("q_b1_1_3_10", "lesson_b1_1_3", "multiple_choice", "Khi bạn bè nói 'Thanks a lot!', bạn trả lời thế nào?", "Khi bạn bè nói 'Thanks a lot!', bạn trả lời thế nào?", listOf("You're welcome!", "I'm tired.", "How's it going?", "I'm busy."), "You're welcome!", "Đáp lại lời cảm ơn bằng 'You're welcome!'.", 2, 10),
        Quiz("q_b1_1_3_11", "lesson_b1_1_3", "multiple_choice", "Điền từ thích hợp: 'She is very ___ this week.' (bận rộn)", "Điền từ thích hợp: 'She is very ___ this week.' (bận rộn)", listOf("busy", "well", "thanks", "welcome"), "busy", "'busy' là tính từ mang nghĩa bận rộn.", 2, 11),
        Quiz("q_b1_1_3_12", "lesson_b1_1_3", "multiple_choice", "Câu nào dùng để hỏi lại sức khỏe người đối diện?", "Câu nào dùng để hỏi lại sức khỏe người đối diện?", listOf("I'm fine, thanks. And you?", "Goodbye, take care.", "You're welcome.", "I am a student."), "I'm fine, thanks. And you?", "'And you?' dùng để hỏi lại 'Còn bạn thì sao?'.", 2, 12),
        Quiz("q_b1_1_3_13", "lesson_b1_1_3", "multiple_choice", "Chọn câu trả lời phù hợp cho 'How are you today?':", "Chọn câu trả lời phù hợp cho 'How are you today?':", listOf("I'm doing very well, thanks.", "My name is Tom.", "I live in Da Nang.", "See you tomorrow."), "I'm doing very well, thanks.", "Trả lời về trạng thái sức khỏe với 'I'm doing very well'.", 2, 13),
        Quiz("q_b1_1_3_14", "lesson_b1_1_3", "multiple_choice", "Dịch sang tiếng Anh: 'Hôm nay tôi hơi mệt.'", "Dịch sang tiếng Anh: 'Hôm nay tôi hơi mệt.'", listOf("I am a bit tired today.", "I am very happy today.", "I feel great today.", "You're welcome today."), "I am a bit tired today.", "'a bit tired' nghĩa là hơi mệt một chút.", 2, 14),
        Quiz("q_b1_1_3_15", "lesson_b1_1_3", "multiple_choice", "Trước khi tạm biệt bạn, câu nào lịch sự và ấm áp nhất?", "Trước khi tạm biệt bạn, câu nào lịch sự và ấm áp nhất?", listOf("See you soon, take care!", "How's it going?", "I am busy.", "What is your name?"), "See you soon, take care!", "'See you soon, take care!' vừa hẹn gặp lại vừa chúc giữ sức khỏe.", 2, 15),

        // lesson_b1_2_1 (15 quizzes)
        Quiz("q_b1_2_1_1", "lesson_b1_2_1", "multiple_choice", "Từ 'Country' có nghĩa là gì?", "Từ 'Country' có nghĩa là gì?", listOf("Quốc gia", "Thành phố", "Ngôn ngữ", "Quê hương"), "Quốc gia", "'Country' nghĩa là đất nước, quốc gia.", 2, 1),
        Quiz("q_b1_2_1_2", "lesson_b1_2_1", "multiple_choice", "Từ 'Nationality' nghĩa là gì?", "Từ 'Nationality' nghĩa là gì?", listOf("Quốc tịch", "Tên riêng", "Tuổi tác", "Nghề nghiệp"), "Quốc tịch", "'Nationality' nghĩa là quốc tịch.", 2, 2),
        Quiz("q_b1_2_1_3", "lesson_b1_2_1", "multiple_choice", "Từ 'Hometown' dùng để chỉ nơi nào?", "Từ 'Hometown' dùng để chỉ nơi nào?", listOf("Quê hương", "Nơi làm việc", "Trường đại học", "Sân bay"), "Quê hương", "'Hometown' là quê hương.", 2, 3),
        Quiz("q_b1_2_1_4", "lesson_b1_2_1", "multiple_choice", "Từ 'City' có nghĩa là gì?", "Từ 'City' có nghĩa là gì?", listOf("Thành phố", "Ngôi làng", "Quốc gia", "Thế giới"), "Thành phố", "'City' nghĩa là thành phố.", 2, 4),
        Quiz("q_b1_2_1_5", "lesson_b1_2_1", "multiple_choice", "Quốc tịch của người đến từ nước Japan là gì?", "Quốc tịch của người đến từ nước Japan là gì?", listOf("Japanese", "Japan", "Vietnamese", "English"), "Japanese", "Người Nhật hoặc tiếng Nhật là 'Japanese'.", 2, 5),
        Quiz("q_b1_2_1_6", "lesson_b1_2_1", "multiple_choice", "Từ 'Language' có nghĩa là gì?", "Từ 'Language' có nghĩa là gì?", listOf("Ngôn ngữ", "Quốc gia", "Thành phố", "Sở thích"), "Ngôn ngữ", "'Language' nghĩa là ngôn ngữ.", 2, 6),
        Quiz("q_b1_2_1_7", "lesson_b1_2_1", "multiple_choice", "Động từ 'Speak' có nghĩa là gì?", "Động từ 'Speak' có nghĩa là gì?", listOf("Nói", "Nghe", "Đọc", "Viết"), "Nói", "'Speak' nghĩa là nói (đặc biệt đi với ngôn ngữ).", 2, 7),
        Quiz("q_b1_2_1_8", "lesson_b1_2_1", "multiple_choice", "Từ 'Vietnamese' có thể chỉ điều gì?", "Từ 'Vietnamese' có thể chỉ điều gì?", listOf("Người Việt hoặc tiếng Việt", "Chỉ tên thủ đô", "Chỉ tên châu lục", "Chỉ tên món ăn"), "Người Việt hoặc tiếng Việt", "'Vietnamese' vừa là quốc tịch vừa là ngôn ngữ.", 2, 8),
        Quiz("q_b1_2_1_9", "lesson_b1_2_1", "multiple_choice", "Câu hỏi chuẩn để hỏi 'Bạn đến từ đâu?' là gì?", "Câu hỏi chuẩn để hỏi 'Bạn đến từ đâu?' là gì?", listOf("Where are you from?", "Where you from?", "What are you from?", "How are you from?"), "Where are you from?", "Cấu trúc đúng là 'Where are you from?'.", 2, 9),
        Quiz("q_b1_2_1_10", "lesson_b1_2_1", "multiple_choice", "Chọn câu đúng ngữ pháp:", "Chọn câu đúng ngữ pháp:", listOf("I am from Vietnam.", "I am from Vietnamese.", "I from Vietnam.", "I am Vietnam from."), "I am from Vietnam.", "Sau 'be from' dùng tên quốc gia (Vietnam).", 2, 10),
        Quiz("q_b1_2_1_11", "lesson_b1_2_1", "multiple_choice", "Chọn câu đúng ngữ pháp:", "Chọn câu đúng ngữ pháp:", listOf("She is Japanese.", "She is from Japanese.", "She from Japan.", "She speak Japan."), "She is Japanese.", "Khi nói quốc tịch không dùng 'from'.", 2, 11),
        Quiz("q_b1_2_1_12", "lesson_b1_2_1", "multiple_choice", "Điền từ: 'English is an international ___.'", "Điền từ: 'English is an international ___.'", listOf("language", "country", "city", "hometown"), "language", "Tiếng Anh là một ngôn ngữ (language) quốc tế.", 2, 12),
        Quiz("q_b1_2_1_13", "lesson_b1_2_1", "multiple_choice", "Điền từ: 'I ___ English and Vietnamese.'", "Điền từ: 'I ___ English and Vietnamese.'", listOf("speak", "live", "am", "from"), "speak", "Động từ 'speak' dùng với các ngôn ngữ.", 2, 13),
        Quiz("q_b1_2_1_14", "lesson_b1_2_1", "multiple_choice", "Dịch sang tiếng Anh: 'Quê hương tôi là Đà Nẵng.'", "Dịch sang tiếng Anh: 'Quê hương tôi là Đà Nẵng.'", listOf("My hometown is Da Nang.", "My country is Da Nang.", "My nationality is Da Nang.", "My language is Da Nang."), "My hometown is Da Nang.", "'My hometown is...' dùng để nói quê hương của mình.", 2, 14),
        Quiz("q_b1_2_1_15", "lesson_b1_2_1", "multiple_choice", "Khi trả lời 'What is your nationality?', câu nào đúng?", "Khi trả lời 'What is your nationality?', câu nào đúng?", listOf("I am Vietnamese.", "I live in Hanoi.", "I am twenty years old.", "My name is Lan."), "I am Vietnamese.", "Trả lời câu hỏi quốc tịch bằng tính từ chỉ quốc tịch.", 2, 15),

        // lesson_b1_2_2 (15 quizzes)
        Quiz("q_b1_2_2_1", "lesson_b1_2_2", "multiple_choice", "Từ 'Doctor' nghĩa là gì?", "Từ 'Doctor' nghĩa là gì?", listOf("Bác sĩ", "Y tá", "Giáo viên", "Kỹ sư"), "Bác sĩ", "'Doctor' là bác sĩ.", 2, 1),
        Quiz("q_b1_2_2_2", "lesson_b1_2_2", "multiple_choice", "Từ 'Engineer' có nghĩa là gì?", "Từ 'Engineer' có nghĩa là gì?", listOf("Kỹ sư", "Đầu bếp", "Tài xế", "Nhân viên văn phòng"), "Kỹ sư", "'Engineer' nghĩa là kỹ sư.", 2, 2),
        Quiz("q_b1_2_2_3", "lesson_b1_2_2", "multiple_choice", "Từ nào có nghĩa là 'y tá'?", "Từ nào có nghĩa là 'y tá'?", listOf("Nurse", "Chef", "Driver", "Teacher"), "Nurse", "'Nurse' là y tá.", 2, 3),
        Quiz("q_b1_2_2_4", "lesson_b1_2_2", "multiple_choice", "Từ 'Chef' nghĩa là gì?", "Từ 'Chef' nghĩa là gì?", listOf("Đầu bếp", "Tài xế", "Bác sĩ", "Giáo viên"), "Đầu bếp", "'Chef' là đầu bếp.", 2, 4),
        Quiz("q_b1_2_2_5", "lesson_b1_2_2", "multiple_choice", "Cụm từ 'Office worker' nghĩa tiếng Việt là gì?", "Cụm từ 'Office worker' nghĩa tiếng Việt là gì?", listOf("Nhân viên văn phòng", "Kỹ sư phần mềm", "Tài xế xe buýt", "Giáo viên tiếng Anh"), "Nhân viên văn phòng", "'Office worker' là nhân viên văn phòng.", 2, 5),
        Quiz("q_b1_2_2_6", "lesson_b1_2_2", "multiple_choice", "Từ 'Driver' có nghĩa là gì?", "Từ 'Driver' có nghĩa là gì?", listOf("Tài xế", "Đầu bếp", "Y tá", "Công ty"), "Tài xế", "'Driver' nghĩa là tài xế, người lái xe.", 2, 6),
        Quiz("q_b1_2_2_7", "lesson_b1_2_2", "multiple_choice", "Từ 'Company' nghĩa là gì?", "Từ 'Company' nghĩa là gì?", listOf("Công ty", "Bệnh viện", "Trường học", "Nhà hàng"), "Công ty", "'Company' nghĩa là công ty.", 2, 7),
        Quiz("q_b1_2_2_8", "lesson_b1_2_2", "multiple_choice", "Từ 'Teacher' nghĩa là gì?", "Từ 'Teacher' nghĩa là gì?", listOf("Giáo viên", "Học sinh", "Bác sĩ", "Kỹ sư"), "Giáo viên", "'Teacher' nghĩa là giáo viên.", 2, 8),
        Quiz("q_b1_2_2_9", "lesson_b1_2_2", "multiple_choice", "Điền mạo từ đúng: 'He is ___ software engineer.'", "Điền mạo từ đúng: 'He is ___ software engineer.'", listOf("a", "an", "two", "are"), "a", "Trước 'software' (âm /s/) dùng mạo từ 'a'.", 2, 9),
        Quiz("q_b1_2_2_10", "lesson_b1_2_2", "multiple_choice", "Điền mạo từ đúng: 'I am ___ engineer.'", "Điền mạo từ đúng: 'I am ___ engineer.'", listOf("an", "a", "from", "in"), "an", "'engineer' bắt đầu bằng nguyên âm nên dùng 'an'.", 2, 10),
        Quiz("q_b1_2_2_11", "lesson_b1_2_2", "multiple_choice", "Điền mạo từ đúng: 'She is ___ office worker.'", "Điền mạo từ đúng: 'She is ___ office worker.'", listOf("an", "a", "on", "to"), "an", "'office' bắt đầu bằng nguyên âm nên dùng 'an'.", 2, 11),
        Quiz("q_b1_2_2_12", "lesson_b1_2_2", "multiple_choice", "Câu hỏi nào hỏi về nghề nghiệp?", "Câu hỏi nào hỏi về nghề nghiệp?", listOf("What do you do?", "How are you?", "Where do you live?", "What is your hobby?"), "What do you do?", "'What do you do?' nghĩa là 'Bạn làm nghề gì?'.", 2, 12),
        Quiz("q_b1_2_2_13", "lesson_b1_2_2", "multiple_choice", "Điền giới từ đúng: 'He works ___ a tech company.'", "Điền giới từ đúng: 'He works ___ a tech company.'", listOf("for", "on", "under", "between"), "for", "'work for + tên công ty' nghĩa là làm việc cho công ty đó.", 2, 13),
        Quiz("q_b1_2_2_14", "lesson_b1_2_2", "multiple_choice", "Dịch câu: 'Tôi làm việc từ thứ Hai đến thứ Sáu.'", "Dịch câu: 'Tôi làm việc từ thứ Hai đến thứ Sáu.'", listOf("I work from Monday to Friday.", "I work at a school.", "I love my new job.", "He is a bus driver."), "I work from Monday to Friday.", "'from ... to ...' nghĩa là từ ... đến ....", 2, 14),
        Quiz("q_b1_2_2_15", "lesson_b1_2_2", "multiple_choice", "Chọn câu đúng ngữ pháp:", "Chọn câu đúng ngữ pháp:", listOf("My sister is an English teacher.", "My sister is English teacher.", "My sister are an English teacher.", "My sister have an English teacher."), "My sister is an English teacher.", "Dùng 'is' với 'My sister' và 'an' trước 'English'.", 2, 15),

        // lesson_b1_2_3 (15 quizzes)
        Quiz("q_b1_2_3_1", "lesson_b1_2_3", "multiple_choice", "Cụm từ 'Phone number' nghĩa là gì?", "Cụm từ 'Phone number' nghĩa là gì?", listOf("Số điện thoại", "Địa chỉ nhà", "Tin nhắn", "Thư điện tử"), "Số điện thoại", "'Phone number' là số điện thoại.", 2, 1),
        Quiz("q_b1_2_3_2", "lesson_b1_2_3", "multiple_choice", "Từ 'Address' có nghĩa là gì?", "Từ 'Address' có nghĩa là gì?", listOf("Địa chỉ", "Số điện thoại", "Họ tên", "Công ty"), "Địa chỉ", "'Address' nghĩa là địa chỉ.", 2, 2),
        Quiz("q_b1_2_3_3", "lesson_b1_2_3", "multiple_choice", "Động từ 'Spell' nghĩa tiếng Việt là gì?", "Động từ 'Spell' nghĩa tiếng Việt là gì?", listOf("Đánh vần", "Gọi điện", "Viết thư", "Nhắn tin"), "Đánh vần", "'Spell' nghĩa là đánh vần.", 2, 3),
        Quiz("q_b1_2_3_4", "lesson_b1_2_3", "multiple_choice", "Từ 'Message' có nghĩa là gì?", "Từ 'Message' có nghĩa là gì?", listOf("Tin nhắn", "Số không", "Dấu chấm", "Cuộc gọi"), "Tin nhắn", "'Message' nghĩa là tin nhắn, thông điệp.", 2, 4),
        Quiz("q_b1_2_3_5", "lesson_b1_2_3", "multiple_choice", "Từ 'Zero' là số mấy?", "Từ 'Zero' là số mấy?", listOf("Số 0", "Số 1", "Số 2", "Số 10"), "Số 0", "'Zero' là số 0.", 2, 5),
        Quiz("q_b1_2_3_6", "lesson_b1_2_3", "multiple_choice", "Từ 'Dot' trong địa chỉ website hoặc email nghĩa là gì?", "Từ 'Dot' trong địa chỉ website hoặc email nghĩa là gì?", listOf("Dấu chấm", "Dấu phẩy", "Ký tự @", "Gạch ngang"), "Dấu chấm", "'Dot' nghĩa là dấu chấm.", 2, 6),
        Quiz("q_b1_2_3_7", "lesson_b1_2_3", "multiple_choice", "Động từ 'Call' có nghĩa là gì?", "Động từ 'Call' có nghĩa là gì?", listOf("Gọi điện", "Đánh vần", "Nghe nhạc", "Gửi thư"), "Gọi điện", "'Call' nghĩa là gọi điện thoại.", 2, 7),
        Quiz("q_b1_2_3_8", "lesson_b1_2_3", "multiple_choice", "Từ 'Double' dùng khi nào trong đọc số?", "Từ 'Double' dùng khi nào trong đọc số?", listOf("Hai số giống nhau liền kề", "Số không ở đầu", "Số cuối cùng", "Số có ba chữ số"), "Hai số giống nhau liền kề", "'Double' chỉ cặp hai chữ số giống nhau liên tiếp.", 2, 8),
        Quiz("q_b1_2_3_9", "lesson_b1_2_3", "multiple_choice", "Email 'an@gmail.com' đọc là gì?", "Email 'an@gmail.com' đọc là gì?", listOf("an at gmail dot com", "an dot gmail at com", "an in gmail dot com", "an at gmail zero com"), "an at gmail dot com", "'@' đọc là 'at' và '.' đọc là 'dot'.", 2, 9),
        Quiz("q_b1_2_3_10", "lesson_b1_2_3", "multiple_choice", "Cụm số '77' trong số điện thoại đọc tự nhiên là gì?", "Cụm số '77' trong số điện thoại đọc tự nhiên là gì?", listOf("double seven", "two seven", "dot seven", "seven zero"), "double seven", "Đọc là 'double seven'.", 2, 10),
        Quiz("q_b1_2_3_11", "lesson_b1_2_3", "multiple_choice", "Câu nào dùng để hỏi số điện thoại?", "Câu nào dùng để hỏi số điện thoại?", listOf("What is your phone number?", "Where is your address?", "Could you spell your name?", "Did you get my message?"), "What is your phone number?", "Câu chuẩn để hỏi số điện thoại là 'What is your phone number?'.", 2, 11),
        Quiz("q_b1_2_3_12", "lesson_b1_2_3", "multiple_choice", "Câu 'Could you spell your name?' dùng để làm gì?", "Câu 'Could you spell your name?' dùng để làm gì?", listOf("Nhờ người khác đánh vần tên", "Hỏi địa chỉ nhà", "Nhờ gọi điện lại", "Hỏi quốc tịch"), "Nhờ người khác đánh vần tên", "Dùng khi bạn không nghe rõ cách viết tên.", 2, 12),
        Quiz("q_b1_2_3_13", "lesson_b1_2_3", "multiple_choice", "Điền từ đúng: 'Please ___ me an email.'", "Điền từ đúng: 'Please ___ me an email.'", listOf("send", "spell", "double", "dot"), "send", "'send me an email' nghĩa là gửi cho tôi một email.", 2, 13),
        Quiz("q_b1_2_3_14", "lesson_b1_2_3", "multiple_choice", "Dịch câu: 'Tối nay gọi cho tôi lúc 8 giờ nhé.'", "Dịch câu: 'Tối nay gọi cho tôi lúc 8 giờ nhé.'", listOf("Call me tonight at eight.", "Send me a message tonight.", "Write your address here.", "Spell your phone number."), "Call me tonight at eight.", "'Call me tonight at eight' diễn đạt chính xác yêu cầu gọi điện lúc 8h tối.", 2, 14),
        Quiz("q_b1_2_3_15", "lesson_b1_2_3", "multiple_choice", "Điền từ đúng: 'I got your ___ this morning.' (tin nhắn)", "Điền từ đúng: 'I got your ___ this morning.' (tin nhắn)", listOf("message", "address", "zero", "dot"), "message", "'message' nghĩa là tin nhắn.", 2, 15),

        // lesson_b1_3_1 (15 quizzes)
        Quiz("q_b1_3_1_1", "lesson_b1_3_1", "multiple_choice", "Từ 'Parents' nghĩa là gì?", "Từ 'Parents' nghĩa là gì?", listOf("Bố mẹ", "Ông bà", "Anh chị em", "Con cái"), "Bố mẹ", "'Parents' là bố và mẹ.", 2, 1),
        Quiz("q_b1_3_1_2", "lesson_b1_3_1", "multiple_choice", "Từ 'Grandfather' nghĩa là gì?", "Từ 'Grandfather' nghĩa là gì?", listOf("Ông", "Bà", "Bố", "Chú"), "Ông", "'Grandfather' nghĩa là ông (nội hoặc ngoại).", 2, 2),
        Quiz("q_b1_3_1_3", "lesson_b1_3_1", "multiple_choice", "Từ 'Grandmother' nghĩa là gì?", "Từ 'Grandmother' nghĩa là gì?", listOf("Bà", "Mẹ", "Chị gái", "Cô"), "Bà", "'Grandmother' nghĩa là bà.", 2, 3),
        Quiz("q_b1_3_1_4", "lesson_b1_3_1", "multiple_choice", "Từ 'Cousin' dùng để gọi ai?", "Từ 'Cousin' dùng để gọi ai?", listOf("Anh/chị/em họ", "Em ruột", "Bố mẹ", "Bạn thân"), "Anh/chị/em họ", "'Cousin' chỉ anh chị em họ.", 2, 4),
        Quiz("q_b1_3_1_5", "lesson_b1_3_1", "multiple_choice", "Cụm từ 'Only child' nghĩa là gì?", "Cụm từ 'Only child' nghĩa là gì?", listOf("Con một", "Con trưởng", "Con út", "Sinh đôi"), "Con một", "'Only child' nghĩa là con một trong gia đình.", 2, 5),
        Quiz("q_b1_3_1_6", "lesson_b1_3_1", "multiple_choice", "Từ 'Brother' có nghĩa là gì?", "Từ 'Brother' có nghĩa là gì?", listOf("Anh trai hoặc em trai", "Chị gái hoặc em gái", "Anh họ", "Bố"), "Anh trai hoặc em trai", "'Brother' chỉ anh/em trai.", 2, 6),
        Quiz("q_b1_3_1_7", "lesson_b1_3_1", "multiple_choice", "Từ 'Sister' có nghĩa là gì?", "Từ 'Sister' có nghĩa là gì?", listOf("Chị gái hoặc em gái", "Mẹ", "Bà", "Chị họ"), "Chị gái hoặc em gái", "'Sister' chỉ chị/em gái.", 2, 7),
        Quiz("q_b1_3_1_8", "lesson_b1_3_1", "multiple_choice", "Từ 'Mother' nghĩa là gì?", "Từ 'Mother' nghĩa là gì?", listOf("Mẹ", "Bà", "Chị", "Vợ"), "Mẹ", "'Mother' nghĩa là mẹ.", 2, 8),
        Quiz("q_b1_3_1_9", "lesson_b1_3_1", "multiple_choice", "Chọn động từ đúng: 'I ___ one younger brother.'", "Chọn động từ đúng: 'I ___ one younger brother.'", listOf("have", "has", "is", "are"), "have", "'I' đi với động từ 'have'.", 2, 9),
        Quiz("q_b1_3_1_10", "lesson_b1_3_1", "multiple_choice", "Chọn động từ đúng: 'Lan ___ two cousins.'", "Chọn động từ đúng: 'Lan ___ two cousins.'", listOf("has", "have", "are", "am"), "has", "'Lan' là ngôi thứ 3 số ít nên dùng 'has'.", 2, 10),
        Quiz("q_b1_3_1_11", "lesson_b1_3_1", "multiple_choice", "Hoàn thành câu: 'There ___ five people in my family.'", "Hoàn thành câu: 'There ___ five people in my family.'", listOf("are", "is", "has", "have"), "are", "'five people' là số nhiều nên dùng 'There are'.", 2, 11),
        Quiz("q_b1_3_1_12", "lesson_b1_3_1", "multiple_choice", "Câu nào hỏi gia đình bạn có mấy người?", "Câu nào hỏi gia đình bạn có mấy người?", listOf("How many people are there in your family?", "Where does your family live?", "What is your mother's job?", "Do you have a pet?"), "How many people are there in your family?", "'How many people...' dùng để hỏi số lượng thành viên.", 2, 12),
        Quiz("q_b1_3_1_13", "lesson_b1_3_1", "multiple_choice", "Dịch câu: 'Cô ấy là con một.'", "Dịch câu: 'Cô ấy là con một.'", listOf("She is an only child.", "She has only child.", "She is a cousin.", "She has one sister."), "She is an only child.", "Cấu trúc đúng là 'She is an only child.'.", 2, 13),
        Quiz("q_b1_3_1_14", "lesson_b1_3_1", "multiple_choice", "Điền từ đúng: 'My father ___ drinking tea.'", "Điền từ đúng: 'My father ___ drinking tea.'", listOf("likes", "like", "are", "have"), "likes", "'My father' là số ít nên động từ 'like' thêm 's'.", 2, 14),
        Quiz("q_b1_3_1_15", "lesson_b1_3_1", "multiple_choice", "Nếu bạn có 1 anh trai, câu nào đúng?", "Nếu bạn có 1 anh trai, câu nào đúng?", listOf("I have an older brother.", "I am an older brother.", "I has an older brother.", "I have an only child."), "I have an older brother.", "'older brother' là anh trai.", 2, 15),

        // lesson_b1_3_2 (15 quizzes)
        Quiz("q_b1_3_2_1", "lesson_b1_3_2", "multiple_choice", "Từ 'Tall' có nghĩa là gì?", "Từ 'Tall' có nghĩa là gì?", listOf("Cao", "Thấp", "Gầy", "Trẻ"), "Cao", "'Tall' nghĩa là cao.", 2, 1),
        Quiz("q_b1_3_2_2", "lesson_b1_3_2", "multiple_choice", "Từ 'Slim' có nghĩa là gì?", "Từ 'Slim' có nghĩa là gì?", listOf("Mảnh khảnh, thon gọn", "Thấp bé", "Già cả", "Tóc ngắn"), "Mảnh khảnh, thon gọn", "'Slim' nghĩa là thon gọn, mảnh khảnh.", 2, 2),
        Quiz("q_b1_3_2_3", "lesson_b1_3_2", "multiple_choice", "Từ 'Glasses' nghĩa là gì?", "Từ 'Glasses' nghĩa là gì?", listOf("Kính mắt", "Đôi mắt", "Mái tóc", "Nụ cười"), "Kính mắt", "'Glasses' nghĩa là kính mắt.", 2, 3),
        Quiz("q_b1_3_2_4", "lesson_b1_3_2", "multiple_choice", "Từ 'Handsome' thường dùng để khen ai?", "Từ 'Handsome' thường dùng để khen ai?", listOf("Nam giới (đẹp trai)", "Đồ ăn ngon", "Ngôi nhà đẹp", "Thời tiết tốt"), "Nam giới (đẹp trai)", "'Handsome' nghĩa là đẹp trai, điển trai.", 2, 4),
        Quiz("q_b1_3_2_5", "lesson_b1_3_2", "multiple_choice", "Từ 'Friendly' nghĩa là gì?", "Từ 'Friendly' nghĩa là gì?", listOf("Thân thiện", "Trẻ trung", "Cao lớn", "Mệt mỏi"), "Thân thiện", "'Friendly' nghĩa là thân thiện.", 2, 5),
        Quiz("q_b1_3_2_6", "lesson_b1_3_2", "multiple_choice", "Từ 'Young' trái nghĩa với từ nào?", "Từ 'Young' trái nghĩa với từ nào?", listOf("Old", "Tall", "Slim", "Short"), "Old", "'Young' (trẻ) trái nghĩa với 'Old' (già).", 2, 6),
        Quiz("q_b1_3_2_7", "lesson_b1_3_2", "multiple_choice", "Từ 'Hair' nghĩa là gì?", "Từ 'Hair' nghĩa là gì?", listOf("Tóc", "Mắt", "Kính", "Tai"), "Tóc", "'Hair' nghĩa là tóc.", 2, 7),
        Quiz("q_b1_3_2_8", "lesson_b1_3_2", "multiple_choice", "Từ 'Eyes' nghĩa tiếng Việt là gì?", "Từ 'Eyes' nghĩa tiếng Việt là gì?", listOf("Đôi mắt", "Mái tóc", "Nụ cười", "Chiều cao"), "Đôi mắt", "'Eyes' nghĩa là đôi mắt.", 2, 8),
        Quiz("q_b1_3_2_9", "lesson_b1_3_2", "multiple_choice", "Chọn câu đúng để mô tả chiều cao:", "Chọn câu đúng để mô tả chiều cao:", listOf("He is tall and slim.", "He has tall and slim.", "He are tall and slim.", "He wear tall and slim."), "He is tall and slim.", "Mô tả chiều cao và dáng người dùng động từ 'to be'.", 2, 9),
        Quiz("q_b1_3_2_10", "lesson_b1_3_2", "multiple_choice", "Chọn câu đúng để mô tả đôi mắt:", "Chọn câu đúng để mô tả đôi mắt:", listOf("He has bright brown eyes.", "He is bright brown eyes.", "He wear brown eyes.", "He have brown eyes."), "He has bright brown eyes.", "Dùng 'has' với chủ ngữ 'He' khi nói về đặc điểm bộ phận cơ thể.", 2, 10),
        Quiz("q_b1_3_2_11", "lesson_b1_3_2", "multiple_choice", "Chọn cụm từ đúng trật tự tính từ:", "Chọn cụm từ đúng trật tự tính từ:", listOf("long black hair", "black long hair", "hair long black", "long hair black"), "long black hair", "Tính từ kích thước/độ dài (long) đứng trước màu sắc (black).", 2, 11),
        Quiz("q_b1_3_2_12", "lesson_b1_3_2", "multiple_choice", "Điền động từ đúng: 'I ___ glasses when I read.'", "Điền động từ đúng: 'I ___ glasses when I read.'", listOf("wear", "am", "speak", "live"), "wear", "Động từ 'wear' nghĩa là mặc hoặc đeo (kính).", 2, 12),
        Quiz("q_b1_3_2_13", "lesson_b1_3_2", "multiple_choice", "Điền từ đúng: 'She has a ___ smile.'", "Điền từ đúng: 'She has a ___ smile.'", listOf("friendly", "tall", "old", "short"), "friendly", "'a friendly smile' nghĩa là một nụ cười thân thiện.", 2, 13),
        Quiz("q_b1_3_2_14", "lesson_b1_3_2", "multiple_choice", "Dịch câu: 'Tóc cô ấy dài và thẳng.'", "Dịch câu: 'Tóc cô ấy dài và thẳng.'", listOf("Her hair is long and straight.", "She is long and straight.", "Her eyes are long.", "She wears short hair."), "Her hair is long and straight.", "'Her hair is long and straight' dịch chuẩn câu trên.", 2, 14),
        Quiz("q_b1_3_2_15", "lesson_b1_3_2", "multiple_choice", "Câu 'My grandpa is old but active.' có nghĩa là gì?", "Câu 'My grandpa is old but active.' có nghĩa là gì?", listOf("Ông tôi lớn tuổi nhưng vẫn năng động.", "Ông tôi còn trẻ và rất cao.", "Ông tôi đeo kính khi đọc sách.", "Ông tôi có mái tóc ngắn màu đen."), "Ông tôi lớn tuổi nhưng vẫn năng động.", "'active' nghĩa là năng động, nhanh nhẹn.", 2, 15),

        // lesson_b1_3_3 (15 quizzes)
        Quiz("q_b1_3_3_1", "lesson_b1_3_3", "multiple_choice", "Từ 'His' có nghĩa là gì?", "Từ 'His' có nghĩa là gì?", listOf("Của anh ấy", "Của cô ấy", "Của tôi", "Của họ"), "Của anh ấy", "'His' nghĩa là của anh ấy.", 2, 1),
        Quiz("q_b1_3_3_2", "lesson_b1_3_3", "multiple_choice", "Từ 'Her' có nghĩa là gì?", "Từ 'Her' có nghĩa là gì?", listOf("Của cô ấy", "Của anh ấy", "Của chúng tôi", "Của bạn"), "Của cô ấy", "'Her' nghĩa là của cô ấy.", 2, 2),
        Quiz("q_b1_3_3_3", "lesson_b1_3_3", "multiple_choice", "Từ 'Our' nghĩa là gì?", "Từ 'Our' nghĩa là gì?", listOf("Của chúng tôi", "Của họ", "Của tôi", "Của cô ấy"), "Của chúng tôi", "'Our' là tính từ sở hữu của 'We'.", 2, 3),
        Quiz("q_b1_3_3_4", "lesson_b1_3_3", "multiple_choice", "Từ 'Their' nghĩa là gì?", "Từ 'Their' nghĩa là gì?", listOf("Của họ", "Của chúng tôi", "Của bạn", "Của anh ấy"), "Của họ", "'Their' là tính từ sở hữu của 'They'.", 2, 4),
        Quiz("q_b1_3_3_5", "lesson_b1_3_3", "multiple_choice", "Từ 'Husband' có nghĩa là gì?", "Từ 'Husband' có nghĩa là gì?", listOf("Chồng", "Vợ", "Anh trai", "Hàng xóm"), "Chồng", "'Husband' nghĩa là người chồng.", 2, 5),
        Quiz("q_b1_3_3_6", "lesson_b1_3_3", "multiple_choice", "Từ 'Wife' có nghĩa là gì?", "Từ 'Wife' có nghĩa là gì?", listOf("Vợ", "Chồng", "Chị gái", "Mẹ"), "Vợ", "'Wife' nghĩa là người vợ.", 2, 6),
        Quiz("q_b1_3_3_7", "lesson_b1_3_3", "multiple_choice", "Từ 'Neighbor' nghĩa tiếng Việt là gì?", "Từ 'Neighbor' nghĩa tiếng Việt là gì?", listOf("Hàng xóm", "Bạn thân", "Anh họ", "Giáo viên"), "Hàng xóm", "'Neighbor' nghĩa là hàng xóm.", 2, 7),
        Quiz("q_b1_3_3_8", "lesson_b1_3_3", "multiple_choice", "Từ 'Friend' nghĩa là gì?", "Từ 'Friend' nghĩa là gì?", listOf("Bạn bè", "Gia đình", "Hàng xóm", "Vợ chồng"), "Bạn bè", "'Friend' nghĩa là bạn.", 2, 8),
        Quiz("q_b1_3_3_9", "lesson_b1_3_3", "multiple_choice", "Điền từ đúng: 'This is ___ best friend.' (của tôi)", "Điền từ đúng: 'This is ___ best friend.' (của tôi)", listOf("my", "your", "his", "their"), "my", "'my' nghĩa là của tôi.", 2, 9),
        Quiz("q_b1_3_3_10", "lesson_b1_3_3", "multiple_choice", "Điền từ đúng: 'Is that ___ backpack?' (của bạn)", "Điền từ đúng: 'Is that ___ backpack?' (của bạn)", listOf("your", "my", "our", "her"), "your", "'your' nghĩa là của bạn.", 2, 10),
        Quiz("q_b1_3_3_11", "lesson_b1_3_3", "multiple_choice", "Cách viết sở hữu đúng cho 'áo khoác của Tom':", "Cách viết sở hữu đúng cho 'áo khoác của Tom':", listOf("Tom's jacket", "Tom jacket", "Jacket's Tom", "Toms jacket"), "Tom's jacket", "Dùng 's sau danh từ chỉ người sở hữu.", 2, 11),
        Quiz("q_b1_3_3_12", "lesson_b1_3_3", "multiple_choice", "Điền từ đúng: '___ house is near the park.' (của chúng tôi)", "Điền từ đúng: '___ house is near the park.' (của chúng tôi)", listOf("Our", "His", "Her", "My"), "Our", "'Our' nghĩa là của chúng tôi.", 2, 12),
        Quiz("q_b1_3_3_13", "lesson_b1_3_3", "multiple_choice", "Dịch câu: 'Vợ anh ấy dạy âm nhạc.'", "Dịch câu: 'Vợ anh ấy dạy âm nhạc.'", listOf("His wife teaches music.", "Her husband teaches music.", "My sister teaches music.", "Our neighbor teaches music."), "His wife teaches music.", "'His wife' là vợ của anh ấy.", 2, 13),
        Quiz("q_b1_3_3_14", "lesson_b1_3_3", "multiple_choice", "Chọn câu đúng ngữ pháp:", "Chọn câu đúng ngữ pháp:", listOf("Lan's mother is a nurse.", "Lan mother is a nurse.", "Mother's Lan is a nurse.", "Her's mother is a nurse."), "Lan's mother is a nurse.", "Sở hữu cách chuẩn là 'Lan's mother'.", 2, 14),
        Quiz("q_b1_3_3_15", "lesson_b1_3_3", "multiple_choice", "Câu 'Our neighbor is very helpful.' nghĩa là gì?", "Câu 'Our neighbor is very helpful.' nghĩa là gì?", listOf("Hàng xóm của chúng tôi rất hay giúp đỡ.", "Bạn thân của tôi sống gần công viên.", "Chú chó của họ rất nghịch ngợm.", "Chồng cô ấy là một kiến trúc sư."), "Hàng xóm của chúng tôi rất hay giúp đỡ.", "'helpful' nghĩa là hay giúp đỡ, có ích.", 2, 15)
    )
}
