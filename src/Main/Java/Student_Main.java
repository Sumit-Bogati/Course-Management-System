package Main.Java;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Window;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import Main.Java.Backend.DB_Connection;

public class Student_Main {

    private JFrame frmStudentsFrame;
    private JTable studentTable;
    private JTextField StudentSearchField;
    private JLabel notFoundLabel;
    private DefaultTableModel tableModel;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Student_Main window = new Student_Main();
                    window.frmStudentsFrame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public Student_Main() {
        initialize();
    }

    private void initialize() {
        frmStudentsFrame = new JFrame();
        frmStudentsFrame.setTitle("STUDENTS FRAME");
        frmStudentsFrame.setBounds(250, 10, 1150, 800);
        frmStudentsFrame.getContentPane().setLayout(null);

        JPanel studentPanel = new JPanel();
        studentPanel.setBounds(308, 10, 818, 730);
        frmStudentsFrame.getContentPane().add(studentPanel);
        studentPanel.setLayout(null);

        JPanel studentTopPanel = new JPanel();
        studentTopPanel.setBounds(10, 10, 800, 60);
        studentTopPanel.setLayout(null);
        studentTopPanel.setBackground(new Color(10, 76, 137));
        studentPanel.add(studentTopPanel);

        JLabel studentLabel = new JLabel("STUDENTS");
        studentLabel.setBackground(new Color(10, 76, 137));
        studentLabel.setForeground(Color.WHITE);
        studentLabel.setFont(new Font("Roboto", Font.BOLD, 25));
        studentLabel.setBounds(10, 10, 130, 30);
        studentTopPanel.add(studentLabel);

        JPanel studentMiddlePanel = new JPanel();
        studentMiddlePanel.setBounds(10, 80, 800, 640);
        studentMiddlePanel.setBackground(new Color(229, 229, 229));
        studentPanel.add(studentMiddlePanel);

        // Create the table model
        tableModel = new DefaultTableModel();
        tableModel.addColumn("ID");
        tableModel.addColumn("Username");
        tableModel.addColumn("Email");
        tableModel.addColumn("Course");

        // Create the JTable with the table model
        studentTable = new JTable(tableModel);
        studentTable.setRowSelectionAllowed(false);
        studentTable.setEnabled(false);
        studentTable.setFont(new Font("Lato", Font.PLAIN, 14));
        studentTable.setRowHeight(35);

        // Set the font for the column headers
        JTableHeader header = studentTable.getTableHeader();
        header.setFont(new Font("Lato", Font.BOLD, 16));
        header.setBackground(Color.decode("#0a4c89"));
        header.setForeground(Color.decode("#f0f0f0"));;
        studentMiddlePanel.setLayout(null);

        // Add the JTable to a JScrollPane to enable scrolling
        JScrollPane studentTablePane = new JScrollPane(studentTable);
        studentTablePane.setBounds(10, 100, 780, 500);
        studentMiddlePanel.add(studentTablePane);

        StudentSearchField = new JTextField();
        StudentSearchField.setFont(new Font("Lato", Font.BOLD, 15));
        StudentSearchField.setBounds(10, 30, 254, 30);
        studentMiddlePanel.add(StudentSearchField);

        notFoundLabel = new JLabel("");
        notFoundLabel.setBounds(10, 65, 188, 25);
        notFoundLabel.setForeground(Color.RED);
        notFoundLabel.setFont(new Font("Lato", Font.BOLD, 15));
        studentMiddlePanel.add(notFoundLabel);
        
        JButton AddStudentsButton = new JButton("ADD");
        AddStudentsButton.setBackground(new Color(10, 76, 137));
        AddStudentsButton.setForeground(new Color(255, 255, 255));
        AddStudentsButton.setFont(new Font("Lato", Font.BOLD, 15));
        AddStudentsButton.setBounds(578, 29, 100, 30);
        studentMiddlePanel.add(AddStudentsButton);
        
     // ActionListener for the "Add Students" button
        AddStudentsButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (Login_Main.isAdmin()) {
                    openAddStudentsForm();
                } else {
                    JOptionPane.showMessageDialog(frmStudentsFrame, "Only admin can perform this action.", "Access Denied", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        AddStudentsButton.setVisible(Login_Main.isAdmin());


        
        JButton DeleteStudentsButton = new JButton("DELETE");
        DeleteStudentsButton.setBackground(new Color(10, 76, 137));
        DeleteStudentsButton.setForeground(new Color(255, 255, 255));
        DeleteStudentsButton.setFont(new Font("Lato", Font.BOLD, 15));
        DeleteStudentsButton.setBounds(690, 29, 100, 30);
        studentMiddlePanel.add(DeleteStudentsButton);
        
        JLabel lblSearchForStudents = new JLabel("Search For Students");
        lblSearchForStudents.setFont(new Font("Lato", Font.BOLD, 15));
        lblSearchForStudents.setBounds(10, 10, 140, 13);
        studentMiddlePanel.add(lblSearchForStudents);
        
        // ActionListener for the "Delete Students" button
        DeleteStudentsButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (Login_Main.isAdmin()) {
                    openDeleteStudentsForm();
                } else {
                    JOptionPane.showMessageDialog(frmStudentsFrame, "Only admin can perform this action.", "Access Denied", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        DeleteStudentsButton.setVisible(Login_Main.isAdmin());

        
      

        // Document listener for real-time search as the user types
        StudentSearchField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void changedUpdate(DocumentEvent e) {
                updateSearch();
            }

            @Override
            public void insertUpdate(DocumentEvent e) {
                updateSearch();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                updateSearch();
            }

            private void updateSearch() {
                String searchTerm = StudentSearchField.getText().trim();
                fetchAndDisplayStudents(searchTerm);
            }
        });

        // Initial fetch and display of all students
        fetchAndDisplayStudents("");
    }

    void fetchAndDisplayStudents(String searchTerm) {
        tableModel.setRowCount(0); // Clear the table before displaying new results
        notFoundLabel.setText(""); // Clear the "Student not available" message

        try {
            Connection connection = DB_Connection.getConnection();

            String query;
            if (searchTerm.isEmpty()) {
                query = "SELECT * FROM student";
            } else {
                query = "SELECT * FROM student WHERE username LIKE ?";
            }

            PreparedStatement preparedStatement = connection.prepareStatement(query);

            if (!searchTerm.isEmpty()) {
                preparedStatement.setString(1, "%" + searchTerm + "%");
            }

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                String id = resultSet.getString("ID");
                String username = resultSet.getString("username");
                String email = resultSet.getString("email");
                String course = resultSet.getString("Course");

                // Add row to the table model
                tableModel.addRow(new String[]{id, username, email, course});
            }

            if (tableModel.getRowCount() == 0) {
                notFoundLabel.setText("Student not available");
            }

            resultSet.close();
            preparedStatement.close();
            connection.close();

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public Window getFrame() {
        return frmStudentsFrame;
    }
    
    private void openAddStudentsForm() {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    AddStudents_Main addStudentsForm = new AddStudents_Main(Student_Main.this);
                    addStudentsForm.getFrame().setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
    
 // Method to open the Delete Student form
    private void openDeleteStudentsForm() {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    DeleteStudent_Main deleteStudentsForm = new DeleteStudent_Main(Student_Main.this);
                    deleteStudentsForm.getFrame().setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
    
   
}