package Main.Java;

import java.awt.Color;
import java.awt.Component;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Window;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.DefaultListModel;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import Main.Java.Backend.DB_Connection;

public class Course_Main {

    private JFrame frmCourseFrame;
    private JTextField searchField;
    private JLabel notFoundLabel;
    private DefaultListModel<String> listModel;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Course_Main window = new Course_Main();
                    window.frmCourseFrame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public Course_Main() {
        initialize();
    }

    private void initialize() {
        frmCourseFrame = new JFrame();
        frmCourseFrame.setTitle("COURSE FRAME");
        frmCourseFrame.setBounds(250, 10, 1150, 800);
        frmCourseFrame.getContentPane().setLayout(null);

        JPanel CoursesPanel = new JPanel();
        CoursesPanel.setLayout(null);
        CoursesPanel.setBounds(308, 10, 818, 730);
        frmCourseFrame.getContentPane().add(CoursesPanel);

        JPanel CourseTopPanel = new JPanel();
        CourseTopPanel.setLayout(null);
        CourseTopPanel.setBackground(new Color(10, 76, 137));
        CourseTopPanel.setBounds(10, 10, 800, 60);
        CoursesPanel.add(CourseTopPanel);

        JLabel CoursesLabel = new JLabel("COURSES");
        CoursesLabel.setForeground(Color.WHITE);
        CoursesLabel.setFont(new Font("Roboto", Font.BOLD, 25));
        CoursesLabel.setBounds(10, 10, 120, 30);
        CourseTopPanel.add(CoursesLabel);

        JPanel CoursesMiddlepanel = new JPanel();
        CoursesMiddlepanel.setLayout(null);
        CoursesMiddlepanel.setBackground(new Color(229, 229, 229));
        CoursesMiddlepanel.setBounds(10, 80, 800, 640);
        CoursesPanel.add(CoursesMiddlepanel);

        // Create the list model
        listModel = new DefaultListModel<>();

        // Create the JList with the list model
        JList<String> courseList = new JList<>(listModel);
        courseList.setFont(new Font("Lato", Font.BOLD, 15));

        // Set a custom cell renderer for the JList
        courseList.setCellRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);

                // Check if the value is a course name (larger font size)
                if (value.toString().startsWith("Course: ")) {
                    label.setFont(new Font("Lato", Font.BOLD, 25)); // Set font size for course name
                } else if (value.toString().startsWith("Year")) { // Check if the value is a year and semester information
                    label.setFont(new Font("Lato", Font.BOLD, 17)); // Set font size for year and semester information
                } else { // Otherwise, it's a module name (smaller font size)
                    label.setFont(new Font("Lato", Font.PLAIN, 13)); // Set font size for module name
                }

                return label;
            }
        });

        // Add the JList to a JScrollPane to enable scrolling
        JScrollPane scrollPane = new JScrollPane(courseList);
        scrollPane.setBounds(10, 100, 780, 500);
        CoursesMiddlepanel.add(scrollPane);

        searchField = new JTextField();
        searchField.setFont(new Font("Lato", Font.BOLD, 15));
        searchField.setBounds(10, 33, 254, 30);
        CoursesMiddlepanel.add(searchField);

        notFoundLabel = new JLabel("");
        notFoundLabel.setForeground(Color.RED);
        notFoundLabel.setFont(new Font("Lato", Font.BOLD, 15));
        notFoundLabel.setBounds(10, 68, 188, 25);
        CoursesMiddlepanel.add(notFoundLabel);

        JButton AddCourseButton = new JButton("Add Course");
        AddCourseButton.setForeground(new Color(255, 255, 255));
        AddCourseButton.setBackground(new Color(10, 76, 137));
        AddCourseButton.setFont(new Font("Lato", Font.BOLD, 15));
        AddCourseButton.setBounds(340, 29, 130, 30);
        AddCourseButton.setFocusable(false);
        CoursesMiddlepanel.add(AddCourseButton);
        
        // ActionListener for the "Add Course" button
        AddCourseButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (Login_Main.isAdmin()) {
                    openCourseForm();
                } else {
                    JOptionPane.showMessageDialog(frmCourseFrame, "Only admin can perform this action.", "Access Denied", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        AddCourseButton.setVisible(Login_Main.isAdmin());

        JButton EditCourseButton = new JButton("Edit Course");
        EditCourseButton.setBackground(new Color(10, 76, 137));
        EditCourseButton.setForeground(new Color(255, 255, 255));
        EditCourseButton.setFont(new Font("Lato", Font.BOLD, 15));
        EditCourseButton.setBounds(500, 29, 130, 30);
        EditCourseButton.setFocusable(false);
        CoursesMiddlepanel.add(EditCourseButton);

        // ActionListener for the "Edit Course" button
        EditCourseButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (Login_Main.isAdmin()) {
                    openCourseEditForm();
                } else {
                    JOptionPane.showMessageDialog(frmCourseFrame, "Only admin can perform this action.", "Access Denied", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        EditCourseButton.setVisible(Login_Main.isAdmin());

        JButton DeleteCourseButton = new JButton("Delete Course");
        DeleteCourseButton.setBackground(new Color(10, 76, 137));
        DeleteCourseButton.setForeground(new Color(255, 255, 255));
        DeleteCourseButton.setFont(new Font("Lato", Font.BOLD, 15));
        DeleteCourseButton.setBounds(650, 32, 140, 30);
        DeleteCourseButton.setFocusable(false);
        CoursesMiddlepanel.add(DeleteCourseButton);
        
        // ActionListener for the "Delete Course" button
        DeleteCourseButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (Login_Main.isAdmin()) {
                    openCourseDeleteForm();
                } else {
                    JOptionPane.showMessageDialog(frmCourseFrame, "Only admin can perform this action.", "Access Denied", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        DeleteCourseButton.setVisible(Login_Main.isAdmin());


        JLabel SearchLabel = new JLabel("Search For Courses");
        SearchLabel.setFont(new Font("Lato", Font.BOLD, 14));
        SearchLabel.setBounds(15, 15, 140, 13);
        CoursesMiddlepanel.add(SearchLabel);

        // Document listener for real-time search as the user types
        searchField.getDocument().addDocumentListener(new DocumentListener() {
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
                String searchTerm = searchField.getText().trim();
                fetchAndDisplayCourses(searchTerm);
            }
        });

        // Initial fetch and display of all courses
        fetchAndDisplayCourses("");
    }

    public DefaultListModel<String> fetchAndDisplayCourses(String searchTerm) {
        listModel.clear();
        notFoundLabel.setText("  ");

        try {
            Connection connection = DB_Connection.getConnection();

            String query;
            if (searchTerm.isEmpty()) {
                query = "SELECT c.ID, c.courseName, c.No_of_Years, m.Module1, m.Module2, m.Module3, m.Year, m.Semester " +
                        "FROM Course c " +
                        "LEFT JOIN Module m ON c.ID = m.CourseID " +
                        "ORDER BY c.ID, m.Year, m.Semester";
            } else {
                query = "SELECT c.ID, c.courseName, c.No_of_Years, m.Module1, m.Module2, m.Module3, m.Year, m.Semester " +
                        "FROM Course c " +
                        "LEFT JOIN Module m ON c.ID = m.CourseID " +
                        "WHERE c.courseName LIKE ? " +
                        "ORDER BY c.ID, m.Year, m.Semester";
            }

            PreparedStatement preparedStatement = connection.prepareStatement(query);

            if (!searchTerm.isEmpty()) {
                preparedStatement.setString(1, "%" + searchTerm + "%");
            }

            ResultSet resultSet = preparedStatement.executeQuery();

            String currentCourseId = null;
            String courseName = null;
            String noOfYears = null;

            while (resultSet.next()) {
                String courseId = resultSet.getString("ID");

                // Check if the course ID has changed
                if (!courseId.equals(currentCourseId)) {
                    // If it's not the first course, add an empty line to separate courses
                    if (currentCourseId != null) {
                        listModel.addElement("  "); // Add empty line
                    }

                    // Update currentCourseId and retrieve courseName and noOfYears
                    currentCourseId = courseId;
                    courseName = resultSet.getString("courseName");
                    noOfYears = resultSet.getString("No_of_Years");

                    // Add course information to the list model
                    listModel.addElement("Course: " + courseId + " " + (courseName != null ? courseName : "null"));
                }

                String module1 = resultSet.getString("Module1");
                String module2 = resultSet.getString("Module2");
                String module3 = resultSet.getString("Module3");
                String year = resultSet.getString("Year");
                String semester = resultSet.getString("Semester");

                listModel.addElement(""); // Add empty line

                // Add year and semester information if available
                if (year != null && semester != null) {
                    listModel.addElement("Year: " + year + " Semester " + semester);
                }

                // Add modules if they exist
                if (module1 != null && !module1.isEmpty()) {
                    listModel.addElement("Module 1: " + module1);
                }
                if (module2 != null && !module2.isEmpty()) {
                    listModel.addElement("Module 2: " + module2);
                }
                if (module3 != null && !module3.isEmpty()) {
                    listModel.addElement("Module 3: " + module3);
                }
            }

            if (listModel.isEmpty()) {
                notFoundLabel.setText("Course not available");
            }

            resultSet.close();
            preparedStatement.close();
            connection.close();

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return listModel;
    }

    public Window getFrame() {
        return frmCourseFrame;
    }

    // Method to open the CourseForm_Main frame
    public void openCourseForm() {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    CourseForm_Main courseForm = new CourseForm_Main(Course_Main.this);
                    courseForm.getFrame().setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    // Method to open the CourseEdit_Main frame
    private void openCourseEditForm() {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    CourseEdit_Main courseEditForm = new CourseEdit_Main(Course_Main.this);
                    courseEditForm.getFrame().setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    // Method to open the CourseEdit_Main frame
    private void openCourseDeleteForm() {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    DeleteCourse_Main courseDeleteForm = new DeleteCourse_Main(Course_Main.this);
                    courseDeleteForm.getFrame().setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
}
