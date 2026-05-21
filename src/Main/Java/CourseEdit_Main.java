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

public class CourseEdit_Main {

    private JFrame CourseEditframe;
    private JTextField CourseNametextField;
    private JTextField CourseIdtextField;
    private JTextField CourseYeartextField;
    private Course_Main courseMain; 

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    CourseEdit_Main window = new CourseEdit_Main();
                    window.CourseEditframe.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public CourseEdit_Main() {
        initialize();
    }
    
    public CourseEdit_Main(Course_Main courseMain) {
        this.courseMain = courseMain;
        initialize();
    }

    private void initialize() {
        CourseEditframe = new JFrame();
        CourseEditframe.setBounds(700, 130, 500, 500);
        CourseEditframe.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        CourseEditframe.getContentPane().setLayout(null);

        JPanel CourseEditPanel = new JPanel();
        CourseEditPanel.setBounds(10, 10, 466, 443);
        CourseEditframe.getContentPane().add(CourseEditPanel);
        CourseEditPanel.setLayout(null);

        JLabel EditCourseLabel = new JLabel("EDIT COURSE");
        EditCourseLabel.setFont(new Font("Roboto", Font.BOLD, 25));
        EditCourseLabel.setBounds(141, 10, 160, 40);
        CourseEditPanel.add(EditCourseLabel);

        JLabel CourseNameLabel = new JLabel("Enter New Course Name");
        CourseNameLabel.setFont(new Font("Lato", Font.BOLD, 15));
        CourseNameLabel.setBounds(141, 144, 190, 30);
        CourseEditPanel.add(CourseNameLabel);

        CourseNametextField = new JTextField();
        CourseNametextField.setFont(new Font("Lato", Font.BOLD, 15));
        CourseNametextField.setBounds(141, 184, 190, 30);
        CourseEditPanel.add(CourseNametextField);
        CourseNametextField.setColumns(10);

        JLabel CourseIDLabel = new JLabel("Course ID");
        CourseIDLabel.setFont(new Font("Lato", Font.BOLD, 15));
        CourseIDLabel.setBounds(141, 64, 190, 30);
        CourseEditPanel.add(CourseIDLabel);

        CourseIdtextField = new JTextField();
        CourseIdtextField.setFont(new Font("Lato", Font.BOLD, 15));
        CourseIdtextField.setColumns(10);
        CourseIdtextField.setBounds(141, 104, 190, 30);
        CourseEditPanel.add(CourseIdtextField);

        JLabel CourseYearLabel = new JLabel("Course Year");
        CourseYearLabel.setFont(new Font("Lato", Font.BOLD, 15));
        CourseYearLabel.setBounds(141, 218, 190, 30);
        CourseEditPanel.add(CourseYearLabel);

        CourseYeartextField = new JTextField();
        CourseYeartextField.setFont(new Font("Lato", Font.BOLD, 15));
        CourseYeartextField.setColumns(10);
        CourseYeartextField.setBounds(141, 258, 190, 30);
        CourseEditPanel.add(CourseYeartextField);

        JButton UpdateButton = new JButton("UPDATE");
        UpdateButton.setForeground(new Color(240, 240, 240));
        UpdateButton.setBackground(new Color(10, 76, 137));
        UpdateButton.setFont(new Font("Lato", Font.BOLD, 15));
        UpdateButton.setBounds(92, 332, 121, 30);
        CourseEditPanel.add(UpdateButton);

        JButton editModuleLabel = new JButton("MODULE");
        editModuleLabel.setForeground(new Color(240, 240, 240));
        editModuleLabel.setBackground(new Color(10, 76, 137));
        editModuleLabel.setFont(new Font("Lato", Font.BOLD, 15));
        editModuleLabel.setBounds(271, 332, 121, 30);
        CourseEditPanel.add(editModuleLabel);
        
        // ActionListener for the "MODULE" button
        editModuleLabel.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	openEditModule();
            }
        });

        // ActionListener for the "UPDATE" button
        UpdateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Call a method to update the course in the database
                if (updateCourse()) {
                    // If update is successful, show a success popup
                    JOptionPane.showMessageDialog(CourseEditframe, "Course updated successfully", "Success",
                            JOptionPane.INFORMATION_MESSAGE);
                } else {
                    // If update fails, show an error popup
                    JOptionPane.showMessageDialog(CourseEditframe, "Failed to update course", "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

     
    }

    public Window getFrame() {
        return CourseEditframe;
    }

    private boolean updateCourse() {
        try {
            Connection connection = DB_Connection.getConnection();

            // SQL query to update the course based on Course ID
            String query = "UPDATE course SET courseName=?, No_Of_Years=? WHERE ID=?";

            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, CourseNametextField.getText());
            preparedStatement.setString(2, CourseYeartextField.getText());
            preparedStatement.setString(3, CourseIdtextField.getText());

            // Execute the update query
            int rowsUpdated = preparedStatement.executeUpdate();

            preparedStatement.close();
            connection.close();

            if (rowsUpdated > 0) {
                // Refresh the data in the Course_Main frame
                if (courseMain != null) {
                    courseMain.fetchAndDisplayCourses(""); // Assuming fetchAndDisplayCourses is a method in Course_Main to refresh data
                }
               
                // Show success message
                JOptionPane.showMessageDialog(CourseEditframe, "Course updated successfully", "Success",
                        JOptionPane.INFORMATION_MESSAGE);
                
                // Dispose of the frame when the user clicks "OK"
                CourseEditframe.dispose();

                return true;
            } else {
                // If update fails, show an error popup
                JOptionPane.showMessageDialog(CourseEditframe, "Failed to update course", "Error",
                        JOptionPane.ERROR_MESSAGE);

                return false; // Return false if update fails
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
            return false; // Return false if there is an exception, indicating failure
        }
    }
    
    private void openEditModule() {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Edit_Module openEditModule = new Edit_Module(courseMain, CourseEditframe);
                    CourseEditframe.setVisible(false); 
                    openEditModule.getFrame().setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
}
