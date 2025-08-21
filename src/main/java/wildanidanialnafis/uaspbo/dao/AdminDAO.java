package wildanidanialnafis.uaspbo.dao;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import wildanidanialnafis.uaspbo.connection.DatabaseConnection;
import wildanidanialnafis.uaspbo.model.Admin;

import java.sql.*;

public class AdminDAO {

    private Connection connection;

    // Constructor to initialize the connection
    public AdminDAO() {
        DatabaseConnection databaseConnection = new DatabaseConnection();
        connection = databaseConnection.getConnection();
    }

    // Create operation
    public void createAdmin(Admin admin) {
        try {
            String query = "INSERT INTO admins (username, fullname, email, password) VALUES (?, ?, ?, ?)";
            try (PreparedStatement statement = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
                statement.setString(1, admin.getUsername());
                statement.setString(2, admin.getFullname());
                statement.setString(3, admin.getEmail());
                statement.setString(4, admin.getPassword());

                int rowsAffected = statement.executeUpdate();

                System.out.println(rowsAffected + " row(s) affected");

                ResultSet generatedKeys = statement.getGeneratedKeys();
                if (generatedKeys.next()) {
                    admin.setAdminId(generatedKeys.getLong(1));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            // Handle the exception appropriately
        }
    }

    public ObservableList<Admin> getAllAdmin() {
        ObservableList<Admin> adminList = FXCollections.observableArrayList();
        String query = "SELECT * FROM admins";

        try(
                PreparedStatement statement = connection.prepareStatement(query);
                ResultSet resultSet = statement.executeQuery();
        ) {
            while (resultSet.next()) {
                adminList.add(mapResultSetToAdmin(resultSet));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return adminList;
    }

    // Read operation
    public Admin getAdminById(int adminId) {
        try {
            String query = "SELECT * FROM admins WHERE adminId = ?";
            try (PreparedStatement statement = connection.prepareStatement(query)) {
                statement.setInt(1, adminId);

                try (ResultSet resultSet = statement.executeQuery()) {
                    if (resultSet.next()) {
                        return mapResultSetToAdmin(resultSet);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            // Handle the exception appropriately
        }
        return null;
    }

    public Admin getAdminByUsername(String username) {
        try {
            String query = "SELECT * FROM admins WHERE username = ?";
            try (PreparedStatement statement = connection.prepareStatement(query)) {
                statement.setString(1, username);

                try (ResultSet resultSet = statement.executeQuery()) {
                    if (resultSet.next()) {
                        return mapResultSetToAdmin(resultSet);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            // Handle the exception appropriately
        }
        return null;
    }

    public Admin getAdminByEmail(String email) {
        try {
            String query = "SELECT * FROM admins WHERE email = ?";
            try (PreparedStatement statement = connection.prepareStatement(query)) {
                statement.setString(1, email);

                try (ResultSet resultSet = statement.executeQuery()) {
                    if (resultSet.next()) {
                        return mapResultSetToAdmin(resultSet);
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
    public void updateAdmin(Admin admin) {
        try {
            String query = "UPDATE admins SET username = ?, fullname = ?, email = ?, password = ? WHERE adminId = ?";
            try (PreparedStatement statement = connection.prepareStatement(query)) {
                statement.setString(1, admin.getUsername());
                statement.setString(2, admin.getFullname());
                statement.setString(3, admin.getEmail());
                statement.setString(4, admin.getPassword());
                statement.setLong(5, admin.getAdminId());

                statement.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            // Handle the exception appropriately
        }
    }

    // Delete operation
    public void deleteAdmin(int adminId) {
        try {
            String query = "DELETE FROM admins WHERE adminId = ?";
            try (PreparedStatement statement = connection.prepareStatement(query)) {
                statement.setInt(1, adminId);

                statement.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            // Handle the exception appropriately
        }
    }

    // Helper method to map ResultSet to Admin object
    private Admin mapResultSetToAdmin(ResultSet resultSet) throws SQLException {
        Admin admin = new Admin();
        admin.setAdminId(resultSet.getLong("admin_id"));
        admin.setUsername(resultSet.getString("username"));
        admin.setFullname(resultSet.getString("fullname"));
        admin.setEmail(resultSet.getString("email"));
        admin.setPassword(resultSet.getString("password"));
        return admin;
    }

    // Additional methods for listing all admins, searching, etc., can be added as needed.
}

