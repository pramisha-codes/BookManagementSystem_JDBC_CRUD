
package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnect {

    // Database connection details
    private static final String URL =
            "jdbc:oracle:thin:@localhost:1521:xe";

    private static final String USER = "bca";

private static final String PASSWORD = System.getenv("DB_PASSWORD");

    // Method to establish database connection
    public static Connection getConnection() {

        Connection con = null;

        try {
            con = DriverManager.getConnection(
                    URL, USER, PASSWORD);

            System.out.println("Database connected successfully!");

        } catch (SQLException e) {

            System.out.println("Database connection failed!");
            e.printStackTrace();
        }

        return con;
    }
}
