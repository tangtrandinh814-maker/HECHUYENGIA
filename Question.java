import java.util.List;

/**
 * Lớp Question - Đại diện cho một câu hỏi trong hệ chuyên gia
 */
public class Question {
    private String text;           // Nội dung câu hỏi
    private List<String> answers;  // Các câu trả lời có thể
    private String userAnswer;     // Câu trả lời của người dùng

    public Question(String text, List<String> answers) {
        this.text = text;
        this.answers = answers;
        this.userAnswer = null;
    }

    public String getText() { 
        return text; 
    }

    public List<String> getAnswers() { 
        return answers; 
    }

    public String getUserAnswer() { 
        return userAnswer; 
    }

    public void setUserAnswer(String answer) { 
        this.userAnswer = answer; 
    }

    public boolean isAnswered() { 
        return userAnswer != null; 
    }

    @Override
    public String toString() {
        return text;
    }
}