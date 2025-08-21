package wildanidanialnafis.uaspbo.connection;

import lombok.Getter;

import java.sql.*;

public class DatabaseConnection {

    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/uas_praktikum_pbo_gui";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "";

    private Connection connection;

    public DatabaseConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            this.connection = DriverManager.getConnection(JDBC_URL, USERNAME, PASSWORD);
            System.out.println("Berhasil");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Connection getConnection() {
        return this.connection;
    }
}
