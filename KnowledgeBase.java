import java.util.*;

/**
 * Lớp KnowledgeBase - Cơ sở tri thức của hệ chuyên gia
 * Chứa thông tin về các ngành học, câu hỏi và quy tắc
 * Phiên bản mở rộng: 45 ngành học
 */
public class KnowledgeBase {
    private List<Major> majors;
    private List<Question> questions;
    private List<Rule> rules;

    public KnowledgeBase() {
        majors = new ArrayList<>();
        questions = new ArrayList<>();
        rules = new ArrayList<>();
        initializeMajors();
        initializeQuestions();
        initializeRules();
    }

    /**
     * Khởi tạo danh sách 45 ngành học phổ biến tại Việt Nam
     */
    private void initializeMajors() {
        // 1. Công nghệ Thông tin
        majors.add(new Major(
            "Công nghệ Thông tin",
            "Ngành CNTT đào tạo chuyên gia về phát triển phần mềm, quản trị hệ thống, an ninh mạng và các công nghệ số hiện đại.",
            "Nhu cầu tuyển dụng cao, mức lương hấp dẫn (15-50 triệu/tháng), cơ hội làm việc tại các tập đoàn công nghệ lớn hoặc startup sáng tạo.",
            "Tư duy logic tốt, đam mê công nghệ, khả năng giải quyết vấn đề, kiên nhẫn và ham học hỏi.",
            "ĐH Bách Khoa Hà Nội, ĐH Bách Khoa TP.HCM, ĐH Công nghệ - ĐHQG Hà Nội, ĐH KHTN - ĐHQG TP.HCM, ĐH FPT"
        ));

        // 2. Kỹ thuật Điện - Điện tử
        majors.add(new Major(
            "Kỹ thuật Điện - Điện tử",
            "Đào tạo kỹ sư về thiết kế, vận hành và bảo trì các hệ thống điện, điện tử, tự động hóa công nghiệp.",
            "Làm việc tại các nhà máy, công ty sản xuất, công ty tư vấn thiết kế. Mức lương 12-40 triệu/tháng.",
            "Giỏi Toán, Lý, tư duy logic, khả năng làm việc thực hành, tỉ mỉ và cẩn thận.",
            "ĐH Bách Khoa Hà Nội, ĐH Bách Khoa TP.HCM, ĐH Sư phạm Kỹ thuật TP.HCM, ĐH Công nghiệp Hà Nội"
        ));

        // 3. Kỹ thuật Cơ khí
        majors.add(new Major(
            "Kỹ thuật Cơ khí",
            "Đào tạo về thiết kế, chế tạo và vận hành các hệ thống cơ khí, máy móc công nghiệp.",
            "Nhu cầu lớn tại các khu công nghiệp, nhà máy sản xuất. Lương 10-35 triệu/tháng.",
            "Tư duy không gian tốt, giỏi vẽ kỹ thuật, khả năng tính toán, yêu thích làm việc với máy móc.",
            "ĐH Bách Khoa Hà Nội, ĐH Bách Khoa TP.HCM, ĐH Giao thông Vận tải, ĐH Sư phạm Kỹ thuật"
        ));

        // 4. Kỹ thuật Xây dựng
        majors.add(new Major(
            "Kỹ thuật Xây dựng",
            "Đào tạo kỹ sư xây dựng công trình dân dụng, công nghiệp, giao thông, thủy lợi.",
            "Nhu cầu ổn định, cơ hội làm việc tại các công ty xây dựng, tư vấn thiết kế. Lương 10-40 triệu/tháng.",
            "Tư duy không gian, khả năng tính toán, sức khỏe tốt, kiên nhẫn và tỉ mỉ.",
            "ĐH Xây dựng Hà Nội, ĐH Kiến trúc Hà Nội, ĐH Bách Khoa TP.HCM, ĐH Giao thông Vận tải"
        ));

        // 5. Quản trị Kinh doanh
        majors.add(new Major(
            "Quản trị Kinh doanh",
            "Đào tạo về quản lý doanh nghiệp, marketing, nhân sự, tài chính doanh nghiệp và khởi nghiệp.",
            "Cơ hội đa dạng tại mọi lĩnh vực, có thể khởi nghiệp. Lương 8-50 triệu/tháng tùy vị trí.",
            "Kỹ năng giao tiếp tốt, tư duy chiến lược, khả năng làm việc nhóm, linh hoạt và sáng tạo.",
            "ĐH Ngoại thương, ĐH Kinh tế Quốc dân, ĐH Kinh tế TP.HCM, ĐH Bách Khoa, ĐH Thương mại"
        ));

        // 6. Tài chính - Ngân hàng
        majors.add(new Major(
            "Tài chính - Ngân hàng",
            "Đào tạo về phân tích tài chính, đầu tư, ngân hàng, chứng khoán và quản lý rủi ro.",
            "Làm việc tại ngân hàng, công ty chứng khoán, bảo hiểm. Lương 10-60 triệu/tháng.",
            "Giỏi Toán, tư duy phân tích, cẩn thận, trung thực, khả năng làm việc dưới áp lực.",
            "ĐH Kinh tế Quốc dân, ĐH Ngoại thương, ĐH Kinh tế TP.HCM, Học viện Ngân hàng, ĐH Thương mại"
        ));

        // 7. Kế toán - Kiểm toán
        majors.add(new Major(
            "Kế toán - Kiểm toán",
            "Đào tạo về ghi chép, phân tích và kiểm tra các giao dịch tài chính của doanh nghiệp.",
            "Nhu cầu ổn định tại mọi doanh nghiệp. Lương 8-35 triệu/tháng, có thể cao hơn với chứng chỉ quốc tế.",
            "Tỉ mỉ, cẩn thận, trung thực, giỏi Toán, khả năng tập trung cao.",
            "ĐH Kinh tế Quốc dân, ĐH Kinh tế TP.HCM, ĐH Ngoại thương, ĐH Thương mại, ĐH Công nghiệp"
        ));

        // 8. Y khoa
        majors.add(new Major(
            "Y khoa",
            "Đào tạo bác sĩ chẩn đoán, điều trị bệnh và chăm sóc sức khỏe con người.",
            "Nghề nghiệp cao quý, ổn định. Lương 15-80 triệu/tháng tùy kinh nghiệm và chuyên khoa.",
            "Điểm cao các môn Sinh, Hóa, tính kiên nhẫn, trách nhiệm cao, khả năng chịu áp lực tốt.",
            "ĐH Y Hà Nội, ĐH Y Dược TP.HCM, ĐH Y Dược Huế, ĐH Y Dược Cần Thơ, Học viện Quân y"
        ));

        // 9. Dược học
        majors.add(new Major(
            "Dược học",
            "Đào tạo dược sĩ về thuốc, chế biến, phân phối và tư vấn sử dụng thuốc an toàn.",
            "Làm việc tại bệnh viện, nhà thuốc, công ty dược. Lương 10-40 triệu/tháng.",
            "Giỏi Hóa, Sinh, cẩn thận, tỉ mỉ, trách nhiệm cao, yêu thích nghiên cứu.",
            "ĐH Dược Hà Nội, ĐH Y Dược TP.HCM, ĐH Y Dược Huế, ĐH Y Dược Cần Thơ"
        ));

        // 10. Điều dưỡng
        majors.add(new Major(
            "Điều dưỡng",
            "Đào tạo về chăm sóc, theo dõi và hỗ trợ bác sĩ trong quá trình điều trị bệnh nhân.",
            "Nhu cầu cao tại bệnh viện và các cơ sở y tế. Lương 8-25 triệu/tháng, có thể đi làm việc nước ngoài.",
            "Yêu thương con người, kiên nhẫn, cẩn thận, sức khỏe tốt, khả năng chịu đựng áp lực.",
            "ĐH Y Hà Nội, ĐH Y Dược TP.HCM, ĐH Điều dưỡng Nam Định, các trường Cao đẳng Y tế"
        ));

        // 11. Ngôn ngữ Anh
        majors.add(new Major(
            "Ngôn ngữ Anh",
            "Đào tạo về ngôn ngữ, văn hóa, dịch thuật và giảng dạy tiếng Anh.",
            "Làm giáo viên, biên phiên dịch, hướng dẫn viên du lịch. Lương 8-30 triệu/tháng.",
            "Đam mê ngoại ngữ, khả năng giao tiếp tốt, giọng nói hay, ham học hỏi văn hóa.",
            "ĐH Ngoại ngữ - ĐHQG Hà Nội, ĐH KHXH&NV TP.HCM, ĐH Hà Nội, ĐH Sư phạm các vùng"
        ));

        // 12. Tiếng Trung Quốc
        majors.add(new Major(
            "Tiếng Trung Quốc",
            "Đào tạo về tiếng Trung, văn hóa Trung Hoa, dịch thuật và giao lưu thương mại.",
            "Cơ hội cao với các công ty Trung Quốc, công ty xuất nhập khẩu. Lương 10-35 triệu/tháng.",
            "Khả năng ghi nhớ tốt, kiên trì luyện tập, đam mê văn hóa Á Đông.",
            "ĐH Ngoại ngữ - ĐHQG Hà Nội, ĐH KHXH&NV TP.HCM, ĐH Hà Nội, ĐH Thương mại"
        ));

        // 13. Sư phạm Toán
        majors.add(new Major(
            "Sư phạm Toán",
            "Đào tạo giáo viên dạy Toán ở các cấp học phổ thông.",
            "Công việc ổn định, có ý nghĩa xã hội. Lương 8-20 triệu/tháng + thu nhập thêm từ dạy kèm.",
            "Giỏi Toán, yêu trẻ em, kiên nhẫn, khả năng truyền đạt tốt, nhiệt tình.",
            "ĐH Sư phạm Hà Nội, ĐH Sư phạm TP.HCM, ĐH Sư phạm các tỉnh, ĐH Vinh"
        ));

        // 14. Sư phạm Ngữ văn
        majors.add(new Major(
            "Sư phạm Ngữ văn",
            "Đào tạo giáo viên dạy Văn, bồi dưỡng kỹ năng đọc viết và cảm thụ văn học.",
            "Công việc ổn định, ý nghĩa. Lương 8-20 triệu/tháng + thu nhập từ dạy thêm.",
            "Yêu văn học, khả năng diễn đạt tốt, đọc nhiều, kiên nhẫn, yêu nghề.",
            "ĐH Sư phạm Hà Nội, ĐH Sư phạm TP.HCM, ĐH Sư phạm các tỉnh, ĐH KHXH&NV"
        ));

        // 15. Thiết kế Đồ họa
        majors.add(new Major(
            "Thiết kế Đồ họa",
            "Đào tạo về thiết kế logo, branding, quảng cáo, bao bì và các sản phẩm truyền thông trực quan.",
            "Làm việc tại agency, công ty truyền thông, freelance. Lương 8-40 triệu/tháng.",
            "Thẩm mỹ tốt, sáng tạo, khéo léo, am hiểu công nghệ, khả năng làm việc deadline.",
            "ĐH Kiến trúc Hà Nội, ĐH Mỹ thuật TP.HCM, ĐH FPT, Arena Multimedia, ĐH RMIT"
        ));

        // 16. Kiến trúc
        majors.add(new Major(
            "Kiến trúc",
            "Đào tạo kiến trúc sư thiết kế các công trình xây dựng, không gian sống và đô thị.",
            "Làm việc tại công ty thiết kế, tư vấn. Lương 10-50 triệu/tháng tùy dự án.",
            "Tư duy không gian tốt, sáng tạo, thẩm mỹ cao, giỏi vẽ, kiên nhẫn.",
            "ĐH Kiến trúc Hà Nội, ĐH Kiến trúc TP.HCM, ĐH Bách Khoa, ĐH Xây dựng"
        ));

        // 17. Báo chí - Truyền thông
        majors.add(new Major(
            "Báo chí - Truyền thông",
            "Đào tạo về viết báo, biên tập, sản xuất nội dung đa phương tiện và quản lý truyền thông.",
            "Làm việc tại báo, đài, agency truyền thông, công ty. Lương 8-35 triệu/tháng.",
            "Khả năng viết tốt, tư duy nhạy bén, giao tiếp giỏi, ham hiểu biết, chịu được áp lực.",
            "ĐH Báo chí và Tuyên truyền, ĐH KHXH&NV Hà Nội, ĐH KHXH&NV TP.HCM, Học viện Báo chí và Tuyên truyền"
        ));

        // 18. Marketing
        majors.add(new Major(
            "Marketing",
            "Đào tạo về nghiên cứu thị trường, xây dựng thương hiệu, quảng cáo và bán hàng.",
            "Nhu cầu cao, đa dạng lĩnh vực. Lương 8-50 triệu/tháng tùy vị trí và kinh nghiệm.",
            "Sáng tạo, giao tiếp tốt, hiểu tâm lý khách hàng, linh hoạt, am hiểu digital.",
            "ĐH Kinh tế Quốc dân, ĐH Ngoại thương, ĐH Kinh tế TP.HCM, ĐH Thương mại, ĐH FPT"
        ));

        // 19. Công nghệ Sinh học
        majors.add(new Major(
            "Công nghệ Sinh học",
            "Đào tạo về ứng dụng sinh học vào y học, nông nghiệp, công nghiệp và môi trường.",
            "Nghiên cứu, làm việc tại viện, công ty dược, thực phẩm. Lương 10-40 triệu/tháng.",
            "Giỏi Sinh, Hóa, tư duy khoa học, kiên nhẫn, tỉ mỉ, yêu nghiên cứu.",
            "ĐH Khoa học Tự nhiên - ĐHQG Hà Nội, ĐH KHTN - ĐHQG TP.HCM, ĐH Bách Khoa, ĐH Nông nghiệp"
        ));

        // 20. Môi trường
        majors.add(new Major(
            "Môi trường",
            "Đào tạo về bảo vệ, quản lý và phục hồi môi trường, xử lý ô nhiễm.",
            "Làm việc tại sở môi trường, công ty tư vấn, doanh nghiệp. Lương 8-30 triệu/tháng.",
            "Yêu thiên nhiên, trách nhiệm cao, kiên nhẫn, giỏi các môn khoa học tự nhiên.",
            "ĐH Khoa học Tự nhiên - ĐHQG, ĐH Bách Khoa, ĐH Nông nghiệp, ĐH Tài nguyên và Môi trường"
        ));

        // 21. Luật
        majors.add(new Major(
            "Luật",
            "Đào tạo về pháp luật, tư vấn pháp lý, đại diện tố tụng và nghiên cứu luật.",
            "Làm luật sư, công chức, pháp chế doanh nghiệp. Lương 10-60 triệu/tháng.",
            "Tư duy logic, trí nhớ tốt, khả năng phân tích, tranh luận, trung thực.",
            "ĐH Luật Hà Nội, ĐH Luật TP.HCM, Học viện Tư pháp, ĐH Quốc gia các vùng"
        ));

        // 22. Quản trị Khách sạn - Du lịch
        majors.add(new Major(
            "Quản trị Khách sạn - Du lịch",
            "Đào tạo về quản lý khách sạn, resort, tổ chức tour, dịch vụ du lịch.",
            "Làm việc tại khách sạn, công ty du lịch, hãng hàng không. Lương 8-35 triệu/tháng.",
            "Giao tiếp tốt, ngoại ngữ giỏi, linh hoạt, chịu được áp lực, yêu du lịch.",
            "ĐH Văn hóa Hà Nội, ĐH Văn hóa TP.HCM, ĐH Hà Nội, ĐH Ngoại thương, ĐH Hoa Sen"
        ));

        // 23. Nông học
        majors.add(new Major(
            "Nông học",
            "Đào tạo về trồng trọt, bảo vệ thực vật, công nghệ sau thu hoạch và nông nghiệp công nghệ cao.",
            "Làm việc tại công ty nông nghiệp, trang trại, viện nghiên cứu. Lương 8-30 triệu/tháng.",
            "Yêu thiên nhiên, kiên nhẫn, chịu khó, giỏi Sinh, Hóa, sẵn sàng làm việc thực địa.",
            "ĐH Nông nghiệp Hà Nội, ĐH Nông lâm TP.HCM, ĐH Cần Thơ, ĐH Huế"
        ));

        // 24. Thú y
        majors.add(new Major(
            "Thú y",
            "Đào tạo bác sĩ thú y chẩn đoán, điều trị bệnh cho động vật và kiểm dịch.",
            "Làm việc tại phòng khám, trang trại, cơ quan kiểm dịch. Lương 10-35 triệu/tháng.",
            "Yêu động vật, kiên nhẫn, dũng cảm, giỏi Sinh, Hóa, sẵn sàng đi công tác.",
            "ĐH Nông nghiệp Hà Nội, ĐH Nông lâm TP.HCM, ĐH Cần Thơ, ĐH Huế"
        ));

        // 25. Tâm lý học
        majors.add(new Major(
            "Tâm lý học",
            "Đào tạo về nghiên cứu và tư vấn tâm lý, hành vi con người trong các bối cảnh khác nhau.",
            "Tư vấn tâm lý, HR, giáo dục, nghiên cứu. Lương 8-30 triệu/tháng.",
            "Đồng cảm cao, khả năng lắng nghe, kiên nhẫn, thích nghiên cứu con người.",
            "ĐH KHXH&NV Hà Nội, ĐH KHXH&NV TP.HCM, ĐH Sư phạm, ĐH Hà Nội"
        ));

        // 26. Công nghệ Thực phẩm
        majors.add(new Major(
            "Công nghệ Thực phẩm",
            "Đào tạo về chế biến, bảo quản, kiểm định an toàn thực phẩm và nghiên cứu sản phẩm mới.",
            "Làm việc tại nhà máy thực phẩm, viện nghiên cứu, cơ quan kiểm định. Lương 8-30 triệu/tháng.",
            "Giỏi Hóa, Sinh, tỉ mỉ, cẩn thận, yêu thích nghiên cứu và sáng tạo.",
            "ĐH Bách Khoa, ĐH Nông nghiệp, ĐH Công nghiệp TP.HCM, ĐH Công nghiệp Thực phẩm"
        ));

        // 27. Logistics và Quản lý chuỗi cung ứng
        majors.add(new Major(
            "Logistics và Quản lý chuỗi cung ứng",
            "Đào tạo về quản lý hệ thống vận chuyển, kho bãi, xuất nhập khẩu và phân phối hàng hóa.",
            "Nhu cầu cực lớn do sự phát triển của TMĐT. Lương 12-45 triệu/tháng.",
            "Tư duy hệ thống, giỏi ngoại ngữ, khả năng lập kế hoạch và chịu áp lực cao.",
            "ĐH Ngoại thương, ĐH Giao thông Vận tải, ĐH Kinh tế TP.HCM, ĐH Hàng hải"
        ));

        // 28. Kỹ thuật Hàng không
        majors.add(new Major(
            "Kỹ thuật Hàng không",
            "Đào tạo kỹ sư thiết kế, bảo dưỡng máy bay và các thiết bị bay.",
            "Cơ hội làm việc tại các hãng hàng không lớn. Lương 20-60 triệu/tháng.",
            "Giỏi Toán, Lý, Tiếng Anh tốt, cực kỳ tỉ mỉ và trách nhiệm.",
            "ĐH Bách Khoa Hà Nội, ĐH Bách Khoa TP.HCM, Học viện Hàng không Việt Nam"
        ));

        // 29. Khoa học Dữ liệu và Trí tuệ Nhân tạo
        majors.add(new Major(
            "Khoa học Dữ liệu và Trí tuệ Nhân tạo",
            "Đào tạo về khai phá dữ liệu, học máy (Machine Learning) và phát triển thuật toán AI.",
            "Ngành mũi nhọn 4.0, mức lương từ 20-100 triệu/tháng tùy năng lực.",
            "Tư duy toán học xuất sắc, đam mê lập trình, khả năng tự học và nghiên cứu chuyên sâu.",
            "ĐH Bách Khoa Hà Nội, ĐH Công nghệ - ĐHQG HN, ĐH FPT, ĐH UIT"
        ));

        // 30. An ninh nội chính / Sĩ quan chỉ huy
        majors.add(new Major(
            "An ninh nội chính / Sĩ quan chỉ huy",
            "Đào tạo cán bộ thực thi pháp luật, bảo vệ an ninh tổ quốc hoặc chỉ huy quân sự.",
            "Được nhà nước nuôi học phí, có việc làm ngay sau khi tốt nghiệp, chế độ đãi ngộ tốt.",
            "Sức khỏe tốt, lý lịch trong sạch, tính kỷ luật cực cao, lòng yêu nước.",
            "Học viện An ninh Nhân dân, Học viện Cảnh sát, Học viện Kỹ thuật Quân sự"
        ));

        // 31. Thương mại Điện tử
        majors.add(new Major(
            "Thương mại Điện tử",
            "Sự kết hợp giữa kinh doanh và công nghệ thông tin trên các nền tảng số.",
            "Tốc độ tăng trưởng cực nhanh, làm việc tại Shopee, Lazada, TikTok hoặc startup.",
            "Nhạy bén với công nghệ, tư duy marketing, kỹ năng phân tích hành vi người dùng.",
            "ĐH Kinh tế Quốc dân, ĐH Thương mại, ĐH Kinh tế - Luật, ĐH Sư phạm Kỹ thuật"
        ));

        // 32. Quan hệ Quốc tế
        majors.add(new Major(
            "Quan hệ Quốc tế",
            "Nghiên cứu về chính trị thế giới, ngoại giao, luật quốc tế và đàm phán đa phương.",
            "Làm việc tại Bộ Ngoại giao, các tổ chức quốc tế (UN, UNESCO) hoặc tập đoàn đa quốc gia.",
            "Ngoại ngữ xuất sắc, kỹ năng giao tiếp và đàm phán, kiến thức xã hội sâu rộng.",
            "Học viện Ngoại giao, ĐH KHXH&NV, ĐH RMIT"
        ));

        // 33. Kỹ thuật mật mã / An toàn thông tin
        majors.add(new Major(
            "Kỹ thuật mật mã / An toàn thông tin",
            "Bảo vệ dữ liệu, chống tấn công mạng và xây dựng hệ thống bảo mật.",
            "Nhu cầu cực cao trong khối ngân hàng và chính phủ. Lương 15-60 triệu/tháng.",
            "Tư duy logic, kiên nhẫn, đạo đức nghề nghiệp tốt, giỏi toán rời rạc.",
            "Học viện Kỹ thuật Mật mã, Học viện Bưu chính Viễn thông, ĐH Bách Khoa"
        ));

        // 34. Thiết kế Thời trang
        majors.add(new Major(
            "Thiết kế Thời trang",
            "Đào tạo về phác thảo, cắt may, chất liệu và quản trị thương hiệu thời trang.",
            "Cơ hội làm việc tại các nhà mốt hoặc khởi nghiệp thương hiệu riêng.",
            "Sáng tạo, thẩm mỹ cá nhân mạnh mẽ, tỉ mỉ, hiểu biết về xu hướng.",
            "ĐH Mỹ thuật Công nghiệp, ĐH Kiến trúc, ĐH Văn Lang, ĐH Hutech"
        ));

        // 35. Truyền thông đa phương tiện
        majors.add(new Major(
            "Truyền thông đa phương tiện",
            "Sản xuất video, hình ảnh, âm thanh và nội dung sáng tạo trên các nền tảng số.",
            "Làm việc tại các đài truyền hình, công ty giải trí, agency quảng cáo.",
            "Sáng tạo không giới hạn, nhạy bén xu hướng, thành thạo công cụ đồ họa.",
            "Học viện Báo chí & Tuyên truyền, ĐH FPT, ĐH PTIT, ĐH RMIT"
        ));

        // 36. Kỹ thuật Ô tô
        majors.add(new Major(
            "Kỹ thuật Ô tô",
            "Thiết kế, chế tạo, lắp ráp và bảo trì các dòng xe cơ giới và xe điện.",
            "Nhu cầu lớn từ VinFast và các tập đoàn nước ngoài như Toyota, Honda.",
            "Sức khỏe tốt, yêu thích máy móc, giỏi kỹ thuật, tư duy thực tế.",
            "ĐH Bách Khoa, ĐH Sư phạm Kỹ thuật, ĐH Giao thông Vận tải"
        ));

        // 37. Kỹ thuật Nhiệt (Điện lạnh)
        majors.add(new Major(
            "Kỹ thuật Nhiệt (Điện lạnh)",
            "Thiết kế hệ thống điều hòa không khí, lò hơi, và các hệ thống nhiệt năng.",
            "Công việc ổn định tại các tòa nhà, khu công nghiệp. Lương 12-30 triệu/tháng.",
            "Cẩn thận, chịu khó, giỏi Vật lý, thích làm việc thực tế.",
            "ĐH Bách Khoa, ĐH Công nghiệp, ĐH Sư phạm Kỹ thuật"
        ));

        // 38. Xã hội học
        majors.add(new Major(
            "Xã hội học",
            "Nghiên cứu về các quan hệ xã hội, sự biến đổi và cấu trúc của cộng đồng.",
            "Làm việc tại các viện nghiên cứu, tổ chức phi chính phủ (NGO), bộ phận nhân sự.",
            "Yêu thích quan sát, tư duy phản biện tốt, kỹ năng phân tích dữ liệu xã hội.",
            "ĐH KHXH&NV, ĐH Mở, ĐH Công đoàn"
        ));

        // 39. Đông phương học
        majors.add(new Major(
            "Đông phương học",
            "Nghiên cứu ngôn ngữ, lịch sử, văn hóa các nước khu vực phía Đông (Nhật, Hàn, Ấn...).",
            "Biên phiên dịch, hướng dẫn viên, đối ngoại tại các tập đoàn đa quốc gia.",
            "Khả năng học ngoại ngữ, đam mê tìm hiểu văn hóa lịch sử, giao tiếp tốt.",
            "ĐH KHXH&NV, ĐH Ngoại ngữ, ĐH Văn Hiến"
        ));

        // 40. Kỹ thuật Điều khiển và Tự động hóa
        majors.add(new Major(
            "Kỹ thuật Điều khiển và Tự động hóa",
            "Thiết kế và vận hành các hệ thống điều khiển tự động, robot và dây chuyền sản xuất thông minh.",
            "Làm việc tại các nhà máy thông minh (Smart Factory), lương 15-45 triệu/tháng.",
            "Giỏi Toán, Vật lý, tư duy hệ thống và đam mê robot.",
            "ĐH Bách Khoa, ĐH Sư phạm Kỹ thuật, ĐH Giao thông Vận tải"
        ));

        // 41. Công nghệ bán dẫn
        majors.add(new Major(
            "Công nghệ bán dẫn",
            "Thiết kế vi mạch, quy trình sản xuất và kiểm thử linh kiện bán dẫn.",
            "Ngành trọng điểm quốc gia, cơ hội làm việc tại Intel, Samsung, Nvidia.",
            "Cực kỳ giỏi vật lý chất rắn, tính kiên trì, tư duy chính xác tuyệt đối.",
            "ĐH Bách Khoa, ĐH Quốc gia (Hà Nội & TP.HCM), ĐH FPT"
        ));

        // 42. Quản trị Hàng không
        majors.add(new Major(
            "Quản trị Hàng không",
            "Quản lý khai thác bay, an ninh hàng không, quản trị cảng hàng không và vận chuyển.",
            "Làm việc tại các hãng bay hoặc tổng công ty cảng hàng không.",
            "Tiếng Anh tốt, phong thái chuyên nghiệp, khả năng quản lý và xử lý tình huống.",
            "Học viện Hàng không Việt Nam"
        ));

        // 43. Thương mại quốc tế
        majors.add(new Major(
            "Thương mại quốc tế",
            "Nghiên cứu về dòng chuyển dịch hàng hóa, dịch vụ và vốn giữa các quốc gia.",
            "Làm việc tại các tập đoàn xuất nhập khẩu, hải quan, cảng biển.",
            "Nhạy bén kinh tế, giỏi ngoại ngữ, am hiểu luật pháp quốc tế.",
            "ĐH Ngoại thương, ĐH Kinh tế Quốc dân, ĐH Thương mại"
        ));

        // 44. Quản lý tài nguyên và môi trường biển
        majors.add(new Major(
            "Quản lý tài nguyên và môi trường biển",
            "Nghiên cứu khai thác bền vững tài nguyên biển và bảo vệ hệ sinh thái đại dương.",
            "Làm việc tại các sở tài nguyên, viện hải dương học, công ty du lịch biển.",
            "Yêu thích biển, sẵn sàng làm việc thực địa, giỏi các môn khoa học tự nhiên.",
            "ĐH Tài nguyên và Môi trường, ĐH Hàng hải, ĐH Nha Trang"
        ));

        // 45. Kỹ thuật Gỗ và Nội thất
        majors.add(new Major(
            "Kỹ thuật Gỗ và Nội thất",
            "Đào tạo về thiết kế đồ gỗ, công nghệ chế biến và quản lý sản xuất nội thất.",
            "Việt Nam là nước xuất khẩu gỗ lớn, cơ hội việc làm tại các nhà máy xuất khẩu.",
            "Tư duy thẩm mỹ kết hợp kỹ thuật, am hiểu vật liệu, sức khỏe tốt.",
            "ĐH Lâm nghiệp, ĐH Bách Khoa, ĐH Sư phạm Kỹ thuật"
        ));
    }

    /**
     * Khởi tạo danh sách câu hỏi
     */
    private void initializeQuestions() {
        questions.add(new Question(
            "Bạn thích làm việc với lĩnh vực nào nhất?",
            Arrays.asList(
                "Công nghệ và máy tính",
                "Kinh doanh và quản lý",
                "Y tế và chăm sóc sức khỏe",
                "Giáo dục và đào tạo",
                "Nghệ thuật và sáng tạo",
                "Khoa học và nghiên cứu",
                "Luật pháp và chính sách",
                "Truyền thông và quảng cáo"
            )
        ));

        questions.add(new Question(
            "Môn học nào bạn giỏi nhất?",
            Arrays.asList(
                "Toán học",
                "Vật lý",
                "Hóa học",
                "Sinh học",
                "Văn học",
                "Tiếng Anh",
                "Lịch sử - Địa lý",
                "Tin học"
            )
        ));

        questions.add(new Question(
            "Bạn thích môi trường làm việc như thế nào?",
            Arrays.asList(
                "Văn phòng với máy tính",
                "Ngoài trời và thực địa",
                "Phòng lab và nghiên cứu",
                "Tiếp xúc nhiều người",
                "Làm việc độc lập",
                "Môi trường sáng tạo",
                "Bệnh viện và phòng khám",
                "Nhà máy và khu công nghiệp"
            )
        ));

        questions.add(new Question(
            "Kỹ năng nào là điểm mạnh của bạn?",
            Arrays.asList(
                "Tư duy logic và giải quyết vấn đề",
                "Giao tiếp và thuyết trình",
                "Sáng tạo và thẩm mỹ",
                "Tính toán và phân tích",
                "Chăm sóc và đồng cảm",
                "Lãnh đạo và quản lý",
                "Nghiên cứu và tìm hiểu",
                "Khéo tay và thực hành"
            )
        ));

        questions.add(new Question(
            "Mục tiêu nghề nghiệp của bạn là gì?",
            Arrays.asList(
                "Thu nhập cao và ổn định",
                "Phát triển bản thân và sáng tạo",
                "Giúp đỡ người khác",
                "Nghiên cứu và phát minh",
                "Khởi nghiệp riêng",
                "Công việc ổn định lâu dài",
                "Cơ hội đi nước ngoài",
                "Danh tiếng và địa vị xã hội"
            )
        ));

        questions.add(new Question(
            "Bạn thích làm việc với đối tượng nào?",
            Arrays.asList(
                "Công nghệ và thiết bị",
                "Con người và cộng đồng",
                "Số liệu và dữ liệu",
                "Nghệ thuật và ý tưởng",
                "Thiên nhiên và môi trường",
                "Động vật",
                "Trẻ em và học sinh",
                "Doanh nghiệp và tổ chức"
            )
        ));

        questions.add(new Question(
            "Điều gì quan trọng nhất với bạn trong công việc?",
            Arrays.asList(
                "Sự ổn định và bảo đảm",
                "Cơ hội thăng tiến",
                "Sự linh hoạt và tự do",
                "Ý nghĩa xã hội",
                "Thu nhập cao",
                "Môi trường năng động",
                "Được học hỏi liên tục",
                "Cân bằng công việc - cuộc sống"
            )
        ));

        questions.add(new Question(
            "Bạn sẵn sàng học tập trong bao lâu?",
            Arrays.asList(
                "4 năm (đại học)",
                "5-6 năm (đại học + chuyên ngành)",
                "Trên 6 năm (đào tạo dài hạn)",
                "Học liên tục suốt đời",
                "Tốt nghiệp sớm nhất có thể"
            )
        ));

        questions.add(new Question(
            "Khối thi sở trường của bạn là gì?",
            Arrays.asList(
                "Khối A (Toán, Lý, Hóa)",
                "Khối A1 (Toán, Lý, Anh)",
                "Khối B (Toán, Hóa, Sinh)",
                "Khối C (Văn, Sử, Địa)",
                "Khối D (Toán, Văn, Anh)",
                "Khối V, H (Vẽ, Nghệ thuật)"
            )
        ));

        questions.add(new Question(
            "Bạn có sở thích đặc biệt nào dưới đây không?",
            Arrays.asList(
                "Tháo lắp, sửa chữa đồ đạc",
                "Viết lách, kể chuyện",
                "Tranh luận, bảo vệ lẽ phải",
                "Chăm sóc cây cối, thú cưng",
                "Tổ chức sự kiện, làm leader",
                "Lập trình, chơi game",
                "Học ngoại ngữ mới"
            )
        ));
    }

    /**
     * Khởi tạo các quy tắc suy luận (Rules)
     */
    private void initializeRules() {
        // ============ QUY TẮC CHO 45 NGÀNH HỌC ============
        
        // 1. CNTT
        rules.add(new Rule(
            Arrays.asList("lĩnh_vực=Công nghệ và máy tính", "môn_giỏi=Toán học"),
            "Công nghệ Thông tin", 90
        ));
        rules.add(new Rule(
            Arrays.asList("lĩnh_vực=Công nghệ và máy tính", "kỹ_năng=Tư duy logic và giải quyết vấn đề"),
            "Công nghệ Thông tin", 85
        ));
        rules.add(new Rule(
            Arrays.asList("môn_giỏi=Tin học", "môi_trường=Văn phòng với máy tính"),
            "Công nghệ Thông tin", 80
        ));

        // 2-4. Kỹ thuật (Điện, Cơ khí, Xây dựng)
        rules.add(new Rule(
            Arrays.asList("môn_giỏi=Vật lý", "kỹ_năng=Khéo tay và thực hành"),
            "Kỹ thuật Điện - Điện tử", 85
        ));
        rules.add(new Rule(
            Arrays.asList("môn_giỏi=Vật lý", "môi_trường=Nhà máy và khu công nghiệp"),
            "Kỹ thuật Cơ khí", 85
        ));
        rules.add(new Rule(
            Arrays.asList("môn_giỏi=Vật lý", "kỹ_năng=Tính toán và phân tích"),
            "Kỹ thuật Xây dựng", 85
        ));

        // 5-7. Kinh tế
        rules.add(new Rule(
            Arrays.asList("lĩnh_vực=Kinh doanh và quản lý", "kỹ_năng=Lãnh đạo và quản lý"),
            "Quản trị Kinh doanh", 90
        ));
        rules.add(new Rule(
            Arrays.asList("lĩnh_vực=Kinh doanh và quản lý", "môn_giỏi=Toán học"),
            "Tài chính - Ngân hàng", 90
        ));
        rules.add(new Rule(
            Arrays.asList("môn_giỏi=Toán học", "kỹ_năng=Tính toán và phân tích"),
            "Kế toán - Kiểm toán", 85
        ));

        // 8-10. Y Dược
        rules.add(new Rule(
            Arrays.asList("lĩnh_vực=Y tế và chăm sóc sức khỏe", "môn_giỏi=Sinh học"),
            "Y khoa", 95
        ));
        rules.add(new Rule(
            Arrays.asList("khối_thi=Khối B (Toán, Hóa, Sinh)", "mục_tiêu=Giúp đỡ người khác"),
            "Y khoa", 95
        ));
        rules.add(new Rule(
            Arrays.asList("lĩnh_vực=Y tế và chăm sóc sức khỏe", "môn_giỏi=Hóa học"),
            "Dược học", 90
        ));
        rules.add(new Rule(
            Arrays.asList("lĩnh_vực=Y tế và chăm sóc sức khỏe", "kỹ_năng=Chăm sóc và đồng cảm"),
            "Điều dưỡng", 90
        ));

        // 11-12. Ngoại ngữ
        rules.add(new Rule(
            Arrays.asList("môn_giỏi=Tiếng Anh", "kỹ_năng=Giao tiếp và thuyết trình"),
            "Ngôn ngữ Anh", 90
        ));
        rules.add(new Rule(
            Arrays.asList("môn_giỏi=Tiếng Anh", "mục_tiêu=Cơ hội đi nước ngoài"),
            "Tiếng Trung Quốc", 75
        ));

        // 13-14. Sư phạm
        rules.add(new Rule(
            Arrays.asList("lĩnh_vực=Giáo dục và đào tạo", "môn_giỏi=Toán học"),
            "Sư phạm Toán", 90
        ));
        rules.add(new Rule(
            Arrays.asList("lĩnh_vực=Giáo dục và đào tạo", "môn_giỏi=Văn học"),
            "Sư phạm Ngữ văn", 90
        ));

        // 15-16. Nghệ thuật
        rules.add(new Rule(
            Arrays.asList("lĩnh_vực=Nghệ thuật và sáng tạo", "kỹ_năng=Sáng tạo và thẩm mỹ"),
            "Thiết kế Đồ họa", 90
        ));
        rules.add(new Rule(
            Arrays.asList("lĩnh_vực=Nghệ thuật và sáng tạo", "môn_giỏi=Toán học"),
            "Kiến trúc", 85
        ));

        // 17-18. Truyền thông
        rules.add(new Rule(
            Arrays.asList("lĩnh_vực=Truyền thông và quảng cáo", "kỹ_năng=Giao tiếp và thuyết trình"),
            "Báo chí - Truyền thông", 90
        ));
        rules.add(new Rule(
            Arrays.asList("lĩnh_vực=Truyền thông và quảng cáo", "kỹ_năng=Sáng tạo và thẩm mỹ"),
            "Marketing", 90
        ));

        // 19-20. Khoa học
        rules.add(new Rule(
            Arrays.asList("lĩnh_vực=Khoa học và nghiên cứu", "môn_giỏi=Sinh học"),
            "Công nghệ Sinh học", 90
        ));
        rules.add(new Rule(
            Arrays.asList("lĩnh_vực=Khoa học và nghiên cứu", "đối_tượng=Thiên nhiên và môi trường"),
            "Môi trường", 90
        ));

        // 21. Luật
        rules.add(new Rule(
            Arrays.asList("lĩnh_vực=Luật pháp và chính sách", "kỹ_năng=Tư duy logic và giải quyết vấn đề"),
            "Luật", 90
        ));

        // 22. Du lịch
        rules.add(new Rule(
            Arrays.asList("kỹ_năng=Giao tiếp và thuyết trình", "môn_giỏi=Tiếng Anh"),
            "Quản trị Khách sạn - Du lịch", 85
        ));

        // 23-24. Nông nghiệp
        rules.add(new Rule(
            Arrays.asList("môn_giỏi=Sinh học", "đối_tượng=Thiên nhiên và môi trường"),
            "Nông học", 85
        ));
        rules.add(new Rule(
            Arrays.asList("lĩnh_vực=Y tế và chăm sóc sức khỏe", "đối_tượng=Động vật"),
            "Thú y", 95
        ));

        // 25. Tâm lý
        rules.add(new Rule(
            Arrays.asList("kỹ_năng=Chăm sóc và đồng cảm", "đối_tượng=Con người và cộng đồng"),
            "Tâm lý học", 90
        ));

        // 26. Thực phẩm
        rules.add(new Rule(
            Arrays.asList("môn_giỏi=Hóa học", "kỹ_năng=Nghiên cứu và tìm hiểu"),
            "Công nghệ Thực phẩm", 85
        ));

        // 27. Logistics
        rules.add(new Rule(
            Arrays.asList("lĩnh_vực=Kinh doanh và quản lý", "khối_thi=Khối A1 (Toán, Lý, Anh)"),
            "Logistics và Quản lý chuỗi cung ứng", 85
        ));

        // 28. Hàng không
        rules.add(new Rule(
            Arrays.asList("môn_giỏi=Vật lý", "môn_giỏi=Toán học"),
            "Kỹ thuật Hàng không", 90
        ));

        // 29. AI & Data Science
        rules.add(new Rule(
            Arrays.asList("lĩnh_vực=Công nghệ và máy tính", "môn_giỏi=Toán học", "sở_thích=Lập trình, chơi game"),
            "Khoa học Dữ liệu và Trí tuệ Nhân tạo", 95
        ));

        // 30. An ninh
        rules.add(new Rule(
            Arrays.asList("mục_tiêu=Công việc ổn định lâu dài", "sở_thích=Sức khỏe tốt, kỷ luật"),
            "An ninh nội chính / Sĩ quan chỉ huy", 90
        ));

        // 31. Thương mại điện tử
        rules.add(new Rule(
            Arrays.asList("lĩnh_vực=Kinh doanh và quản lý", "lĩnh_vực=Công nghệ và máy tính"),
            "Thương mại Điện tử", 85
        ));

        // 32. Quan hệ quốc tế
        rules.add(new Rule(
            Arrays.asList("khối_thi=Khối D (Toán, Văn, Anh)", "kỹ_năng=Giao tiếp và thuyết trình", "sở_thích=Học ngoại ngữ mới"),
            "Quan hệ Quốc tế", 90
        ));

        // 33. An toàn thông tin
        rules.add(new Rule(
            Arrays.asList("lĩnh_vực=Công nghệ và máy tính", "môn_giỏi=Tin học", "mục_tiêu=Thu nhập cao và ổn định"),
            "Kỹ thuật mật mã / An toàn thông tin", 85
        ));

        // 34. Thiết kế thời trang
        rules.add(new Rule(
            Arrays.asList("khối_thi=Khối V, H (Vẽ, Nghệ thuật)", "kỹ_năng=Sáng tạo và thẩm mỹ"),
            "Thiết kế Thời trang", 95
        ));

        // 35. Truyền thông đa phương tiện
        rules.add(new Rule(
            Arrays.asList("lĩnh_vực=Truyền thông và quảng cáo", "sở_thích=Viết lách, kể chuyện"),
            "Truyền thông đa phương tiện", 90
        ));

        // 36. Kỹ thuật Ô tô
        rules.add(new Rule(
            Arrays.asList("môn_giỏi=Vật lý", "sở_thích=Tháo lắp, sửa chữa đồ đạc"),
            "Kỹ thuật Ô tô", 90
        ));

        // 37. Kỹ thuật Nhiệt
        rules.add(new Rule(
            Arrays.asList("môn_giỏi=Vật lý", "môi_trường=Nhà máy và khu công nghiệp"),
            "Kỹ thuật Nhiệt (Điện lạnh)", 80
        ));

        // 38. Xã hội học
        rules.add(new Rule(
            Arrays.asList("khối_thi=Khối C (Văn, Sử, Địa)", "đối_tượng=Con người và cộng đồng"),
            "Xã hội học", 85
        ));

        // 39. Đông phương học
        rules.add(new Rule(
            Arrays.asList("khối_thi=Khối D (Toán, Văn, Anh)", "sở_thích=Học ngoại ngữ mới"),
            "Đông phương học", 85
        ));

        // 40. Tự động hóa
        rules.add(new Rule(
            Arrays.asList("lĩnh_vực=Công nghệ và máy tính", "môn_giỏi=Vật lý", "sở_thích=Tháo lắp, sửa chữa đồ đạc"),
            "Kỹ thuật Điều khiển và Tự động hóa", 90
        ));

        // 41. Bán dẫn
        rules.add(new Rule(
            Arrays.asList("môn_giỏi=Vật lý", "môn_giỏi=Toán học", "kỹ_năng=Nghiên cứu và tìm hiểu"),
            "Công nghệ bán dẫn", 95
        ));

        // 42. Quản trị hàng không
        rules.add(new Rule(
            Arrays.asList("lĩnh_vực=Kinh doanh và quản lý", "mục_tiêu=Cơ hội đi nước ngoài"),
            "Quản trị Hàng không", 80
        ));

        // 43. Thương mại quốc tế
        rules.add(new Rule(
            Arrays.asList("lĩnh_vực=Kinh doanh và quản lý", "môn_giỏi=Tiếng Anh"),
            "Thương mại quốc tế", 85
        ));

        // 44. Môi trường biển
        rules.add(new Rule(
            Arrays.asList("lĩnh_vực=Khoa học và nghiên cứu", "môi_trường=Ngoài trời và thực địa"),
            "Quản lý tài nguyên và môi trường biển", 85
        ));

        // 45. Kỹ thuật Gỗ
        rules.add(new Rule(
            Arrays.asList("môn_giỏi=Vật lý", "sở_thích=Tháo lắp, sửa chữa đồ đạc", "kỹ_năng=Sáng tạo và thẩm mỹ"),
            "Kỹ thuật Gỗ và Nội thất", 80
        ));
    }

    // Getters
    public List<Major> getMajors() { 
        return majors; 
    }
    
    public List<Question> getQuestions() { 
        return questions; 
    }
    
    public List<Rule> getRules() { 
        return rules; 
    }

    public Major getMajorByName(String name) {
        for (Major major : majors) {
            if (major.getName().equals(name)) {
                return major;
            }
        }
        return null;
    }
}