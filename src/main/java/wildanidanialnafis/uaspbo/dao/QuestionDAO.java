package wildanidanialnafis.uaspbo.dao;

import com.fasterxml.jackson.core.JsonProcessingException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import wildanidanialnafis.uaspbo.connection.DatabaseConnection;
import wildanidanialnafis.uaspbo.model.Question;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.sql.*;

public class QuestionDAO {

    private final Connection connection;

    public QuestionDAO() {
        DatabaseConnection databaseConnection = new DatabaseConnection();
        this.connection = databaseConnection.getConnection();
    }

    public void createQuestion(Question question) {
        String query = "INSERT INTO questions (question, choice_answer, correct_answer_index, correct_answer, exam_id) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, question.getQuestion());
            ObjectMapper objectMapper = new ObjectMapper();
            String jsonData = objectMapper.writeValueAsString(question.getChoiceAnswer());
            statement.setString(2, jsonData);
            statement.setInt(3, question.getCorrectAnswerIndex());
            statement.setString(4, question.getCorrectAnswer());
            statement.setLong(5, question.getExamId());
            int rowsAffected = statement.executeUpdate();

            System.out.println(rowsAffected + " row(s) affected");

            ResultSet generatedKeys = statement.getGeneratedKeys();
            if (generatedKeys.next()) {
                question.setQuestionId((long) generatedKeys.getInt(1));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    public ObservableList<Question> getAllQuestion() {
        ObservableList<Question> questionsList = FXCollections.observableArrayList();
        String query = "SELECT * FROM questions";

        try(
                PreparedStatement statement = connection.prepareStatement(query);
                ResultSet resultSet = statement.executeQuery();
        ) {
            while (resultSet.next()) {
                questionsList.add(mapResultToQuestion(resultSet));
            }

        } catch (SQLException | JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        return questionsList;
    }

    public ObservableList<Question> getAllQuestionByExamId(Long examId) {
        ObservableList<Question> questionsList = FXCollections.observableArrayList();

        // Add a null check for examId
        if (examId == null) {
            // Handle the case where examId is null
            return questionsList;
        }

        String query = "SELECT * FROM questions WHERE exam_id = ?";

        try (
                PreparedStatement statement = connection.prepareStatement(query);
        ) {
            statement.setLong(1, examId);

            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    questionsList.add(mapResultToQuestion(resultSet));
                }
            }

        } catch (SQLException | JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        return questionsList;
    }

    public Question getQuestionByExamId(Long examId) {
        // Add a null check for examId
        if (examId == null) {
            // Handle the case where examId is null
            return null;
        }

        String query = "SELECT * FROM questions WHERE exam_id = ?";

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setLong(1, examId);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return mapResultToQuestion(resultSet);
                }
            }

        } catch (SQLException | JsonProcessingException e) {
            throw new RuntimeException(e);
        }

        return null; // Return null if no question is found
    }


    public void updateQuestion(Question question) {
        try {
            String query = "UPDATE questions SET question = ?, choice_answer = ?, correct_answer_index = ?, correct_answer = ? WHERE question_id = ?";
            try (PreparedStatement statement = connection.prepareStatement(query)){
                statement.setString(1, question.getQuestion());
                ObjectMapper objectMapper = new ObjectMapper();
                String jsonData = objectMapper.writeValueAsString(question.getChoiceAnswer());
                statement.setString(2, jsonData);
                statement.setInt(3, question.getCorrectAnswerIndex());
                statement.setString(4, question.getCorrectAnswer());
                statement.setLong(5, question.getQuestionId());
                int rowsAffected = statement.executeUpdate();

                System.out.println(rowsAffected + " row(s) affected");
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteQuestionByExamId(Long examId) {
        try {
            String query = "DELETE FROM questions WHERE exam_id = ?";
            try (PreparedStatement statement = connection.prepareStatement(query)) {
                statement.setLong(1, examId);

                statement.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            // Handle the exception appropriately
        }
    }

    public void deleteQuestion(Long questionId) {
        try {
            String query = "DELETE FROM questions WHERE question_id = ?";
            try (PreparedStatement statement = connection.prepareStatement(query)) {
                statement.setLong(1, questionId);

                statement.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            // Handle the exception appropriately
        }
    }

    public Long getNumberOfQuestion(Long examId) {
        try {
            String query = "SELECT COUNT(*) FROM questions WHERE exam_id = ?";
            try (PreparedStatement statement = connection.prepareStatement(query)) {
                statement.setLong(1, examId);

                try (ResultSet resultSet = statement.executeQuery()) {
                    if (resultSet.next()) {
                        return resultSet.getLong(1);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0L; // or any default value if an error occurs
    }


    public Question mapResultToQuestion(ResultSet resultSet) throws SQLException, JsonProcessingException {
        Question question = new Question();
        question.setQuestionId(resultSet.getLong("question_id"));
        question.setQuestion(resultSet.getString("question"));
        String jsonData  = resultSet.getString("choice_answer");
        ObjectMapper objectMapper = new ObjectMapper();
        String[] array = objectMapper.readValue(jsonData, String[].class);
        ObservableList<String> observableList = FXCollections.observableArrayList(array);
        question.setChoiceAnswer(observableList);
        question.setCorrectAnswerIndex(Integer.parseInt(resultSet.getString("correct_answer_index")));
        question.setCorrectAnswer(resultSet.getString("correct_answer"));
        question.setExamId(resultSet.getLong("exam_id"));
        return question;
    }
}
