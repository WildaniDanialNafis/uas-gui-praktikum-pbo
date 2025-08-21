package wildanidanialnafis.uaspbo.session;

import wildanidanialnafis.uaspbo.model.Question;

public class QuestionSession {
    private static QuestionSession instance;
    private Question question; // Replace Admin admin with Question question

    private QuestionSession() {
    }

    public static synchronized QuestionSession getInstance() {
        if (instance == null) {
            instance = new QuestionSession();
        }
        return instance;
    }

    public Question getQuestion() {
        return question;
    }

    public void setQuestion(Question question) {
        this.question = question;
    }

    public void clearSession() {
        question = null; // Reset question-specific information to default or null
        // Add any other session data you need to reset
    }
}

