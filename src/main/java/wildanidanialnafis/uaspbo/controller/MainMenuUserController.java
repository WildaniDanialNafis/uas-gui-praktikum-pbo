package wildanidanialnafis.uaspbo.controller;


import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Accordion;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import wildanidanialnafis.uaspbo.UasPraktikumPboApplication;
import wildanidanialnafis.uaspbo.model.User;
import wildanidanialnafis.uaspbo.session.*;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class MainMenuUserController implements Initializable {

    private Stage primaryStage;

    private AnchorPane listUser, listExam;

    @FXML
    private VBox contentContainerVBox;

    @FXML
    private ImageView homeView, examView, analyzeView, historyView, searchView;

    @FXML
    private Parent userTable, testTable;

    @FXML
    private Button removeUserTableButton, removeTestTableButton;

    @FXML
    private Label usernameLabel;

    @FXML
    private Accordion accordion;

    private UserSession userSession;

    private User user;


    public MainMenuUserController() {
    }

    // Method to initialize the primaryStage
    public void initPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

        userSession = UserSession.getInstance();
        user = userSession.getUser();

        usernameLabel.setText(user.getUsername());


    }

    private void switchUserTable() {
        if(contentContainerVBox.getChildren().contains(listUser)) {
            contentContainerVBox.getChildren().remove(listUser);
        } else {
            loadUserTable();
            contentContainerVBox.getChildren().add(listUser);
        }
    }

    public void switchExamTable() {
        if(contentContainerVBox.getChildren().contains(listExam)) {
            contentContainerVBox.getChildren().remove(listExam);
        } else {
            loadExamTable();
            contentContainerVBox.getChildren().add(listExam);
        }
    }

    private void loadUserTable() {
        FXMLLoader loader = new FXMLLoader((UasPraktikumPboApplication.class.getResource("list-user-view.fxml")));
        try {
            listUser = loader.load();
            ListUserController listUserController = loader.getController();
            listUserController.setParentController(this);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void loadExamTable() {
        FXMLLoader loader = new FXMLLoader((UasPraktikumPboApplication.class.getResource("list-exam-view.fxml")));
        try {
            listExam = loader.load();
            ListExamController listExamController = loader.getController();
            listExamController.setParentController(this);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void loadExamPage() throws IOException {
        FXMLLoader loader = new FXMLLoader(UasPraktikumPboApplication.class.getResource("questions-view.fxml"));
        Parent root = loader.load();

        QuestionsController controller = loader.getController();

        controller.initPrimaryStage(primaryStage);

        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    @FXML
    void handleHomeEntered(MouseEvent event) {
        Image newImage = new Image(String.valueOf(UasPraktikumPboApplication.class.getResource("white-home.png")));
        homeView.setImage(newImage);
    }

    @FXML
    void handleHomeExited(MouseEvent event) {
        Image newImage = new Image(String.valueOf(UasPraktikumPboApplication.class.getResource("home.png")));
        homeView.setImage(newImage);
    }

    public void handleExamEntered(MouseEvent mouseEvent) {
        Image newImage = new Image(String.valueOf(UasPraktikumPboApplication.class.getResource("white-category.png")));
        examView.setImage(newImage);
    }

    public void handleExamExited(MouseEvent mouseEvent) {
        Image newImage = new Image(String.valueOf(UasPraktikumPboApplication.class.getResource("category.png")));
        examView.setImage(newImage);
    }

    public void handleAnalyzeEntered(MouseEvent mouseEvent) {
        Image newImage = new Image(String.valueOf(UasPraktikumPboApplication.class.getResource("white-chart.png")));
        analyzeView.setImage(newImage);
    }

    public void handleAnalyzeExited(MouseEvent mouseEvent) {
        Image newImage = new Image(String.valueOf(UasPraktikumPboApplication.class.getResource("chart.png")));
        analyzeView.setImage(newImage);
    }

    public void handleHistoryEntered(MouseEvent mouseEvent) {
        Image newImage = new Image(String.valueOf(UasPraktikumPboApplication.class.getResource("white-history.png")));
        historyView.setImage(newImage);
    }

    public void handleHistoryExited(MouseEvent mouseEvent) {
        Image newImage = new Image(String.valueOf(UasPraktikumPboApplication.class.getResource("history.png")));
        historyView.setImage(newImage);
    }

    public void handleSearchEntered(MouseEvent mouseEvent) {
        Image newImage = new Image(String.valueOf(UasPraktikumPboApplication.class.getResource("white-search.png")));
        searchView.setImage(newImage);
    }

    public void handleSearchExited(MouseEvent mouseEvent) {
        Image newImage = new Image(String.valueOf(UasPraktikumPboApplication.class.getResource("search.png")));
        searchView.setImage(newImage);
    }

    public void handleHomeClicked(MouseEvent mouseEvent) {
        switchExamTable();
    }

    public void handleLogoutClicked(MouseEvent mouseEvent) throws IOException {
        UserSession.getInstance().clearSession();
        ExamSession.getInstance().clearSession();
        QuestionSession.getInstance().clearSession();
        UserExamSession.getInstance().clearSession();
        FXMLLoader loader = new FXMLLoader(UasPraktikumPboApplication.class.getResource("login-and-register-view.fxml"));
        Parent root = loader.load();

        LoginAndRegisterController controller = loader.getController();

        controller.initPrimaryStage(primaryStage);

        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
