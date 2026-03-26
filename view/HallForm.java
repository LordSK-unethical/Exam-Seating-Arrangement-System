package view;

import controller.HallController;
import javax.swing.*;
import java.awt.*;

/**
 * HallForm Class
 * GUI for setting hall capacity
 */
public class HallForm extends JFrame {
    private JTextField capacityField;
    private HallController hallController;

    public HallForm() {
        hallController = new HallController();
        
        // Set up the frame
        setTitle("Set Hall Capacity");
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Create components
        JLabel capacityLabel = new JLabel("Capacity:");
        capacityField = new JTextField(20);
        
        // Load current capacity
        if (hallController.getHall() != null) {
            capacityField.setText(String.valueOf(hallController.getHall().getCapacity()));
        }
        
        JButton saveButton = new JButton("Save");
        
        // Layout
        JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        panel.add(capacityLabel);
        panel.add(capacityField);
        panel.add(new JLabel());  // Empty cell
        panel.add(saveButton);
        
        add(panel);
        
        // Button action
        saveButton.addActionListener(e -> saveCapacity());
    }

    private void saveCapacity() {
        try {
            int capacity = Integer.parseInt(capacityField.getText());
            
            if (hallController.saveHallCapacity(capacity)) {
                JOptionPane.showMessageDialog(this, "Hall capacity saved successfully!");
            } else {
                JOptionPane.showMessageDialog(this, "Failed to save capacity!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}