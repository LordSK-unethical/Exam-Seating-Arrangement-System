package controller;

import model.Student;
import dao.StudentDAO;
import java.util.List;

/**
 * StudentController Class
 * Handles business logic for Student operations
 */
public class StudentController {
    private StudentDAO studentDAO;

    public StudentController() {
        studentDAO = new StudentDAO();
    }

    /**
     * Add a new student
     * @param name Student name
     * @param rollNo Student roll number
     * @return true if successful
     */
    public boolean addStudent(String name, String rollNo) {
        // Validation
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Name cannot be empty!");
            return false;
        }
        if (rollNo == null || rollNo.trim().isEmpty()) {
            System.out.println("Roll number cannot be empty!");
            return false;
        }

        Student student = new Student(name.trim(), rollNo.trim());
        return studentDAO.insertStudent(student);
    }

    /**
     * Get all students
     * @return List of students
     */
    public List<Student> getAllStudents() {
        return studentDAO.getAllStudents();
    }

    /**
     * Delete a student
     * @param id Student ID
     * @return true if successful
     */
    public boolean deleteStudent(int id) {
        return studentDAO.deleteStudent(id);
    }
}