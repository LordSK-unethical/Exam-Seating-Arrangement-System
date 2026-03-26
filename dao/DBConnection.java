package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DBConnection Class
 * Handles database connection to MySQL
 */
public class DBConnection {
    // Database credentials - UPDATE THESE FOR YOUR SYSTEM
    private static final String URL = "jdbc:mysql://localhost:3306/exam_seating";
    private static final String USERNAME = "app_user";
    private static final String PASSWORD = "jpksucks";  // Change to your MySQL password

    private static Connection connection;

    /**
     * Get database connection
     * @return Connection object
     */
    public static Connection getConnection() {
        try {
            // Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Create connection
            connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            
            System.out.println("Database connected successfully!");
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Database connection failed!");
            e.printStackTrace();
        }
        return connection;
    }

    /**
     * Close database connection
     */
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Database connection closed.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}