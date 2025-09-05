import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Map;

/**
 * Desktop GUI version using Java Swing
 */
public class StudentGUI extends JFrame {
    private StudentManager studentManager;
    private DefaultTableModel tableModel;
    private JTable studentTable;
    private JTextField nameField, ageField, courseField, gradeField, emailField, searchField;
    private JLabel statsLabel;
    
    public StudentGUI() {
        studentManager = new StudentManager();
        initializeGUI();
        refreshTable();
        updateStatistics();
    }
    
    private void initializeGUI() {
        setTitle("🎓 Student Management System - Desktop Version");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        // Create components
        createMenuBar();
        createInputPanel();
        createTablePanel();
        createButtonPanel();
        createStatusPanel();
        
        // Set window properties
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        
        // File menu
        JMenu fileMenu = new JMenu("File");
        JMenuItem exportItem = new JMenuItem("Export Data");
        JMenuItem exitItem = new JMenuItem("Exit");
        
        exportItem.addActionListener(e -> exportData());
        exitItem.addActionListener(e -> System.exit(0));
        
        fileMenu.add(exportItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);
        
        // View menu
        JMenu viewMenu = new JMenu("View");
        JMenuItem refreshItem = new JMenuItem("Refresh");
        JMenuItem statisticsItem = new JMenuItem("Show Statistics");
        
        refreshItem.addActionListener(e -> {
            refreshTable();
            updateStatistics();
        });
        statisticsItem.addActionListener(e -> showStatistics());
        
        viewMenu.add(refreshItem);
        viewMenu.add(statisticsItem);
        
        // Help menu
        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(e -> showAbout());
        helpMenu.add(aboutItem);
        
        menuBar.add(fileMenu);
        menuBar.add(viewMenu);
        menuBar.add(helpMenu);
        
        setJMenuBar(menuBar);
    }
    
    private void createInputPanel() {
        JPanel inputPanel = new JPanel(new GridBagLayout());
        inputPanel.setBorder(BorderFactory.createTitledBorder("Student Information"));
        inputPanel.setBackground(new Color(240, 248, 255));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Input fields
        nameField = new JTextField(15);
        ageField = new JTextField(5);
        courseField = new JTextField(15);
        gradeField = new JTextField(5);
        emailField = new JTextField(15);
        
        // Labels and fields
        gbc.gridx = 0; gbc.gridy = 0;
        inputPanel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        inputPanel.add(nameField, gbc);
        
        gbc.gridx = 2; gbc.gridy = 0;
        inputPanel.add(new JLabel("Age:"), gbc);
        gbc.gridx = 3;
        inputPanel.add(ageField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        inputPanel.add(new JLabel("Course:"), gbc);
        gbc.gridx = 1;
        inputPanel.add(courseField, gbc);
        
        gbc.gridx = 2; gbc.gridy = 1;
        inputPanel.add(new JLabel("Grade:"), gbc);
        gbc.gridx = 3;
        inputPanel.add(gradeField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        inputPanel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 3;
        inputPanel.add(emailField, gbc);
        
        add(inputPanel, BorderLayout.NORTH);
    }
    
    private void createTablePanel() {
        // Table model
        String[] columnNames = {"ID", "Name", "Age", "Course", "Grade", "Letter", "Status"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table read-only
            }
        };
        
        studentTable = new JTable(tableModel);
        studentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        studentTable.setRowHeight(25);
        
        // Color coding for grades
        studentTable.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, 
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                
                if (!isSelected) {
                    String status = (String) table.getValueAt(row, 6); // Status column
                    if ("Passing".equals(status)) {
                        c.setBackground(new Color(230, 255, 230)); // Light green
                    } else {
                        c.setBackground(new Color(255, 230, 230)); // Light red
                    }
                }
                return c;
            }
        });
        
        // Table selection listener
        studentTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedStudent();
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(studentTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Students List"));
        
        // Search panel
        JPanel searchPanel = new JPanel(new FlowLayout());
        searchPanel.add(new JLabel("Search:"));
        searchField = new JTextField(20);
        searchField.addActionListener(e -> searchStudents());
        JButton searchButton = new JButton("🔍 Search");
        searchButton.addActionListener(e -> searchStudents());
        JButton clearButton = new JButton("Clear");
        clearButton.addActionListener(e -> {
            searchField.setText("");
            refreshTable();
        });
        
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(clearButton);
        
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.add(searchPanel, BorderLayout.NORTH);
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        
        add(tablePanel, BorderLayout.CENTER);
    }
    
    private void createButtonPanel() {
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBackground(new Color(245, 245, 245));
        
        JButton addButton = new JButton("➕ Add Student");
        JButton updateButton = new JButton("✏️ Update Student");
        JButton deleteButton = new JButton("🗑️ Delete Student");
        JButton clearButton = new JButton("🧹 Clear Fields");
        
        // Style buttons
        Color buttonColor = new Color(70, 130, 180);
        Font buttonFont = new Font("Arial", Font.BOLD, 12);
        
        JButton[] buttons = {addButton, updateButton, deleteButton, clearButton};
        for (JButton button : buttons) {
            button.setBackground(buttonColor);
            button.setForeground(Color.WHITE);
            button.setFont(buttonFont);
            button.setFocusPainted(false);
            button.setBorder(BorderFactory.createRaisedBorderBorder());
        }
        
        // Button actions
        addButton.addActionListener(e -> addStudent());
        updateButton.addActionListener(e -> updateStudent());
        deleteButton.addActionListener(e -> deleteStudent());
        clearButton.addActionListener(e -> clearFields());
        
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);
        
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    private void createStatusPanel() {
        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        statusPanel.setBackground(new Color(240, 240, 240));
        statusPanel.setBorder(BorderFactory.createLoweredBorderBorder());
        
        statsLabel = new JLabel("Ready");
        statusPanel.add(statsLabel);
        
        add(statusPanel, BorderLayout.PAGE_END);
    }
    
    private void addStudent() {
        try {
            String name = nameField.getText().trim();
            int age = Integer.parseInt(ageField.getText().trim());
            String course = courseField.getText().trim();
            double grade = Double.parseDouble(gradeField.getText().trim());
            String email = emailField.getText().trim();
            
            if (name.isEmpty() || course.isEmpty() || email.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (grade < 0 || grade > 100) {
                JOptionPane.showMessageDialog(this, "Grade must be between 0 and 100!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (studentManager.addStudent(name, age, course, grade, email)) {
                JOptionPane.showMessageDialog(this, "Student added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearFields();
                refreshTable();
                updateStatistics();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add student!", "Error", JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers for age and grade!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void updateStudent() {
        int selectedRow = studentTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a student to update!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            int id = (Integer) tableModel.getValueAt(selectedRow, 0);
            String name = nameField.getText().trim();
            int age = Integer.parseInt(ageField.getText().trim());
            String course = courseField.getText().trim();
            double grade = Double.parseDouble(gradeField.getText().trim());
            String email = emailField.getText().trim();
            
            if (name.isEmpty() || course.isEmpty() || email.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (studentManager.updateStudent(id, name, age, course, grade, email)) {
                JOptionPane.showMessageDialog(this, "Student updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearFields();
                refreshTable();
                updateStatistics();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update student!", "Error", JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers for age and grade!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void deleteStudent() {
        int selectedRow = studentTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a student to delete!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int id = (Integer) tableModel.getValueAt(selectedRow, 0);
        String name = (String) tableModel.getValueAt(selectedRow, 1);
        
        int result = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete " + name + "?", 
            "Confirm Delete", 
            JOptionPane.YES_NO_OPTION);
        
        if (result == JOptionPane.YES_OPTION) {
            if (studentManager.deleteStudent(id)) {
                JOptionPane.showMessageDialog(this, "Student deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearFields();
                refreshTable();
                updateStatistics();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete student!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void clearFields() {
        nameField.setText("");
        ageField.setText("");
        courseField.setText("");
        gradeField.setText("");
        emailField.setText("");
    }
    
    private void loadSelectedStudent() {
        int selectedRow = studentTable.getSelectedRow();
        if (selectedRow != -1) {
            nameField.setText((String) tableModel.getValueAt(selectedRow, 1));
            ageField.setText(tableModel.getValueAt(selectedRow, 2).toString());
            courseField.setText((String) tableModel.getValueAt(selectedRow, 3));
            gradeField.setText(tableModel.getValueAt(selectedRow, 4).toString());
            
            // Get email from student object
            int id = (Integer) tableModel.getValueAt(selectedRow, 0);
            Student student = studentManager.findStudentById(id);
            if (student != null) {
                emailField.setText(student.getEmail());
            }
        }
    }
    
    private void refreshTable() {
        tableModel.setRowCount(0);
        List<Student> students = studentManager.getAllStudents();
        for (Student student : students) {
            tableModel.addRow(student.toTableRow());
        }
    }
    
    private void searchStudents() {
        String keyword = searchField.getText().trim();
        if (keyword.isEmpty()) {
            refreshTable();
            return;
        }
        
        tableModel.setRowCount(0);
        List<Student> results = studentManager.searchStudents(keyword);
        for (Student student : results) {
            tableModel.addRow(student.toTableRow());
        }
        
        statsLabel.setText("Found " + results.size() + " students matching '" + keyword + "'");
    }
    
    private void updateStatistics() {
        Map<String, Object> stats = studentManager.getStatistics();
        int total = (Integer) stats.get("totalStudents");
        double avgGrade = (Double) stats.get("averageGrade");
        int passing = (Integer) stats.get("passingStudents");
        
        statsLabel.setText(String.format("Total: %d | Average Grade: %.1f | Passing: %d", 
            total, avgGrade, passing));
    }
    
    private void showStatistics() {
        Map<String, Object> stats = studentManager.getStatistics();
        
        StringBuilder message = new StringBuilder();
        message.append("📊 STUDENT STATISTICS\n\n");
        message.append("Total Students: ").append(stats.get("totalStudents")).append("\n");
        message.append("Average Grade: ").append(String.format("%.2f", stats.get("averageGrade"))).append("\n");
        message.append("Passing Students: ").append(stats.get("passingStudents")).append("\n");
        message.append("Failing Students: ").append(stats.get("failingStudents")).append("\n\n");
        
        message.append("Grade Distribution:\n");
        @SuppressWarnings("unchecked")
        Map<String, Long> gradeDistribution = (Map<String, Long>) stats.get("gradeDistribution");
        gradeDistribution.forEach((grade, count) -> 
            message.append("  ").append(grade).append(": ").append(count).append(" students\n"));
        
        message.append("\nCourse Distribution:\n");
        @SuppressWarnings("unchecked")
        Map<String, Long> courseDistribution = (Map<String, Long>) stats.get("courseDistribution");
        courseDistribution.forEach((course, count) -> 
            message.append("  ").append(course).append(": ").append(count).append(" students\n"));
        
        JOptionPane.showMessageDialog(this, message.toString(), "Statistics", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void exportData() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setSelectedFile(new java.io.File("students_export.txt"));
        
        if (fileChooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            // Export functionality would be implemented here
            JOptionPane.showMessageDialog(this, "Export functionality would save to: " + 
                fileChooser.getSelectedFile().getAbsolutePath(), "Export", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void showAbout() {
        String message = """
            🎓 Student Management System
            Desktop GUI Version
            
            Features:
            • Add, Update, Delete Students
            • Search and Filter
            • Statistics and Reports
            • Data Persistence
            
            Built with Java Swing
            Demonstrates GUI programming concepts
            """;
        
        JOptionPane.showMessageDialog(this, message, "About", JOptionPane.INFORMATION_MESSAGE);
    }
    
    public static void main(String[] args) {
        // Set look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeel());
        } catch (Exception e) {
            // Use default look and feel
        }
        
        SwingUtilities.invokeLater(() -> new StudentGUI());
    }
}