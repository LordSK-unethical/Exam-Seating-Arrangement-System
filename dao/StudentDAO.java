package dao;

import model.Student;
import dao.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * StudentDAO Class
 * Handles database operations for Student
 */
public class StudentDAO {

    /**
     * Insert a new student into database
     * @param student Student object to insert
     * @return true if successful, false otherwise
     */
    public boolean insertStudent(Student student) {
        Connection conn = DBConnection.getConnection();
        String sql = "INSERT INTO students (name, roll_no) VALUES (?, ?)";
        
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, student.getName());
            ps.setString(2, student.getRollNo());
            
            int result = ps.executeUpdate();
            ps.close();
            return result > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Get all students from database
     * @return List of Student objects
     */
    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        Connection conn = DBConnection.getConnection();
        String sql = "SELECT * FROM students ORDER BY id";
        
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                Student s = new Student();
                s.setId(rs.getInt("id"));
                s.setName(rs.getString("name"));
                s.setRollNo(rs.getString("roll_no"));
                students.add(s);
            }
            
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return students;
    }

    /**
     * Delete a student by ID
     * @param id Student ID to delete
     * @return true if successful
     */
    public boolean deleteStudent(int id) {
        Connection conn = DBConnection.getConnection();
        String sql = "DELETE FROM students WHERE id = ?";
        
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            int result = ps.executeUpdate();
            ps.close();
            return result > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}