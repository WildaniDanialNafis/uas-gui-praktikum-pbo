package wildanidanialnafis.uaspbo.controller;


import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Accordion;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import wildanidanialnafis.uaspbo.UasPraktikumPboApplication;
import wildanidanialnafis.uaspbo.model.Exam;
import wildanidanialnafis.uaspbo.session.AdminSession;
import wildanidanialnafis.uaspbo.session.ExamSession;
import wildanidanialnafis.uaspbo.session.QuestionSession;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class MainMenuAdminController implements Initializable {

    private Stage primaryStage;

    private AnchorPane listUser,listExam, createExam, showExam,updateExam, listQuestion, createQuestion, updateQuestion;

    @FXML
    private VBox contentContainerVBox;

    @FXML
    private ImageView homeView, examView, analyzeView, historyView, searchView;

    @FXML
    private Parent adminUserTable;

    @FXML
    private Button removeUserTableButton, removeTestTableButton;

    @FXML
    private CreateExamController createExamController;

    @FXML
    private Accordion accordion;

    // Method to initialize the primaryStage
    public void initPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {



    }

    private void switchUserTable() {
        if(contentContainerVBox.getChildren().contains(listUser)) {
            contentContainerVBox.getChildren().remove(listUser);
        } else {
            loadUserTable();
            contentContainerVBox.getChildren().add(listUser);
        }
    }

    public void removeTestTable() {
        if(contentContainerVBox.getChildren().contains(listExam)) {
            contentContainerVBox.getChildren().remove(listExam);
        } else {
            loadListExamFile();
            contentContainerVBox.getChildren().add(listExam);
        }
    }

    public void removeCreateExam() {
        if(contentContainerVBox.getChildren().contains(createExam)) {
            contentContainerVBox.getChildren().remove(createExam);
        } else {
            loadCreateExamFile();
            contentContainerVBox.getChildren().add(createExam);
        }
    }

    public void removeShowExam() {
        if(contentContainerVBox.getChildren().contains(showExam)) {
            contentContainerVBox.getChildren().remove(showExam);
        } else {
            loadShowExamFile();
            contentContainerVBox.getChildren().add(showExam);
        }
    }

    public void removeUpdateExam() {
        if(contentContainerVBox.getChildren().contains(updateExam)) {
            contentContainerVBox.getChildren().remove(updateExam);
        } else {
            loadUpdateExamFile();
            contentContainerVBox.getChildren().add(updateExam);
        }
    }

    public void removeListQuestion() {
        if(contentContainerVBox.getChildren().contains(listQuestion)) {
            contentContainerVBox.getChildren().remove(listQuestion);
        } else {
            loadQuestionTableFile();
            contentContainerVBox.getChildren().add(listQuestion);
        }
    }

    public void removeCreateQuestion() {
        if(contentContainerVBox.getChildren().contains(createQuestion)) {
            contentContainerVBox.getChildren().remove(createQuestion);
        } else {
            loadCreateQuestionFile();
            contentContainerVBox.getChildren().add(createQuestion);
        }
    }

    public void removeUpdateQuestion() {
        if(contentContainerVBox.getChildren().contains(updateQuestion)) {
            contentContainerVBox.getChildren().remove(updateQuestion);
        } else {
            loadUpdateQuestionFile();
            contentContainerVBox.getChildren().add(updateQuestion);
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

    private void loadListExamFile() {
        FXMLLoader loader = new FXMLLoader(UasPraktikumPboApplication.class.getResource("list-exam-in-admin-view.fxml"));
        try {
            listExam = loader.load();
            ListExamInAdminController listExamInAdminController = loader.getController();
            listExamInAdminController.setParentController(this);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadCreateExamFile() {
        FXMLLoader loader = new FXMLLoader(UasPraktikumPboApplication.class.getResource("create-exam-view.fxml"));
        try {
            createExam = loader.load();
            CreateExamController createExamController = loader.getController();
            createExamController.setParentController(this);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadShowExamFile() {
        FXMLLoader loader = new FXMLLoader(UasPraktikumPboApplication.class.getResource("show-exam-in-admin-view.fxml"));
        try {
            showExam = loader.load();
            ShowExamInAdminController showExamInAdminController = loader.getController();
            showExamInAdminController.setParentController(this);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadUpdateExamFile() {
        FXMLLoader loader = new FXMLLoader(UasPraktikumPboApplication.class.getResource("update-exam-view.fxml"));
        try {
            updateExam = loader.load();
            UpdateExamController updateExamController = loader.getController();
            updateExamController.setParentController(this);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void loadQuestionTableFile() {
        FXMLLoader loader = new FXMLLoader(UasPraktikumPboApplication.class.getResource("list-question-in-admin-view.fxml"));
        try {
            listQuestion = loader.load();
            ListQuestionInAdminController updateExamController = loader.getController();
            updateExamController.setParentController(this);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void loadCreateQuestionFile() {
        FXMLLoader loader = new FXMLLoader(UasPraktikumPboApplication.class.getResource("create-question-view.fxml"));
        try {
            createQuestion = loader.load();
            CreateQuestionController updateExamController = loader.getController();
            updateExamController.setParentController(this);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void loadUpdateQuestionFile() {
        FXMLLoader loader = new FXMLLoader((UasPraktikumPboApplication.class.getResource("update-question-view.fxml")));
        try {
            updateQuestion = loader.load();
            UpdateQuestionController updateQuestionController = loader.getController();
            updateQuestionController.setParentController(this);
        } catch (IOException e) {
            e.printStackTrace();
        }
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
        removeTestTable();
    }

    public void handleLogoutClicked(MouseEvent mouseEvent) throws IOException {
        AdminSession.getInstance().clearSession();
        ExamSession.getInstance().clearSession();
        QuestionSession.getInstance().clearSession();
        FXMLLoader loader = new FXMLLoader(UasPraktikumPboApplication.class.getResource("login-and-register-view.fxml"));
        Parent root = loader.load();

        LoginAndRegisterController controller = loader.getController();

        controller.initPrimaryStage(primaryStage);

        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
