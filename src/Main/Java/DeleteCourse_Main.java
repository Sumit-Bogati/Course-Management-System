package Main.Java;

import java.awt.EventQueue;
import java.awt.Window;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JOptionPane;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import Main.Java.Backend.DB_Connection;
import java.awt.Color;

public class DeleteCourse_Main {

    private JFrame CourseDeleteframe;
    private JTextField CourseIDtextField;
    private Course_Main courseMain; 


    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    DeleteCourse_Main window = new DeleteCourse_Main();
                    window.CourseDeleteframe.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public DeleteCourse_Main() {
        initialize();
    }

    public DeleteCourse_Main(Course_Main courseMain) {
        this.courseMain = courseMain;
        initialize();
    }

    
    private void initialize() {
        CourseDeleteframe = new JFrame();
        CourseDeleteframe.setAlwaysOnTop(true);
        CourseDeleteframe.setBounds(700, 130, 400, 400);
        CourseDeleteframe.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        CourseDeleteframe.getContentPane().setLayout(null);

        JPanel CourseDeletePanel = new JPanel();
        CourseDeletePanel.setBounds(10, 10, 366, 343);
        CourseDeleteframe.getContentPane().add(CourseDeletePanel);
        CourseDeletePanel.setLayout(null);

        JLabel DeleteCourseLabel = new JLabel("Delete Course");
        DeleteCourseLabel.setFont(new Font("Roboto", Font.BOLD, 25));
        DeleteCourseLabel.setBounds(112, 10, 171, 40);
        CourseDeletePanel.add(DeleteCourseLabel);

        JLabel CourseIdLabel = new JLabel("COURSE ID");
        CourseIdLabel.setFont(new Font("Lato", Font.BOLD, 15));
        CourseIdLabel.setBounds(120, 84, 91, 31);
        CourseDeletePanel.add(CourseIdLabel);

        CourseIDtextField = new JTextField();
        CourseIDtextField.setFont(new Font("Lato", Font.BOLD, 15));
        CourseIDtextField.setBounds(120, 125, 163, 31);
        CourseDeletePanel.add(CourseIDtextField);
        CourseIDtextField.setColumns(10);

        JButton DeleteButton = new JButton("DELETE");
        DeleteButton.setForeground(new Color(255, 255, 255));
        DeleteButton.setBackground(new Color(10, 76, 137));
        DeleteButton.setFont(new Font("Lato", Font.BOLD, 15));
        DeleteButton.setBounds(63, 205, 110, 31);
        CourseDeletePanel.add(DeleteButton);

        JButton ModuleButton = new JButton("MODULE");
        ModuleButton.setForeground(new Color(255, 255, 255));
        ModuleButton.setBackground(new Color(10, 76, 137));
        ModuleButton.setFont(new Font("Lato", Font.BOLD, 15));
        ModuleButton.setBounds(215, 205, 110, 31);
        CourseDeletePanel.add(ModuleButton);

        // ActionListener for the "DELETE" button
        DeleteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Call a method to delete the course from the database
                if (deleteCourse()) {
                    // If delete is successful, show a success popup
                    JOptionPane.showMessageDialog(CourseDeleteframe, "Course deleted successfully", "Success",
                            JOptionPane.INFORMATION_MESSAGE);
                    
                    
                    CourseDeleteframe.dispose();

                } else {
                    // If delete fails, show an error popup
                    JOptionPane.showMessageDialog(CourseDeleteframe, "Invalid Number Failed to delete course", "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // ActionListener for the "CLOSE" button
        ModuleButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	openDeletModule();
            }
        });
    }

    public Window getFrame() {
        return CourseDeleteframe;
    }

 // Method to delete the course from the database
    private boolean deleteCourse() {
        try {
            Connection connection = DB_Connection.getConnection();

            // SQL query to delete the course based on Course ID
            String query = "DELETE FROM course WHERE ID=?";

            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, CourseIDtextField.getText());

            // Execute the delete query
            int rowsDeleted = preparedStatement.executeUpdate();

            preparedStatement.close();
            connection.close();

            if (rowsDeleted > 0) {
                // Refresh the data in the Course_Main frame
                if (courseMain != null) {
                    courseMain.fetchAndDisplayCourses("");
                }

                // Return true if at least one row is deleted, indicating success
                return true;
            } else {
                // Return false if no rows are deleted, indicating failure
                return false;
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
            return false; // Return false if there is an exception, indicating failure
        }
    }
    
    private void openDeletModule() {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Delete_Module openDeletModule = new Delete_Module(courseMain, CourseDeleteframe);
                    CourseDeleteframe.setVisible(false); 
                    openDeletModule.getFrame().setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

}
