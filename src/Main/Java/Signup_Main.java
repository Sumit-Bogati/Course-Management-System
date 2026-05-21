package Main.Java;

import java.awt.EventQueue; 
import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JPanel;
import java.awt.Color;
import javax.swing.ImageIcon;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.sql.DatabaseMetaData;



import Main.Java.Backend.*;

public class Signup_Main {

	private JFrame frmSignupFrame;
	private JTextField UsernametextField;
	private JPasswordField PasswordField;
	private JTextField EmailField;
	
	public JFrame getFrame() {
        return frmSignupFrame;
    }

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Signup_Main window = new Signup_Main();
					window.frmSignupFrame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public Signup_Main() {
		DB_Connection.initializeTables();
		initialize();
	}

	private void initialize() {
		frmSignupFrame = new JFrame();
		frmSignupFrame.getContentPane().setBackground(new Color(240, 240, 240));
		frmSignupFrame.setTitle("SIGNUP FRAME");
		frmSignupFrame.setBounds(550, 70, 550, 700);
		frmSignupFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmSignupFrame.getContentPane().setLayout(null);
		
		JPanel SingupToPanel = new JPanel();
		SingupToPanel.setBackground(new Color(10, 76, 137));
		SingupToPanel.setBounds(10, 10, 516, 64);
		frmSignupFrame.getContentPane().add(SingupToPanel);
		SingupToPanel.setLayout(null);
		
		JLabel SignupWelcomeLabel = new JLabel("Welcome To Signup Panel\r\n");
		SignupWelcomeLabel.setForeground(new Color(255, 255, 255));
		SignupWelcomeLabel.setFont(new Font("Roboto", Font.BOLD, 30));
		SignupWelcomeLabel.setBackground(new Color(240, 240, 240));
		SignupWelcomeLabel.setBounds(84, 10, 363, 41);
		SingupToPanel.add(SignupWelcomeLabel);
		
		UsernametextField = new JTextField();
		UsernametextField.setFont(new Font("Lato", Font.BOLD, 15));
		UsernametextField.setBounds(170, 250, 200, 25);
		frmSignupFrame.getContentPane().add(UsernametextField);
		UsernametextField.setColumns(10);
		
		JLabel UsernameLabel = new JLabel("Username");
		UsernameLabel.setBounds(170, 220, 80, 30);
		frmSignupFrame.getContentPane().add(UsernameLabel);
		UsernameLabel.setForeground(Color.BLACK);
		UsernameLabel.setFont(new Font("Lato", Font.BOLD, 15));
		
		JLabel CourseImageLabel = new JLabel("New label");
		CourseImageLabel.setBounds(217, 120, 90, 90);
		frmSignupFrame.getContentPane().add(CourseImageLabel);
		CourseImageLabel.setIcon(new ImageIcon(Signup_Main.class.getResource("/icon/course.png")));
		
		JLabel CMSLabel = new JLabel("Course Management System");
		CMSLabel.setBounds(118, 84, 319, 46);
		frmSignupFrame.getContentPane().add(CMSLabel);
		CMSLabel.setForeground(Color.BLACK);
		CMSLabel.setFont(new Font("Roboto", Font.BOLD, 23));
		
		JLabel PasswordLabel = new JLabel("Password");
		PasswordLabel.setFont(new Font("Lato", Font.BOLD, 15));
		PasswordLabel.setBounds(170, 340, 80, 30);
		frmSignupFrame.getContentPane().add(PasswordLabel);
		
		PasswordField = new JPasswordField();
		PasswordField.setFont(new Font("Lato", Font.BOLD, 15));
		PasswordField.setBounds(170, 370, 200, 25);
		frmSignupFrame.getContentPane().add(PasswordField);
		
		JLabel EmailLabel = new JLabel("Email");
		EmailLabel.setFont(new Font("Lato", Font.BOLD, 15));
		EmailLabel.setBounds(170, 280, 80, 30);
		frmSignupFrame.getContentPane().add(EmailLabel);
		
		EmailField = new JTextField();
		EmailField.setFont(new Font("Lato", Font.BOLD, 15));
		EmailField.setBounds(170, 310, 200, 25);
		frmSignupFrame.getContentPane().add(EmailField);
		EmailField.setColumns(10);
		
		JComboBox UserModecomboBox = new JComboBox();
		UserModecomboBox.setBackground(new Color(242, 242, 242));
		UserModecomboBox.setFont(new Font("Lato", Font.BOLD, 15));
		UserModecomboBox.setModel(new DefaultComboBoxModel(new String[] {"Select User Mode", "Student"}));
		UserModecomboBox.setBounds(170, 420, 200, 25);
		frmSignupFrame.getContentPane().add(UserModecomboBox);
		
		JComboBox CoursecomboBox = new JComboBox();
		CoursecomboBox.setBackground(new Color(242, 242, 242));
		CoursecomboBox.setFont(new Font("Lato", Font.BOLD, 15));
		CoursecomboBox.setModel(new DefaultComboBoxModel(new String[] {"BIT", "BIBM", "IMBA"}));
		CoursecomboBox.setBounds(170, 470, 200, 25);
		CoursecomboBox.setVisible(false);
		frmSignupFrame.getContentPane().add(CoursecomboBox);
		
		UserModecomboBox.addActionListener(e -> {
            if (UserModecomboBox.getSelectedItem().equals("Student")) {
            	CoursecomboBox.setVisible(true);
            } else {
            	CoursecomboBox.setVisible(false);
            }
        });
      
		
		JButton SignupButton = new JButton("Signup");
		SignupButton.setForeground(new Color(240, 240, 240));
		SignupButton.setBackground(new Color(10, 76, 137));
		SignupButton.setFont(new Font("Roboto", Font.BOLD, 15));
		SignupButton.setBounds(129, 536, 100, 30);
		SignupButton.setFocusable(false);
		frmSignupFrame.getContentPane().add(SignupButton);
		SignupButton.addActionListener(new ActionListener() {
		    @Override
		    public void actionPerformed(ActionEvent e) {
		        // Retrieve user input
		        String username = UsernametextField.getText().trim();
		        String password = new String(PasswordField.getPassword());
		        String email = EmailField.getText().trim();
		        String userType = UserModecomboBox.getSelectedItem().toString();
		        String course = CoursecomboBox.isVisible() ? CoursecomboBox.getSelectedItem().toString() : "";

		        // Validate input
		        if (username.isEmpty() || password.isEmpty() || email.isEmpty() || userType.equals("Select User Mode")) {
		            // Display an error popup for empty fields
		            JOptionPane.showMessageDialog(frmSignupFrame, "All fields must be filled!", "Error", JOptionPane.ERROR_MESSAGE);
		            return;
		        }

		        // Additional validation for username
		        if (!username.matches(".*\\D.*")) {
		            // Display an error popup for a username containing numeric characters
		            JOptionPane.showMessageDialog(frmSignupFrame, "Username cannot contain numeric characters!", "Error", JOptionPane.ERROR_MESSAGE);
		            return;
		        }

		        // Insert data into the database based on user type
		        try (Connection connection = DB_Connection.getConnection()) {
		            String insertQuery = "";

		            switch (userType) {
		                case "Student":
		                    insertQuery = "INSERT INTO student (username, password, email, course) VALUES (?, ?, ?, ?)";
		                    break;
		                default:
		                    // Handle invalid user type
		                    JOptionPane.showMessageDialog(frmSignupFrame, "Invalid User Type!", "Error", JOptionPane.ERROR_MESSAGE);
		                    return;
		            }

		            try (PreparedStatement insertStatement = connection.prepareStatement(insertQuery)) {
		                insertStatement.setString(1, username);
		                insertStatement.setString(2, password);
		                insertStatement.setString(3, email);

		                // Set additional parameters based on user type
		                switch (userType) {
		                    case "Student":
		                        insertStatement.setString(4, course);
		                        break;
		                }

		                int rowsAffected = insertStatement.executeUpdate();

		                if (rowsAffected > 0) {
		                    // Display a success popup
		                	JOptionPane.showMessageDialog(frmSignupFrame, "User registered successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
		                    System.out.println("User registered successfully!");

		                    // Clear text fields after successful registration
		                    UsernametextField.setText("");
		                    PasswordField.setText("");
		                    EmailField.setText("");
		                    UserModecomboBox.setSelectedIndex(0);
		                    
		                } else {
		                    // Display an error popup
		                    JOptionPane.showMessageDialog(frmSignupFrame, "Error registering user!", "Error", JOptionPane.ERROR_MESSAGE);
		                    System.out.println("Error registering user!");
		                }
		            }
		        } catch (SQLException ex) {
		            ex.printStackTrace();
		            // Display an error popup for database connection issues
		            JOptionPane.showMessageDialog(frmSignupFrame, "Database error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		        }
		    }
		});
		
		JButton LoginButton = new JButton("Login");
		LoginButton.setForeground(new Color(240, 240, 240));
		LoginButton.setBackground(new Color(10, 76, 137));
		LoginButton.setFont(new Font("Roboto", Font.BOLD, 15));
		LoginButton.setBounds(313, 536, 100, 30);
		LoginButton.setFocusable(false);
		frmSignupFrame.getContentPane().add(LoginButton);
		
		LoginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frmSignupFrame.dispose(); 
                Login_Main loginFrame = new Login_Main();
                loginFrame.getFrame().setVisible(true);
            }
        });

	}	
	
}