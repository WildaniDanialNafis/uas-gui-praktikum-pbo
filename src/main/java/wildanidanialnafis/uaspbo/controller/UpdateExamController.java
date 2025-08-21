package wildanidanialnafis.uaspbo.controller;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Spinner;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;
import wildanidanialnafis.uaspbo.dao.ExamDAO;
import wildanidanialnafis.uaspbo.model.Exam;
import wildanidanialnafis.uaspbo.session.ExamSession;

import java.net.URL;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class UpdateExamController implements Initializable {

    @FXML
    private TextArea testTitleArea, statusArea;

    @FXML
    private DatePicker dateFromPicker, dateToPicker;

    @FXML
    private Spinner<Integer> hourFromSpinner, hourToSpinner, minuteFromSpinner, minuteToSpinner, timerHourSpinner, timerMinuteSpinner;

    @FXML
    private Button submitButton;

    private Stage primaryStage;

    private Exam examtoUpdate;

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

        ExamSession examSession = ExamSession.getInstance();
        examtoUpdate = examSession.getExam();

        setPrevExam(examtoUpdate);

        setEditableSpinner();

        submitButton.setOnAction(event -> {
            updateExam();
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

    public void updateExam() {

        ExamDAO examDAO = new ExamDAO();
        Exam exam = new Exam();
        exam.setExamTitle(testTitleArea.getText());
        System.out.println(testTitleArea.getText());
        exam.setDateFrom(Date.valueOf(dateFromPicker.getValue()));
        exam.setDateTo(Date.valueOf(dateToPicker.getValue()));
        exam.setHourFrom(hourFromSpinner.getValue());
        exam.setHourTo(hourToSpinner.getValue());
        exam.setMinuteFrom(minuteFromSpinner.getValue());
        exam.setMinuteTo(minuteToSpinner.getValue());
        exam.setTimeMinute(timerHourSpinner.getValue()*60 + timerMinuteSpinner.getValue());
        exam.setStatus(statusArea.getText());
        exam.setExamId(examtoUpdate.getExamId());
        examDAO.updateExam(exam);

        if (mainMenuAdminController != null) {
            mainMenuAdminController.removeUpdateExam();
            mainMenuAdminController.removeTestTable();
        }
    }

    public void setPrevExam(Exam exam) {
        testTitleArea.setText(exam.getExamTitle());
        dateFromPicker.setValue(exam.getDateFrom().toLocalDate());
        dateToPicker.setValue(exam.getDateTo().toLocalDate());
        hourFromSpinner.getValueFactory().setValue(exam.getHourFrom());
        hourToSpinner.getValueFactory().setValue(exam.getHourTo());
        minuteFromSpinner.getValueFactory().setValue(exam.getMinuteFrom());
        minuteToSpinner.getValueFactory().setValue(exam.getMinuteTo());
        int hour = (int)exam.getTimeMinute()/60;
        int minute = exam.getTimeMinute()%60;
        timerHourSpinner.getValueFactory().setValue(hour);
        timerMinuteSpinner.getValueFactory().setValue(minute);
        statusArea.setText(exam.getStatus());
    }
}
