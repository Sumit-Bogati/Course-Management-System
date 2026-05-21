package Main.Java;
import java.awt.EventQueue;
import java.awt.Window;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import Main.Java.Backend.DB_Connection;

import javax.swing.JOptionPane;
import java.awt.Font;
import java.awt.Color;

public class EditTeacher_Main {

    private JFrame frame;
    private JTextField teacherIdtextField;
    private JTextField textField;
    private JTextField TeacherEmailtextField;
    private Teacher_Main teacherMain;


    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    EditTeacher_Main window = new EditTeacher_Main();
                    window.frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public EditTeacher_Main() {
        initialize();
    }
    
    public EditTeacher_Main(Teacher_Main teacherMain) {
        this.teacherMain = teacherMain;
        initialize();
    }


    private void initialize() {
        frame = new JFrame();
        frame.setBounds(600, 150, 500, 500);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.getContentPane().setLayout(null);

        JPanel EditPanel = new JPanel();
        EditPanel.setBounds(10, 10, 466, 443);
        frame.getContentPane().add(EditPanel);
        EditPanel.setLayout(null);

        JLabel EditTeacherLabel = new JLabel("EDIT TEACHER");
        EditTeacherLabel.setFont(new Font("Roboto", Font.BOLD, 25));
        EditTeacherLabel.setBounds(141, 10, 200, 45);
        EditPanel.add(EditTeacherLabel);

        JLabel TeacherIDLabel = new JLabel("TEACHER ID");
        TeacherIDLabel.setFont(new Font("Lato", Font.BOLD, 15));
        TeacherIDLabel.setBounds(140, 80, 97, 25);
        EditPanel.add(TeacherIDLabel);

        teacherIdtextField = new JTextField();
        teacherIdtextField.setFont(new Font("Lato", Font.BOLD, 15));
        teacherIdtextField.setBounds(140, 109, 200, 25);
        EditPanel.add(teacherIdtextField);
        teacherIdtextField.setColumns(10);

        JLabel TeacherNameLabel = new JLabel("TEACHER NAME");
        TeacherNameLabel.setFont(new Font("Lato", Font.BOLD, 15));
        TeacherNameLabel.setBounds(140, 148, 129, 25);
        EditPanel.add(TeacherNameLabel);

        textField = new JTextField();
        textField.setFont(new Font("Lato", Font.BOLD, 15));
        textField.setColumns(10);
        textField.setBounds(140, 183, 200, 25);
        EditPanel.add(textField);

        JLabel TeacherEmailLabel = new JLabel("TEACHER EMAIL");
        TeacherEmailLabel.setFont(new Font("Lato", Font.BOLD, 15));
        TeacherEmailLabel.setBounds(140, 224, 120, 25);
        EditPanel.add(TeacherEmailLabel);

        TeacherEmailtextField = new JTextField();
        TeacherEmailtextField.setFont(new Font("Lato", Font.BOLD, 15));
        TeacherEmailtextField.setColumns(10);
        TeacherEmailtextField.setBounds(140, 259, 200, 25);
        EditPanel.add(TeacherEmailtextField);

        JButton UpdateButton = new JButton("UPDATE");
        UpdateButton.setBackground(new Color(10, 76, 137));
        UpdateButton.setForeground(new Color(255, 255, 255));
        UpdateButton.setFont(new Font("Lato", Font.BOLD, 15));
        UpdateButton.setBounds(120, 328, 117, 30);
        EditPanel.add(UpdateButton);

        JButton CloseButton = new JButton("CLOSE");
        CloseButton.setBackground(new Color(10, 76, 137));
        CloseButton.setForeground(new Color(255, 255, 255));
        CloseButton.setFont(new Font("Lato", Font.BOLD, 15));
        CloseButton.setBounds(286, 328, 117, 30);
        EditPanel.add(CloseButton);

        UpdateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                updateTeacherDetails();
            }
        });

        CloseButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Close the EditTeacher_Main window
                frame.dispose();
            }
        });
    }

    private void updateTeacherDetails() {
        try {
            Connection connection = DB_Connection.getConnection();

            String teacherId = teacherIdtextField.getText().trim();
            String newName = textField.getText().trim();
            String newEmail = TeacherEmailtextField.getText().trim();

            String query = "UPDATE teacher SET username=?, email=? WHERE ID=?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, newName);
            preparedStatement.setString(2, newEmail);
            preparedStatement.setString(3, teacherId);

            int updatedRows = preparedStatement.executeUpdate();

            if (updatedRows > 0) {
                // Successful update
                JOptionPane.showMessageDialog(null, "Teacher details updated successfully");

                // Refresh the teacher table in the Teacher_Main frame
                if (teacherMain != null) {
                    teacherMain.fetchAndDisplayTeachers("");
                }
                
                // Close the EditTeacher_Main window
                frame.dispose();
            } else {
                JOptionPane.showMessageDialog(null, "Update failed");
            }

            preparedStatement.close();
            connection.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public Window getFrame() {
        return frame;
    }
}
