package wildanidanialnafis.uaspbo.model;

import javafx.collections.ObservableList;

public class Question {

    private Long questionId;

    private String question;

    private ObservableList<String> choiceAnswer;

    private int correctAnswerIndex;

    private String correctAnswer;

    private Long examId;

    public Question() {
    }

    public Question(String question, ObservableList<String> choiceAnswer, int correctAnswerIndex, String correctAnswer, Long examId) {
        this.question = question;
        this.choiceAnswer = choiceAnswer;
        this.correctAnswerIndex = correctAnswerIndex;
        this.correctAnswer = correctAnswer;
        this.examId = examId;
    }

    public Long getQuestionId() {
        return questionId;
    }

    public void setQuestionId(Long questionId) {
        this.questionId = questionId;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public ObservableList<String> getChoiceAnswer() {
        return choiceAnswer;
    }

    public void setChoiceAnswer(ObservableList<String> choiceAnswer) {
        this.choiceAnswer = choiceAnswer;
    }

    public int getCorrectAnswerIndex() {
        return correctAnswerIndex;
    }

    public void setCorrectAnswerIndex(int correctAnswerIndex) {
        this.correctAnswerIndex = correctAnswerIndex;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public void setCorrectAnswer(String correctAnswer) {
        this.correctAnswer = correctAnswer;
    }

    public Long getExamId() {
        return examId;
    }

    public void setExamId(Long examId) {
        this.examId = examId;
    }
}
