package wildanidanialnafis.uaspbo.session;

import wildanidanialnafis.uaspbo.model.UserExam;

public class UserExamSession {
    private static UserExamSession instance;
    private UserExam userExam;

    private UserExamSession() {
    }

    public static synchronized UserExamSession getInstance() {
        if (instance == null) {
            instance = new UserExamSession();
        }
        return instance;
    }

    public UserExam getUserExam() {
        return userExam;
    }

    public void setUserExam(UserExam userExam) {
        this.userExam = userExam;
    }

    public void clearSession() {
        userExam = null; // Reset user exam-specific information to default or null
        // Add any other session data you need to reset
    }
}

