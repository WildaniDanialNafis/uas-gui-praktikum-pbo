package wildanidanialnafis.uaspbo.controller;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import wildanidanialnafis.uaspbo.UasPraktikumPboApplication;
import wildanidanialnafis.uaspbo.dao.ExamDAO;
import wildanidanialnafis.uaspbo.dao.QuestionDAO;
import wildanidanialnafis.uaspbo.model.Exam;
import wildanidanialnafis.uaspbo.model.Question;
import wildanidanialnafis.uaspbo.session.ExamSession;
import wildanidanialnafis.uaspbo.session.QuestionSession;

import java.io.IOException;
import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;

public class ListQuestionInAdminController implements Initializable {

    @FXML
    private Button createQuestionButton, backToExamButton;

    @FXML
    private TableView<Question> questionTable;

    @FXML
    private TableColumn<Question, String> questionColumn, answerColumn;

    @FXML
    private TableColumn<Question, Question> actionColumn;

    private ExamSession examSession;

    private ObservableList<Question> questionList;

    private Long examId;

    private MainMenuAdminController mainMenuAdminController;

    public void setParentController(MainMenuAdminController parentController) {
        this.mainMenuAdminController = parentController;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

        examSession = ExamSession.getInstance();
        examId = examSession.getExam().getExamId();

        buildQuestionTable(examId);

        createQuestionButton.setOnAction(event -> {
            goToCreateQuestionPage();
        });

        backToExamButton.setOnAction(event -> {
            goToExamTablePage();
        });
    }

    public void buildQuestionTable(Long examId) {
        QuestionDAO questionDAO = new QuestionDAO();
        questionList = questionDAO.getAllQuestionByExamId(examId);
        questionColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getQuestion().replaceAll("\\<.*?\\>", "")));
        answerColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getCorrectAnswer()));
        actionColumn.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue()));

        actionColumn.setCellFactory(col -> new TableCell<Question, Question>() {
            private final HBox buttonsBox = new HBox();
            private final Button showButton = new Button("Show");
            private final Button updateButton = new Button("Update");
            private final Button deleteButton = new Button("Delete");

            {
                buttonsBox.setSpacing(5);

                buttonsBox.getChildren().addAll(showButton, updateButton, deleteButton);

                // Add event handlers for your buttons
                showButton.setOnAction(event -> {
                    try {
                        handleShowButton(getItem());
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                });
                updateButton.setOnAction(event -> handleUpdateButton(getItem()));
                deleteButton.setOnAction(event -> handleDeleteButton(getItem()));

                // Set styles for the buttons
                String buttonStyle1 = "-fx-background-color: #007BFC; -fx-text-fill: #ffffff;";
                String buttonStyle3 = "-fx-background-color: #26A743; -fx-text-fill: #ffffff;";
                String buttonStyle4 = "-fx-background-color: #DC3644; -fx-text-fill: #ffffff;";

                showButton.setStyle(buttonStyle1);
                updateButton.setStyle(buttonStyle3);
                deleteButton.setStyle(buttonStyle4);

                // Set hover effect for the buttons
                String hoverStyle1 = "-fx-background-color: #00438A;";
                String hoverStyle3 = "-fx-background-color: #1F8736;";
                String hoverStyle4 = "-fx-background-color: #B82D39;";

                showButton.setOnMouseEntered(e -> showButton.setStyle(buttonStyle1 + hoverStyle1));
                showButton.setOnMouseExited(e -> showButton.setStyle(buttonStyle1));
                updateButton.setOnMouseEntered(e -> updateButton.setStyle(buttonStyle3 + hoverStyle3));
                updateButton.setOnMouseExited(e -> updateButton.setStyle(buttonStyle3));
                deleteButton.setOnMouseEntered(e -> deleteButton.setStyle(buttonStyle4 + hoverStyle4));
                deleteButton.setOnMouseExited(e -> deleteButton.setStyle(buttonStyle4));
            }

            @Override
            protected void updateItem(Question question, boolean empty) {
                super.updateItem(question, empty);

                if (empty || question == null) {
                    setGraphic(null);
                } else {
                    setGraphic(buttonsBox);
                }
            }
        });

        questionTable.setItems(questionList);
    }

    private void handleShowButton(Question question) throws IOException {
        QuestionSession questionSession = QuestionSession.getInstance();
        questionSession.setQuestion(question);
        goToShowQuestionPage();
    }

    private void handleUpdateButton(Question question) {
        QuestionSession questionSession = QuestionSession.getInstance();
        questionSession.setQuestion(question);
        goToUpdateQuestionPage();
    }

    private void handleDeleteButton(Question question) {
        showWarning(question);
    }

    public void goToCreateQuestionPage() {
        if (mainMenuAdminController != null) {
            mainMenuAdminController.removeListQuestion();
            mainMenuAdminController.removeCreateQuestion();
        }
    }

    public void goToShowQuestionPage() throws IOException {
        Stage stage = new Stage();
        Parent root = FXMLLoader.load(UasPraktikumPboApplication.class.getResource("show-question-in-admin-view.fxml"));
        Scene scene = new Scene(root);

        stage.setScene(scene);
        stage.show();
    }

    public void goToUpdateQuestionPage() {
        if (mainMenuAdminController != null)  {
            mainMenuAdminController.removeListQuestion();
            mainMenuAdminController.removeUpdateQuestion();
        }
    }

    public void goToExamTablePage() {
        if (mainMenuAdminController != null) {
            examSession.clearSession();
            mainMenuAdminController.removeListQuestion();
            mainMenuAdminController.removeTestTable();
        }
    }

    private void showWarning(Question question) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Peringatan");
        alert.setHeaderText(null);
        alert.setContentText("Apakah anda yakin ingin mengapus Pertanyaan?");

        // Add a cancel button
        ButtonType cancelBtn = new ButtonType("Batal", ButtonType.CANCEL.getButtonData());
        alert.getButtonTypes().add(cancelBtn);

        // Show the alert and wait for user action
        Optional<ButtonType> result = alert.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {
            QuestionDAO questionDAO = new QuestionDAO();
            questionDAO.deleteQuestion(question.getQuestionId());
            buildQuestionTable(examId);
        } else {
            System.out.println("Cancel button clicked. Action canceled.");
            // Add your action for cancel button here or simply close the application
        }
    }
}
