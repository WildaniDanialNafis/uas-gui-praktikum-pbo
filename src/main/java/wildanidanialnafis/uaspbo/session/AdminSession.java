package wildanidanialnafis.uaspbo.session;

import wildanidanialnafis.uaspbo.model.Admin;

public class AdminSession {
    private static AdminSession instance;
    private Admin admin; // Replace Long examId with Admin admin

    private AdminSession() {
    }

    public static synchronized AdminSession getInstance() {
        if (instance == null) {
            instance = new AdminSession();
        }
        return instance;
    }

    public Admin getAdmin() {
        return admin;
    }

    public void setAdmin(Admin admin) {
        this.admin = admin;
    }

    public void clearSession() {
        admin = null; // Reset user-specific information to default or null
        // Add any other session data you need to reset
    }
}

