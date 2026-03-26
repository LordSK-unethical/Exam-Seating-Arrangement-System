package view;

import controller.StudentController;
import javax.swing.*;
import java.awt.*;

/**
 * StudentForm Class
 * GUI for adding students
 */
public class StudentForm extends JFrame {
    private JTextField nameField;
    private JTextField rollNoField;
    private StudentController studentController;

    public StudentForm() {
        studentController = new StudentController();
        
        // Set up the frame
        setTitle("Add Student");
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Create components
        JLabel nameLabel = new JLabel("Name:");
        nameField = new JTextField(20);
        
        JLabel rollNoLabel = new JLabel("Roll No:");
        rollNoField = new JTextField(20);
        
        JButton saveButton = new JButton("Save");
        
        // Layout
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        panel.add(nameLabel);
        panel.add(nameField);
        panel.add(rollNoLabel);
        panel.add(rollNoField);
        panel.add(new JLabel());  // Empty cell
        panel.add(saveButton);
        
        add(panel);
        
        // Button action
        saveButton.addActionListener(e -> saveStudent());
    }

    private void saveStudent() {
        String name = nameField.getText();
        String rollNo = rollNoField.getText();
        
        if (studentController.addStudent(name, rollNo)) {
            JOptionPane.showMessageDialog(this, "Student added successfully!");
            nameField.setText("");
            rollNoField.setText("");
        } else {
            JOptionPane.showMessageDialog(this, "Failed to add student!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}