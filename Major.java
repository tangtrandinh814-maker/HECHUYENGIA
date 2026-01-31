/**
 * Lớp Major - Đại diện cho một ngành học
 * Chứa thông tin chi tiết về ngành học
 */
public class Major {
    private String name;           // Tên ngành
    private String description;    // Mô tả ngành
    private String prospects;      // Triển vọng nghề nghiệp
    private String strengths;      // Điểm mạnh cần có
    private String universities;   // Các trường đào tạo
    private double matchScore;     // Điểm phù hợp

    public Major(String name, String description, String prospects, 
                 String strengths, String universities) {
        this.name = name;
        this.description = description;
        this.prospects = prospects;
        this.strengths = strengths;
        this.universities = universities;
        this.matchScore = 0.0;
    }

    // Getters và Setters
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getProspects() { return prospects; }
    public String getStrengths() { return strengths; }
    public String getUniversities() { return universities; }
    public double getMatchScore() { return matchScore; }
    
    public void setMatchScore(double score) { this.matchScore = score; }
    
    public void addScore(double score) { this.matchScore += score; }

    @Override
    public String toString() {
        return String.format("%s (Độ phù hợp: %.0f%%)", name, matchScore);
    }

    public String getDetailedInfo() {
        StringBuilder sb = new StringBuilder();
        sb.append("╔══════════════════════════════════════════════════════════════╗\n");
        sb.append(String.format("║  NGÀNH: %-52s║\n", name));
        sb.append("╠══════════════════════════════════════════════════════════════╣\n");
        sb.append(String.format("║  Độ phù hợp: %-47s║\n", String.format("%.0f%%", matchScore)));
        sb.append("╠══════════════════════════════════════════════════════════════╣\n");
        sb.append("║  MÔ TẢ:                                                      ║\n");
        sb.append(wrapText(description, 60));
        sb.append("╠══════════════════════════════════════════════════════════════╣\n");
        sb.append("║  TRIỂN VỌNG NGHỀ NGHIỆP:                                     ║\n");
        sb.append(wrapText(prospects, 60));
        sb.append("╠══════════════════════════════════════════════════════════════╣\n");
        sb.append("║  ĐIỂM MẠNH CẦN CÓ:                                           ║\n");
        sb.append(wrapText(strengths, 60));
        sb.append("╠══════════════════════════════════════════════════════════════╣\n");
        sb.append("║  CÁC TRƯỜNG ĐÀO TẠO UY TÍN:                                  ║\n");
        sb.append(wrapText(universities, 60));
        sb.append("╚══════════════════════════════════════════════════════════════╝\n");
        return sb.toString();
    }

    private String wrapText(String text, int width) {
        StringBuilder result = new StringBuilder();
        String[] words = text.split(" ");
        StringBuilder line = new StringBuilder("║  ");
        
        for (String word : words) {
            if (line.length() + word.length() + 1 > width - 2) {
                while (line.length() < width - 1) {
                    line.append(" ");
                }
                line.append("║\n");
                result.append(line);
                line = new StringBuilder("║  ");
            }
            if (line.length() > 3) line.append(" ");
            line.append(word);
        }
        
        while (line.length() < width - 1) {
            line.append(" ");
        }
        line.append("║\n");
        result.append(line);
        
        return result.toString();
    }
}