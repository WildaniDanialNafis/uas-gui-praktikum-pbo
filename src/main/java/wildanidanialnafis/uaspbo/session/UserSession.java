package wildanidanialnafis.uaspbo.session;

import wildanidanialnafis.uaspbo.model.User;

public class UserSession {
    private static UserSession instance;
    private User user; // Replace Admin admin with User user

    private UserSession() {
    }

    public static synchronized UserSession getInstance() {
        if (instance == null) {
            instance = new UserSession();
        }
        return instance;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void clearSession() {
        user = null; // Reset user-specific information to default or null
        // Add any other session data you need to reset
    }
}

