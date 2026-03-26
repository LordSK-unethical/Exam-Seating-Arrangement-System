import view.MainScreen;
import dao.DBConnection;
import javax.swing.SwingUtilities;

/**
 * Main Class
 * Entry point of the application
 */
public class Main {
    public static void main(String[] args) {
        // Test database connection
        System.out.println("Testing database connection...");
        DBConnection.getConnection();
        
        // Run GUI on Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            MainScreen screen = new MainScreen();
            screen.setVisible(true);
        });
    }
}