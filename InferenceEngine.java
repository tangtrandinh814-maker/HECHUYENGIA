import java.util.*;

/**
 * Lớp InferenceEngine - Động cơ suy diễn
 * Sử dụng thuật toán Forward Chaining để suy luận
 */
public class InferenceEngine {
    private KnowledgeBase knowledgeBase;
    private List<Fact> workingMemory;  // Bộ nhớ làm việc chứa các sự kiện
    private Map<String, Double> majorScores;  // Điểm số cho mỗi ngành

    public InferenceEngine(KnowledgeBase kb) {
        this.knowledgeBase = kb;
        this.workingMemory = new ArrayList<>();
        this.majorScores = new HashMap<>();
        
        // Khởi tạo điểm ban đầu cho tất cả các ngành
        for (Major major : kb.getMajors()) {
            majorScores.put(major.getName(), 0.0);
        }
    }

    /**
     * Thêm sự kiện mới vào bộ nhớ làm việc
     */
    public void addFact(String attribute, String value) {
        Fact fact = new Fact(attribute, value);
        if (!workingMemory.contains(fact)) {
            workingMemory.add(fact);
            System.out.println("✓ Đã thêm sự kiện: " + fact);
        }
    }

    /**
     * Thực hiện suy diễn tiến (Forward Chaining)
     * Duyệt qua tất cả các quy tắc và kích hoạt các quy tắc phù hợp
     */
    public void infer() {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║           BẮT ĐẦU QUÁ TRÌNH SUY DIỄN                   ║");
        System.out.println("╚════════════════════════════════════════════════════════╝\n");

        boolean changed;
        int iteration = 0;
        
        do {
            changed = false;
            iteration++;
            System.out.println("→ Vòng lặp suy diễn #" + iteration);
            
            for (Rule rule : knowledgeBase.getRules()) {
                if (rule.canFire(workingMemory)) {
                    String majorName = rule.getConclusion();
                    double confidence = rule.getConfidence();
                    
                    // Cộng điểm cho ngành học
                    double currentScore = majorScores.getOrDefault(majorName, 0.0);
                    majorScores.put(majorName, currentScore + confidence);
                    
                    System.out.println("  ✓ Kích hoạt quy tắc: " + rule);
                    System.out.println("    → Tăng điểm cho ngành: " + majorName + 
                                     " (+" + confidence + "%)");
                    
                    changed = true;
                }
            }
            
            if (!changed) {
                System.out.println("  → Không có quy tắc nào được kích hoạt thêm");
            }
            
        } while (changed && iteration < 10);  // Giới hạn 10 vòng lặp
        
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║           KẾT THÚC QUÁ TRÌNH SUY DIỄN                  ║");
        System.out.println("╚════════════════════════════════════════════════════════╝\n");
    }

    /**
     * Lấy danh sách các ngành được đề xuất theo thứ tự điểm cao nhất
     */
    public List<Major> getRecommendedMajors() {
        List<Major> recommendedMajors = new ArrayList<>();
        
        // Cập nhật điểm cho các ngành
        for (Major major : knowledgeBase.getMajors()) {
            double score = majorScores.getOrDefault(major.getName(), 0.0);
            major.setMatchScore(score);
            if (score > 0) {
                recommendedMajors.add(major);
            }
        }
        
        // Sắp xếp theo điểm giảm dần
        recommendedMajors.sort((m1, m2) -> 
            Double.compare(m2.getMatchScore(), m1.getMatchScore())
        );
        
        return recommendedMajors;
    }

    /**
     * Lấy ngành phù hợp nhất
     */
    public Major getBestMajor() {
        List<Major> recommended = getRecommendedMajors();
        if (recommended.isEmpty()) {
            return null;
        }
        return recommended.get(0);
    }

    /**
     * Lấy top N ngành phù hợp nhất
     */
    public List<Major> getTopMajors(int n) {
        List<Major> recommended = getRecommendedMajors();
        return recommended.subList(0, Math.min(n, recommended.size()));
    }

    /**
     * Reset hệ thống
     */
    public void reset() {
        workingMemory.clear();
        for (String majorName : majorScores.keySet()) {
            majorScores.put(majorName, 0.0);
        }
        System.out.println("✓ Đã reset hệ thống");
    }

    /**
     * Hiển thị các sự kiện hiện có
     */
    public void displayFacts() {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║           CÁC SỰ KIỆN HIỆN CÓ                          ║");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        
        if (workingMemory.isEmpty()) {
            System.out.println("║  (Chưa có sự kiện nào)                                 ║");
        } else {
            for (Fact fact : workingMemory) {
                String factStr = "  • " + fact.toString();
                System.out.printf("║  %-54s║%n", factStr);
            }
        }
        
        System.out.println("╚════════════════════════════════════════════════════════╝\n");
    }

    /**
     * Hiển thị kết quả suy diễn
     */
    public void displayResults() {
        List<Major> recommended = getRecommendedMajors();
        
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║           KẾT QUẢ Tư VẤN NGÀNH HỌC                     ║");
        System.out.println("╠════════════════════════════════════════════════════════╣");
        
        if (recommended.isEmpty()) {
            System.out.println("║  Chưa có đủ thông tin để đưa ra tư vấn.                ║");
            System.out.println("║  Vui lòng trả lời thêm câu hỏi.                        ║");
        } else {
            System.out.println("║  CÁC NGÀNH PHÙ HỢP VỚI BẠN (theo thứ tự):             ║");
            System.out.println("╠════════════════════════════════════════════════════════╣");
            
            int rank = 1;
            for (Major major : recommended) {
                if (rank <= 5) {  // Hiển thị top 5
                    String rankStr = String.format("  %d. %-35s %.0f%%", 
                        rank, major.getName(), major.getMatchScore());
                    System.out.printf("║  %-54s║%n", rankStr);
                    rank++;
                }
            }
        }
        
        System.out.println("╚════════════════════════════════════════════════════════╝\n");
    }

    // Getters
    public List<Fact> getWorkingMemory() { 
        return workingMemory; 
    }

    public Map<String, Double> getMajorScores() { 
        return majorScores; 
    }
}