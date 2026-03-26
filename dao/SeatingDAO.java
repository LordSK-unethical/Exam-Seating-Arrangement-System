package dao;

import model.Seating;
import model.Student;
import model.Hall;
import dao.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * SeatingDAO Class
 * Handles database operations for Seating arrangement
 */
public class SeatingDAO {

    /**
     * Generate seating arrangement
     * Assigns seat numbers to students based on hall capacity
     * @return true if successful
     */
    public boolean generateSeating() {
        Connection conn = DBConnection.getConnection();
        
        try {
            // Clear existing seating
            Statement clearStmt = conn.createStatement();
            clearStmt.executeUpdate("DELETE FROM seating");
            clearStmt.close();
            
            // Get hall capacity
            HallDAO hallDAO = new HallDAO();
            Hall hall = hallDAO.getHall();
            
            if (hall == null) {
                System.out.println("Hall capacity not set!");
                return false;
            }
            
            int capacity = hall.getCapacity();
            
            // Get all students
            StudentDAO studentDAO = new StudentDAO();
            List<Student> students = studentDAO.getAllStudents();
            
            // Assign seats sequentially up to capacity
            String sql = "INSERT INTO seating (student_id, seat_no) VALUES (?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            
            int seatNo = 1;
            for (Student student : students) {
                if (seatNo > capacity) {
                    break;  // Stop when capacity is reached
                }
                ps.setInt(1, student.getId());
                ps.setInt(2, seatNo);
                ps.executeUpdate();
                seatNo++;
            }
            
            ps.close();
            System.out.println("Seating arrangement generated successfully!");
            return true;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Get seating list with student details
     * @return List of Seating objects with student info
     */
    public List<Seating> getSeatingList() {
        List<Seating> seatingList = new ArrayList<>();
        Connection conn = DBConnection.getConnection();
        
        String sql = "SELECT s.id, s.student_id, s.seat_no, " +
                     "st.name, st.roll_no " +
                     "FROM seating s " +
                     "JOIN students st ON s.student_id = st.id " +
                     "ORDER BY s.seat_no";
        
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                Seating seating = new Seating();
                seating.setId(rs.getInt("id"));
                seating.setStudentId(rs.getInt("student_id"));
                seating.setSeatNo(rs.getInt("seat_no"));
                seating.setStudentName(rs.getString("name"));
                seating.setStudentRollNo(rs.getString("roll_no"));
                seatingList.add(seating);
            }
            
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return seatingList;
    }
}