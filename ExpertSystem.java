/**
 * Lớp ExpertSystem - Lớp chính để khởi chạy hệ chuyên gia
 * Tích hợp tất cả các thành phần: GUI, KnowledgeBase, InferenceEngine
 */
public class ExpertSystem {
    
    public static void main(String[] args) {
        // In thông tin hệ thống
        printWelcomeBanner();
        
        try {
            // Khởi tạo cơ sở tri thức
            System.out.println("Đang khởi tạo cơ sở tri thức...");
            KnowledgeBase knowledgeBase = new KnowledgeBase();
            System.out.println("✓ Đã tải " + knowledgeBase.getMajors().size() + " ngành học");
            System.out.println("✓ Đã tải " + knowledgeBase.getQuestions().size() + " câu hỏi");
            System.out.println("✓ Đã tải " + knowledgeBase.getRules().size() + " quy tắc suy luận");
            
            // Khởi tạo động cơ suy diễn
            System.out.println("\nĐang khởi tạo động cơ suy diễn...");
            InferenceEngine inferenceEngine = new InferenceEngine(knowledgeBase);
            System.out.println("✓ Động cơ suy diễn đã sẵn sàng");
            
            // Khởi tạo và hiển thị giao diện
            System.out.println("\nĐang khởi động giao diện người dùng...");
            javax.swing.SwingUtilities.invokeLater(() -> {
                GUI gui = new GUI(knowledgeBase, inferenceEngine);
                gui.display();
                System.out.println("✓ Giao diện đã sẵn sàng!");
                System.out.println("\n" + "=".repeat(60));
                System.out.println("HỆ THỐNG ĐÃ SẴN SÀNG - Vui lòng sử dụng giao diện để tư vấn");
                System.out.println("=".repeat(60) + "\n");
            });
            
        } catch (Exception e) {
            System.err.println("❌ Lỗi khi khởi động hệ thống:");
            e.printStackTrace();
            System.exit(1);
        }
    }
    
    /**
     * In banner chào mừng
     */
    private static void printWelcomeBanner() {
        System.out.println("\n" + "═".repeat(70));
        System.out.println("║" + " ".repeat(68) + "║");
        System.out.println("║" + centerText("HỆ CHUYÊN GIA TƯ VẤN CHỌN NGÀNH HỌC", 68) + "║");
        System.out.println("║" + centerText("Nhóm 6", 68) + "║");
        System.out.println("║" + " ".repeat(68) + "║");
        System.out.println("║" + centerText("Phiên bản 1.0 - 2026", 68) + "║");
        System.out.println("║" + centerText("Sử dụng thuật toán Forward Chaining", 68) + "║");
        System.out.println("║" + " ".repeat(68) + "║");
        System.out.println("═".repeat(70));
        System.out.println();
    }
    
    /**
     * Căn giữa text
     */
    private static String centerText(String text, int width) {
        int padding = (width - text.length()) / 2;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < padding; i++) {
            sb.append(" ");
        }
        sb.append(text);
        while (sb.length() < width) {
            sb.append(" ");
        }
        return sb.toString();
    }
}