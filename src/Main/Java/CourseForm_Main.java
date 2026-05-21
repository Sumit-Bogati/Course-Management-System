package Main.Java;

import java.awt.EventQueue;
import java.awt.Window;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;

import Main.Java.Backend.DB_Connection;

import javax.swing.JButton;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.awt.Color;

public class CourseForm_Main {

	private JFrame frame;
	private JTextField Module1textField;
	private JTextField Module2textField;
	private JTextField Module3textField;
	private JTextField YeartextField;
	private JTextField SemestertextField;
	private JTextField CourseNameField;
	private JTextField NoOfYeartextField;
    private Course_Main courseMain; 
    private JTextField CourseIDtextField;


	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CourseForm_Main window = new CourseForm_Main();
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
	public CourseForm_Main() {
		initialize();
	}
	
	 public CourseForm_Main(Course_Main courseMain) {
	        this.courseMain = courseMain;
	        initialize();
	    }

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(600, 100, 600, 600);
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JPanel CourseFormpanel = new JPanel();
		CourseFormpanel.setBounds(10, 10, 566, 543);
		frame.getContentPane().add(CourseFormpanel);
		CourseFormpanel.setLayout(null);
		
		JLabel AddCourseLabel = new JLabel("Add Course");
		AddCourseLabel.setFont(new Font("Roboto", Font.BOLD, 25));
		AddCourseLabel.setBounds(10, 10, 143, 30);
		CourseFormpanel.add(AddCourseLabel);
		
		JLabel YearLabel = new JLabel("Enter Year");
		YearLabel.setFont(new Font("Lato", Font.BOLD, 15));
		YearLabel.setBounds(24, 234, 95, 30);
		CourseFormpanel.add(YearLabel);
		
		YeartextField = new JTextField();
		YeartextField.setFont(new Font("Lato", Font.BOLD, 15));
		YeartextField.setBounds(24, 274, 150, 30);
		CourseFormpanel.add(YeartextField);
		YeartextField.setColumns(10);
		
		
		JLabel Module1Label = new JLabel("Module 1");
		Module1Label.setFont(new Font("Lato", Font.BOLD, 15));
		Module1Label.setBounds(271, 320, 75, 30);
		CourseFormpanel.add(Module1Label);
		
		Module1textField = new JTextField();
		Module1textField.setFont(new Font("Lato", Font.BOLD, 15));
		Module1textField.setBounds(271, 360, 150, 30);
		CourseFormpanel.add(Module1textField);
		Module1textField.setColumns(10);
		
		JLabel Module2Label = new JLabel("Module 2");
		Module2Label.setFont(new Font("Lato", Font.BOLD, 15));
		Module2Label.setBounds(24, 409, 75, 30);
		CourseFormpanel.add(Module2Label);
		
		Module2textField = new JTextField();
		Module2textField.setFont(new Font("Lato", Font.BOLD, 15));
		Module2textField.setColumns(10);
		Module2textField.setBounds(24, 450, 150, 30);
		CourseFormpanel.add(Module2textField);
		
		JLabel Module3Label = new JLabel("Module 3");
		Module3Label.setFont(new Font("Lato", Font.BOLD, 15));
		Module3Label.setBounds(271, 409, 75, 30);
		CourseFormpanel.add(Module3Label);
		
		Module3textField = new JTextField();
		Module3textField.setFont(new Font("Lato", Font.BOLD, 15));
		Module3textField.setColumns(10);
		Module3textField.setBounds(271, 450, 150, 30);
		CourseFormpanel.add(Module3textField);
	
		JLabel SemesterLabel = new JLabel("Semester");
		SemesterLabel.setFont(new Font("Lato", Font.BOLD, 15));
		SemesterLabel.setBounds(271, 239, 75, 20);
		CourseFormpanel.add(SemesterLabel);
		
		SemestertextField = new JTextField();
		SemestertextField.setFont(new Font("Lato", Font.BOLD, 15));
		SemestertextField.setBounds(271, 274, 150, 30);
		CourseFormpanel.add(SemestertextField);
		SemestertextField.setColumns(10);
		
		JLabel CourseNameLabel = new JLabel("Course Name");
		CourseNameLabel.setFont(new Font("Lato", Font.BOLD, 15));
		CourseNameLabel.setBounds(24, 85, 95, 30);
		CourseFormpanel.add(CourseNameLabel);
		
		CourseNameField = new JTextField();
		CourseNameField.setFont(new Font("Lato", Font.BOLD, 15));
		CourseNameField.setBounds(24, 125, 150, 30);
		CourseFormpanel.add(CourseNameField);
		CourseNameField.setColumns(10);
		
		JLabel NoOfYearLabel = new JLabel("No of Year");
		NoOfYearLabel.setFont(new Font("Lato", Font.BOLD, 15));
		NoOfYearLabel.setBounds(258, 90, 75, 20);
		CourseFormpanel.add(NoOfYearLabel);
		
		NoOfYeartextField = new JTextField();
		NoOfYeartextField.setFont(new Font("Lato", Font.BOLD, 15));
		NoOfYeartextField.setBounds(258, 125, 150, 30);
		CourseFormpanel.add(NoOfYeartextField);
		NoOfYeartextField.setColumns(10);
		
		JButton AddCourseButton = new JButton("Add Course");
		AddCourseButton.setForeground(new Color(240, 240, 240));
		AddCourseButton.setBackground(new Color(10, 76, 137));
		AddCourseButton.setFont(new Font("Lato", Font.BOLD, 15));
		AddCourseButton.setBounds(170, 13, 120, 30);
		CourseFormpanel.add(AddCourseButton);
		AddCourseButton.setFocusable(false);
		
		// ActionListener for the "Add Course" button
        AddCourseButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addCourseToDatabase();
            }
        });
        
		
		JButton AddModuleButton = new JButton("Add Modules");
		AddModuleButton.setForeground(new Color(240, 240, 240));
		AddModuleButton.setBackground(new Color(10, 76, 137));
		AddModuleButton.setFont(new Font("Lato", Font.BOLD, 15));
		AddModuleButton.setBounds(300, 13, 125, 30);
		CourseFormpanel.add(AddModuleButton);
		AddModuleButton.setFocusable(false);
		
		AddModuleButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addModuleToDatabase();
            }
        });
		
        
		
		JButton CloseButton = new JButton("Close");
		CloseButton.setForeground(new Color(240, 240, 240));
		CloseButton.setBackground(new Color(10, 76, 137));
		CloseButton.setFont(new Font("Lato", Font.BOLD, 15));
		CloseButton.setBounds(435, 13, 125, 30);
		CourseFormpanel.add(CloseButton);
		CloseButton.setFocusable(false);
		
		JLabel AddModuleLabel = new JLabel("Add Module");
		AddModuleLabel.setFont(new Font("Lato", Font.BOLD, 25));
		AddModuleLabel.setBounds(24, 186, 154, 30);
		CourseFormpanel.add(AddModuleLabel);
		
		JLabel CourseIDLabel = new JLabel("CourseID");
		CourseIDLabel.setFont(new Font("Lato", Font.BOLD, 15));
		CourseIDLabel.setBounds(24, 325, 85, 20);
		CourseFormpanel.add(CourseIDLabel);
		
		CourseIDtextField = new JTextField();
		CourseIDtextField.setFont(new Font("Lato", Font.BOLD, 15));
		CourseIDtextField.setBounds(24, 356, 150, 30);
		CourseFormpanel.add(CourseIDtextField);
		CourseIDtextField.setColumns(10);
		
		// ActionListener for the "Close" button
        CloseButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                closeCourseForm();
            }
        });

	}
	

	private void addCourseToDatabase() {
	    String courseName = CourseNameField.getText().trim();
	    String noOfYears = NoOfYeartextField.getText().trim();

	    try {
	        Connection connection = DB_Connection.getConnection();

	        // Insert the course information into the course table
	        String courseQuery = "INSERT INTO course (courseName, No_of_Years) VALUES (?, ?)";
	        PreparedStatement courseStatement = connection.prepareStatement(courseQuery);
	        courseStatement.setString(1, courseName);
	        courseStatement.setString(2, noOfYears);

	        int courseRowsAffected = courseStatement.executeUpdate();

	        if (courseRowsAffected > 0) {
	            // Course added successfully
	            JOptionPane.showMessageDialog(frame, "Course added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

	            // Refresh the data in the Course_Main frame
	            if (courseMain != null) {
	                courseMain.fetchAndDisplayCourses("");
	            }

	            // Dispose of the frame when the user clicks "OK"
	            frame.dispose();
	        } else {
	            // Course insertion failed
	            JOptionPane.showMessageDialog(frame, "Failed to add the course.", "Error", JOptionPane.ERROR_MESSAGE);
	        }

	        courseStatement.close();
	        connection.close();

	    } catch (SQLException ex) {
	        ex.printStackTrace();
	    }
	}



	private void addModuleToDatabase() {
	    String courseId = CourseIDtextField.getText().trim();
	    String module1 = Module1textField.getText().trim();
	    String module2 = Module2textField.getText().trim();
	    String module3 = Module3textField.getText().trim();
	    String year = YeartextField.getText().trim();
	    String semester = SemestertextField.getText().trim();

	    // Check if any of the fields are empty
	    if (courseId.isEmpty() || year.isEmpty() || semester.isEmpty()) {
	        // If any of the fields are empty, show an error message
	        JOptionPane.showMessageDialog(frame, "Please fill in all required fields (Course ID, Year, Semester).", "Error", JOptionPane.ERROR_MESSAGE);
	        return; // Exit the method
	    }

	    try {
	        Connection connection = DB_Connection.getConnection();

	        // Check if the module with the same courseId, year, and semester already exists
	        String checkModuleQuery = "SELECT * FROM module WHERE CourseID = ? AND Year = ? AND Semester = ?";
	        PreparedStatement checkModuleStatement = connection.prepareStatement(checkModuleQuery);
	        checkModuleStatement.setString(1, courseId);
	        checkModuleStatement.setString(2, year);
	        checkModuleStatement.setString(3, semester);
	        ResultSet moduleResultSet = checkModuleStatement.executeQuery();

	        if (moduleResultSet.next()) {
	            // Module with the same courseId, year, and semester already exists
	            JOptionPane.showMessageDialog(frame, "A module with the same Course ID, Year, and Semester already exists.", "Error", JOptionPane.ERROR_MESSAGE);
	        } else {
	            // Module does not exist, proceed to insert
	            // Insert the module information into the module table
	            String moduleQuery = "INSERT INTO module (CourseID, Module1, Module2, Module3, Year, Semester) VALUES (?, ?, ?, ?, ?, ?)";
	            PreparedStatement moduleStatement = connection.prepareStatement(moduleQuery);
	            moduleStatement.setString(1, courseId);
	            moduleStatement.setString(2, module1);
	            moduleStatement.setString(3, module2);
	            moduleStatement.setString(4, module3);
	            moduleStatement.setString(5, year);
	            moduleStatement.setString(6, semester);

	            int moduleRowsAffected = moduleStatement.executeUpdate();

	            if (moduleRowsAffected > 0) {
	                // Module added successfully
	                JOptionPane.showMessageDialog(frame, "Module added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

	                // Refresh the data in the Course_Main frame
	                if (courseMain != null) {
	                    courseMain.fetchAndDisplayCourses("");
	                }
	            } else {
	                // Module insertion failed
	                JOptionPane.showMessageDialog(frame, "Failed to add the module.", "Error", JOptionPane.ERROR_MESSAGE);
	            }

	            moduleStatement.close();
	        }

	        checkModuleStatement.close();
	        connection.close();

	    } catch (SQLException ex) {
	        ex.printStackTrace();
	    }
	}

	public Window getFrame() {
		return frame;
	}
	
	  // Method to close the CourseForm frame
    private void closeCourseForm() {
        frame.dispose();
    }
}
