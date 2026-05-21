package Main.Java;

import java.awt.EventQueue; 
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;

import Main.Java.Backend.DB_Connection;

import javax.swing.JRadioButton;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class TeacherAssign_Main {
    
    private JFrame frame;
    private JTextField CourseIdtextField;
    private JTextField TeacherIDtextField;
    private Connection connection;
    private JRadioButton AssignRadioButton;
    private JRadioButton UNAssignRadioButton;
    private Teacher_Main teacherMain;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    TeacherAssign_Main window = new TeacherAssign_Main();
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
    public TeacherAssign_Main() {
        initialize();
        // Establish database connection
        try {
            connection = DB_Connection.getConnection();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Initialize the contents of the frame.
     */
    private void initialize() {
        frame = new JFrame();
        frame.setBounds(550, 130, 600, 400);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.getContentPane().setLayout(null);
        
        JPanel AssignPanel = new JPanel();
        AssignPanel.setBounds(10, 10, 566, 343);
        frame.getContentPane().add(AssignPanel);
        AssignPanel.setLayout(null);
        
        JLabel teacherAssignLabel = new JLabel("TEACHER ASSIGN");
        teacherAssignLabel.setBounds(175, 10, 233, 43);
        teacherAssignLabel.setFont(new Font("Roboto", Font.BOLD, 25));
        AssignPanel.add(teacherAssignLabel);
        
        JLabel CourseIDLabel = new JLabel("COURSE ID");
        CourseIDLabel.setBounds(296, 139, 80, 30);
        CourseIDLabel.setFont(new Font("Lato", Font.BOLD, 15));
        AssignPanel.add(CourseIDLabel);
        
        CourseIdtextField = new JTextField();
        CourseIdtextField.setFont(new Font("Lato", Font.BOLD, 15));
        CourseIdtextField.setBounds(296, 179, 145, 30);
        AssignPanel.add(CourseIdtextField);
        CourseIdtextField.setColumns(10);
        
        JLabel TeacherIdLabel = new JLabel("TEACHER ID");
        TeacherIdLabel.setFont(new Font("Lato", Font.BOLD, 15));
        TeacherIdLabel.setBounds(96, 139, 109, 30);
        AssignPanel.add(TeacherIdLabel);
        
        TeacherIDtextField = new JTextField();
        TeacherIDtextField.setFont(new Font("Lato", Font.BOLD, 15));
        TeacherIDtextField.setBounds(96, 179, 145, 30);
        AssignPanel.add(TeacherIDtextField);
        TeacherIDtextField.setColumns(10);
        
        AssignRadioButton = new JRadioButton("ASSIGN");
        AssignRadioButton.setFont(new Font("Lato", Font.BOLD, 15));
        AssignRadioButton.setBounds(96, 73, 92, 30);
        AssignPanel.add(AssignRadioButton);
        
        UNAssignRadioButton = new JRadioButton("UNASSIGN");
        UNAssignRadioButton.setFont(new Font("Lato", Font.BOLD, 15));
        UNAssignRadioButton.setBounds(296, 73, 107, 30);
        AssignPanel.add(UNAssignRadioButton);
        
        ButtonGroup group = new ButtonGroup();
        group.add(AssignRadioButton);
        group.add(UNAssignRadioButton);
        
        JButton OKButton = new JButton("OK");
        OKButton.setForeground(new Color(255, 255, 255));
        OKButton.setBackground(new Color(10, 76, 137));
        OKButton.setFont(new Font("Lato", Font.BOLD, 15));
        OKButton.setBounds(248, 253, 66, 30);
        AssignPanel.add(OKButton);
        OKButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (AssignRadioButton.isSelected()) {
                    assignModuleToTeacher();
                } else if (UNAssignRadioButton.isSelected()) {
                    unassignModuleFromTeacher();
                } else {
                    JOptionPane.showMessageDialog(frame, "Please select either Assign or Unassign", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    private void assignModuleToTeacher() {
        // Retrieve input values from text fields
        String courseId = CourseIdtextField.getText();
        String teacherId = TeacherIDtextField.getText();

        // Validate input values
        if (courseId.isEmpty() || teacherId.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Please fill in all the fields", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Perform the assignment operation in the database
        try {
            // Check if the teacher is already assigned to the module
            String query = "SELECT AssignedModule FROM teacher WHERE ID = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, teacherId);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                String assignedModules = resultSet.getString("AssignedModule");
                if (assignedModules != null && assignedModules.contains(courseId)) {
                    JOptionPane.showMessageDialog(frame, "Teacher is already assigned to this module", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            // Create a PreparedStatement to execute the SQL query to retrieve all module names based on the course ID
            query = "SELECT Module1, Module2, Module3 FROM module WHERE CourseID = ?";
            statement = connection.prepareStatement(query);

            // Set the parameter in the PreparedStatement
            statement.setString(1, courseId);

            // Execute the query to retrieve the module names
            ResultSet moduleResultSet = statement.executeQuery();

            // Store available modules in a StringBuilder
            StringBuilder modulesBuilder = new StringBuilder();
            boolean modulesFound = false;
            while (moduleResultSet.next()) {
                modulesFound = true;
                // Check each module column and add available modules to the StringBuilder
                if (moduleResultSet.getString("Module1") != null) {
                    modulesBuilder.append(moduleResultSet.getString("Module1")).append(", ");
                }
                if (moduleResultSet.getString("Module2") != null) {
                    modulesBuilder.append(moduleResultSet.getString("Module2")).append(", ");
                }
                if (moduleResultSet.getString("Module3") != null) {
                    modulesBuilder.append(moduleResultSet.getString("Module3")).append(", ");
                }
            }

            if (modulesFound) {
                // Remove the trailing ", " from the StringBuilder
                if (modulesBuilder.length() > 0) {
                    modulesBuilder.setLength(modulesBuilder.length() - 2);
                }

                // Prompt the user to select modules to assign
                String[] modules = modulesBuilder.toString().split(", ");
                String selectedModules = (String) JOptionPane.showInputDialog(frame, "Select modules to assign:", "Modules", JOptionPane.PLAIN_MESSAGE, null, modules, modules[0]);

                // If user cancels or no module selected, return
                if (selectedModules == null || selectedModules.isEmpty()) {
                    return;
                }

                // Assign selected modules to the teacher
                assignModulesToTeacherAndUpdate(selectedModules, teacherId);
            } else {
                // If no modules are available for the specified course, show an error message
                JOptionPane.showMessageDialog(frame, "No modules found for the provided course ID", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(frame, "Error occurred while assigning module to teacher", "Error", JOptionPane.ERROR_MESSAGE);
        }
        refreshTable();
    }


 // method to assign the module to the teacher and update the database
    private void assignModulesToTeacherAndUpdate(String selectedModules, String teacherId) throws SQLException {
        // Retrieve existing assigned modules for the teacher
        String existingModules = null; // Initialize it as null
        String query = "SELECT AssignedModule FROM teacher WHERE ID = ?";
        PreparedStatement statement = connection.prepareStatement(query);
        statement.setString(1, teacherId);
        ResultSet resultSet = statement.executeQuery();
        if (resultSet.next()) {
            existingModules = resultSet.getString("AssignedModule");
        }

        // Check if existingModules is null and initialize it with an empty string if null
        if (existingModules == null) {
            existingModules = "";
        }

        // Append new modules to the existing ones
        if (!existingModules.isEmpty()) {
            existingModules += ", " + selectedModules;
        } else {
            existingModules = selectedModules;
        }

        // Update the AssignedModule column in the teacher table
        String updateQuery = "UPDATE teacher SET AssignedModule = ? WHERE ID = ?";
        PreparedStatement updateStatement = connection.prepareStatement(updateQuery);
        updateStatement.setString(1, existingModules);
        updateStatement.setString(2, teacherId);
        int rowsAffected = updateStatement.executeUpdate();

        if (rowsAffected > 0) {
            JOptionPane.showMessageDialog(frame, "Modules assigned to teacher successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(frame, "No teacher found with the provided ID", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void unassignModuleFromTeacher() {
        // Retrieve input value from text field
        String teacherId = TeacherIDtextField.getText();

        // Validate input value
        if (teacherId.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Please enter the Teacher ID", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Perform the unassignment operation in the database
        try {
            // Retrieve assigned modules for the teacher
            String assignedModules = null;
            String query = "SELECT AssignedModule FROM teacher WHERE ID = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, teacherId);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                assignedModules = resultSet.getString("AssignedModule");
            }

            // Check if assignedModules is null or empty
            if (assignedModules == null || assignedModules.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "No modules assigned to this teacher", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Prompt the user to select modules to unassign
            String[] modules = assignedModules.split(", ");
            String selectedModule = (String) JOptionPane.showInputDialog(frame, "Select module to unassign:", "Modules", JOptionPane.PLAIN_MESSAGE, null, modules, modules[0]);

            // If user cancels or no module selected, return
            if (selectedModule == null || selectedModule.isEmpty()) {
                return;
            }

            // Remove the selected module from the assigned modules list
            String updatedModules = assignedModules.replace(selectedModule + ", ", "").replace(", " + selectedModule, "").replace(selectedModule, "");

            // Update the AssignedModule column in the teacher table
            String updateQuery = "UPDATE teacher SET AssignedModule = ? WHERE ID = ?";
            PreparedStatement updateStatement = connection.prepareStatement(updateQuery);
            updateStatement.setString(1, updatedModules);
            updateStatement.setString(2, teacherId);
            int rowsAffected = updateStatement.executeUpdate();

            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(frame, "Module unassigned from teacher successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(frame, "No teacher found with the provided ID", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(frame, "Error occurred while unassigning module from teacher", "Error", JOptionPane.ERROR_MESSAGE);
        }
        refreshTable();
    }
    
    private void refreshTable() {
        if (teacherMain != null) {
            teacherMain.fetchAndDisplayTeachers(""); // Refresh the table
        }
    }
    
    public void setTeacherMain(Teacher_Main teacherMain) {
        this.teacherMain = teacherMain;
    }


    public JFrame getFrame() {
        return frame;
    }
}
