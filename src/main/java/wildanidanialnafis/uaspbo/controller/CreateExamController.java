package wildanidanialnafis.uaspbo.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import wildanidanialnafis.uaspbo.UasPraktikumPboApplication;
import wildanidanialnafis.uaspbo.dao.ExamDAO;
import wildanidanialnafis.uaspbo.model.Exam;

import java.io.IOException;
import java.net.URL;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class CreateExamController implements Initializable {

    @FXML
    private TextArea testTitleArea, statusArea;

    @FXML
    private DatePicker dateFromPicker, dateToPicker;

    @FXML
    private Spinner<Integer> hourFromSpinner, hourToSpinner, minuteFromSpinner, minuteToSpinner, timerHourSpinner, timerMinuteSpinner;

    @FXML
    private Button submitButton;

    private Stage primaryStage;

    @FXML
    private MainMenuAdminController mainMenuAdminController;

    public void setParentController(MainMenuAdminController mainMenuAdminController) {
        this.mainMenuAdminController = mainMenuAdminController;
    }

    // Method to initialize the primaryStage
    public void initPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        dateFromPicker.setValue(LocalDate.now());
        dateToPicker.setValue(LocalDate.now());

        setEditableSpinner();

        submitButton.setOnAction(event -> {
            createTest();
        });
    }

    private void setEditableSpinner() {
        hourFromSpinner.setEditable(true);
        hourToSpinner.setEditable(true);
        minuteFromSpinner.setEditable(true);
        minuteToSpinner.setEditable(true);
        timerHourSpinner.setEditable(true);
        timerMinuteSpinner.setEditable(true);
    }

    public void createTest() {

        ExamDAO examDAO = new ExamDAO();
        Exam exam = new Exam();
        exam.setExamTitle(testTitleArea.getText());
        exam.setDateFrom(Date.valueOf(dateFromPicker.getValue()));
        exam.setDateTo(Date.valueOf(dateToPicker.getValue()));
        exam.setHourFrom(hourFromSpinner.getValue());
        exam.setHourTo(hourToSpinner.getValue());
        exam.setMinuteFrom(minuteFromSpinner.getValue());
        exam.setMinuteTo(minuteToSpinner.getValue());
        exam.setTimeMinute(timerHourSpinner.getValue()*60 + timerMinuteSpinner.getValue());
        exam.setStatus(statusArea.getText());
        System.out.println(LocalDate.now());
        examDAO.createExam(exam);

        if (mainMenuAdminController != null) {
            mainMenuAdminController.removeCreateExam();
            mainMenuAdminController.removeTestTable();
        }
    }
}
