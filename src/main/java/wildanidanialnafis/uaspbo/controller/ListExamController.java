package wildanidanialnafis.uaspbo.controller;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import wildanidanialnafis.uaspbo.dao.ExamDAO;
import wildanidanialnafis.uaspbo.dao.UserExamDAO;
import wildanidanialnafis.uaspbo.model.Exam;
import wildanidanialnafis.uaspbo.model.UserExam;
import wildanidanialnafis.uaspbo.session.ExamSession;
import wildanidanialnafis.uaspbo.session.UserSession;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;

public class ListExamController implements Initializable {

    @FXML
    private TableView<Exam> testTable;

    @FXML
    private TableColumn<Exam, String> testTitleColumn, timeFromColumn, timeToColumn, statusColumn;

    @FXML
    private TableColumn<Exam, Exam> actionColumn;

    private Stage primaryStage;

    private ObservableList<Exam> listExam;

    private MainMenuUserController mainMenuUserController;

    private String status = "";

    public void setParentController(MainMenuUserController parentController) {
        this.mainMenuUserController = parentController;
    }

    public void initPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

        ExamDAO examDAO = new ExamDAO();
        listExam = examDAO.getAllExam();

        testTitleColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getExamTitle()));
        timeFromColumn.setCellValueFactory(cellData -> {
            Exam exam = cellData.getValue();
            if (exam.getHourFrom() < 10) {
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
                if (exam.getMinuteTo() < 10) {
                    return new SimpleStringProperty(String.format(exam.getDateTo() + " 0" + exam.getHourTo() + ":0" + exam.getMinuteTo() + ":00"));
                } else {
                    return new SimpleStringProperty(String.format(exam.getDateTo() + " 0" + exam.getHourTo() + ":" + exam.getMinuteTo() + ":00"));
                }
            } else {
                if (exam.getMinuteTo() < 10) {
                    return new SimpleStringProperty(String.format(exam.getDateTo() + " " + exam.getHourTo() + ":0" + exam.getMinuteTo() + ":00"));
                } else {
                    return new SimpleStringProperty(String.format(exam.getDateTo() + " " + exam.getHourTo() + ":" + exam.getMinuteTo() + ":00"));
                }
            }
        });
        statusColumn.setCellValueFactory(cellData -> {
            UserSession userSession = UserSession.getInstance();

            Exam exam = cellData.getValue();

            // Assuming you have a method in your DAO to get UserExam based on Exam details
            UserExamDAO userExamDAO = new UserExamDAO();
            // Assuming that you have a method to get UserExam by exam details
            UserExam userExam = userExamDAO.getUserExamByExamDetails(userSession.getUser().getUserId(), exam);

            // Assuming getStatus() is a method in UserExam entity
            status = (userExam != null) ? String.valueOf(userExam.getScore()) : "Not Available";

            return new SimpleStringProperty(status);
        });

        actionColumn.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue())); // Use cellData.getValue() directly

        actionColumn.setCellFactory(col -> new TableCell<Exam, Exam>() {
            private final HBox buttonsBox = new HBox();
            private final Button doItButton = new Button("Kerjakan");

            {
                doItButton.setOnAction(event -> {
                    try {
                        handleDoItButton(getItem());
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                });
            }

            @Override
            protected void updateItem(Exam exam, boolean empty) {
                super.updateItem(exam, empty);

                if (empty || exam == null) {
                    setGraphic(null);
                } else {
                    // Assuming you have a method to get the status from the cell value
                    String status = getStatusFromCellValue(exam);

                    // Assuming you have a method to get the LocalDateTime from the timeToColumn
                    LocalDateTime examDateTime = getDateTimeFromColumn(exam);

                    // Set button style based on the status
                    String buttonStyle = (status.equals("Not Available") && !examDateTime.isBefore(LocalDateTime.now()))
                            ? "-fx-background-color: gray; -fx-text-fill: white;"
                            : "-fx-background-color: #007BFC; -fx-text-fill: #ffffff;";

                    doItButton.setStyle(buttonStyle);

                    String hoverStyle = (status.equals("Not Available")) ? "-fx-background-color: #00438A;" : "";
                    doItButton.setOnMouseEntered(e -> doItButton.setStyle(buttonStyle + hoverStyle));
                    doItButton.setOnMouseExited(e -> doItButton.setStyle(buttonStyle));

                    // Add doItButton to buttonsBox only when status is "Not Available" and timeToColumn is not over current date and time
                    if (status.equals("Not Available") && !examDateTime.isBefore(LocalDateTime.now())) {
                        buttonsBox.getChildren().setAll(doItButton);
                    } else {
                        buttonsBox.getChildren().clear();
                    }

                    setGraphic(buttonsBox);
                }
            }

            private LocalDateTime getDateTimeFromColumn(Exam exam) {
                // Assuming you have a method to get the LocalDateTime from the timeToColumn
                String timeToValue = timeToColumn.getCellData(exam);
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                return LocalDateTime.parse(timeToValue, formatter);
            }


            private String getStatusFromCellValue(Exam exam) {
                // Modify this method based on how you retrieve the status from the Exam entity
                UserExamDAO userExamDAO = new UserExamDAO();
                UserExam userExam = userExamDAO.getUserExamByExamDetails(UserSession.getInstance().getUser().getUserId(), exam);
                return (userExam != null) ? String.valueOf(userExam.getScore()) : "Not Available";
            }
        });

        testTable.setItems(listExam);
    }

    private void handleDoItButton(Exam exam) throws IOException {
        ExamSession examSession = ExamSession.getInstance();
        examSession.setExam(exam);
        goToExamPage();
    }

    private void goToExamPage() throws IOException {
        if (mainMenuUserController != null) {
            mainMenuUserController.loadExamPage();
        }
    }

}
