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
import java.sql.DatabaseMetaData;

import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import Main.Java.Backend.DB_Connection;

public class Teacher_Main {

    private JFrame frmTeachers;
    private JTable teacherTable;
    private JLabel notFoundLabel;
    private JTextField teacherSearchField;
    private DefaultTableModel tableModel;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Teacher_Main window = new Teacher_Main();
                    window.frmTeachers.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public Teacher_Main() {
        initialize();
    }

    private void initialize() {
        frmTeachers = new JFrame();
        frmTeachers.setTitle("TEACHERS");
        frmTeachers.setBounds(250, 10, 1150, 800);
        frmTeachers.getContentPane().setLayout(null);

        JPanel teachersPanel = new JPanel();
        teachersPanel.setBounds(308, 10, 818, 730);
        frmTeachers.getContentPane().add(teachersPanel);
        teachersPanel.setLayout(null);

        JPanel teacherTopPanel = new JPanel();
        teacherTopPanel.setBounds(10, 10, 800, 60);
        teacherTopPanel.setLayout(null);
        teacherTopPanel.setBackground(new Color(10, 76, 137));
        teachersPanel.add(teacherTopPanel);

        JLabel teacherLabel = new JLabel("TEACHERS");
        teacherLabel.setForeground(new Color(240, 240, 240));
        teacherLabel.setFont(new Font("Roboto", Font.BOLD, 25));
        teacherLabel.setBounds(10, 10, 140, 30);
        teacherTopPanel.add(teacherLabel);

        JPanel teacherMiddlePanel = new JPanel();
        teacherMiddlePanel.setBounds(10, 80, 800, 641);
        teacherMiddlePanel.setBackground(new Color(229, 229, 229));
        teachersPanel.add(teacherMiddlePanel);
        teacherMiddlePanel.setLayout(null);

        // Create the table model
        tableModel = new DefaultTableModel();
        tableModel.addColumn("ID");
        tableModel.addColumn("Username"); 
        tableModel.addColumn("Email");  
        tableModel.addColumn("Assigned Module");

        // Create the JTable with the table model
        teacherTable = new JTable(tableModel);
        teacherTable.setRowSelectionAllowed(false);
        teacherTable.setEnabled(false);
        teacherTable.setFont(new Font("Lato", Font.PLAIN, 14));
        teacherTable.setRowHeight(35);

        // Set the font for the column headers
        JTableHeader header = teacherTable.getTableHeader();
        header.setFont(new Font("Lato", Font.BOLD, 16));
        header.setBackground(Color.decode("#0a4c89"));
        header.setForeground(Color.decode("#f0f0f0"));
        teacherMiddlePanel.setLayout(null);

        // Add the JTable to a JScrollPane to enable scrolling
        JScrollPane teacherTablePane = new JScrollPane(teacherTable);
        teacherTablePane.setEnabled(false);
        teacherTablePane.setBounds(10, 100, 780, 500);
        teacherMiddlePanel.add(teacherTablePane);

        teacherSearchField = new JTextField();
        teacherSearchField.setFont(new Font("Lato", Font.BOLD, 15));
        teacherSearchField.setBounds(10, 30, 254, 30);
        teacherMiddlePanel.add(teacherSearchField);
        
        notFoundLabel = new JLabel("");
        notFoundLabel.setBounds(10, 65, 188, 25);
        notFoundLabel.setForeground(Color.RED);
        notFoundLabel.setFont(new Font("Lato", Font.BOLD, 15));
        teacherMiddlePanel.add(notFoundLabel);
        
        JButton AddTeacherButton = new JButton("ADD");
        AddTeacherButton.setForeground(new Color(255, 255, 255));
        AddTeacherButton.setBackground(new Color(10, 76, 137));
        AddTeacherButton.setFont(new Font("Lato", Font.BOLD, 15));
        AddTeacherButton.setBounds(332, 29, 100, 30);
        teacherMiddlePanel.add(AddTeacherButton);
        
        AddTeacherButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (Login_Main.isAdmin()) {
                    openAddTeacherForm();
                } else {
                    JOptionPane.showMessageDialog(frmTeachers, "Only admin can perform this action.", "Access Denied", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        AddTeacherButton.setVisible(Login_Main.isAdmin());


        
        JButton EditTeacherButton = new JButton("EDIT");
        EditTeacherButton.setBackground(new Color(10, 76, 137));
        EditTeacherButton.setForeground(new Color(255, 255, 255));
        EditTeacherButton.setFont(new Font("Lato", Font.BOLD, 15));
        EditTeacherButton.setBounds(452, 28, 100, 30);
        teacherMiddlePanel.add(EditTeacherButton);
        EditTeacherButton.setFocusable(false);
        
        EditTeacherButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (Login_Main.isAdmin()) {
                    editAddTeacherForm();
                } else {
                    JOptionPane.showMessageDialog(frmTeachers, "Only admin can perform this action.", "Access Denied", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        EditTeacherButton.setVisible(Login_Main.isAdmin());

        
        JButton DeleteTeacherButton = new JButton("DELETE");
        DeleteTeacherButton.setBackground(new Color(10, 76, 137));
        DeleteTeacherButton.setForeground(new Color(255, 255, 255));
        DeleteTeacherButton.setFont(new Font("Lato", Font.BOLD, 15));
        DeleteTeacherButton.setBounds(571, 28, 100, 30);
        teacherMiddlePanel.add(DeleteTeacherButton);
        DeleteTeacherButton.setFocusable(false);
        
        // ActionListener for the "Delete Teacher" button
        DeleteTeacherButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (Login_Main.isAdmin()) {
                    deleteAddTeacherForm();
                } else {
                    JOptionPane.showMessageDialog(frmTeachers, "Only admin can perform this action.", "Access Denied", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        DeleteTeacherButton.setVisible(Login_Main.isAdmin());

        
        JLabel lblSearchForTeachers = new JLabel("Search For Teachers");
        lblSearchForTeachers.setFont(new Font("Lato", Font.BOLD, 15));
        lblSearchForTeachers.setBounds(10, 10, 140, 13);
        teacherMiddlePanel.add(lblSearchForTeachers);
        
        JButton AssignTeacherButton = new JButton("ASSIGN");
        AssignTeacherButton.setBackground(new Color(10, 76, 137));
        AssignTeacherButton.setForeground(new Color(255, 255, 255));
        AssignTeacherButton.setFont(new Font("Lato", Font.BOLD, 15));
        AssignTeacherButton.setBounds(690, 28, 100, 30);
        teacherMiddlePanel.add(AssignTeacherButton);
        AssignTeacherButton.setFocusable(false);
        
        AssignTeacherButton.addActionListener(new ActionListener() {
	        public void actionPerformed(ActionEvent e) {
	        		openAssignTeacher();
	        	}
	        });
        AssignTeacherButton.setVisible(Login_Main.isAdmin());

    
        
        
        // Document listener for real-time search as the user types
        teacherSearchField.getDocument().addDocumentListener(new DocumentListener() {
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
                String searchTerm = teacherSearchField.getText().trim();
                fetchAndDisplayTeachers(searchTerm);
            }
        });

        // Initial fetch and display of all teachers
        fetchAndDisplayTeachers("");
    }

    void fetchAndDisplayTeachers(String searchTerm) {
        tableModel.setRowCount(0); // Clear the table before displaying new results
        notFoundLabel.setText(""); // Clear the "Teacher not available" message

        try {
            Connection connection = DB_Connection.getConnection();

            String query;
            if (searchTerm.isEmpty()) {
                query = "SELECT * FROM teacher";
            } else {
                query = "SELECT * FROM teacher WHERE username LIKE ?";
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
                String asignedmodule = resultSet.getString("AssignedModule");

                if (asignedmodule == null) {
                    asignedmodule = ""; // Set to empty string if the assigned module is null
                }
                tableModel.addRow(new String[]{id, username, email, asignedmodule});
            }

            if (tableModel.getRowCount() == 0) {
                notFoundLabel.setText("Teacher not available");
            }

            resultSet.close();
            preparedStatement.close();
            connection.close();

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }


    public Window getFrame() {
        return frmTeachers;
    }
    
  
    private void openAddTeacherForm() {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    AddTeacher_Main addTeacherForm = new AddTeacher_Main(Teacher_Main.this);
                    addTeacherForm.getFrame().setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
    
    private void editAddTeacherForm() {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    EditTeacher_Main editTeacherForm = new EditTeacher_Main(Teacher_Main.this);
                    editTeacherForm.getFrame().setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
    
    private void deleteAddTeacherForm() {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    DeleteTeacher_Main deleteTeacherForm = new DeleteTeacher_Main(Teacher_Main.this);
                    deleteTeacherForm.getFrame().setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
    
	
	 // Method to open the Delete Student form
   private void openAssignTeacher() {
       EventQueue.invokeLater(new Runnable() {
           public void run() {
               try {
                  TeacherAssign_Main assignTeacher = new TeacherAssign_Main();
                  assignTeacher.setTeacherMain(Teacher_Main.this);
                  assignTeacher.getFrame().setVisible(true);
               } catch (Exception e) {
                   e.printStackTrace();
               }
           }
       });
   }
}