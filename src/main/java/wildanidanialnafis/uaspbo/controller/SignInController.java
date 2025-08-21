package wildanidanialnafis.uaspbo.controller;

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
import wildanidanialnafis.uaspbo.dao.ExamDAO;
import wildanidanialnafis.uaspbo.dao.UserDAO;
import wildanidanialnafis.uaspbo.model.User;
import wildanidanialnafis.uaspbo.model.UserExam;
import wildanidanialnafis.uaspbo.scenebuilder.StartScene;
import wildanidanialnafis.uaspbo.security.BCrypt;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class SignInController implements Initializable {

    @FXML
    private TextField usernameField, fullNameField, emailField;

    @FXML
    private PasswordField passwordField, confirmPasswordField;

    @FXML
    private Button signinButton, loginButton;

    private Stage stage;

    private Parent root;

    private Scene scene;

    private UasPraktikumPboApplication uasPraktikumPboApplication;

    private StartScene startScene;

    private Stage primaryStage;

    // Method to initialize the primaryStage
    public void initPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

        signinButton.setOnAction(event -> {
            register();
        });

        loginButton.setOnAction(event -> {

            FXMLLoader loader = new FXMLLoader(UasPraktikumPboApplication.class.getResource("login-view.fxml"));
            Parent root;
            try {
                root = loader.load();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

            LogInController controller = loader.getController();

            controller.initPrimaryStage(primaryStage);

            Scene scene = new Scene(root);
            primaryStage.setScene(scene);
            primaryStage.show();

        });
    }

    private void register() {

        UserDAO userDAO = new UserDAO();
        User user = new User();

        user.setUsername(usernameField.getText());
        user.setFullname(fullNameField.getText());
        user.setEmail(emailField.getText());
        user.setPassword(BCrypt.hashpw(passwordField.getText(), BCrypt.gensalt()));
        userDAO.createUser(user);
    }
}
