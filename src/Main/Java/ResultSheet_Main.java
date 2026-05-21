package Main.Java;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

import java.awt.Font;

import Main.Java.Backend.DB_Connection;
import java.awt.Color;

public class ResultSheet_Main {

    private JFrame frame;
    private JTextField StudentIdtextField;
    private JTable resultTable;
    private JLabel displayStudentNameLabel;
    private JLabel displayStudentCourseLabel;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    ResultSheet_Main window = new ResultSheet_Main();
                    window.frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the application.
     */
    public ResultSheet_Main() {
        initialize();
    }

    /**
     * Initialize the contents of the frame.
     */
    private void initialize() {
        frame = new JFrame();
        frame.setBounds(500, 130, 800, 600);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.getContentPane().setLayout(null);

        JPanel ViewResultPanel = new JPanel();
        ViewResultPanel.setBounds(10, 20, 766, 533);
        frame.getContentPane().add(ViewResultPanel);
        ViewResultPanel.setLayout(null);

        JLabel StudentResultLabel = new JLabel("STUDENT RESULT");
        StudentResultLabel.setFont(new Font("Roboto", Font.BOLD, 25));
        StudentResultLabel.setBounds(10, 10, 245, 37);
        ViewResultPanel.add(StudentResultLabel);

        JLabel StudentNameLabel = new JLabel("STUDENT NAME :");
        StudentNameLabel.setFont(new Font("Lato", Font.BOLD, 15));
        StudentNameLabel.setBounds(10, 57, 130, 30);
        ViewResultPanel.add(StudentNameLabel);

        displayStudentNameLabel = new JLabel("");
        displayStudentNameLabel.setFont(new Font("Lato", Font.BOLD, 15));
        displayStudentNameLabel.setBounds(141, 57, 156, 30);
        ViewResultPanel.add(displayStudentNameLabel);

        JLabel StudentCourseLabel = new JLabel("COURSE :");
        StudentCourseLabel.setFont(new Font("Lato", Font.BOLD, 15));
        StudentCourseLabel.setBounds(10, 109, 130, 30);
        ViewResultPanel.add(StudentCourseLabel);

        displayStudentCourseLabel = new JLabel("");
        displayStudentCourseLabel.setFont(new Font("Lato", Font.BOLD, 15));
        displayStudentCourseLabel.setBounds(99, 109, 156, 30);
        ViewResultPanel.add(displayStudentCourseLabel);

        JLabel StudentIdLabel = new JLabel("ENTER STUDENT ID");
        StudentIdLabel.setFont(new Font("Lato", Font.BOLD, 15));
        StudentIdLabel.setBounds(408, 57, 155, 30);
        ViewResultPanel.add(StudentIdLabel);

        StudentIdtextField = new JTextField();
        StudentIdtextField.setFont(new Font("Lato", Font.BOLD, 15));
        StudentIdtextField.setBounds(408, 96, 172, 28);
        ViewResultPanel.add(StudentIdtextField);
        StudentIdtextField.setColumns(10);

        // Create the result table
        resultTable = new JTable();
        resultTable.setBounds(10, 160, 746, 362);

        // Create a scroll pane for the table
        JScrollPane scrollPane = new JScrollPane(resultTable);
        scrollPane.setBounds(10, 160, 746, 362);
        ViewResultPanel.add(scrollPane);

        // Add a button to fetch and display results
        JButton btnSearchResults = new JButton("SEARCH");
        btnSearchResults.setForeground(new Color(255, 255, 255));
        btnSearchResults.setBackground(new Color(10, 76, 137));
        btnSearchResults.setFont(new Font("Lato", Font.BOLD, 15));
        btnSearchResults.setBounds(614, 94, 117, 28);
        ViewResultPanel.add(btnSearchResults);
        btnSearchResults.setFocusable(false);

        // ActionListener for the "SEARCH" button
        btnSearchResults.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                fetchAndDisplayResults();
            }
        });
    }

    private void fetchAndDisplayResults() {
        String studentId = StudentIdtextField.getText().trim();

        // Clear previous data from the table
        DefaultTableModel model = new DefaultTableModel();
        resultTable.setModel(model);

        try {
            Connection connection = DB_Connection.getConnection();

            // Check if the student exists in the student table
            String checkStudentQuery = "SELECT * FROM student WHERE ID = ?";
            try (PreparedStatement checkStudentStatement = connection.prepareStatement(checkStudentQuery)) {
                checkStudentStatement.setString(1, studentId);
                ResultSet checkStudentResult = checkStudentStatement.executeQuery();

                if (!checkStudentResult.next()) {
                    // If the student does not exist, display a message and return
                    displayStudentNameLabel.setText("");
                    displayStudentCourseLabel.setText("");
                    JOptionPane.showMessageDialog(frame, "Student does not exist", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            // Retrieve student information
            String studentQuery = "SELECT username, course FROM student WHERE ID = ?";
            try (PreparedStatement studentStatement = connection.prepareStatement(studentQuery)) {
                studentStatement.setString(1, studentId);
                ResultSet studentResult = studentStatement.executeQuery();

                if (studentResult.next()) {
                    String studentName = studentResult.getString("username");
                    String course = studentResult.getString("course");

                    // Display student information
                    displayStudentNameLabel.setText(studentName);
                    displayStudentCourseLabel.setText(course);
                }
            }

            // Retrieve result information
            String resultQuery = "SELECT ModuleName, Grade, Percentage FROM result WHERE StudentId = ?";
            try (PreparedStatement resultStatement = connection.prepareStatement(resultQuery)) {
                resultStatement.setString(1, studentId);
                ResultSet resultResultSet = resultStatement.executeQuery();

                // Populate the table with result information
                DefaultTableModel modelResult = new DefaultTableModel();
                resultTable.setModel(modelResult);
                
                resultTable.setFont(new Font("Lato", Font.PLAIN, 12));

                modelResult.addColumn("Student ID");
                modelResult.addColumn("Student Name");
                modelResult.addColumn("Module Name");
                modelResult.addColumn("Grade");
                modelResult.addColumn("Percentage");
                modelResult.addColumn("Result"); 
                
                JTableHeader header = resultTable.getTableHeader();
                header.setFont(new Font("Lato", Font.BOLD, 15)); 

                if (!resultResultSet.next()) {
                    // If no result is available, display a message
                    JOptionPane.showMessageDialog(frame, "Result Unavailable", "Information", JOptionPane.INFORMATION_MESSAGE);
                    return;
                }

                do {
                    String moduleName = resultResultSet.getString("ModuleName");
                    String grade = resultResultSet.getString("Grade");
                    String percentage = resultResultSet.getString("Percentage");

                    // Retrieve student name and ID for each row
                    String studentName = displayStudentNameLabel.getText();
                    String studentID = studentId;

                    // Determine Pass/Fail based on percentage
                    String result = (Double.parseDouble(percentage) < 40) ? "Fail" : "Pass";

                    modelResult.addRow(new Object[]{studentID, studentName, moduleName, grade, percentage, result});
                } while (resultResultSet.next());
            }

            connection.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }


    public JFrame getFrame() {
        return frame;
    }
}
