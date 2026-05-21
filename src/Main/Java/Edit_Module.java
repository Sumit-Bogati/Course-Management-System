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

public class Edit_Module {

    private JFrame frame;
    private JTextField NewModuelNametextField;
    private JTextField ModuletextField;
    private JTextField YeartextField;
    private JTextField SemestertextField;
    private JTextField courseIDtextField;
    private Connection connection;
    private Course_Main courseMain;
    private JFrame courseEditFrame;


    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Edit_Module window = new Edit_Module();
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
    public Edit_Module() {
        initialize();
    }
    
    public Edit_Module(Course_Main courseMain) {
        this.courseMain = courseMain;
        initialize();
    }
    
    public Edit_Module(Course_Main courseMain, JFrame courseEditFrame) {
        this.courseMain = courseMain;
        this.courseEditFrame = courseEditFrame;
        initialize();
    }

    
    /**
     * Initialize the contents of the frame.
     */
    private void initialize() {
        frame = new JFrame();
        frame.setBounds(700, 130, 500, 500);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.getContentPane().setLayout(null);
        
        JPanel ModuleEditPanel = new JPanel();
        ModuleEditPanel.setBounds(10, 10, 466, 443);
        frame.getContentPane().add(ModuleEditPanel);
        ModuleEditPanel.setLayout(null);
        
        JLabel EditModuleLabel = new JLabel("Edit Module");
        EditModuleLabel.setBounds(158, 10, 142, 40);
        EditModuleLabel.setFont(new Font("Roboto", Font.BOLD, 25));
        ModuleEditPanel.add(EditModuleLabel);
        
        JLabel lblEnterNewModule = new JLabel("Enter Module Name");
        lblEnterNewModule.setBounds(29, 235, 170, 30);
        lblEnterNewModule.setFont(new Font("Lato", Font.BOLD, 15));
        ModuleEditPanel.add(lblEnterNewModule);
        
        NewModuelNametextField = new JTextField();
        NewModuelNametextField.setFont(new Font("Lato", Font.BOLD, 15));
        NewModuelNametextField.setBounds(29, 275, 150, 30);
        NewModuelNametextField.setColumns(10);
        ModuleEditPanel.add(NewModuelNametextField);
        
        JLabel ModuleIDLabel = new JLabel("Module");
        ModuleIDLabel.setBounds(272, 144, 103, 30);
        ModuleIDLabel.setFont(new Font("Lato", Font.BOLD, 15));
        ModuleEditPanel.add(ModuleIDLabel);
        
        ModuletextField = new JTextField();
        ModuletextField.setFont(new Font("Lato", Font.BOLD, 15));
        ModuletextField.setBounds(272, 184, 150, 30);
        ModuletextField.setColumns(10);
        ModuleEditPanel.add(ModuletextField);
        
        JLabel YearLabel = new JLabel("Year");
        YearLabel.setBounds(272, 60, 103, 30);
        YearLabel.setFont(new Font("Lato", Font.BOLD, 15));
        ModuleEditPanel.add(YearLabel);
        
        YeartextField = new JTextField();
        YeartextField.setFont(new Font("Lato", Font.BOLD, 15));
        YeartextField.setBounds(272, 93, 150, 30);
        YeartextField.setColumns(10);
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
        
        JButton UpdateButton = new JButton("UPDATE");
        UpdateButton.setForeground(new Color(255, 255, 255));
        UpdateButton.setBackground(new Color(10, 76, 137));
        UpdateButton.setBounds(178, 340, 121, 30);
        UpdateButton.setFont(new Font("Lato", Font.BOLD, 15));
        ModuleEditPanel.add(UpdateButton);
        
        JLabel CourseIDLabel = new JLabel("Course Id");
        CourseIDLabel.setFont(new Font("Lato", Font.BOLD, 15));
        CourseIDLabel.setBounds(29, 60, 170, 30);
        ModuleEditPanel.add(CourseIDLabel);
        
        courseIDtextField = new JTextField();
        courseIDtextField.setFont(new Font("Lato", Font.BOLD, 15));
        courseIDtextField.setColumns(10);
        courseIDtextField.setBounds(29, 93, 150, 30);
        ModuleEditPanel.add(courseIDtextField);
        
        try {
            // Initialize the database connection
            connection = DB_Connection.getConnection();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        // Add action listener to the UPDATE button
        UpdateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                updateModule();
            }
        });
    }
    
    private void updateModule() {
        // Retrieve input values from text fields
        String newModuleName = NewModuelNametextField.getText().trim();
        String moduleNumberStr = ModuletextField.getText().trim();
        String yearStr = YeartextField.getText().trim();
        String semesterStr = SemestertextField.getText().trim();
        String courseIDStr = courseIDtextField.getText().trim();

        // Validate input values
        if (newModuleName.isEmpty() || moduleNumberStr.isEmpty() || yearStr.isEmpty() || semesterStr.isEmpty() || courseIDStr.isEmpty()) {
            // Show error message if any field is empty
            JOptionPane.showMessageDialog(frame, "Please fill in all fields.");
            return;
        }

        try {
            // Parse input values to appropriate data types
            int moduleNumber = Integer.parseInt(moduleNumberStr);
            int year = Integer.parseInt(yearStr);
            int semester = Integer.parseInt(semesterStr);
            int courseID = Integer.parseInt(courseIDStr);

            // Validate module number
            if (moduleNumber < 1 || moduleNumber > 3) {
                JOptionPane.showMessageDialog(frame, "Module number must be between 1 and 3.");
                return;
            }

            // Construct SQL UPDATE statement
            String updateQuery = "UPDATE module SET module" + moduleNumber + " = ? WHERE CourseID = ? AND year = ? AND semester = ?";
            PreparedStatement statement = connection.prepareStatement(updateQuery);
            statement.setString(1, newModuleName);
            statement.setInt(2, courseID);
            statement.setInt(3, year);
            statement.setInt(4, semester);

            // Execute the update statement
            int rowsAffected = statement.executeUpdate();

            if (rowsAffected > 0) {
                // Update successful
                JOptionPane.showMessageDialog(frame, "Module updated successfully.");
                frame.dispose();
                // Refresh and display the courses immediately after updating the module
                if (courseMain != null) {
                    courseMain.fetchAndDisplayCourses("");
                    courseEditFrame.setVisible(false);

                } 
            } else {
                // No rows affected, module not found
                JOptionPane.showMessageDialog(frame, "Module not found for the given course ID, year, and semester.");
            }
        } catch (NumberFormatException ex) {
            // Show error message for invalid numeric input
            JOptionPane.showMessageDialog(frame, "Please enter valid numeric values for module number, year, semester, and course ID.");
        } catch (SQLException ex) {
            // Show error message for SQL exception
            JOptionPane.showMessageDialog(frame, "Error updating module: " + ex.getMessage());
        }
    }

    
    public JFrame getFrame() {
        return frame;
    }
}
