package Main.Java;

import java.awt.EventQueue;  

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Desktop;

import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

import Main.Java.Backend.DB_Connection;

public class Dashboard_Main {

	private JFrame frmDashboard;
	private JPanel LeftButtonpanel;
	private Course_Main courseMain; 
	private Student_Main studentMain;
    private Teacher_Main teacherMain;
    private Settings_Main settingsMain;
    private String enrolledCourses;
    private String userName;



	

    public JFrame getFrame() {
        return frmDashboard;
    }
    
    public JPanel getLeftButtonPanel() {
        return LeftButtonpanel;
    }


	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Dashboard_Main window = new Dashboard_Main();
					window.frmDashboard.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	
	public Dashboard_Main() {
		initialize();
		courseMain = new Course_Main();
        studentMain = new Student_Main();
        teacherMain = new Teacher_Main();
        settingsMain = new Settings_Main();
		
	}

	public Dashboard_Main(String enrolledCourses, String userName) {
		this.enrolledCourses = enrolledCourses;
	    this.userName = userName;
		initialize();
		courseMain = new Course_Main();
        studentMain = new Student_Main();
        teacherMain = new Teacher_Main();
        settingsMain = new Settings_Main();

	}

	private void initialize() {
		frmDashboard = new JFrame();
		frmDashboard.setTitle("DASHBOARD");
		frmDashboard.setBounds(250, 10, 1150, 800);
		frmDashboard.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmDashboard.getContentPane().setLayout(null);
		
		LeftButtonpanel = new JPanel();
		LeftButtonpanel.setBounds(10, 10, 290, 730);
		LeftButtonpanel.setBackground(new Color(10, 76, 137));
		frmDashboard.getContentPane().add(LeftButtonpanel);
		LeftButtonpanel.setLayout(null);
		
		JLabel CmsLabel = new JLabel("Course Management System\r\n");
		CmsLabel.setBounds(10, 10, 270, 50);
		CmsLabel.setForeground(new Color(240, 240, 240));
		CmsLabel.setFont(new Font("Roboto", Font.BOLD, 20));
		LeftButtonpanel.add(CmsLabel);
		
		JLabel CmsImageLabel = new JLabel("New label");
		CmsImageLabel.setBounds(96, 57, 90, 90);
		CmsImageLabel.setIcon(new ImageIcon(Dashboard_Main.class.getResource("/icon/course.png")));
		LeftButtonpanel.add(CmsImageLabel);
		
		JButton DashboardButton = new JButton("DASHBOARD");
		DashboardButton.setBounds(75, 175, 140, 35);
		DashboardButton.setForeground(new Color(10, 76, 137));
		DashboardButton.setBackground(new Color(240, 240, 240));
		DashboardButton.setFont(new Font("Lato", Font.BOLD, 15));
		DashboardButton.setFocusable(false);
		LeftButtonpanel.add(DashboardButton);
		
		 // Add ActionListener to DashboardButton
        DashboardButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                showDashboardFrame(); // Call the method to show the dashboard frame
            }
        });
		
		JButton CourseButton = new JButton("COURSE");
		CourseButton.setBounds(75, 225, 140, 35);
		CourseButton.setForeground(new Color(10, 76, 137));
		CourseButton.setFont(new Font("Lato", Font.BOLD, 15));
		CourseButton.setBackground(new Color(240, 240, 240));
		CourseButton.setFocusable(false);
		LeftButtonpanel.add(CourseButton);
		
		// Add ActionListener to CourseButton
        CourseButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                openCoursePanel(); // Call the method to open the course panel
            }
        });
		
		JButton StudentButton = new JButton("STUDENT");
		StudentButton.setBounds(75, 275, 140, 35);
		StudentButton.setForeground(new Color(10, 76, 137));
		StudentButton.setFont(new Font("Lato", Font.BOLD, 15));
		StudentButton.setBackground(new Color(240, 240, 240));
		StudentButton.setFocusable(false);
		LeftButtonpanel.add(StudentButton);
		
		StudentButton.addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	            	openStudentPanel(); // Call the method to show the dashboard frame
	            }
	        });
		
		JButton TeacherButton = new JButton("TEACHER");
		TeacherButton.setBounds(75, 325, 140, 35);
		TeacherButton.setForeground(new Color(10, 76, 137));
		TeacherButton.setFont(new Font("Lato", Font.BOLD, 15));
		TeacherButton.setBackground(new Color(240, 240, 240));
		TeacherButton.setFocusable(false);
		LeftButtonpanel.add(TeacherButton);
		
		TeacherButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	openTeacherPanel(); // Call the method to show the dashboard frame
            }
        });
		
		JButton MailButton = new JButton("MAIL");
		MailButton.setBounds(75, 375, 140, 35);
		MailButton.setForeground(new Color(10, 76, 137));
		MailButton.setFont(new Font("Lato", Font.BOLD, 15));
		MailButton.setBackground(new Color(240, 240, 240));
		MailButton.setFocusable(false);
		LeftButtonpanel.add(MailButton);
		
		// Add ActionListener to MailButton
		MailButton.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        openMailLink(); // Call the method to open the mail link
		    }
		});

		
		JButton SettingsButton = new JButton("SETTINGS");
		SettingsButton.setBounds(75, 425, 140, 35);
		SettingsButton.setForeground(new Color(10, 76, 137));
		SettingsButton.setFont(new Font("Lato", Font.BOLD, 15));
		SettingsButton.setBackground(new Color(240, 240, 240));
		SettingsButton.setFocusable(false);
		LeftButtonpanel.add(SettingsButton);
		
		SettingsButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	openSettingsPanel(); // Call the method to show the dashboard frame
            }
        });
		
		JButton LogoutButton = new JButton("LOGOUT");
		LogoutButton.setBounds(75, 475, 140, 35);
		LogoutButton.setForeground(new Color(10, 76, 137));
		LogoutButton.setFont(new Font("Lato", Font.BOLD, 15));
		LogoutButton.setBackground(new Color(240, 240, 240));
		LogoutButton.setFocusable(false);
		LeftButtonpanel.add(LogoutButton);
		
		// Add ActionListener to LogoutButton
		LogoutButton.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        openSignupPage(); // Call the method to open the signup page
		    }
		});

		
		JPanel DashboardPanel = new JPanel();
		DashboardPanel.setBounds(308, 10, 818, 730);
		frmDashboard.getContentPane().add(DashboardPanel);
		DashboardPanel.setLayout(null);
		
		JPanel DashboardTopPanel = new JPanel();
		DashboardTopPanel.setBounds(10, 10, 800, 60);
		DashboardTopPanel.setBackground(new Color(10, 76, 137));
		DashboardPanel.add(DashboardTopPanel);
		DashboardTopPanel.setLayout(null);
		
		JLabel DashboardLabel = new JLabel("DASHBOARD");
		DashboardLabel.setBounds(10, 10, 150, 30);
		DashboardLabel.setForeground(new Color(240, 240, 240));
		DashboardLabel.setFont(new Font("Roboto", Font.BOLD, 25));
		DashboardTopPanel.add(DashboardLabel);

//---------------------------------------------------------------------------------------------------------------------------------------------------------------------
		
		JPanel DashboardBottompanel = new JPanel();
		DashboardBottompanel.setBounds(10, 80, 799, 221);
		DashboardBottompanel.setBackground(new Color(229, 229, 229));
		DashboardPanel.add(DashboardBottompanel);
		DashboardBottompanel.setLayout(null);
		
		JPanel TotalStudentPanel = new JPanel();
		TotalStudentPanel.setBackground(new Color(10, 76, 137));
		TotalStudentPanel.setBounds(25, 26, 180, 165);
		DashboardBottompanel.add(TotalStudentPanel);
		TotalStudentPanel.setLayout(null);
		
		JLabel TotalStudentLabel = new JLabel("Total Students");
		TotalStudentLabel.setForeground(new Color(255, 255, 255));
		TotalStudentLabel.setFont(new Font("Lato", Font.BOLD, 20));
		TotalStudentLabel.setBounds(10, 10, 160, 39);
		TotalStudentPanel.add(TotalStudentLabel);
		
		JLabel TotalStudentsNumberLabel = new JLabel("0");
		TotalStudentsNumberLabel.setFont(new Font("Lato", Font.BOLD, 50));
		TotalStudentsNumberLabel.setForeground(new Color(255, 255, 255));
		TotalStudentsNumberLabel.setBounds(60, 60, 60, 50);
		TotalStudentPanel.add(TotalStudentsNumberLabel);
		
		JPanel TotalTeachersPanel = new JPanel();
		TotalTeachersPanel.setBackground(new Color(10, 76, 137));
		TotalTeachersPanel.setBounds(309, 26, 180, 165);
		DashboardBottompanel.add(TotalTeachersPanel);
		TotalTeachersPanel.setLayout(null);
		
		JLabel TotalTeacherLabel = new JLabel("Total Teachers");
		TotalTeacherLabel.setForeground(Color.WHITE);
		TotalTeacherLabel.setFont(new Font("Lato", Font.BOLD, 20));
		TotalTeacherLabel.setBounds(10, 10, 150, 30);
		TotalTeachersPanel.add(TotalTeacherLabel);
		
		JLabel TotalTeacherNumberLabel = new JLabel("0");
		TotalTeacherNumberLabel.setFont(new Font("Lato", Font.BOLD, 50));
		TotalTeacherNumberLabel.setForeground(Color.WHITE);
		TotalTeacherNumberLabel.setBounds(60, 60, 60, 50);
		TotalTeachersPanel.add(TotalTeacherNumberLabel);
		
		JPanel TotalCoursePanel = new JPanel();
		TotalCoursePanel.setBackground(new Color(10, 76, 137));
		TotalCoursePanel.setBounds(591, 26, 180, 165);
		DashboardBottompanel.add(TotalCoursePanel);
		TotalCoursePanel.setLayout(null);
		
		JLabel TotalCourseLabel = new JLabel("Total Courses");
		TotalCourseLabel.setForeground(Color.WHITE);
		TotalCourseLabel.setFont(new Font("Lato", Font.BOLD, 20));
		TotalCourseLabel.setBounds(10, 10, 150, 30);
		TotalCoursePanel.add(TotalCourseLabel);
		
		JLabel TotalCoursesNumberLabel = new JLabel("0");
		TotalCoursesNumberLabel.setFont(new Font("Lato", Font.BOLD, 50));
		TotalCoursesNumberLabel.setForeground(Color.WHITE);
		TotalCoursesNumberLabel.setBounds(60, 60, 60, 50);
		TotalCoursePanel.add(TotalCoursesNumberLabel);
		
		 try {
		        Connection connection = DB_Connection.getConnection();

		        int totalStudents = getTotalCount(connection, "Student");
		        int totalTeachers = getTotalCount(connection, "Teacher");
		        int totalCourses = getTotalCount(connection, "Courses");

		        // Update labels with the fetched data
		        TotalStudentsNumberLabel.setText(Integer.toString(totalStudents));
		        TotalTeacherNumberLabel.setText(Integer.toString(totalTeachers));
		        TotalCoursesNumberLabel.setText(Integer.toString(totalCourses));

		        JPanel DashboardMiddlepanel = new JPanel();
		        DashboardMiddlepanel.setBounds(10, 311, 800, 410);
		        DashboardMiddlepanel.setBackground(new Color(229, 229, 229));
		        DashboardPanel.add(DashboardMiddlepanel);
		        DashboardMiddlepanel.setLayout(null);

		        JLabel StudentEnrollmentLabel = new JLabel("STUDENT ENROLLMENT");
		        StudentEnrollmentLabel.setBounds(10, 100, 240, 35);
		        StudentEnrollmentLabel.setFont(new Font("Lato", Font.BOLD, 20));
		        DashboardMiddlepanel.add(StudentEnrollmentLabel);

		        if (enrolledCourses != null && !enrolledCourses.isEmpty()) {
		            JLabel EnrolledCourseLabel = new JLabel("ENROLLED COURSE:");
		            EnrolledCourseLabel.setFont(new Font("Lato", Font.BOLD, 15));
		            EnrolledCourseLabel.setBounds(10, 140, 150, 30);
		            DashboardMiddlepanel.add(EnrolledCourseLabel);

		            JLabel DisplayEnrolledCourseLabel = new JLabel(enrolledCourses);
		            DisplayEnrolledCourseLabel.setFont(new Font("Lato", Font.BOLD, 15));
		            DisplayEnrolledCourseLabel.setBounds(170, 140, 150, 30);
		            DashboardMiddlepanel.add(DisplayEnrolledCourseLabel);

		            // Make the Student Enrollment label visible for students
		            StudentEnrollmentLabel.setVisible(true);
		        } else {
		            // Make the Student Enrollment label invisible for non-students
		            StudentEnrollmentLabel.setVisible(false);
		        }

		        JLabel WelcomeLabel = new JLabel("Welcome, " + userName + "!");
		        WelcomeLabel.setBounds(10, 10, 400, 40);
		        WelcomeLabel.setFont(new Font("Lato", Font.BOLD, 30));
		        DashboardMiddlepanel.add(WelcomeLabel);
		        
		     // Display the current day, date, and time
		        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE, d MMMM uuuu");
		        LocalDateTime dateTime = LocalDateTime.now();
		        String formattedDateTime = dateTime.format(formatter);

		        JLabel DateTimeLabel = new JLabel(formattedDateTime);
		        DateTimeLabel.setBounds(10, 48, 300, 20);
		        DateTimeLabel.setFont(new Font("Lato", Font.BOLD, 15));
		        DashboardMiddlepanel.add(DateTimeLabel);

		        JButton ViewProgressButton = new JButton("VIEW RESULT");
		        ViewProgressButton.setBackground(new Color(240, 240, 240));
		        ViewProgressButton.setForeground(new Color(10, 76, 137));
		        ViewProgressButton.setBounds(670, 10, 120, 35);
		        ViewProgressButton.setFont(new Font("Tahoma", Font.BOLD, 12));
		        ViewProgressButton.setFocusable(false);
		        DashboardMiddlepanel.add(ViewProgressButton);
		        
		        ViewProgressButton.addActionListener(new ActionListener() {
		            public void actionPerformed(ActionEvent e) {
		                openResultSheetForm();
		            }
		        });
		        
		        JButton AddResultButton = new JButton("Add Result");
		        AddResultButton.setForeground(new Color(10, 76, 137));
		        AddResultButton.setBackground(new Color(240, 240, 240));
		        AddResultButton.setFont(new Font("Lato", Font.BOLD, 15));
		        AddResultButton.setBounds(532, 10, 120, 35);
		        DashboardMiddlepanel.add(AddResultButton);
		        AddResultButton.setFocusable(false);
		        AddResultButton.addActionListener(new ActionListener() {
			        public void actionPerformed(ActionEvent e) {
			        		openAddResult();
			        	}
			        });
		        
		        AddResultButton.setVisible(Login_Main.isTeacher());
   
		        connection.close();
		    } catch (SQLException e) {
		        e.printStackTrace();
		    }
		}
	
	private int getTotalCount(Connection connection, String userType) throws SQLException {
	    String query;

	    switch (userType) {
	        case "Student":
	            query = "SELECT COUNT(*) FROM Student";
	            break;
	        case "Teacher":
	            query = "SELECT COUNT(*) FROM Teacher";
	            break;
	        case "Courses":  
	            query = "SELECT COUNT(*) FROM Course";
	            break;
	        default:
	            throw new IllegalArgumentException("Invalid userType: " + userType);
	    }
	    try (PreparedStatement preparedStatement = connection.prepareStatement(query);
	            ResultSet resultSet = preparedStatement.executeQuery()) {
	           if (resultSet.next()) {
	               return resultSet.getInt(1);
	           }
	       }

	       return 0;
	   }
	
	// Method to open the mail link
	private void openMailLink() {
	    try {
	        // Open the default web browser with the specified URL
	        Desktop.getDesktop().browse(new URI("https://mail.google.com/mail/np03cs4a220114@heraldcollege.edu.np"));
	    } catch (IOException | URISyntaxException ex) {
	        ex.printStackTrace();
	    }
	}

	
	 // Method to open the Delete Student form
    private void openResultSheetForm() {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                   ResultSheet_Main resultSheetForm = new ResultSheet_Main();
                   resultSheetForm.getFrame().setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
	
    private void openAddResult() {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                   AddResult_Main openAddResult = new AddResult_Main();
                   openAddResult.getFrame().setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
    
	// Method to open the signup page
	private void openSignupPage() {
	    // Hide all frames
	    frmDashboard.setVisible(false);
	    courseMain.getFrame().setVisible(false);
	    studentMain.getFrame().setVisible(false);
	    teacherMain.getFrame().setVisible(false);
	    settingsMain.getFrame().setVisible(false);

	    // Dispose all frames
	    frmDashboard.dispose();
	    courseMain.getFrame().dispose();
	    studentMain.getFrame().dispose();
	    teacherMain.getFrame().dispose();
	    settingsMain.getFrame().dispose();

	    // Create and display the signup frame
	    Signup_Main signupFrame = new Signup_Main();
	    signupFrame.getFrame().setVisible(true);
	}
	
	private void showDashboardFrame() {
	    // Show the dashboard frame
	    frmDashboard.setVisible(true);

	    // Set the position of LeftButtonpanel
	    LeftButtonpanel.setBounds(10, 10, 290, 730);

	    // Add the LeftButtonpanel to the dashboard frame's content pane
	    frmDashboard.getContentPane().add(LeftButtonpanel);

	    // Hide the course frame if it is currently visible
	    if (courseMain.getFrame().isVisible()) {
	        courseMain.getFrame().setVisible(false);
	    }

	    // Hide the student frame if it is currently visible
	    if (studentMain.getFrame().isVisible()) {
	        studentMain.getFrame().setVisible(false);
	    }

	    // Hide the teacher frame if it is currently visible
	    if (teacherMain.getFrame().isVisible()) {
	        teacherMain.getFrame().setVisible(false);
	    }
	    
	    if (settingsMain.getFrame().isVisible()) {
	    	settingsMain.getFrame().setVisible(false);
	    }
	}

	private void openCoursePanel() {
	    // Show the course frame
	    courseMain.getFrame().setVisible(true);

	    // Set the position of LeftButtonpanel
	    LeftButtonpanel.setBounds(10, 10, 290, 730);

	    // Add the LeftButtonpanel to the course frame's content pane
	    ((JFrame) courseMain.getFrame()).getContentPane().add(LeftButtonpanel);

	    // Hide the dashboard frame
	    frmDashboard.setVisible(false);

	    // Hide the student frame if it is currently visible
	    if (studentMain.getFrame().isVisible()) {
	        studentMain.getFrame().setVisible(false);
	    }

	    // Hide the teacher frame if it is currently visible
	    if (teacherMain.getFrame().isVisible()) {
	        teacherMain.getFrame().setVisible(false);
	    }
	    
	    if (settingsMain.getFrame().isVisible()) {
	    	settingsMain.getFrame().setVisible(false);
	    }
	}

	private void openStudentPanel() {
	    // Show the student frame
	    studentMain.getFrame().setVisible(true);

	    // Set the position of LeftButtonpanel
	    LeftButtonpanel.setBounds(10, 10, 290, 730);

	    // Add the LeftButtonpanel to the student frame's content pane
	    ((JFrame) studentMain.getFrame()).getContentPane().add(LeftButtonpanel);

	    // Hide the dashboard frame
	    frmDashboard.setVisible(false);

	    // Hide the course frame if it is currently visible
	    if (courseMain.getFrame().isVisible()) {
	        courseMain.getFrame().setVisible(false);
	    }

	    // Hide the teacher frame if it is currently visible
	    if (teacherMain.getFrame().isVisible()) {
	        teacherMain.getFrame().setVisible(false);
	    }
	    
	    if (settingsMain.getFrame().isVisible()) {
	    	settingsMain.getFrame().setVisible(false);
	    }
	}

	private void openTeacherPanel() {
	    // Show the teacher frame
	    teacherMain.getFrame().setVisible(true);

	    // Set the position of LeftButtonpanel
	    LeftButtonpanel.setBounds(10, 10, 290, 730);

	    // Add the LeftButtonpanel to the teacher frame's content pane
	    ((JFrame) teacherMain.getFrame()).getContentPane().add(LeftButtonpanel);

	    // Hide the dashboard frame
	    frmDashboard.setVisible(false);

	    // Hide the course frame if it is currently visible
	    if (courseMain.getFrame().isVisible()) {
	        courseMain.getFrame().setVisible(false);
	    }

	    // Hide the student frame if it is currently visible
	    if (studentMain.getFrame().isVisible()) {
	        studentMain.getFrame().setVisible(false);
	    }
	    
	    if (settingsMain.getFrame().isVisible()) {
	    	settingsMain.getFrame().setVisible(false);
	    }
	}
	
	private void openSettingsPanel() {
	    // Show the settings frame
	    settingsMain = new Settings_Main(userName); 
	    settingsMain.getFrame().setVisible(true);

	    // Set the position of LeftButtonpanel
	    LeftButtonpanel.setBounds(10, 10, 290, 730);

	    // Add the LeftButtonpanel to the settings frame's content pane
	    ((JFrame) settingsMain.getFrame()).getContentPane().add(LeftButtonpanel);

	    // Hide the dashboard frame
	    frmDashboard.setVisible(false);

	    // Check if any other panels are currently visible and hide them
	    if (courseMain.getFrame().isVisible()) {
	        courseMain.getFrame().setVisible(false);
	    }

	    if (studentMain.getFrame().isVisible()) {
	        studentMain.getFrame().setVisible(false);
	    }

	    if (teacherMain.getFrame().isVisible()) {
	        teacherMain.getFrame().setVisible(false);
	    }
	}
}