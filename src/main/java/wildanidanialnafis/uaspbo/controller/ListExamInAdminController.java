package wildanidanialnafis.uaspbo.controller;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ObservableValue;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.stage.Stage;
import wildanidanialnafis.uaspbo.UasPraktikumPboApplication;
import wildanidanialnafis.uaspbo.dao.ExamDAO;
import wildanidanialnafis.uaspbo.dao.QuestionDAO;
import wildanidanialnafis.uaspbo.model.Exam;
import wildanidanialnafis.uaspbo.session.ExamSession;

import java.io.IOException;
import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;

public class ListExamInAdminController implements Initializable {

    @FXML
    private TableView<Exam> testTable;

    @FXML
    private Button createExamButton;

    @FXML
    private TableColumn<Exam, String> testTitleColumn, timeFromColumn, timeToColumn,statusColumn;

    @FXML
    private TableColumn<Exam, Integer> deadlineColumn;

    @FXML
    private TableColumn<Exam, Exam> actionColumn;

    private Stage primaryStage;

    private ObservableList<Exam> listExam;

    private MainMenuAdminController mainMenuAdminController;

    private Button showButton, updateButton,deleteButton;

    public void setParentController(MainMenuAdminController parentController) {
        this.mainMenuAdminController = parentController;
    }

    public void initPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

        createExamButton.setOnAction(event -> {
            goToCreateExamPage();
        });

        buildExamTable();

    }

    public void buildExamTable() {
        ExamDAO examDAO = new ExamDAO();
        listExam = examDAO.getAllExam();

        testTitleColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getExamTitle()));
        timeFromColumn.setCellValueFactory(cellData -> {
            Exam exam = cellData.getValue();
            if (exam.getHourTo() < 10) {
                if (exam.getMinuteFrom() < 10) {
                    return new SimpleStringProperty(String.format(exam.getDateFrom() + " 0" + exam.getHourFrom() + ":0" + exam.getMinuteFrom() + ":00"));
                } else {
                    return new SimpleStringProperty(String.format(exam.getDateFrom() + " 0" + exam.getHourFrom() + ":" + exam.getMinuteFrom() + ":00"));
                }
            } else {
                if (exam.getMinuteFrom() < 10) {
                    return new SimpleStringProperty(String.format(exam.getDateFrom() + " " + exam.getHourFrom() + ":0" + exam.getMinuteFrom() + ":00"));
                } else {
                    return new SimpleStringProperty(String.format(exam.getDateFrom() + " " + exam.getHourFrom() + ":" + exam.getMinuteFrom() + ":00"));
                }
            }
        });
        timeToColumn.setCellValueFactory(cellData -> {
            Exam exam = cellData.getValue();
            if (exam.getHourTo() < 10) {
                if (exam.getMinuteFrom() < 10) {
                    return new SimpleStringProperty(String.format(exam.getDateTo() + " 0" + exam.getHourTo() + ":0" + exam.getMinuteTo() + ":00"));
                } else {
                    return new SimpleStringProperty(String.format(exam.getDateTo() + " 0" + exam.getHourTo() + ":" + exam.getMinuteTo() + ":00"));
                }
            } else {
                if (exam.getMinuteFrom() < 10) {
                    return new SimpleStringProperty(String.format(exam.getDateTo() + " " + exam.getHourTo() + ":0" + exam.getMinuteTo() + ":00"));
                } else {
                    return new SimpleStringProperty(String.format(exam.getDateTo() + " " + exam.getHourTo() + ":" + exam.getMinuteTo() + ":00"));
                }
            }
        });
        deadlineColumn.setCellValueFactory(celldata -> new SimpleIntegerProperty(celldata.getValue().getTimeMinute()).asObject());
        statusColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getStatus()));
        actionColumn.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue())); // Use cellData.getValue() directly

        // Set cell factory for the action column
        actionColumn.setCellFactory(col -> new TableCell<Exam, Exam>() {
            private final HBox buttonsBox = new HBox();
            private final Button showButton = new Button("Show");
            private final Button editButton = new Button("Edit");
            private final Button updateButton = new Button("Update");
            private final Button deleteButton = new Button("Delete");


            {
                buttonsBox.setSpacing(5);

                buttonsBox.getChildren().addAll(showButton, editButton, updateButton, deleteButton);

                // Add event handlers for your buttons
                showButton.setOnAction(event -> handleShowButton(getItem()));
                editButton.setOnAction(event -> handleEditButton(getItem()));
                updateButton.setOnAction(event -> handleUpdateButton(getItem()));
                deleteButton.setOnAction(event -> handleDeleteButton(getItem()));

                String buttonStyle1 = "-fx-background-color: #007BFC; -fx-text-fill: #ffffff;";
                String buttonStyle2 = "-fx-background-color: #FEC107; -fx-text-fill: #ffffff;";
                String buttonStyle3 = "-fx-background-color: #26A743; -fx-text-fill: #ffffff;";
                String buttonStyle4 = "-fx-background-color: #DC3644; -fx-text-fill: #ffffff;";

                showButton.setStyle(buttonStyle1);
                editButton.setStyle(buttonStyle2);
                updateButton.setStyle(buttonStyle3);
                deleteButton.setStyle(buttonStyle4);

                // Set hover effect for the buttons
                String hoverStyle1 = "-fx-background-color: #00438A;";
                String hoverStyle2 = "-fx-background-color: #BA8D05;";
                String hoverStyle3 = "-fx-background-color: #1F8736;";
                String hoverStyle4 = "-fx-background-color: #B82D39;";

                showButton.setOnMouseEntered(e -> showButton.setStyle(buttonStyle1 + hoverStyle1));
                showButton.setOnMouseExited(e -> showButton.setStyle(buttonStyle1));
                editButton.setOnMouseEntered(e -> editButton.setStyle(buttonStyle2 + hoverStyle2));
                editButton.setOnMouseExited(e -> editButton.setStyle(buttonStyle2));
                updateButton.setOnMouseEntered(e -> updateButton.setStyle(buttonStyle3 + hoverStyle3));
                updateButton.setOnMouseExited(e -> updateButton.setStyle(buttonStyle3));
                deleteButton.setOnMouseEntered(e -> deleteButton.setStyle(buttonStyle4 + hoverStyle4));
                deleteButton.setOnMouseExited(e -> deleteButton.setStyle(buttonStyle4));
            }

            @Override
            protected void updateItem(Exam exam, boolean empty) {
                super.updateItem(exam, empty);

                if (empty || exam == null) {
                    setGraphic(null);
                } else {
                    setGraphic(buttonsBox);
                }
            }

            // Set styles for the buttons


        });

        testTable.setItems(listExam);
    }

    // Add methods to handle button actions
    private void handleShowButton(Exam exam) {
        ExamSession examSession = ExamSession.getInstance();
        examSession.setExam(exam);
        goToShowExamPage();
    }
    private void handleEditButton(Exam exam) {
        ExamSession examSession = ExamSession.getInstance();
        examSession.setExam(exam);
        goToQuestionTablePage();
    }

    private void handleUpdateButton(Exam exam) {
        ExamSession examSession = ExamSession.getInstance();
        examSession.setExam(exam);
        goToUpdateExamPage();
    }

    private void handleDeleteButton(Exam exam) {
        showWarning(exam);
    }

    public void goToCreateExamPage() {
        if (mainMenuAdminController != null) {
            mainMenuAdminController.removeTestTable();
            mainMenuAdminController.removeCreateExam();
        }
    }

    public void goToShowExamPage() {
        if (mainMenuAdminController != null) {
            mainMenuAdminController.removeTestTable();
            mainMenuAdminController.removeShowExam();
        }
    }

    public void goToUpdateExamPage() {
        if (mainMenuAdminController != null) {
            mainMenuAdminController.removeTestTable();
            mainMenuAdminController.removeUpdateExam();
        }
    }

    public void goToQuestionTablePage() {
        if (mainMenuAdminController != null) {
            mainMenuAdminController.removeTestTable();
            mainMenuAdminController.removeListQuestion();
        }
    }

    private void showWarning(Exam exam) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Peringatan");
        alert.setHeaderText(null);
        alert.setContentText("Apakah anda yakin ingin mengapus Ujian?");

        // Add a cancel button
        ButtonType cancelBtn = new ButtonType("Batal", ButtonType.CANCEL.getButtonData());
        alert.getButtonTypes().add(cancelBtn);

        // Show the alert and wait for user action
        Optional<ButtonType> result = alert.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {
            QuestionDAO questionDAO = new QuestionDAO();
            questionDAO.deleteQuestionByExamId(exam.getExamId());

            ExamDAO examDAO = new ExamDAO();
            examDAO.deleteExam(exam.getExamId());
            buildExamTable();
        } else {
            System.out.println("Cancel button clicked. Action canceled.");
            // Add your action for cancel button here or simply close the application
        }
    }
}
