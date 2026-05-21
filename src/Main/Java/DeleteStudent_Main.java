package Main.Java;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import Main.Java.Backend.DB_Connection;
import java.awt.Color;

public class DeleteStudent_Main {

    private JFrame frmDeleteStudent;
    private JTextField StudentIdtextField;
    private Student_Main studentMain;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    DeleteStudent_Main window = new DeleteStudent_Main();
                    window.frmDeleteStudent.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the application.
     */
    public DeleteStudent_Main() {
        initialize();
    }
    
    public DeleteStudent_Main(Student_Main studentMain) {
        this.studentMain = studentMain;
        initialize();
    }


    /**
     * Initialize the contents of the frame.
     */
    private void initialize() {
        frmDeleteStudent = new JFrame();
        frmDeleteStudent.setTitle("Delete Student");
        frmDeleteStudent.setBounds(650, 200, 450, 400);
        frmDeleteStudent.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frmDeleteStudent.getContentPane().setLayout(null);

        JPanel DeleteStudentPanel = new JPanel();
        DeleteStudentPanel.setBounds(10, 10, 416, 343);
        frmDeleteStudent.getContentPane().add(DeleteStudentPanel);
        DeleteStudentPanel.setLayout(null);

        JLabel DeleteStudentLabel = new JLabel("DELETE STUDENT");
        DeleteStudentLabel.setFont(new Font("Lato", Font.BOLD, 25));
        DeleteStudentLabel.setBounds(112, 10, 222, 35);
        DeleteStudentPanel.add(DeleteStudentLabel);

        JLabel StudentIdLabel = new JLabel("STUDENT ID");
        StudentIdLabel.setFont(new Font("Lato", Font.BOLD, 15));
        StudentIdLabel.setBounds(120, 86, 88, 29);
        DeleteStudentPanel.add(StudentIdLabel);

        StudentIdtextField = new JTextField();
        StudentIdtextField.setFont(new Font("Lato", Font.BOLD, 15));
        StudentIdtextField.setBounds(119, 124, 181, 29);
        DeleteStudentPanel.add(StudentIdtextField);
        StudentIdtextField.setColumns(10);

        JButton DeleteButton = new JButton("DELETE");
        DeleteButton.setForeground(new Color(255, 255, 255));
        DeleteButton.setBackground(new Color(10, 76, 137));
        DeleteButton.setFont(new Font("Lato", Font.BOLD, 15));
        DeleteButton.setBounds(94, 216, 102, 30);
        DeleteStudentPanel.add(DeleteButton);

        // ActionListener for the "DELETE" button
        DeleteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Call a method to delete the student
                if (deleteStudentFromDatabase()) {
                    // If delete is successful, refresh the student table in the main frame
                    if (studentMain != null) {
                        studentMain.fetchAndDisplayStudents("");
                    }
                }
            }
        });

        JButton CloseButton = new JButton("CLOSE");
        CloseButton.setForeground(new Color(255, 255, 255));
        CloseButton.setBackground(new Color(10, 76, 137));
        CloseButton.setFont(new Font("Lato", Font.BOLD, 15));
        CloseButton.setBounds(251, 216, 102, 30);
        DeleteStudentPanel.add(CloseButton);

        // ActionListener for the "CLOSE" button
        CloseButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Call a method to close the frame
                closeFrame();
            }
        });
    }

    public JFrame getFrame() {
        return frmDeleteStudent;
    }

    public void setStudentMain(Student_Main studentMain) {
        this.studentMain = studentMain;
    }

    private boolean deleteStudentFromDatabase() {
        try {
            Connection connection = DB_Connection.getConnection();

            String query = "DELETE FROM Student WHERE ID = ?";

            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, Integer.parseInt(StudentIdtextField.getText()));

            int rowsDeleted = preparedStatement.executeUpdate();

            if (rowsDeleted > 0) {
                // Student deleted successfully
                JOptionPane.showMessageDialog(frmDeleteStudent, "Student deleted successfully.", "Deletion Success", JOptionPane.INFORMATION_MESSAGE);
                System.out.println("Student deleted successfully.");
                closeFrame();
                preparedStatement.close();
                connection.close();
                return true;
            } else {
                // No rows were deleted, the student may not exist
                JOptionPane.showMessageDialog(frmDeleteStudent, "Student not found or deletion failed.", "Deletion Failure", JOptionPane.ERROR_MESSAGE);
                System.out.println("Student not found or deletion failed.");
                preparedStatement.close();
                connection.close();
                return false;
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    private void closeFrame() {
        frmDeleteStudent.dispose();
    }
}
