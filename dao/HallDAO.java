package dao;

import model.Hall;
import dao.DBConnection;
import java.sql.*;

/**
 * HallDAO Class
 * Handles database operations for Hall
 */
public class HallDAO {

    /**
     * Save or update hall capacity
     * @param hall Hall object with capacity
     * @return true if successful
     */
    public boolean saveHall(Hall hall) {
        Connection conn = DBConnection.getConnection();
        
        // First, check if hall exists
        String checkSql = "SELECT id FROM hall LIMIT 1";
        String sql;
        
        try {
            Statement checkStmt = conn.createStatement();
            ResultSet rs = checkStmt.executeQuery(checkSql);
            
            if (rs.next()) {
                // Update existing hall
                int hallId = rs.getInt("id");
                sql = "UPDATE hall SET capacity = ? WHERE id = ?";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setInt(1, hall.getCapacity());
                ps.setInt(2, hallId);
                int result = ps.executeUpdate();
                ps.close();
                rs.close();
                checkStmt.close();
                return result > 0;
            } else {
                // Insert new hall
                sql = "INSERT INTO hall (capacity) VALUES (?)";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setInt(1, hall.getCapacity());
                int result = ps.executeUpdate();
                ps.close();
                rs.close();
                checkStmt.close();
                return result > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Get current hall capacity
     * @return Hall object or null
     */
    public Hall getHall() {
        Connection conn = DBConnection.getConnection();
        String sql = "SELECT * FROM hall LIMIT 1";
        Hall hall = null;
        
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            if (rs.next()) {
                hall = new Hall();
                hall.setId(rs.getInt("id"));
                hall.setCapacity(rs.getInt("capacity"));
            }
            
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return hall;
    }
}