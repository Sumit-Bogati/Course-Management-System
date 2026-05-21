package Main.Java;


import java.awt.EventQueue;
import java.awt.Window;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import Main.Java.Backend.DB_Connection;

public class Settings_Main {

	private JFrame frame;
    private JPasswordField oldPasswordField;
    private JPasswordField newPasswordField;
    private String username;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Settings_Main window = new Settings_Main();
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
    public Settings_Main() {
        this.username = ""; 
        initialize();
    }
	public Settings_Main(String username) {
        this.username = username;
        initialize();
    }

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(250, 10, 1150, 800);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JPanel SettingsPanel = new JPanel();
		SettingsPanel.setLayout(null);
		SettingsPanel.setBounds(308, 10, 818, 730);
		frame.getContentPane().add(SettingsPanel);
		
		JPanel SettingsTopPanel = new JPanel();
		SettingsTopPanel.setLayout(null);
		SettingsTopPanel.setBackground(new Color(10, 76, 137));
		SettingsTopPanel.setBounds(10, 10, 800, 60);
		SettingsPanel.add(SettingsTopPanel);
		
		JLabel SettingsLabel = new JLabel("SETTINGS");
		SettingsLabel.setForeground(Color.WHITE);
		SettingsLabel.setFont(new Font("Roboto", Font.BOLD, 25));
		SettingsLabel.setBounds(10, 10, 120, 30);
		SettingsTopPanel.add(SettingsLabel);
		
		JPanel SettingsMiddlepanel = new JPanel();
		SettingsMiddlepanel.setBackground(new Color(229, 229, 229));
		SettingsMiddlepanel.setBounds(10, 80, 800, 641);
		SettingsPanel.add(SettingsMiddlepanel);
		SettingsMiddlepanel.setLayout(null);
		
		JLabel SecurityAndLoginLabel = new JLabel("SECURITY AND LOGIN");
		SecurityAndLoginLabel.setBounds(10, 10, 210, 30);
		SecurityAndLoginLabel.setFont(new Font("Lato", Font.BOLD, 20));
		SettingsMiddlepanel.add(SecurityAndLoginLabel);
		
		JLabel OldPasswordLabel = new JLabel("Enter Your Old Password");
		OldPasswordLabel.setBounds(10, 60, 179, 24);
		OldPasswordLabel.setFont(new Font("Lato", Font.BOLD, 15));
		SettingsMiddlepanel.add(OldPasswordLabel);
		
		JLabel NewPasswordLabel = new JLabel("Enter Your New Password");
		NewPasswordLabel.setBounds(10, 140, 194, 24);
		NewPasswordLabel.setFont(new Font("Lato", Font.BOLD, 15));
		SettingsMiddlepanel.add(NewPasswordLabel);
		
		oldPasswordField = new JPasswordField();
		oldPasswordField.setFont(new Font("Lato", Font.BOLD, 15));
		oldPasswordField.setBounds(10, 90, 264, 24);
        SettingsMiddlepanel.add(oldPasswordField);

        newPasswordField = new JPasswordField();
        newPasswordField.setFont(new Font("Lato", Font.BOLD, 15));
        newPasswordField.setBounds(10, 174, 264, 24);
        SettingsMiddlepanel.add(newPasswordField);

        JButton updateButton = new JButton("CHANGE");
        updateButton.setBackground(new Color(10, 76, 137));
        updateButton.setForeground(new Color(255, 255, 255));
        updateButton.setBounds(10, 237, 100, 30);
        updateButton.setFont(new Font("Lato", Font.BOLD, 15));
        SettingsMiddlepanel.add(updateButton);
        updateButton.setFocusable(false);
        
        JLabel HelpLabel = new JLabel("Help & Services");
        HelpLabel.setFont(new Font("Lato", Font.BOLD, 18));
        HelpLabel.setBounds(10, 349, 150, 30);
        SettingsMiddlepanel.add(HelpLabel);
        
        JLabel EmailLabel = new JLabel("If You Find Any Difficulty Using App");
        EmailLabel.setFont(new Font("Lato", Font.BOLD, 15));
        EmailLabel.setBounds(10, 389, 300, 60);
        SettingsMiddlepanel.add(EmailLabel);
        
        JLabel MailLabel = new JLabel("Email : heraldcollege.edu.np");
        MailLabel.setFont(new Font("Lato", Font.BOLD, 15));
        MailLabel.setBounds(10, 459, 300, 30);
        SettingsMiddlepanel.add(MailLabel);

        updateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updatePassword();
            }
        });
    }

    private void updatePassword() {
        String oldPassword = new String(oldPasswordField.getPassword());
        String newPassword = new String(newPasswordField.getPassword());

        try {
            if (validateOldPassword("Student", oldPassword) || validateOldPassword("Teacher", oldPassword)) {
                updatePasswordInDatabase(newPassword);
            } else {
                JOptionPane.showMessageDialog(frame, "Incorrect old password!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(frame, "Database error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private boolean validateOldPassword(String userType, String oldPassword) throws SQLException {
        try (Connection connection = DB_Connection.getConnection()) {
            String query = "SELECT * FROM " + userType + " WHERE username = ? AND password = ?";
            try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
                preparedStatement.setString(1, username);
                preparedStatement.setString(2, oldPassword);

                ResultSet resultSet = preparedStatement.executeQuery();

                return resultSet.next();
            }
        }
    }

    private void updatePasswordInDatabase(String newPassword) throws SQLException {
        try (Connection connection = DB_Connection.getConnection()) {
            String queryStudent = "UPDATE Student SET password = ? WHERE username = ?";
            String queryTeacher = "UPDATE Teacher SET password = ? WHERE username = ?";
            int rowsAffected;

            try (PreparedStatement preparedStatement = connection.prepareStatement(queryStudent)) {
                preparedStatement.setString(1, newPassword);
                preparedStatement.setString(2, username);
                rowsAffected = preparedStatement.executeUpdate();
            }

            if (rowsAffected == 0) {
                // If no rows were affected in the student table, try updating in the teacher table
                try (PreparedStatement preparedStatement = connection.prepareStatement(queryTeacher)) {
                    preparedStatement.setString(1, newPassword);
                    preparedStatement.setString(2, username);
                    rowsAffected = preparedStatement.executeUpdate();
                }
            }

            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(frame, "Password updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(frame, "Failed to update password!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

	public Window getFrame() {
		return frame;
	}
}
