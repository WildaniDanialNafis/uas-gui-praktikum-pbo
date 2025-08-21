package wildanidanialnafis.uaspbo.dao;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import wildanidanialnafis.uaspbo.connection.DatabaseConnection;
import wildanidanialnafis.uaspbo.model.Exam;

import java.sql.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ExamDAO {

    private Connection connection;

    // Constructor to initialize the connection
    public ExamDAO() {
        DatabaseConnection databaseConnection = new DatabaseConnection();
        this.connection = databaseConnection.getConnection();
    }

    // Create operation
    public void createExam(Exam exam) {
        try {
            String query = "INSERT INTO exams (exam_title, date_from, date_to, hour_from, hour_to, minute_from, minute_to, time_minute, status) VALUES ( ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            try (PreparedStatement statement = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
                statement.setString(1, exam.getExamTitle());
                statement.setDate(2, exam.getDateFrom());
                statement.setDate(3, exam.getDateTo());
                statement.setInt(4, exam.getHourFrom());
                statement.setInt(5, exam.getHourTo());
                statement.setInt(6, exam.getMinuteFrom());
                statement.setInt(7, exam.getMinuteTo());
                statement.setInt(8, exam.getTimeMinute());
                statement.setString(9, exam.getStatus());

                int rowsAffected = statement.executeUpdate();

                System.out.println(rowsAffected + " row(s) affected");

                ResultSet generatedKeys = statement.getGeneratedKeys();
                if (generatedKeys.next()) {
                    exam.setExamId((long) generatedKeys.getInt(1));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            // Handle the exception appropriately
        }
    }

    public ObservableList<Exam> getAllExam() {
        ObservableList<Exam> examList = FXCollections.observableArrayList();
        String query = "SELECT * FROM exams";

        try(
                PreparedStatement statement = connection.prepareStatement(query);
                ResultSet resultSet = statement.executeQuery();
        ) {
            while (resultSet.next()) {
                examList.add(mapResultSetToExam(resultSet));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return examList;
    }

    // Read operation
    public Exam getExamById(int examId) {
        try {
            String query = "SELECT * FROM exams WHERE exam_id = ?";
            try (PreparedStatement statement = connection.prepareStatement(query)) {
                statement.setInt(1, examId);

                try (ResultSet resultSet = statement.executeQuery()) {
                    if (resultSet.next()) {
                        return mapResultSetToExam(resultSet);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            // Handle the exception appropriately
        }
        return null;
    }

    // Update operation
    public void updateExam(Exam exam) {
        try {
            String query = "UPDATE exams SET exam_title = ?, date_from = ?, date_to = ?, hour_from = ?, hour_to = ?, minute_from = ?, minute_to = ?, time_minute = ?, status = ? WHERE exam_id = ?";
            try (PreparedStatement statement = connection.prepareStatement(query)) {
                statement.setString(1, exam.getExamTitle());
                statement.setDate(2, exam.getDateFrom());
                statement.setDate(3, exam.getDateTo());
                statement.setInt(4, exam.getHourFrom());
                statement.setInt(5, exam.getHourTo());
                statement.setInt(6, exam.getMinuteFrom());
                statement.setInt(7, exam.getMinuteTo());
                statement.setInt(8, exam.getTimeMinute());
                statement.setString(9, exam.getStatus());
                statement.setLong(10, exam.getExamId());

                statement.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            // Handle the exception appropriately
        }
    }

    // Delete operation
    public void deleteExam(Long examId) {
        try {
            String query = "DELETE FROM exams WHERE exam_id = ?";
            try (PreparedStatement statement = connection.prepareStatement(query)) {
                statement.setLong(1, examId);

                statement.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            // Handle the exception appropriately
        }
    }

    // Helper method to map ResultSet to Exam object
    private Exam mapResultSetToExam(ResultSet resultSet) throws SQLException {
        Exam exam = new Exam();
        exam.setExamId(resultSet.getLong("exam_id"));
        exam.setExamTitle(resultSet.getString("exam_title"));
        exam.setDateFrom(resultSet.getDate("date_from"));
        exam.setDateTo(resultSet.getDate("date_to"));
        exam.setHourFrom(resultSet.getInt("hour_from"));
        exam.setHourTo(resultSet.getInt("hour_to"));
        exam.setMinuteFrom(resultSet.getInt("minute_from"));
        exam.setMinuteTo(resultSet.getInt("minute_to"));
        exam.setTimeMinute(resultSet.getInt("time_minute"));
        exam.setStatus(resultSet.getString("status"));
        return exam;
    }

    // Additional methods for listing all exams, searching, etc., can be added as needed.
}

