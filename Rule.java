import java.util.List;

/**
 * Lớp Rule - Đại diện cho một quy tắc suy luận
 * IF (conditions) THEN (conclusion) WITH confidence
 */
public class Rule {
    private List<String> conditions;  // Các điều kiện (IF)
    private String conclusion;        // Kết luận (THEN)
    private double confidence;        // Độ tin cậy (0-100)

    public Rule(List<String> conditions, String conclusion, double confidence) {
        this.conditions = conditions;
        this.conclusion = conclusion;
        this.confidence = confidence;
    }

    public List<String> getConditions() { 
        return conditions; 
    }

    public String getConclusion() { 
        return conclusion; 
    }

    public double getConfidence() { 
        return confidence; 
    }

    /**
     * Kiểm tra xem quy tắc có thể được kích hoạt không
     * dựa trên các sự kiện hiện có
     */
    public boolean canFire(List<Fact> facts) {
        for (String condition : conditions) {
            boolean found = false;
            for (Fact fact : facts) {
                String factStr = fact.getAttribute() + "=" + fact.getValue();
                if (factStr.equals(condition)) {
                    found = true;
                    break;
                }
            }
            if (!found) return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return String.format("IF %s THEN %s (%.0f%%)", 
            String.join(" AND ", conditions), conclusion, confidence);
    }
}