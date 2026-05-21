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

public class DeleteTeacher_Main {

    private JFrame frame;
    private JTextField TeacherIDtextField;
    private Teacher_Main teacherMain;


    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    DeleteTeacher_Main window = new DeleteTeacher_Main();
                    window.frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public DeleteTeacher_Main() {
        initialize();
    }
    
    public DeleteTeacher_Main(Teacher_Main teacherMain) {
        this.teacherMain = teacherMain;
        initialize();
    }

    private void initialize() {
        frame = new JFrame();
        frame.setBounds(600, 200, 400, 400);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.getContentPane().setLayout(null);

        JPanel DeleteTeacherPanel = new JPanel();
        DeleteTeacherPanel.setBounds(10, 10, 366, 343);
        frame.getContentPane().add(DeleteTeacherPanel);
        DeleteTeacherPanel.setLayout(null);

        JLabel DeleteTeacherLabel = new JLabel("DELETE TEACHER");
        DeleteTeacherLabel.setFont(new Font("Roboto", Font.BOLD, 25));
        DeleteTeacherLabel.setBounds(83, 21, 215, 39);
        DeleteTeacherPanel.add(DeleteTeacherLabel);

        JLabel TeacherIDLabel = new JLabel("TEACHER ID");
        TeacherIDLabel.setFont(new Font("Lato", Font.BOLD, 15));
        TeacherIDLabel.setBounds(94, 80, 102, 33);
        DeleteTeacherPanel.add(TeacherIDLabel);

        TeacherIDtextField = new JTextField();
        TeacherIDtextField.setFont(new Font("Lato", Font.BOLD, 15));
        TeacherIDtextField.setBounds(94, 123, 200, 25);
        DeleteTeacherPanel.add(TeacherIDtextField);
        TeacherIDtextField.setColumns(10);

        JButton DeleteButton = new JButton("DELETE");
        DeleteButton.setForeground(new Color(255, 255, 255));
        DeleteButton.setBackground(new Color(10, 76, 137));
        DeleteButton.setFont(new Font("Lato", Font.BOLD, 15));
        DeleteButton.setBounds(71, 212, 96, 25);
        DeleteTeacherPanel.add(DeleteButton);

        JButton CloseButton = new JButton("CLOSE");
        CloseButton.setForeground(new Color(255, 255, 255));
        CloseButton.setBackground(new Color(10, 76, 137));
        CloseButton.setFont(new Font("Lato", Font.BOLD, 15));
        CloseButton.setBounds(210, 212, 96, 25);
        DeleteTeacherPanel.add(CloseButton);

        DeleteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                deleteTeacher();
            }
        });

        CloseButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Close the DeleteTeacher_Main window
                frame.dispose();
            }
        });
    }

    private void deleteTeacher() {
        try {
            Connection connection = DB_Connection.getConnection();

            String teacherId = TeacherIDtextField.getText().trim();

            String query = "DELETE FROM teacher WHERE ID=?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, teacherId);

            int deletedRows = preparedStatement.executeUpdate();

            if (deletedRows > 0) {
                // Successful deletion
                JOptionPane.showMessageDialog(null, "Teacher deleted successfully");

                // Refresh the teacher table in the Teacher_Main frame
                if (teacherMain != null) {
                    teacherMain.fetchAndDisplayTeachers("");
                }
                
                // Close the DeleteTeacher_Main window
                frame.dispose();
            } else {
                JOptionPane.showMessageDialog(null, "Deletion failed. Teacher ID not found.");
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
