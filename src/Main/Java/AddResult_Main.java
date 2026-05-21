package Main.Java;

import java.awt.EventQueue;
import java.awt.Window;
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
import javax.swing.JTextField;
import javax.swing.JOptionPane;
import java.awt.Font;

import Main.Java.Backend.DB_Connection;
import java.awt.Color;

public class AddResult_Main {

    private JFrame frame;
    private JTextField StudentIdtextField;
    private JTextField StudentNametextField;
    private JTextField ModuleNametextField;
    private JTextField TotalPercentagetextField;
    private JTextField GradetextField;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    AddResult_Main window = new AddResult_Main();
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
    public AddResult_Main() {
        initialize();
    }

    /**
     * Initialize the contents of the frame.
     */
    private void initialize() {
        frame = new JFrame();
        frame.setBounds(600, 130, 600, 500);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.getContentPane().setLayout(null);

        JPanel AddResultPanel = new JPanel();
        AddResultPanel.setBackground(new Color(230, 230, 230));
        AddResultPanel.setBounds(10, 10, 566, 443);
        frame.getContentPane().add(AddResultPanel);
        AddResultPanel.setLayout(null);

        JLabel AddResultLabel = new JLabel("ADD STUDENTS RESULT");
        AddResultLabel.setFont(new Font("Roboto", Font.BOLD, 25));
        AddResultLabel.setBounds(150, 22, 289, 31);
        AddResultPanel.add(AddResultLabel);

        JLabel StudentIdLabel = new JLabel("STUDENT ID");
        StudentIdLabel.setFont(new Font("Lato", Font.BOLD, 15));
        StudentIdLabel.setBounds(10, 91, 100, 30);
        AddResultPanel.add(StudentIdLabel);

        StudentIdtextField = new JTextField();
        StudentIdtextField.setFont(new Font("Lato", Font.BOLD, 15));
        StudentIdtextField.setBounds(10, 131, 215, 31);
        AddResultPanel.add(StudentIdtextField);
        StudentIdtextField.setColumns(10);

        JLabel StudentNameLabel = new JLabel("STUDENT NAME");
        StudentNameLabel.setFont(new Font("Lato", Font.BOLD, 15));
        StudentNameLabel.setBounds(10, 172, 123, 30);
        AddResultPanel.add(StudentNameLabel);

        StudentNametextField = new JTextField();
        StudentNametextField.setFont(new Font("Lato", Font.BOLD, 15));
        StudentNametextField.setColumns(10);
        StudentNametextField.setBounds(10, 212, 215, 31);
        AddResultPanel.add(StudentNametextField);

        JLabel ModuleNameLabel = new JLabel("MODULE NAME");
        ModuleNameLabel.setFont(new Font("Lato", Font.BOLD, 15));
        ModuleNameLabel.setBounds(10, 253, 123, 30);
        AddResultPanel.add(ModuleNameLabel);

        ModuleNametextField = new JTextField();
        ModuleNametextField.setFont(new Font("Lato", Font.BOLD, 15));
        ModuleNametextField.setColumns(10);
        ModuleNametextField.setBounds(10, 293, 215, 31);
        AddResultPanel.add(ModuleNametextField);

        JLabel TotalPercentageLabel = new JLabel("ENTER PERCENTAGE");
        TotalPercentageLabel.setFont(new Font("Lato", Font.BOLD, 15));
        TotalPercentageLabel.setBounds(330, 91, 152, 30);
        AddResultPanel.add(TotalPercentageLabel);

        TotalPercentagetextField = new JTextField();
        TotalPercentagetextField.setFont(new Font("Lato", Font.PLAIN, 15));
        TotalPercentagetextField.setColumns(10);
        TotalPercentagetextField.setBounds(330, 131, 215, 31);
        AddResultPanel.add(TotalPercentagetextField);

        JLabel GradeLabel = new JLabel("ENTER GRADE");
        GradeLabel.setFont(new Font("Lato", Font.BOLD, 15));
        GradeLabel.setBounds(330, 172, 131, 30);
        AddResultPanel.add(GradeLabel);

        GradetextField = new JTextField();
        GradetextField.setFont(new Font("Lato", Font.BOLD, 15));
        GradetextField.setColumns(10);
        GradetextField.setBounds(330, 212, 215, 31);
        AddResultPanel.add(GradetextField);

        JButton AddResultButton = new JButton("ADD RESULT");
        AddResultButton.setForeground(new Color(240, 240, 240));
        AddResultButton.setBackground(new Color(10, 76, 137));
        AddResultButton.setFont(new Font("Lato", Font.BOLD, 15));
        AddResultButton.setBounds(101, 369, 140, 30);
        AddResultPanel.add(AddResultButton);

        JButton CloseButton = new JButton("CLOSE");
        CloseButton.setForeground(new Color(240, 240, 240));
        CloseButton.setBackground(new Color(10, 76, 137));
        CloseButton.setFont(new Font("Lato", Font.BOLD, 15));
        CloseButton.setBounds(330, 369, 142, 31);
        AddResultPanel.add(CloseButton);

        // ActionListener for the "ADD RESULT" button
        AddResultButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (addResultToDatabase()) {
                    JOptionPane.showMessageDialog(frame, "Result added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    frame.dispose(); // Close the frame
                } else {
                    JOptionPane.showMessageDialog(frame, "Error adding result. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // ActionListener for the "CLOSE" button
        CloseButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.dispose(); // Close the frame
            }
        });
    }

    private boolean addResultToDatabase() {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = DB_Connection.getConnection();

            // Check if the provided module exists
            if (!doesModuleExist(connection, ModuleNametextField.getText())) {
                JOptionPane.showMessageDialog(frame, "Module does not exist. Please enter a valid module name.", "Error", JOptionPane.ERROR_MESSAGE);
                return false;
            }

            // Check if the provided student ID and name match any record in the student table
            if (!doesStudentExist(connection, StudentIdtextField.getText(), StudentNametextField.getText())) {
                JOptionPane.showMessageDialog(frame, "Student does not exist. Please enter a valid Student ID and Name.", "Error", JOptionPane.ERROR_MESSAGE);
                return false;
            }

            // Get the course of the student
            String studentCourse = getStudentCourse(connection, StudentIdtextField.getText());

            // Get the course of the module
            String moduleCourse = getModuleCourse(connection, ModuleNametextField.getText());

            // Compare the courses
            if (!studentCourse.equals(moduleCourse)) {
                JOptionPane.showMessageDialog(frame, "Module does not belong to the same course as the student.", "Error", JOptionPane.ERROR_MESSAGE);
                return false;
            }

            // Insert result into the result table
            String query = "INSERT INTO result (StudentId, StudentName, Modulename, Percentage, Grade) VALUES (?, ?, ?, ?, ?)";
            preparedStatement = connection.prepareStatement(query);

            preparedStatement.setString(1, StudentIdtextField.getText());
            preparedStatement.setString(2, StudentNametextField.getText());
            preparedStatement.setString(3, ModuleNametextField.getText());
            preparedStatement.setString(4, TotalPercentagetextField.getText());
            preparedStatement.setString(5, GradetextField.getText());

            int rowsAffected = preparedStatement.executeUpdate();

            return rowsAffected > 0;

        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        } finally {
            try {
                if (preparedStatement != null) {
                    preparedStatement.close();
                }
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }
    
    // Method to get the course of a student
    private String getStudentCourse(Connection connection, String studentId) throws SQLException {
        String query = "SELECT course FROM student WHERE ID = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setString(1, studentId);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                return resultSet.getString("course");
            } else {
                return null;
            }
        }
    }

    // Method to get the course of a module
    private String getModuleCourse(Connection connection, String moduleName) throws SQLException {
        String query = "SELECT courseName FROM course WHERE ID = (SELECT CourseID FROM module WHERE module1 = ? OR module2 = ? OR module3 = ?)";
        try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setString(1, moduleName);
            preparedStatement.setString(2, moduleName);
            preparedStatement.setString(3, moduleName);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                return resultSet.getString("courseName");
            } else {
                return null;
            }
        }
    }

    // Method to check if a module exists
    private boolean doesModuleExist(Connection connection, String moduleName) throws SQLException {
        String query = "SELECT * FROM module WHERE module1 = ? OR module2 = ? OR module3 = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setString(1, moduleName);
            preparedStatement.setString(2, moduleName);
            preparedStatement.setString(3, moduleName);
            ResultSet resultSet = preparedStatement.executeQuery();

            return resultSet.next();
        }
    }

    // Method to check if a student exists
    private boolean doesStudentExist(Connection connection, String studentId, String studentName) throws SQLException {
        String query = "SELECT * FROM student WHERE ID = ? AND username = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setString(1, studentId);
            preparedStatement.setString(2, studentName);
            ResultSet resultSet = preparedStatement.executeQuery();

            return resultSet.next();
        }
    }

    public JFrame getFrame() {
        return frame;
    }
}
