package Main.Java;

import java.awt.EventQueue; 
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.ImageIcon;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import Main.Java.Backend.DB_Connection;

public class Login_Main {

    private JFrame frmLoginFrame;
    private JTextField textField;
    private JPasswordField passwordField;
    private JComboBox UserModecomboBox;
    private String userName;
    public static boolean isAdmin = false;
    public static boolean isTeacher = false;


    public JFrame getFrame() {
        return frmLoginFrame;
    }
    
    public static boolean isAdmin() {
        return isAdmin;
    }
    
    public static boolean isTeacher() {
        return isTeacher;
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Login_Main window = new Login_Main();
                    window.frmLoginFrame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }


    public Login_Main() {
        initialize();
    }

    private void initialize() {
        frmLoginFrame = new JFrame();
        frmLoginFrame.setTitle("LOGIN FRAME");
        frmLoginFrame.setBounds(550, 90, 500, 600);
        frmLoginFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frmLoginFrame.getContentPane().setLayout(null);

        JPanel SingupToPanel = new JPanel();
        SingupToPanel.setLayout(null);
        SingupToPanel.setBackground(new Color(10, 76, 137));
        SingupToPanel.setBounds(10, 0, 466, 61);
        frmLoginFrame.getContentPane().add(SingupToPanel);

        JLabel LoginWelcomeLabel = new JLabel("Welcome To Login Panel\r\n");
        LoginWelcomeLabel.setForeground(Color.WHITE);
        LoginWelcomeLabel.setFont(new Font("Roboto", Font.BOLD, 30));
        LoginWelcomeLabel.setBackground(new Color(240, 240, 240));
        LoginWelcomeLabel.setBounds(72, 10, 338, 41);
        SingupToPanel.add(LoginWelcomeLabel);

        JLabel CMSLabel = new JLabel("Course Management System");
        CMSLabel.setForeground(Color.BLACK);
        CMSLabel.setFont(new Font("Roboto", Font.BOLD, 23));
        CMSLabel.setBounds(100, 71, 310, 46);
        frmLoginFrame.getContentPane().add(CMSLabel);

        JLabel CourseImageLabel = new JLabel("New label");
        CourseImageLabel.setIcon(new ImageIcon(Login_Main.class.getResource("/icon/course.png")));
        CourseImageLabel.setBounds(199, 112, 90, 90);
        frmLoginFrame.getContentPane().add(CourseImageLabel);

        textField = new JTextField();
        textField.setFont(new Font("Lato", Font.BOLD, 15));
        textField.setColumns(10);
        textField.setBounds(141, 240, 200, 25);
        frmLoginFrame.getContentPane().add(textField);

        JLabel UsernameLabel = new JLabel("Username");
        UsernameLabel.setForeground(Color.BLACK);
        UsernameLabel.setFont(new Font("Lato", Font.BOLD, 15));
        UsernameLabel.setBounds(141, 210, 80, 30);
        frmLoginFrame.getContentPane().add(UsernameLabel);

        JLabel PasswordLabel = new JLabel("Password");
        PasswordLabel.setFont(new Font("Lato", Font.BOLD, 15));
        PasswordLabel.setBounds(141, 270, 80, 30);
        frmLoginFrame.getContentPane().add(PasswordLabel);

        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Lato", Font.BOLD, 15));
        passwordField.setBounds(141, 300, 200, 25);
        frmLoginFrame.getContentPane().add(passwordField);

        UserModecomboBox = new JComboBox();
        UserModecomboBox.setModel(new DefaultComboBoxModel(new String[] {"Select User Mode", "Student", "Teacher", "Admin"}));
        UserModecomboBox.setFont(new Font("Lato", Font.BOLD, 15));
        UserModecomboBox.setBackground(new Color(242, 242, 242));
        UserModecomboBox.setBounds(141, 350, 200, 25);
        frmLoginFrame.getContentPane().add(UserModecomboBox);

        JButton LoginButton = new JButton("Login");
        LoginButton.setFont(new Font("Roboto", Font.BOLD, 15));
        LoginButton.setForeground(new Color(240, 240, 240));
        LoginButton.setBackground(new Color(10, 76, 137));
        LoginButton.setBounds(100, 415, 100, 30);
        LoginButton.setFocusable(false);
        frmLoginFrame.getContentPane().add(LoginButton);

        JButton SignupButton = new JButton("Signup");
        SignupButton.setFont(new Font("Roboto", Font.BOLD, 15));
        SignupButton.setForeground(new Color(240, 240, 240));
        SignupButton.setBackground(new Color(10, 76, 137));
        SignupButton.setBounds(284, 415, 100, 30);
        SignupButton.setFocusable(false);
        frmLoginFrame.getContentPane().add(SignupButton);

        SignupButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frmLoginFrame.dispose(); // Close the Login_Main window
                new Signup_Main().getFrame().setVisible(true);
            }
        });


        LoginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Retrieve user input
                String username = textField.getText().trim();
                String password = new String(passwordField.getPassword());
                String userType = UserModecomboBox.getSelectedItem().toString();

                // Validate input
                if (username.isEmpty() || password.isEmpty() || userType.equals("Select User Mode")) {
                    // Display an error popup for empty fields
                    JOptionPane.showMessageDialog(frmLoginFrame, "All fields must be filled!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Check if username and password match in the appropriate table based on user type
                try (Connection connection = DB_Connection.getConnection()) {
                    String query = "";
                    switch (userType) {
                        case "Student":
                            query = "SELECT * FROM student WHERE username = ? AND password = ?";
                            break;
                        case "Teacher":
                            query = "SELECT * FROM teacher WHERE username = ? AND password = ?";
                            break;
                        case "Admin":
                            query = "SELECT * FROM admin WHERE username = ? AND password = ?";
                            break;
                        default:
                            // Handle invalid user type
                            JOptionPane.showMessageDialog(frmLoginFrame, "Invalid User Type!", "Error", JOptionPane.ERROR_MESSAGE);
                            return;
                    }

                    try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
                        preparedStatement.setString(1, username); // Set username parameter
                        preparedStatement.setString(2, password);

                        ResultSet resultSet = preparedStatement.executeQuery();

                        if (resultSet.next()) {
                            // Display a success popup
                            JOptionPane.showMessageDialog(frmLoginFrame, "Login successful!", "Success", JOptionPane.INFORMATION_MESSAGE);

                            // Close the login window
                            frmLoginFrame.dispose();

                            isAdmin = userType.equals("Admin");
                            userName = resultSet.getString("username");
                            isTeacher =  userType.equals("Teacher");

                            if (userType.equals("Student")) {
                                String enrolledCourses = resultSet.getString("course");
                                // Pass enrolled courses and user's name information to the Dashboard_Main class
                                new Dashboard_Main(enrolledCourses, userName).getFrame().setVisible(true);
                            } else {
                                // For non-student users, retrieve the user's name and pass it to the Dashboard_Main class
                                new Dashboard_Main(null, userName).getFrame().setVisible(true);
                            }
                        } else {
                            // Display an error popup if login fails
                            JOptionPane.showMessageDialog(frmLoginFrame, "Invalid username or password!", "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                } catch (SQLException ex) {
                    ex.printStackTrace();
                    // Display an error popup for database connection issues
                    JOptionPane.showMessageDialog(frmLoginFrame, "Database error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }
}
