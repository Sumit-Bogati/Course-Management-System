package Main.Java;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import Main.Java.Backend.DB_Connection;
import java.awt.Color;

public class Delete_Module {

    private JFrame frame;
    private JTextField ModuletextField;
    private JTextField YeartextField;
    private JTextField SemestertextField;
    private JTextField CourseIDtextField;
    private Course_Main courseMain;
    private JFrame courseDeleteFrame;


    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Delete_Module window = new Delete_Module();
                    window.frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public Delete_Module() {
        initialize();
    }
    
    public Delete_Module(Course_Main courseMain) {
        this.courseMain = courseMain;
        initialize();
    }
    
    public Delete_Module(Course_Main courseMain, JFrame courseDeleteFrame) {
        this.courseMain = courseMain;
        this.courseDeleteFrame = courseDeleteFrame;
        initialize();
    }


    private void initialize() {
        frame = new JFrame();
        frame.setBounds(700, 130, 500, 500);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.getContentPane().setLayout(null);
        
        JPanel ModuleEditPanel = new JPanel();
        ModuleEditPanel.setLayout(null);
        ModuleEditPanel.setBounds(10, 10, 466, 443);
        frame.getContentPane().add(ModuleEditPanel);
        
        JLabel DeleteModuleLabel = new JLabel("DELETE MODULE");
        DeleteModuleLabel.setFont(new Font("Roboto", Font.BOLD, 25));
        DeleteModuleLabel.setBounds(129, 10, 200, 40);
        ModuleEditPanel.add(DeleteModuleLabel);
        
        JLabel ModuleIDLabel = new JLabel("Module");
        ModuleIDLabel.setFont(new Font("Lato", Font.BOLD, 15));
        ModuleIDLabel.setBounds(272, 144, 103, 30);
        ModuleEditPanel.add(ModuleIDLabel);
        
        ModuletextField = new JTextField();
        ModuletextField.setFont(new Font("Lato", Font.BOLD, 15));
        ModuletextField.setColumns(10);
        ModuletextField.setBounds(272, 184, 150, 30);
        ModuleEditPanel.add(ModuletextField);
        
        JLabel YearLabel = new JLabel("Year");
        YearLabel.setFont(new Font("Lato", Font.BOLD, 15));
        YearLabel.setBounds(272, 60, 103, 30);
        ModuleEditPanel.add(YearLabel);
        
        YeartextField = new JTextField();
        YeartextField.setFont(new Font("Lato", Font.BOLD, 15));
        YeartextField.setColumns(10);
        YeartextField.setBounds(272, 93, 150, 30);
        ModuleEditPanel.add(YeartextField);
        
        JLabel SemesterLabel = new JLabel("Semester");
        SemesterLabel.setFont(new Font("Lato", Font.BOLD, 15));
        SemesterLabel.setBounds(29, 144, 103, 30);
        ModuleEditPanel.add(SemesterLabel);
        
        SemestertextField = new JTextField();
        SemestertextField.setFont(new Font("Lato", Font.BOLD, 15));
        SemestertextField.setColumns(10);
        SemestertextField.setBounds(30, 184, 150, 30);
        ModuleEditPanel.add(SemestertextField);
        
        JButton DeleteButton = new JButton("DELETE");
        DeleteButton.setForeground(new Color(240, 240, 240));
        DeleteButton.setBackground(new Color(10, 76, 137));
        DeleteButton.setFont(new Font("Lato", Font.BOLD, 15));
        DeleteButton.setBounds(164, 287, 121, 30);
        ModuleEditPanel.add(DeleteButton);
        DeleteButton.setFocusable(false);
        
        JLabel CourseIDLabel = new JLabel("Course Id");
        CourseIDLabel.setFont(new Font("Lato", Font.BOLD, 15));
        CourseIDLabel.setBounds(29, 60, 170, 30);
        ModuleEditPanel.add(CourseIDLabel);
        
        CourseIDtextField = new JTextField();
        CourseIDtextField.setFont(new Font("Lato", Font.BOLD, 15));
        CourseIDtextField.setColumns(10);
        CourseIDtextField.setBounds(29, 93, 150, 30);
        ModuleEditPanel.add(CourseIDtextField);
        
        // ActionListener for the "DELETE" button
        DeleteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	deleteModule();
            }
        });
    }

    private boolean deleteModule() {
        try {
            Connection connection = DB_Connection.getConnection();

            String courseId = CourseIDtextField.getText();
            String year = YeartextField.getText();
            String semester = SemestertextField.getText();

            // Check if module text field is empty
            if (ModuletextField.getText().isEmpty()) {
                // If module text field is empty, delete all modules for the given course, year, and semester
                String query = "UPDATE module SET module1 = NULL, module2 = NULL, module3 = NULL WHERE CourseID = ? AND year = ? AND semester = ?";
                PreparedStatement preparedStatement = connection.prepareStatement(query);
                preparedStatement.setString(1, courseId);
                preparedStatement.setString(2, year);
                preparedStatement.setString(3, semester);

                int rowsUpdated = preparedStatement.executeUpdate();

                preparedStatement.close();
                connection.close();

                if (rowsUpdated > 0) {
                    JOptionPane.showMessageDialog(frame, "All modules for course " + courseId + ", year " + year + ", and semester " + semester + " deleted successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);

                    if (courseMain != null) {
                        courseMain.fetchAndDisplayCourses("");
                        courseDeleteFrame.setVisible(false);
                    }

                    return true;
                } else {
                    JOptionPane.showMessageDialog(frame, "Failed to delete modules.", "Error", JOptionPane.ERROR_MESSAGE);
                    return false;
                }
            } else {
                // If module text field is not empty, delete only the specified module
                String moduleNumber = ModuletextField.getText();

                String query = "UPDATE module SET module" + moduleNumber + " = NULL WHERE CourseID = ? AND year = ? AND semester = ?";
                PreparedStatement preparedStatement = connection.prepareStatement(query);
                preparedStatement.setString(1, courseId);
                preparedStatement.setString(2, year);
                preparedStatement.setString(3, semester);

                int rowsUpdated = preparedStatement.executeUpdate();

                preparedStatement.close();
                connection.close();

                if (rowsUpdated > 0) {
                    JOptionPane.showMessageDialog(frame, "Module " + moduleNumber + " for course " + courseId + ", year " + year + ", and semester " + semester + " deleted successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);

                    if (courseMain != null) {
                        courseMain.fetchAndDisplayCourses("");
                        courseDeleteFrame.setVisible(false);
                    }

                    return true;
                } else {
                    JOptionPane.showMessageDialog(frame, "Failed to delete module " + moduleNumber + ".", "Error", JOptionPane.ERROR_MESSAGE);
                    return false;
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }



    private void clearFields() {
        ModuletextField.setText("");
        YeartextField.setText("");
        SemestertextField.setText("");
        CourseIDtextField.setText("");
    }
    

    public JFrame getFrame() {
        return frame;
    }

}
