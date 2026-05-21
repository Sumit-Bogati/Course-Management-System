package Main.Java;

import java.awt.EventQueue;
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

public class AddTeacher_Main {

    private JFrame frmAddTeacher;
    private JTextField AddTeachertextField;
    private JTextField TeacherEmailtextField;
    private JTextField TeacherIDtextField;
    private Teacher_Main teacherMain;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    AddTeacher_Main window = new AddTeacher_Main();
                    window.frmAddTeacher.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the application.
     */
    public AddTeacher_Main() {
        initialize();
    }
    
    public AddTeacher_Main(Teacher_Main teacherMain) {
        this.teacherMain = teacherMain;
        initialize();
    }


    /**
     * Initialize the contents of the frame.
     */
    private void initialize() {
        frmAddTeacher = new JFrame();
        frmAddTeacher.setTitle("ADD TEACHER");
        frmAddTeacher.setBounds(650, 150, 450, 500);
        frmAddTeacher.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frmAddTeacher.getContentPane().setLayout(null);

        JPanel AddTeacherpanel = new JPanel();
        AddTeacherpanel.setBounds(10, 10, 416, 443);
        frmAddTeacher.getContentPane().add(AddTeacherpanel);
        AddTeacherpanel.setLayout(null);

        JLabel AddTeacherLabel = new JLabel("ADD TEACHER");
        AddTeacherLabel.setFont(new Font("Roboto", Font.BOLD, 25));
        AddTeacherLabel.setBounds(116, 23, 185, 38);
        AddTeacherpanel.add(AddTeacherLabel);

        JLabel TeacherNameLabel = new JLabel("Teacher Name");
        TeacherNameLabel.setFont(new Font("Lato", Font.BOLD, 15));
        TeacherNameLabel.setBounds(130, 94, 100, 28);
        AddTeacherpanel.add(TeacherNameLabel);

        AddTeachertextField = new JTextField();
        AddTeachertextField.setFont(new Font("Lato", Font.BOLD, 15));
        AddTeachertextField.setBounds(130, 132, 154, 28);
        AddTeacherpanel.add(AddTeachertextField);
        AddTeachertextField.setColumns(10);

        JLabel TeacherEmailLabel = new JLabel("Teacher Email");
        TeacherEmailLabel.setFont(new Font("Lato", Font.BOLD, 15));
        TeacherEmailLabel.setBounds(130, 175, 100, 28);
        AddTeacherpanel.add(TeacherEmailLabel);

        TeacherEmailtextField = new JTextField();
        TeacherEmailtextField.setFont(new Font("Lato", Font.BOLD, 15));
        TeacherEmailtextField.setColumns(10);
        TeacherEmailtextField.setBounds(130, 213, 154, 28);
        AddTeacherpanel.add(TeacherEmailtextField);

        JLabel TeacherIdLabel = new JLabel("Teacher ID");
        TeacherIdLabel.setFont(new Font("Lato", Font.BOLD, 15));
        TeacherIdLabel.setBounds(130, 251, 100, 28);
        AddTeacherpanel.add(TeacherIdLabel);

        TeacherIDtextField = new JTextField();
        TeacherIDtextField.setFont(new Font("Lato", Font.BOLD, 15));
        TeacherIDtextField.setColumns(10);
        TeacherIDtextField.setBounds(130, 289, 154, 28);
        AddTeacherpanel.add(TeacherIDtextField);

        JButton AddButton = new JButton("ADD");
        AddButton.setForeground(new Color(240, 240, 240));
        AddButton.setBackground(new Color(10, 76, 137));
        AddButton.setFont(new Font("Lato", Font.BOLD, 15));
        AddButton.setBounds(99, 342, 100, 30);
        AddTeacherpanel.add(AddButton);

        JButton CloseButton = new JButton("CLOSE");
        CloseButton.setForeground(new Color(240, 240, 240));
        CloseButton.setBackground(new Color(10, 76, 137));
        CloseButton.setFont(new Font("Lato", Font.BOLD, 15));
        CloseButton.setBounds(250, 342, 100, 30);
        AddTeacherpanel.add(CloseButton);

        // ActionListener for the "ADD" button
        AddButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    if (addTeacherToDatabase()) {
                        // Refresh the table in the Teacher_Main frame
                        teacherMain.fetchAndDisplayTeachers("");

                        JOptionPane.showMessageDialog(frmAddTeacher, "Teacher added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                        frmAddTeacher.dispose(); // Close the frame
                    } else {
                        JOptionPane.showMessageDialog(frmAddTeacher, "Failed to add teacher.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (SQLException ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(frmAddTeacher, "Error adding teacher to the database.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });


        // ActionListener for the "CLOSE" button
        CloseButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frmAddTeacher.dispose(); // Close the frame
            }
        });
    }

    //method to add teacher to database
    private boolean addTeacherToDatabase() throws SQLException {
        String username = AddTeachertextField.getText();
        String email = TeacherEmailtextField.getText();
        String id = TeacherIDtextField.getText();
        String password = "teacher123"; // Default password

        Connection connection = null;
        PreparedStatement preparedStatement = null;

        try {
            connection = DB_Connection.getConnection();

            String query = "INSERT INTO teacher (ID, username, email, password) VALUES (?, ?, ?, ?)";
            preparedStatement = connection.prepareStatement(query);

            preparedStatement.setString(1, id);
            preparedStatement.setString(2, username);
            preparedStatement.setString(3, email);
            preparedStatement.setString(4, password);

            int rowsAffected = preparedStatement.executeUpdate();

            return rowsAffected > 0;

        } finally {
            if (preparedStatement != null) {
                preparedStatement.close();
            }
            if (connection != null) {
                connection.close();
            }
        }
    }
    public JFrame getFrame() {
        return frmAddTeacher;
    }
}
