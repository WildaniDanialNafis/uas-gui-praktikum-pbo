package wildanidanialnafis.uaspbo.dao;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import wildanidanialnafis.uaspbo.connection.DatabaseConnection;
import wildanidanialnafis.uaspbo.model.Exam;
import wildanidanialnafis.uaspbo.model.UserExam;

import java.sql.*;
import java.time.LocalDateTime;

public class UserExamDAO {

    private final Connection connection;

    public UserExamDAO() {
        DatabaseConnection databaseConnection = new DatabaseConnection();
        this.connection = databaseConnection.getConnection();
    }

    public void createUserExam(UserExam userExam) throws SQLException {
        String query = "INSERT INTO user_exams (user_id, exam_id, is_completed, wrong_answer, correct_answer, total_question, score, created_at) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
            statement.setLong(1, userExam.getUserId());
            statement.setLong(2, userExam.getExamId());
            if (userExam.getCompleted() != null) {
                statement.setBoolean(3, userExam.getCompleted());
            } else {
                statement.setObject(3, null);
            }
            statement.setInt(4, userExam.getWrongAnswer());
            statement.setInt(5, userExam.getCorrectAnswer());
            statement.setInt(6, userExam.getTotalQuestion());
            statement.setDouble(7, userExam.getScore());
            statement.setObject(8, userExam.getCreatedAt());
            int rowsAffected = statement.executeUpdate();

            System.out.println(rowsAffected + " row(s) affected");

            ResultSet generatedKeys = statement.getGeneratedKeys();
            if (generatedKeys.next()) {
                userExam.setUserExamId((long) generatedKeys.getInt(1));
            }
        }
    }

    public ObservableList<UserExam> getAllUserExams() {
        ObservableList<UserExam> userExams = FXCollections.observableArrayList();
        String query = "SELECT * FROM user_exams";
        try (PreparedStatement statement = connection.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                UserExam userExam = mapResultSetToUserExam(resultSet);
                userExams.add(userExam);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return userExams;
    }

    public UserExam getUserExamByExamDetails(Long userId, Exam exam) {
        UserExam userExam = null;
        String query = "SELECT * FROM user_exams WHERE user_id = ? AND exam_id = ?";

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setLong(1, userId);
            statement.setLong(2, exam.getExamId()); // Assuming you have getExamId() method in Exam entity

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    userExam = mapResultSetToUserExam(resultSet);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return userExam;
    }

    private UserExam mapResultSetToUserExam(ResultSet resultSet) throws SQLException {
        UserExam userExam = new UserExam();
        userExam.setUserExamId(resultSet.getLong("user_exam_id"));
        userExam.setUserId(resultSet.getLong("user_id"));
        userExam.setExamId(resultSet.getLong("exam_id"));
        userExam.setCompleted(resultSet.getBoolean("is_completed"));
        userExam.setWrongAnswer(resultSet.getInt("wrong_answer"));
        userExam.setCorrectAnswer(resultSet.getInt("correct_answer"));
        userExam.setTotalQuestion(resultSet.getInt("total_question"));
        userExam.setScore(resultSet.getDouble("score"));
        Timestamp timestamp = resultSet.getTimestamp("created_at");
        userExam.setCreatedAt(timestamp != null ? timestamp.toLocalDateTime() : null);
        return userExam;
    }
}
