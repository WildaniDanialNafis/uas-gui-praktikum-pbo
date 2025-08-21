package wildanidanialnafis.uaspbo.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import wildanidanialnafis.uaspbo.dao.QuestionDAO;
import wildanidanialnafis.uaspbo.model.Exam;
import wildanidanialnafis.uaspbo.session.ExamSession;

import java.net.URL;
import java.util.ResourceBundle;

public class ShowExamInAdminController implements Initializable {

    @FXML
    private AnchorPane mainCard, cardHeader, cardFooter;

    @FXML
    private MainMenuAdminController mainMenuAdminController;

    @FXML
    private Label examTitleLabel, examTimeFromLabel, examTimeToLabel, numberOfQuestionLabel;

    @FXML
    private Button backButton;

    public void setParentController(MainMenuAdminController parentController) {
        this.mainMenuAdminController = parentController;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        showExamData();

        backButton.setOnAction(event -> {
            goToExamListPage();
        });
    }

    private void showExamData() {
        ExamSession examSession = ExamSession.getInstance();

        Exam exam = examSession.getExam();
        examTitleLabel.setText("Judul Ujian : " + exam.getExamTitle());
        if (exam.getHourTo() < 10) {
            if (exam.getMinuteFrom() < 10) {
                examTimeFromLabel.setText("Waktu Mulai : " + exam.getDateFrom() + " 0" + exam.getHourFrom() + ":0" + exam.getMinuteFrom() + ":00");
            } else {
                examTimeFromLabel.setText("Waktu Mulai : " + exam.getDateFrom() + " 0" + exam.getHourFrom() + ":" + exam.getMinuteFrom() + ":00");
            }
        } else {
            if (exam.getMinuteFrom() < 10) {
                examTimeFromLabel.setText("Waktu Mulai : " + exam.getDateFrom() + " " + exam.getHourFrom() + ":0" + exam.getMinuteFrom() + ":00");
            } else {
                examTimeFromLabel.setText("Waktu Mulai : " + exam.getDateFrom() + " " + exam.getHourFrom() + ":" + exam.getMinuteFrom() + ":00");
            }
        }
        if (exam.getHourTo() < 10) {
            if (exam.getMinuteFrom() < 10) {
                examTimeToLabel.setText("Waktu Berakhir : " + exam.getDateTo() + " 0" + exam.getHourTo() + ":0" + exam.getMinuteTo() + ":00");
            } else {
                examTimeToLabel.setText("Waktu Berakhir : " + exam.getDateTo() + " 0" + exam.getHourTo() + ":" + exam.getMinuteTo() + ":00");
            }
        } else {
            if (exam.getMinuteFrom() < 10) {
                examTimeToLabel.setText("Waktu Berakhir : " + exam.getDateTo() + " " + exam.getHourTo() + ":0" + exam.getMinuteTo() + ":00");
            } else {
                examTimeToLabel.setText("Waktu Berakhir : " + exam.getDateTo() + " " + exam.getHourTo() + ":" + exam.getMinuteTo() + ":00");
            }

        }
        QuestionDAO questionDAO = new QuestionDAO();
        Long numberOfQuestion = questionDAO.getNumberOfQuestion(exam.getExamId());
        numberOfQuestionLabel.setText("Jumlah Soal : " + numberOfQuestion);
    }

    private void goToExamListPage() {
        if (mainMenuAdminController != null) {
            mainMenuAdminController.removeShowExam();
            mainMenuAdminController.removeTestTable();
        }
    }
}
