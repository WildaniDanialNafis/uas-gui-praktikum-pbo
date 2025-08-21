package wildanidanialnafis.uaspbo.controller;

import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.springframework.stereotype.Controller;
import wildanidanialnafis.uaspbo.UasPraktikumPboApplication;
import wildanidanialnafis.uaspbo.dao.AdminDAO;
import wildanidanialnafis.uaspbo.dao.UserDAO;
import wildanidanialnafis.uaspbo.model.Admin;
import wildanidanialnafis.uaspbo.model.User;
import wildanidanialnafis.uaspbo.security.BCrypt;
import wildanidanialnafis.uaspbo.session.AdminSession;
import wildanidanialnafis.uaspbo.session.UserSession;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class LogInController implements Initializable {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Button loginButton, signinButton;

    private Stage primaryStage;


    // Method to initialize the primaryStage
    public void initPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {


        loginButton.setOnAction(event -> {
            testInput();
        });

        signinButton.setOnAction(event -> {

            FXMLLoader loader = new FXMLLoader(UasPraktikumPboApplication.class.getResource("signin-view.fxml"));
            Parent root;
            try {
                root = loader.load();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

            SignInController controller = loader.getController();

            controller.initPrimaryStage(primaryStage);

            Scene scene = new Scene(root);
            primaryStage.setScene(scene);
            primaryStage.show();
        });
    }

    public void loginAdmin() {
        FXMLLoader loader = new FXMLLoader(UasPraktikumPboApplication.class.getResource("mainmenu-admin-view.fxml"));
        Parent root;
        try {
            root = loader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        MainMenuAdminController controller = loader.getController();

        controller.initPrimaryStage(primaryStage);

        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public void loginUser() {
        FXMLLoader loader = new FXMLLoader(UasPraktikumPboApplication.class.getResource("mainmenu-user-view.fxml"));
        Parent root;
        try {
            root = loader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        MainMenuUserController controller = loader.getController();

        controller.initPrimaryStage(primaryStage);

        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public void testInput() {
        UserDAO userDAO = new UserDAO();
        AdminDAO adminDAO = new AdminDAO();

        ObservableList<User> userList = userDAO.getAllUser();
        ObservableList<Admin> adminList = adminDAO.getAllAdmin();

        Boolean notFound = true;

        for (User user : userList) {
            if ((usernameField.getText().equals(user.getUsername()) || usernameField.getText().equals(user.getEmail())) && BCrypt.checkpw(passwordField.getText(), user.getPassword())) {
                UserSession userSession = UserSession.getInstance();
                userSession.setUser(user);
                notFound = false;
                loginUser();
            }
        }

        if (notFound) {
            for (Admin admin : adminList) {
                if (usernameField.getText().equals(admin.getUsername()) || usernameField.getText().equals(admin.getEmail()) && BCrypt.checkpw(passwordField.getText(), admin.getPassword())) {
                    AdminSession adminSession = AdminSession.getInstance();
                    adminSession.setAdmin(admin);
                    notFound = true;
                    loginAdmin();
                }
            }
        }
    }
}
