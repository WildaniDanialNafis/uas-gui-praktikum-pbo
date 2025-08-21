package wildanidanialnafis.uaspbo.controller;

import javafx.animation.*;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;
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

public class LoginAndRegisterController implements Initializable {

    @FXML
    private VBox vBoxContainer, vBoxContainer2;

    @FXML
    private Label loginLabel;

    private Stage primaryStage;

    @FXML
    private TextField signinUsernameField, signinFullnameField, emailField, signInPasswordField, confirmPasswordField, loginUsernameField, loginPasswordField;

    @FXML
    private Button signinButton, loginButton;

    @FXML
    private AnchorPane loginContainer;

    boolean isDefaultPosition = true;

    TranslateTransition translateTransition;
    FadeTransition fadeTransition;

    public void initPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        signinButton.setOnAction(event -> {
            register();
        });

        loginButton.setOnAction(event -> {
            testInput();
        });

        setFieldInset();

        // Create the TranslateTransition
        translateTransition = new TranslateTransition(Duration.seconds(1), loginContainer);

        // Create the FadeTransition
        fadeTransition = new FadeTransition(Duration.seconds(1), loginContainer);
        loginLabel.setOnMouseClicked(event -> {
            double containerWidth = loginLabel.getParent().getBoundsInLocal().getWidth();

            if (isDefaultPosition) {
                // Fade out
                fadeTransition.setFromValue(1.0);
                fadeTransition.setToValue(0.0);

                // Change text
                loginLabel.setText("Sign Up");

                // Fade in
                fadeTransition.setFromValue(0.0);
                fadeTransition.setToValue(1.0);

                translateTransition.setToX(-containerWidth);
            } else {
                // Fade out
                fadeTransition.setFromValue(1.0);
                fadeTransition.setToValue(0.0);

                // Change text
                loginLabel.setText("Login");

                // Fade in
                fadeTransition.setFromValue(0.0);
                fadeTransition.setToValue(1.0);

                translateTransition.setToX(0); // Back to the default position
            }

            // Play the animations
            fadeTransition.play();
            translateTransition.play();

            // Toggle the state
            isDefaultPosition = !isDefaultPosition;
        });

        setAlertForNullField();
    }

    private void setFieldInset() {
        VBox.setMargin(signinUsernameField, new Insets(0, 0, 10, 0));
        VBox.setMargin(signinFullnameField, new Insets(0, 0, 10, 0));
        VBox.setMargin(emailField, new Insets(0, 0, 10, 0));
        VBox.setMargin(signInPasswordField, new Insets(0, 0, 10, 0));
        VBox.setMargin(confirmPasswordField, new Insets(0, 0, 10, 0));
        VBox.setMargin(loginUsernameField, new Insets(0, 0, 10, 0));
        VBox.setMargin(loginPasswordField, new Insets(0, 0, 10, 0));
    }

    private void setAlertForNullField() {
        signinUsernameField.textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observableValue, String oldValue, String newValue) {
                VBox vbox = (VBox) signinUsernameField.getParent();
                ObservableList<Node> nodes = vbox.getChildren();
                int index = nodes.indexOf(signinUsernameField);
                if (newValue != null && !newValue.isEmpty()) {
                    if (nodes.get(index + 1) instanceof Label) {
                        nodes.remove(index + 1);
                        VBox.setMargin(signinUsernameField, new Insets(0, 0, 10, 0));
                    }
                } else {
                    VBox.setMargin(signinUsernameField, new Insets(0));
                    Label shouldMessage = new Label("Nama pengguna tidak boleh kosong");
                    shouldMessage.setStyle("-fx-text-fill: red; -fx-font-size: 11;");
                    nodes.add(index + 1, shouldMessage);
                }
            }
        });

        signinFullnameField.textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observableValue, String oldValue, String newValue) {
                VBox vbox = (VBox) signinFullnameField.getParent();
                ObservableList<Node> nodes = vbox.getChildren();
                int index = nodes.indexOf(signinFullnameField);
                if (newValue != null && !newValue.isEmpty()) {
                    if (nodes.get(index + 1) instanceof Label) {
                        nodes.remove(index + 1);
                        VBox.setMargin(signinFullnameField, new Insets(0, 0, 10, 0));
                    }
                } else {
                    VBox.setMargin(signinFullnameField, new Insets(0));
                    Label shouldMessage = new Label("Nama lengkap tidak boleh kosong");
                    shouldMessage.setStyle("-fx-text-fill: red; -fx-font-size: 11;");
                    nodes.add(index + 1, shouldMessage);
                }
            }
        });

        emailField.textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observableValue, String oldValue, String newValue) {
                VBox vbox = (VBox) emailField.getParent();
                ObservableList<Node> nodes = vbox.getChildren();
                int index = nodes.indexOf(emailField);
                if (newValue != null && !newValue.isEmpty()) {
                    if (nodes.get(index + 1) instanceof Label) {
                        nodes.remove(index + 1);
                        VBox.setMargin(emailField, new Insets(0, 0, 10, 0));
                    }
                } else {
                    VBox.setMargin(emailField, new Insets(0));
                    Label shouldMessage = new Label("Email tidak boleh kosong");
                    shouldMessage.setStyle("-fx-text-fill: red; -fx-font-size: 11;");
                    nodes.add(index + 1, shouldMessage);
                }
            }
        });

        signInPasswordField.textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observableValue, String oldValue, String newValue) {
                VBox vbox = (VBox) signInPasswordField.getParent();
                ObservableList<Node> nodes = vbox.getChildren();
                int index = nodes.indexOf(signInPasswordField);
                if (newValue != null && !newValue.isEmpty()) {
                    if (nodes.get(index + 1) instanceof Label) {
                        nodes.remove(index + 1);
                        VBox.setMargin(signInPasswordField, new Insets(0, 0, 10, 0));
                    }
                } else {
                    VBox.setMargin(signInPasswordField, new Insets(0));
                    Label shouldMessage = new Label("Password tidak boleh kosong");
                    shouldMessage.setStyle("-fx-text-fill: red; -fx-font-size: 11;");
                    nodes.add(index + 1, shouldMessage);
                }
            }
        });

        confirmPasswordField.textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observableValue, String oldValue, String newValue) {
                VBox vbox = (VBox) confirmPasswordField.getParent();
                ObservableList<Node> nodes = vbox.getChildren();
                int index = nodes.indexOf(confirmPasswordField);
                if (newValue != null && !newValue.isEmpty()) {
                    if (nodes.get(index + 1) instanceof Label) {
                        nodes.remove(index + 1);
                        VBox.setMargin(confirmPasswordField, new Insets(0, 0, 10, 0));
                    }
                } else {
                    VBox.setMargin(confirmPasswordField, new Insets(0));
                    Label shouldMessage = new Label("Konfirmasi password tidak boleh kosong");
                    shouldMessage.setStyle("-fx-text-fill: red; -fx-font-size: 11;");
                    nodes.add(index + 1, shouldMessage);
                }
            }
        });

        loginUsernameField.textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observableValue, String oldValue, String newValue) {
                VBox vbox = (VBox) loginUsernameField.getParent();
                ObservableList<Node> nodes = vbox.getChildren();
                int index = nodes.indexOf(loginUsernameField);
                if (newValue != null && !newValue.isEmpty()) {
                    if (nodes.get(index + 1) instanceof Label) {
                        nodes.remove(index + 1);
                        VBox.setMargin(loginUsernameField, new Insets(0, 0, 10, 0));
                    }
                } else {
                    VBox.setMargin(loginUsernameField, new Insets(0));
                    Label shouldMessage = new Label("Nama pengguna tidak boleh kosong");
                    shouldMessage.setStyle("-fx-text-fill: red; -fx-font-size: 11;");
                    nodes.add(index + 1, shouldMessage);
                }
            }
        });

        loginPasswordField.textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observableValue, String oldValue, String newValue) {
                VBox vbox = (VBox) loginPasswordField.getParent();
                ObservableList<Node> nodes = vbox.getChildren();
                int index = nodes.indexOf(loginPasswordField);
                if (newValue != null && !newValue.isEmpty()) {
                    if (nodes.get(index + 1) instanceof Label) {
                        nodes.remove(index + 1);
                        VBox.setMargin(loginPasswordField, new Insets(0, 0, 10, 0));
                    }
                } else {
                    VBox.setMargin(loginPasswordField, new Insets(0));
                    Label shouldMessage = new Label("Password tidak boleh kosong");
                    shouldMessage.setStyle("-fx-text-fill: red; -fx-font-size: 11;");
                    nodes.add(index + 1, shouldMessage);
                }
            }
        });
    }

    private void register() {

        UserDAO userDAO = new UserDAO();
        User user = new User();

        String username = signinUsernameField.getText();
        String fullname = signinFullnameField.getText();
        String email = emailField.getText();
        String password = signInPasswordField.getText();
        String confirm_password = confirmPasswordField.getText();

        if (username != null && !username.isEmpty() &&
                fullname != null && !fullname.isEmpty() &&
                email != null && !email.isEmpty() &&
                password != null && !password.isEmpty() &&
                confirm_password != null && !confirm_password.isEmpty() &&
                password.equals(confirm_password)) {

            user.setUsername(username);
            user.setFullname(fullname);
            user.setEmail(email);
            user.setPassword(BCrypt.hashpw(password, BCrypt.gensalt()));

            userDAO.createUser(user);

        } else {

            if (username == null || username.isEmpty()) {
                // Handle null or empty username
                VBox vbox = (VBox) signinUsernameField.getParent();
                int index = vbox.getChildren().indexOf(signinUsernameField);
                if (index != -1) {
                    VBox.setMargin(signinUsernameField, new Insets(0));
                    Label shouldMessage = new Label("Nama pengguna tidak boleh kosong");
                    shouldMessage.setStyle("-fx-text-fill: red; -fx-font-size: 11;");
                    vbox.getChildren().add(index + 1, shouldMessage);
                }
            }

            if (fullname == null || fullname.isEmpty()) {
                // Handle null or empty fullname
                VBox vbox = (VBox) signinFullnameField.getParent();
                int index = vbox.getChildren().indexOf(signinFullnameField);
                if (index != -1) {
                    VBox.setMargin(signinFullnameField, new Insets(0));
                    Label shouldMessage = new Label("Nama lengkap tidak boleh kosong");
                    shouldMessage.setStyle("-fx-text-fill: red; -fx-font-size: 11;");
                    vbox.getChildren().add(index + 1, shouldMessage);
                }
            }

            if (email == null || email.isEmpty()) {
                // Handle null or empty email
                VBox vbox = (VBox) emailField.getParent();
                int index = vbox.getChildren().indexOf(emailField);
                if (index != -1) {
                    VBox.setMargin(emailField, new Insets(0));
                    Label shouldMessage = new Label("Email tidak boleh kosong");
                    shouldMessage.setStyle("-fx-text-fill: red; -fx-font-size: 11;");
                    vbox.getChildren().add(index + 1, shouldMessage);
                }
            }

            if (password == null || password.isEmpty()) {
                // Handle null or empty password
                VBox vbox = (VBox) signInPasswordField.getParent();
                int index = vbox.getChildren().indexOf(signInPasswordField);
                if (index != -1) {
                    VBox.setMargin(signInPasswordField, new Insets(0));
                    Label shouldMessage = new Label("Password tidak boleh kosong");
                    shouldMessage.setStyle("-fx-text-fill: red; -fx-font-size: 11;");
                    vbox.getChildren().add(index + 1, shouldMessage);
                }
            }

            if (confirm_password == null || confirm_password.isEmpty()) {
                // Handle null or empty password
                VBox vbox = (VBox) confirmPasswordField.getParent();
                int index = vbox.getChildren().indexOf(confirmPasswordField);
                if (index != -1) {
                    VBox.setMargin(confirmPasswordField, new Insets(0));
                    Label shouldMessage = new Label("Konfirmasi password tidak boleh kosong");
                    shouldMessage.setStyle("-fx-text-fill: red; -fx-font-size: 11;");
                    vbox.getChildren().add(index + 1, shouldMessage);
                }
            }

            if (!password.equals(confirm_password)) {
                VBox vbox = (VBox) confirmPasswordField.getParent();
                int index = vbox.getChildren().indexOf(confirmPasswordField);
                if (index != -1) {
                    VBox.setMargin(confirmPasswordField, new Insets(0));
                    Label shouldMessage = new Label("Tidak sama dengan password");
                    shouldMessage.setStyle("-fx-text-fill: red; -fx-font-size: 11;");
                    vbox.getChildren().add(index + 1, shouldMessage);
                }
            }
        }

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

        if (notFound) {
            for (User user : userList) {
                if ((loginUsernameField.getText().equals(user.getUsername()) || loginUsernameField.getText().equals(user.getEmail())) && BCrypt.checkpw(loginPasswordField.getText(), user.getPassword())) {
                    UserSession userSession = UserSession.getInstance();
                    userSession.setUser(user);
                    notFound = false;
                    loginUser();
                }
            }
        }

        if (notFound) {
            for (Admin admin : adminList) {
                if (loginUsernameField.getText().equals(admin.getUsername()) || loginUsernameField.getText().equals(admin.getEmail()) && BCrypt.checkpw(loginPasswordField.getText(), admin.getPassword())) {
                    AdminSession adminSession = AdminSession.getInstance();
                    adminSession.setAdmin(admin);
                    notFound = true;
                    loginAdmin();
                }
            }
        }

        if (notFound) {
            VBox vbox = (VBox) loginUsernameField.getParent();
            int index = vbox.getChildren().indexOf(loginUsernameField);
            if (index != -1) {
                if (vbox.getChildren().get(index+1) instanceof Label) {
                    vbox.getChildren().remove(index+1);
                }
                VBox.setMargin(loginUsernameField, new Insets(0));
                Label shouldMessage = new Label("Nama pengguna atau password salah");
                shouldMessage.setStyle("-fx-text-fill: red; -fx-font-size: 11;");
                vbox.getChildren().add(index + 1, shouldMessage);
            }
        }
    }

    private void showInformationAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    private void showErrorAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
