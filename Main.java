/**
 * Main class - Điểm khởi đầu của chương trình
 * Hệ Chuyên Gia Tư Vấn Chọn Ngành Học
 */
public class Main {
    public static void main(String[] args) {
        // Đảm bảo sử dụng UTF-8 encoding
        System.setProperty("file.encoding", "UTF-8");
        
        // Khởi tạo cơ sở tri thức
        KnowledgeBase knowledgeBase = new KnowledgeBase();
        
        // Khởi tạo công cụ suy luận
        InferenceEngine inferenceEngine = new InferenceEngine(knowledgeBase);
        
        // Khởi tạo và hiển thị giao diện
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                GUI gui = new GUI(knowledgeBase, inferenceEngine);
                gui.display();
            }
        });
    }
}