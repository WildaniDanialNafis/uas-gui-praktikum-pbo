package wildanidanialnafis.uaspbo.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class UserExam {

    private Long userExamId;

    private Long userId;

    private Long examId;

    private Boolean isCompleted;

    private int wrongAnswer;

    private int correctAnswer;

    private int totalQuestion;

    private double score;

    private LocalDateTime createdAt;

    public UserExam() {
    }

    public UserExam(Long userId, Long examId, Boolean isCompleted, int wrongAnswer, int correctAnswer, int totalQuestion, double score, LocalDateTime createdAt) {
        this.userId = userId;
        this.examId = examId;
        this.isCompleted = isCompleted;
        this.wrongAnswer = wrongAnswer;
        this.correctAnswer = correctAnswer;
        this.totalQuestion = totalQuestion;
        this.score = score;
        this.createdAt = createdAt;
    }

    public Long getUserExamId() {
        return userExamId;
    }

    public void setUserExamId(Long userExamId) {
        this.userExamId = userExamId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getExamId() {
        return examId;
    }

    public void setExamId(Long examId) {
        this.examId = examId;
    }

    public Boolean getCompleted() {
        return isCompleted;
    }

    public void setCompleted(Boolean completed) {
        isCompleted = completed;
    }

    public int getWrongAnswer() {
        return wrongAnswer;
    }

    public void setWrongAnswer(int wrongAnswer) {
        this.wrongAnswer = wrongAnswer;
    }

    public int getCorrectAnswer() {
        return correctAnswer;
    }

    public void setCorrectAnswer(int correctAnswer) {
        this.correctAnswer = correctAnswer;
    }

    public int getTotalQuestion() {
        return totalQuestion;
    }

    public void setTotalQuestion(int totalQuestion) {
        this.totalQuestion = totalQuestion;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
