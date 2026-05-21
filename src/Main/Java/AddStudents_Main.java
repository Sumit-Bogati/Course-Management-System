package Main.Java;

import java.awt.EventQueue;
import java.awt.Window;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.Font;

import Main.Java.Backend.DB_Connection;
import java.awt.Color;

public class AddStudents_Main {

    private JFrame frmAddStudents;
    private JTextField StudentNametextField;
    private JTextField StudentIdtextField;
    private JTextField StudentEmailtextField;
    private JTextField StudentCoursetextField;
    private Student_Main studentMain;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    AddStudents_Main window = new AddStudents_Main();
                    window.frmAddStudents.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the application.
     */
    public AddStudents_Main() {
        initialize();
    }
    
    public AddStudents_Main(Student_Main studentMain) {
        this.studentMain = studentMain;
        initialize();
    }


    /**
     * Initialize the contents of the frame.
     */
    private void initialize() {
        frmAddStudents = new JFrame();
        frmAddStudents.setTitle("Add Students");
        frmAddStudents.setBounds(650, 150, 450, 500);
        frmAddStudents.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frmAddStudents.getContentPane().setLayout(null);

        JPanel AddStudentsPanel = new JPanel();
        AddStudentsPanel.setBounds(10, 10, 415, 453);
        frmAddStudents.getContentPane().add(AddStudentsPanel);
        AddStudentsPanel.setLayout(null);

        JLabel AddStudentsLabel = new JLabel("ADD STUDENTS");
        AddStudentsLabel.setFont(new Font("Roboto", Font.BOLD, 25));
        AddStudentsLabel.setBounds(115, 10, 199, 38);
        AddStudentsPanel.add(AddStudentsLabel);

        JLabel StudentsNameLabel = new JLabel("Student Name");
        StudentsNameLabel.setFont(new Font("Lato", Font.BOLD, 15));
        StudentsNameLabel.setBounds(124, 81, 100, 30);
        AddStudentsPanel.add(StudentsNameLabel);

        StudentNametextField = new JTextField();
        StudentNametextField.setFont(new Font("Lato", Font.BOLD, 15));
        StudentNametextField.setBounds(124, 114, 164, 25);
        AddStudentsPanel.add(StudentNametextField);
        StudentNametextField.setColumns(10);

        JLabel StudentsIdLabel = new JLabel("Student ID");
        StudentsIdLabel.setFont(new Font("Lato", Font.BOLD, 15));
        StudentsIdLabel.setBounds(124, 144, 100, 30);
        AddStudentsPanel.add(StudentsIdLabel);

        StudentIdtextField = new JTextField();
        StudentIdtextField.setFont(new Font("Lato", Font.BOLD, 15));
        StudentIdtextField.setColumns(10);
        StudentIdtextField.setBounds(124, 179, 164, 25);
        AddStudentsPanel.add(StudentIdtextField);

        JLabel StudentsEmailLabel = new JLabel("Student Email");
        StudentsEmailLabel.setFont(new Font("Lato", Font.BOLD, 15));
        StudentsEmailLabel.setBounds(124, 214, 100, 30);
        AddStudentsPanel.add(StudentsEmailLabel);

        StudentEmailtextField = new JTextField();
        StudentEmailtextField.setFont(new Font("Lato", Font.BOLD, 15));
        StudentEmailtextField.setColumns(10);
        StudentEmailtextField.setBounds(124, 254, 164, 25);
        AddStudentsPanel.add(StudentEmailtextField);

        JButton AddButton = new JButton("ADD");
        AddButton.setForeground(new Color(240, 240, 240));
        AddButton.setBackground(new Color(10, 76, 137));
        AddButton.setFont(new Font("Lato", Font.BOLD, 15));
        AddButton.setBounds(98, 390, 90, 30);
        AddStudentsPanel.add(AddButton);

        JButton CloseButton = new JButton("CLOSE");
        CloseButton.setForeground(new Color(240, 240, 240));
        CloseButton.setBackground(new Color(10, 76, 137));
        CloseButton.setFont(new Font("Lato", Font.BOLD, 15));
        CloseButton.setBounds(245, 390, 90, 30);
        AddStudentsPanel.add(CloseButton);

        JLabel StudentsCourseLabel = new JLabel("Student Course");
        StudentsCourseLabel.setFont(new Font("Lato", Font.BOLD, 15));
        StudentsCourseLabel.setBounds(124, 285, 126, 30);
        AddStudentsPanel.add(StudentsCourseLabel);

        StudentCoursetextField = new JTextField();
        StudentCoursetextField.setFont(new Font("Lato", Font.BOLD, 15));
        StudentCoursetextField.setColumns(10);
        StudentCoursetextField.setBounds(124, 325, 164, 25);
        AddStudentsPanel.add(StudentCoursetextField);

        // ActionListener for the "ADD" button
        AddButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addStudentToDatabase();
            }
        });

        // ActionListener for the "CLOSE" button
        CloseButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                closeFrame();
            }
        });
    }
    
    private void addStudentToDatabase() {
        try {
            Connection connection = DB_Connection.getConnection();

            // Check if the entered course exists in the database
            String courseQuery = "SELECT * FROM course WHERE courseName = ?";
            try (PreparedStatement courseStatement = connection.prepareStatement(courseQuery)) {
                courseStatement.setString(1, StudentCoursetextField.getText());
                if (!courseStatement.executeQuery().next()) {
                    // Display error message if the course does not exist
                    JOptionPane.showMessageDialog(frmAddStudents, "Error: Course does not exist!", "Error", JOptionPane.ERROR_MESSAGE);
                    return; // Exit method if the course is not found
                }
            }

            // Check if the username contains a number
            String username = StudentNametextField.getText();
            if (username.matches(".*\\d.*")) {
                // Display error message if the username contains a number
                JOptionPane.showMessageDialog(frmAddStudents, "Error: Username cannot contain a number!", "Error", JOptionPane.ERROR_MESSAGE);
                return; // Exit method if the username contains a number
            }

            // Proceed with inserting the student into the database
            String query = "INSERT INTO student (username, ID, email, password, course) VALUES (?, ?, ?, 'herald123', ?)";
            try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
                preparedStatement.setString(1, username);
                preparedStatement.setString(2, StudentIdtextField.getText());
                preparedStatement.setString(3, StudentEmailtextField.getText());
                preparedStatement.setString(4, StudentCoursetextField.getText());

                preparedStatement.executeUpdate();

                // Display success message
                JOptionPane.showMessageDialog(frmAddStudents, "Student added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                closeFrame();

                // Clear input fields after adding the student
                StudentNametextField.setText("");
                StudentIdtextField.setText("");
                StudentEmailtextField.setText("");
                StudentCoursetextField.setText("");

                // Refresh the student table in the main frame
                if (studentMain != null) {
                    studentMain.fetchAndDisplayStudents("");
                }
            }

            connection.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
            // Display error message
            JOptionPane.showMessageDialog(frmAddStudents, "Error adding student. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    
    private void closeFrame() {
        frmAddStudents.dispose();
    }

    public Window getFrame() {
        return frmAddStudents;
    }
}
