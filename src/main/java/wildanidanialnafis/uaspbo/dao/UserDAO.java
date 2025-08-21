package wildanidanialnafis.uaspbo.dao;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import wildanidanialnafis.uaspbo.connection.DatabaseConnection;
import wildanidanialnafis.uaspbo.model.User;

import java.sql.*;


public class UserDAO {

    private final Connection connection;

    public UserDAO() {
        DatabaseConnection databaseConnection = new DatabaseConnection();
        this.connection = databaseConnection.getConnection();
    }

    public boolean createUser(User user) {
        String query = "INSERT INTO users (username, fullname, email, password) VALUES (?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, user.getUsername());
            statement.setString(2, user.getFullname());
            statement.setString(3, user.getEmail());
            statement.setString(4, user.getPassword());

            int rowsAffected = statement.executeUpdate();

            System.out.println(rowsAffected + " row(s) affected");

            ResultSet generatedKeys = statement.getGeneratedKeys();
            if (generatedKeys.next()) {
                user.setUserId((long) generatedKeys.getInt(1));
            }
            return true;
        } catch (SQLException e) {
            return false;
        }
    }

    public User getUserByUsername(String nim) {
        User user = null;
        String query = "SELECT * FROM users WHERE username = ?";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, nim);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                user = mapResultSetToUser(resultSet);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return user;
    }

    public ObservableList<User> getAllUser() {
        ObservableList<User> userList = FXCollections.observableArrayList();
        String query = "SELECT * FROM users";

        try(
                PreparedStatement statement = connection.prepareStatement(query);
                ResultSet resultSet = statement.executeQuery();
        ) {
            while (resultSet.next()) {
                userList.add(mapResultSetToUser(resultSet));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return userList;
    }

    public void updateUser(User user) {
        String query = "UPDATE users SET username = ?, fullname = ?, email = ?, password = ? WHERE user_id = ?";
        try (PreparedStatement statement = connection.prepareStatement(query)){
            statement.setString(1, user.getUsername());
            statement.setString(2, user.getFullname());
            statement.setString(3, user.getEmail());
            statement.setString(4, user.getPassword());
            statement.executeUpdate();
        } catch (SQLException e) {

        }
    }

    public void deleteUser(String nim) {
        String query = "DELETE FROM users WHERE user_id = ?";
    }
    public User mapResultSetToUser(ResultSet resultSet) throws SQLException {
        User user = new User();
        user.setUserId(resultSet.getLong("user_id"));
        user.setUsername(resultSet.getString("username"));
        user.setFullname(resultSet.getString("fullname"));
        user.setEmail(resultSet.getString("email"));
        user.setPassword(resultSet.getString("password"));
        return user;
    }
}
