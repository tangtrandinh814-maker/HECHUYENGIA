import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.util.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.plaf.basic.BasicProgressBarUI;

public class GUI extends JFrame {
    // Modern Color Palette
    private static final Color PRIMARY_COLOR = new Color(99, 102, 241); // Indigo
    private static final Color PRIMARY_DARK = new Color(79, 70, 229);
    private static final Color SECONDARY_COLOR = new Color(139, 92, 246); // Purple
    private static final Color SUCCESS_COLOR = new Color(16, 185, 129); // Emerald
    private static final Color BACKGROUND_COLOR = new Color(248, 250, 252); // Slate-50
    private static final Color CARD_COLOR = Color.WHITE;
    private static final Color TEXT_PRIMARY = new Color(15, 23, 42); // Slate-900
    private static final Color TEXT_SECONDARY = new Color(100, 116, 139); // Slate-500
    private static final Color HOVER_COLOR = new Color(238, 242, 255); // Indigo-50
    private static final Color SELECTED_COLOR = new Color(224, 231, 255); // Indigo-100
    private static final Color BORDER_COLOR = new Color(226, 232, 240); // Slate-200
    
    private KnowledgeBase knowledgeBase;
    private InferenceEngine inferenceEngine;
    private JPanel mainPanel;
    private JLabel questionLabel;
    private JPanel answersPanel;
    private ButtonGroup answerButtonGroup;
    private JButton nextButton;
    private JButton resetButton;
    private JProgressBar progressBar;
    private JTextArea resultArea;
    private JScrollPane resultScrollPane;
    private int currentQuestionIndex = 0;
    private List<Question> questions;
    private JLabel progressLabel;

    public GUI(KnowledgeBase knowledgeBase, InferenceEngine inferenceEngine) {
        // Đảm bảo sử dụng UTF-8 encoding
        System.setProperty("file.encoding", "UTF-8");
        
        this.knowledgeBase = knowledgeBase;
        this.inferenceEngine = inferenceEngine;
        this.questions = knowledgeBase.getQuestions();
        this.initializeUI();
    }

    private void initializeUI() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            // Cấu hình font mặc định hỗ trợ tiếng Việt
            UIManager.put("Label.font", new Font("Arial", Font.PLAIN, 13));
            UIManager.put("Button.font", new Font("Arial", Font.PLAIN, 13));
            UIManager.put("TextArea.font", new Font("Arial", Font.PLAIN, 13));
        } catch (Exception e) {
            e.printStackTrace();
        }

        setTitle("Hệ Chuyên Gia Tư Vấn Chọn Ngành Học");
        setSize(1000, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main panel with modern background
        mainPanel = new JPanel(new BorderLayout(0, 0));
        mainPanel.setBackground(BACKGROUND_COLOR);

        // Header
        JPanel headerPanel = createModernHeaderPanel();
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Content area with padding
        JPanel contentWrapper = new JPanel(new BorderLayout(20, 20));
        contentWrapper.setBackground(BACKGROUND_COLOR);
        contentWrapper.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JPanel questionPanel = createModernQuestionPanel();
        contentWrapper.add(questionPanel, BorderLayout.CENTER);

        mainPanel.add(contentWrapper, BorderLayout.CENTER);

        // Button panel
        JPanel buttonPanel = createModernButtonPanel();
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Result area (initially hidden)
        resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Arial Unicode MS", Font.PLAIN, 13));
        resultArea.setBackground(CARD_COLOR);
        resultArea.setForeground(TEXT_PRIMARY);
        resultArea.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        resultArea.setLineWrap(true);
        resultArea.setWrapStyleWord(true);
        
        resultScrollPane = new JScrollPane(resultArea);
        resultScrollPane.setBorder(BorderFactory.createEmptyBorder());
        resultScrollPane.setVisible(false);

        add(mainPanel);
        displayQuestion();
    }

    private JPanel createModernHeaderPanel() {
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBackground(PRIMARY_COLOR);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        // Icon and title container
        JPanel titleContainer = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        titleContainer.setBackground(PRIMARY_COLOR);

        // Graduation cap icon
        JLabel iconLabel = new JLabel(createGraduationIcon());
        titleContainer.add(iconLabel);

        // Title
        JLabel titleLabel = new JLabel("HỆ CHUYÊN GIA TƯ VẤN CHỌN NGÀNH HỌC");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        titleContainer.add(titleLabel);

        headerPanel.add(titleContainer);
        headerPanel.add(Box.createRigidArea(new Dimension(0, 10)));

        // Subtitle
        JLabel subtitleLabel = new JLabel("Tìm ngành học phù hợp với sở thích và năng lực của bạn");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 15));
        subtitleLabel.setForeground(new Color(224, 231, 255));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        headerPanel.add(subtitleLabel);

        headerPanel.add(Box.createRigidArea(new Dimension(0, 25)));

        // Progress bar with custom design
        JPanel progressContainer = new JPanel(new BorderLayout(10, 5));
        progressContainer.setBackground(PRIMARY_COLOR);
        
        progressLabel = new JLabel("Câu hỏi 1/" + questions.size());
        progressLabel.setFont(new Font("Arial", Font.BOLD, 13));
        progressLabel.setForeground(Color.WHITE);
        progressContainer.add(progressLabel, BorderLayout.WEST);

        progressBar = new JProgressBar(0, questions.size());
        progressBar.setValue(0);
        progressBar.setStringPainted(false);
        progressBar.setPreferredSize(new Dimension(0, 10));
        progressBar.setBackground(new Color(79, 70, 229));
        progressBar.setForeground(SUCCESS_COLOR);
        progressBar.setBorderPainted(false);
        progressBar.setUI(new ModernProgressBarUI());
        
        progressContainer.add(progressBar, BorderLayout.CENTER);
        headerPanel.add(progressContainer);

        return headerPanel;
    }

    private JPanel createModernQuestionPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 20));
        panel.setBackground(BACKGROUND_COLOR);

        // Question card
        JPanel questionCard = new JPanel(new BorderLayout());
        questionCard.setBackground(CARD_COLOR);
        questionCard.setBorder(createModernCardBorder());

        // Question icon and text
        JPanel questionContent = new JPanel(new BorderLayout(15, 0));
        questionContent.setBackground(CARD_COLOR);
        questionContent.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        JLabel questionIcon = new JLabel(createQuestionIcon());
        questionIcon.setVerticalAlignment(SwingConstants.TOP);
        questionContent.add(questionIcon, BorderLayout.WEST);

        questionLabel = new JLabel("");
        questionLabel.setFont(new Font("Arial", Font.BOLD, 18));
        questionLabel.setForeground(TEXT_PRIMARY);
        questionContent.add(questionLabel, BorderLayout.CENTER);

        questionCard.add(questionContent, BorderLayout.CENTER);
        panel.add(questionCard, BorderLayout.NORTH);

        // Answers card
        JPanel answersCard = new JPanel(new BorderLayout());
        answersCard.setBackground(CARD_COLOR);
        answersCard.setBorder(createModernCardBorder());

        JPanel answersHeader = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 15));
        answersHeader.setBackground(CARD_COLOR);
        JLabel answersIcon = new JLabel(createListIcon());
        answersHeader.add(answersIcon);
        JLabel answersTitle = new JLabel("Chọn câu trả lời phù hợp với bạn:");
        answersTitle.setFont(new Font("Arial", Font.BOLD, 14));
        answersTitle.setForeground(TEXT_SECONDARY);
        answersHeader.add(answersTitle);
        answersCard.add(answersHeader, BorderLayout.NORTH);

        answersPanel = new JPanel();
        answersPanel.setLayout(new BoxLayout(answersPanel, BoxLayout.Y_AXIS));
        answersPanel.setBackground(CARD_COLOR);
        answersPanel.setBorder(BorderFactory.createEmptyBorder(0, 15, 15, 15));

        JScrollPane scrollPane = new JScrollPane(answersPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.setBackground(CARD_COLOR);
        answersCard.add(scrollPane, BorderLayout.CENTER);

        panel.add(answersCard, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createModernButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 20));
        panel.setBackground(BACKGROUND_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));

        // Reset button
        resetButton = createModernButton("↻  Bắt đầu lại", new Color(239, 68, 68), new Color(220, 38, 38));
        resetButton.addActionListener(e -> handleReset());
        panel.add(resetButton);

        // Next button
        nextButton = createModernButton("Tiếp theo  →", PRIMARY_COLOR, PRIMARY_DARK);
        nextButton.addActionListener(e -> handleNextQuestion());
        nextButton.setEnabled(false);
        panel.add(nextButton);

        return panel;
    }

    private JButton createModernButton(String text, Color bgColor, Color hoverColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(bgColor);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(180, 45));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Rounded corners
        button.setBorder(BorderFactory.createEmptyBorder());
        button.setContentAreaFilled(false);
        button.setOpaque(true);
        
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (button.isEnabled()) {
                    button.setBackground(hoverColor);
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(bgColor);
            }
        });

        return button;
    }

    private void displayQuestion() {
        if (currentQuestionIndex >= questions.size()) {
            showResults();
            return;
        }

        Question question = questions.get(currentQuestionIndex);
        questionLabel.setText("<html>" + question.getText() + "</html>");

        answersPanel.removeAll();
        answerButtonGroup = new ButtonGroup();

        for (String answer : question.getAnswers()) {
            JPanel answerOption = createModernAnswerOption(answer, question);
            answersPanel.add(answerOption);
            answersPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        }

        progressBar.setValue(currentQuestionIndex);
        progressLabel.setText("Câu hỏi " + (currentQuestionIndex + 1) + "/" + questions.size());

        answersPanel.revalidate();
        answersPanel.repaint();
        nextButton.setEnabled(false);
    }

    private JPanel createModernAnswerOption(String answer, Question question) {
        JPanel panel = new JPanel(new BorderLayout(10, 0));
        panel.setBackground(CARD_COLOR);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR, 2, true),
            BorderFactory.createEmptyBorder(12, 15, 12, 15)
        ));
        panel.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JRadioButton radioButton = new JRadioButton();
        radioButton.setBackground(CARD_COLOR);
        radioButton.setFocusPainted(false);
        radioButton.addActionListener(e -> {
            nextButton.setEnabled(true);
            question.setUserAnswer(answer);
        });

        JLabel label = new JLabel("<html>" + answer + "</html>");
        label.setFont(new Font("Arial", Font.PLAIN, 14));
        label.setForeground(TEXT_PRIMARY);

        panel.add(radioButton, BorderLayout.WEST);
        panel.add(label, BorderLayout.CENTER);

        // Hover effect
        panel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                panel.setBackground(HOVER_COLOR);
                label.setBackground(HOVER_COLOR);
                radioButton.setBackground(HOVER_COLOR);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (!radioButton.isSelected()) {
                    panel.setBackground(CARD_COLOR);
                    label.setBackground(CARD_COLOR);
                    radioButton.setBackground(CARD_COLOR);
                } else {
                    panel.setBackground(SELECTED_COLOR);
                    label.setBackground(SELECTED_COLOR);
                    radioButton.setBackground(SELECTED_COLOR);
                }
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                radioButton.setSelected(true);
                radioButton.getActionListeners()[0].actionPerformed(null);
                panel.setBackground(SELECTED_COLOR);
                label.setBackground(SELECTED_COLOR);
                radioButton.setBackground(SELECTED_COLOR);
            }
        });

        answerButtonGroup.add(radioButton);

        return panel;
    }

    private void handleNextQuestion() {
        Question question = questions.get(currentQuestionIndex);
        if (question.getUserAnswer() != null) {
            String attributeName = getAttributeName(currentQuestionIndex);
            inferenceEngine.addFact(attributeName, question.getUserAnswer());
            currentQuestionIndex++;
            displayQuestion();
        }
    }

    private String getAttributeName(int index) {
        String[] attributes = {
            "lĩnh_vực",        // Câu 1: Bạn thích làm việc với lĩnh vực nào nhất?
            "môn_giỏi",        // Câu 2: Môn học nào bạn giỏi nhất?
            "môi_trường",      // Câu 3: Bạn thích môi trường làm việc như thế nào?
            "kỹ_năng",         // Câu 4: Kỹ năng nào là điểm mạnh của bạn?
            "mục_tiêu",        // Câu 5: Mục tiêu nghề nghiệp của bạn là gì?
            "đối_tượng",       // Câu 6: Bạn thích làm việc với đối tượng nào?
            "quan_trọng",      // Câu 7: Điều gì quan trọng nhất với bạn trong công việc?
            "thời_gian_học",   // Câu 8: Bạn sẵn sàng học tập trong bao lâu?
            "khối_thi",        // Câu 9: Khối thi sở trường của bạn là gì?
            "sở_thích"         // Câu 10: Bạn có sở thích đặc biệt nào dưới đây không?
        };
        
        // Xử lý an toàn nếu index vượt quá số attributes
        if (index >= attributes.length) {
            return "thuộc_tính_" + (index + 1);
        }
        return attributes[index];
    }

    private void showResults() {
        inferenceEngine.infer();
        List<Major> topMajors = inferenceEngine.getTopMajors(5);

        mainPanel.removeAll();

        // Update header for results
        JPanel headerPanel = createModernHeaderPanel();
        progressBar.setValue(questions.size());
        progressLabel.setText("Hoàn thành ✓");
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Results panel
        JPanel resultsWrapper = new JPanel(new BorderLayout(20, 20));
        resultsWrapper.setBackground(BACKGROUND_COLOR);
        resultsWrapper.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JPanel resultsCard = new JPanel(new BorderLayout());
        resultsCard.setBackground(CARD_COLOR);
        resultsCard.setBorder(createModernCardBorder());

        // Results header
        JPanel resultsHeader = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 20));
        resultsHeader.setBackground(CARD_COLOR);
        JLabel resultsIcon = new JLabel(createTrophyIcon());
        resultsHeader.add(resultsIcon);
        JLabel resultsTitle = new JLabel("KẾT QUẢ TƯ VẤN CHỌN NGÀNH HỌC");
        resultsTitle.setFont(new Font("Arial", Font.BOLD, 20));
        resultsTitle.setForeground(TEXT_PRIMARY);
        resultsHeader.add(resultsTitle);
        resultsCard.add(resultsHeader, BorderLayout.NORTH);

        // Build results text
        StringBuilder results = new StringBuilder();
        
        if (topMajors.isEmpty()) {
            results.append("\n   ⚠️  Chưa có đủ thông tin để đưa ra tư vấn.\n");
            results.append("   Vui lòng thử lại với thông tin đầy đủ hơn.\n");
        } else {
            results.append("\n   Dựa trên thông tin bạn cung cấp, các ngành học phù hợp với bạn:\n\n");
            
            int rank = 1;
            for (Major major : topMajors) {
                results.append("   ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n\n");
                results.append(String.format("   🏆 TOP %d - ĐỘ PHÙ HỢP: %.0f%%\n\n", rank, major.getMatchScore()));
                results.append("   " + major.getDetailedInfo().replace("\n", "\n   "));
                results.append("\n\n");
                rank++;
            }
        }

        resultArea.setText(results.toString());
        resultArea.setCaretPosition(0);
        
        resultScrollPane.setVisible(true);
        resultsCard.add(resultScrollPane, BorderLayout.CENTER);
        resultsWrapper.add(resultsCard, BorderLayout.CENTER);
        mainPanel.add(resultsWrapper, BorderLayout.CENTER);

        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 20));
        buttonPanel.setBackground(BACKGROUND_COLOR);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        
        JButton newResetButton = createModernButton("↻  Làm lại khảo sát", PRIMARY_COLOR, PRIMARY_DARK);
        newResetButton.addActionListener(e -> handleReset());
        buttonPanel.add(newResetButton);
        
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        mainPanel.revalidate();
        mainPanel.repaint();
    }

    private void handleReset() {
        currentQuestionIndex = 0;
        inferenceEngine.reset();
        
        for (Question question : questions) {
            question.setUserAnswer(null);
        }

        mainPanel.removeAll();
        
        JPanel headerPanel = createModernHeaderPanel();
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        JPanel contentWrapper = new JPanel(new BorderLayout(20, 20));
        contentWrapper.setBackground(BACKGROUND_COLOR);
        contentWrapper.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        
        JPanel questionPanel = createModernQuestionPanel();
        contentWrapper.add(questionPanel, BorderLayout.CENTER);
        mainPanel.add(contentWrapper, BorderLayout.CENTER);

        JPanel buttonPanel = createModernButtonPanel();
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        resultScrollPane.setVisible(false);
        displayQuestion();

        mainPanel.revalidate();
        mainPanel.repaint();
    }

    private Border createModernCardBorder() {
        return BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR, 1, true),
            BorderFactory.createEmptyBorder(0, 0, 0, 0)
        );
    }

    // Icon creation methods - simplified for better compatibility
    private ImageIcon createGraduationIcon() {
        return new ImageIcon();
    }

    private ImageIcon createQuestionIcon() {
        return new ImageIcon();
    }

    private ImageIcon createListIcon() {
        return new ImageIcon();
    }

    private ImageIcon createTrophyIcon() {
        return new ImageIcon();
    }

    private ImageIcon createIcon(String emoji, int size) {
        return new ImageIcon();
    }

    public void display() {
        setVisible(true);
    }

    // Custom Progress Bar UI
    class ModernProgressBarUI extends BasicProgressBarUI {
        @Override
        protected void paintDeterminate(Graphics g, JComponent c) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int width = progressBar.getWidth();
            int height = progressBar.getHeight();
            
            // Background
            g2d.setColor(progressBar.getBackground());
            g2d.fillRoundRect(0, 0, width, height, height, height);

            // Progress
            int progressWidth = (int) (width * progressBar.getPercentComplete());
            g2d.setColor(progressBar.getForeground());
            g2d.fillRoundRect(0, 0, progressWidth, height, height, height);

            g2d.dispose();
        }
    }
}