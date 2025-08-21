package wildanidanialnafis.uaspbo.session;

import wildanidanialnafis.uaspbo.model.Exam;

public class ExamSession {
    private static ExamSession instance;
    private Exam exam; // Replace User user with Exam exam

    private ExamSession() {
    }

    public static synchronized ExamSession getInstance() {
        if (instance == null) {
            instance = new ExamSession();
        }
        return instance;
    }

    public Exam getExam() {
        return exam;
    }

    public void setExam(Exam exam) {
        this.exam = exam;
    }

    public void clearSession() {
        exam = null; // Reset user-specific information to default or null
        // Add any other session data you need to reset
    }
}

