package view;

import controller.SeatingController;
import controller.HallController;
import model.Seating;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * MainScreen Class
 * Main window with menu buttons
 */
public class MainScreen extends JFrame {
    private SeatingController seatingController;
    private HallController hallController;
    private JTable seatingTable;
    private DefaultTableModel tableModel;

    public MainScreen() {
        seatingController = new SeatingController();
        hallController = new HallController();
        
        // Set up the frame
        setTitle("Exam Seating Arrangement System");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Create menu bar
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Menu");
        
        JMenuItem addStudentItem = new JMenuItem("Add Student");
        JMenuItem setCapacityItem = new JMenuItem("Set Hall Capacity");
        JMenuItem generateSeatingItem = new JMenuItem("Generate Seating");
        JMenuItem viewSeatingItem = new JMenuItem("View Seating");
        
        menu.add(addStudentItem);
        menu.add(setCapacityItem);
        menu.addSeparator();
        menu.add(generateSeatingItem);
        menu.add(viewSeatingItem);
        
        menuBar.add(menu);
        setJMenuBar(menuBar);
        
        // Create main panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Header label
        JLabel headerLabel = new JLabel("Exam Seating Arrangement", JLabel.CENTER);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 20));
        mainPanel.add(headerLabel, BorderLayout.NORTH);
        
        // Table for seating list
        String[] columns = {"Seat No", "Roll No", "Name"};
        tableModel = new DefaultTableModel(columns, 0);
        seatingTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(seatingTable);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Button panel at bottom
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        JButton generateButton = new JButton("Generate Seating");
        JButton viewButton = new JButton("View Seating List");
        JButton clearButton = new JButton("Clear");
        
        buttonPanel.add(generateButton);
        buttonPanel.add(viewButton);
        buttonPanel.add(clearButton);
        
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
        
        // Button actions
        addStudentItem.addActionListener(e -> openStudentForm());
        setCapacityItem.addActionListener(e -> openHallForm());
        generateSeatingItem.addActionListener(e -> generateSeating());
        viewSeatingItem.addActionListener(e -> viewSeatingList());
        
        generateButton.addActionListener(e -> generateSeating());
        viewButton.addActionListener(e -> viewSeatingList());
        clearButton.addActionListener(e -> clearTable());
    }

    private void openStudentForm() {
        StudentForm form = new StudentForm();
        form.setVisible(true);
    }

    private void openHallForm() {
        HallForm form = new HallForm();
        form.setVisible(true);
    }

    private void generateSeating() {
        // Check if hall capacity is set
        if (hallController.getHall() == null) {
            JOptionPane.showMessageDialog(this, "Please set hall capacity first!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (seatingController.generateSeating()) {
            JOptionPane.showMessageDialog(this, "Seating arrangement generated!");
            viewSeatingList();  // Auto refresh
        } else {
            JOptionPane.showMessageDialog(this, "Failed to generate seating!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void viewSeatingList() {
        clearTable();
        List<Seating> seatingList = seatingController.getSeatingList();
        
        if (seatingList.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No seating arrangement found. Generate seating first!", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        for (Seating s : seatingList) {
            Object[] row = {s.getSeatNo(), s.getStudentRollNo(), s.getStudentName()};
            tableModel.addRow(row);
        }
    }

    private void clearTable() {
        tableModel.setRowCount(0);
    }
}