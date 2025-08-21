package wildanidanialnafis.uaspbo.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import wildanidanialnafis.uaspbo.dao.ExamDAO;
import wildanidanialnafis.uaspbo.model.Exam;

import java.net.URL;
import java.util.ResourceBundle;

public class ListHistoryController implements Initializable {

    @FXML
    private TableView<Exam> testTable;

    @FXML
    private TableColumn<Exam, String> testTitleColumn, timeFromColumn, timeToColumn, doingTimeColumn, scoreColumn, submittedColumn;

    private ObservableList<Exam> listExam;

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
        doingTimeColumn.setCellValueFactory(cellData -> new SimpleStringProperty(String.valueOf(cellData.getValue().getTimeMinute())));
    }
}
