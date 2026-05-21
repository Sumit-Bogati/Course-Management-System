package Main.Java.Backend;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DB_Connection {

    // Database connection parameters
    private static final String URL = "jdbc:mysql://localhost:3306/";
    private static final String DATABASE_NAME = "CourseManagementSystem";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    // Table creation parameters
    private static final String ADMIN_TABLE_NAME = "admin";
    private static final String ADMIN_USERNAME = "Admin";
    private static final String ADMIN_PASSWORD = "admin123";
    private static final String ADMIN_EMAIL = "admin@gmail.com";

    // Establish database connection or create if not exists
    public static Connection getConnection() throws SQLException {
        createDatabaseIfNotExists();
        return DriverManager.getConnection(URL + DATABASE_NAME, USER, PASSWORD);
    }

    public static void initializeTables() {
        try (Connection connection = getConnection()) {
            createStudentTable();
            createCourseTable();
            createTeacherTable();
            createResultTable();
            createModuleTableIfNotExists();
            createAdminTableIfNotExists();
            insertDefaultModuleValues(connection);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

 // Modify createDatabaseIfNotExists() to return a boolean
    private static boolean createDatabaseIfNotExists() {
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement statement = connection.createStatement()) {

            // Check if the database exists
            String checkDatabaseQuery = "SELECT SCHEMA_NAME FROM INFORMATION_SCHEMA.SCHEMATA WHERE SCHEMA_NAME = '" + DATABASE_NAME + "'";
            if (!statement.executeQuery(checkDatabaseQuery).next()) {
                // Database does not exist, create it
                String createDatabaseQuery = "CREATE DATABASE " + DATABASE_NAME;
                statement.executeUpdate(createDatabaseQuery);
                return true; // Return true indicating database creation
            } else {
                return false; // Return false indicating database already exists
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    // Check if the admin table exists, if not, create it
    private static void createAdminTableIfNotExists() {
        try (Connection connection = DriverManager.getConnection(URL + DATABASE_NAME, USER, PASSWORD);
             Statement statement = connection.createStatement()) {

            // Check if the admin table exists
            String checkTableQuery = "SHOW TABLES LIKE '" + ADMIN_TABLE_NAME + "'";
            if (!statement.executeQuery(checkTableQuery).next()) {
                // Admin table does not exist, create it
                String createTableQuery = "CREATE TABLE " + ADMIN_TABLE_NAME + " (" +
                        "id INT PRIMARY KEY AUTO_INCREMENT," +
                        "username VARCHAR(255) NOT NULL," +
                        "password VARCHAR(255) NOT NULL," +
                        "email VARCHAR(255) NOT NULL" +
                        ")";
                statement.executeUpdate(createTableQuery);

                // Insert a default admin record
                String insertAdminQuery = "INSERT INTO " + ADMIN_TABLE_NAME + " (username, password, email) VALUES " +
                        "('" + ADMIN_USERNAME + "', '" + ADMIN_PASSWORD + "', '" + ADMIN_EMAIL + "')";
                statement.executeUpdate(insertAdminQuery);

                System.out.println("Admin table created successfully.");
            } else {
                System.out.println("Admin table already exists.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Method to check and create the "student" table
    private static void createStudentTable() {
        try (Connection connection = getConnection()) {
            DatabaseMetaData metaData = connection.getMetaData();

            String catalog = connection.getCatalog();

            ResultSet resultSet = metaData.getTables(catalog, null, "student", null);

            if (!resultSet.next()) {
                // The "student" table does not exist, create it
                String createTableQuery = "CREATE TABLE student ("
                        + "id INT AUTO_INCREMENT PRIMARY KEY,"
                        + "username VARCHAR(255) NOT NULL,"
                        + "password VARCHAR(255) NOT NULL,"
                        + "email VARCHAR(255) NOT NULL,"
                        + "course VARCHAR(255)"
                        + ")";
                try (PreparedStatement createStatement = connection.prepareStatement(createTableQuery)) {
                    createStatement.executeUpdate();
                    System.out.println("Table 'student' created successfully!");
                }
            } else {
                System.out.println("Table 'student' already exists.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Method to check and create the "course" table
    private static void createCourseTable() {
        try (Connection connection = getConnection()) {
            DatabaseMetaData metaData = connection.getMetaData();

            String catalog = connection.getCatalog();

            ResultSet resultSet = metaData.getTables(catalog, null, "course", null);

            if (!resultSet.next()) {
                // The "course" table does not exist, create it
                String createTableQuery = "CREATE TABLE course ("
                        + "ID INT AUTO_INCREMENT PRIMARY KEY,"
                        + "courseName VARCHAR(255) NOT NULL,"
                        + "No_Of_Years INT NOT NULL"
                        + ")";
                try (PreparedStatement createStatement = connection.prepareStatement(createTableQuery)) {
                    createStatement.executeUpdate();
                    System.out.println("Table 'course' created successfully!");

                    // Insert default values
                    insertDefaultValues(connection);
                }
            } else {
                System.out.println("Table 'course' already exists.");
                // Table exists, insert default values if needed
                checkAndInsertDefaultValues(connection);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void insertDefaultValues(Connection connection) {
        String insertQuery = "INSERT INTO course (courseName, No_Of_Years) VALUES (?, ?)";

        try (PreparedStatement insertStatement = connection.prepareStatement(insertQuery)) {
            // Insert default values
            insertStatement.setString(1, "BIT");
            insertStatement.setInt(2, 3);
            insertStatement.executeUpdate();

            insertStatement.setString(1, "BIBM");
            insertStatement.setInt(2, 4);
            insertStatement.executeUpdate();

            insertStatement.setString(1, "IMBA");
            insertStatement.setInt(2, 2);
            insertStatement.executeUpdate();

            System.out.println("Default values inserted into 'course' table successfully!");
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    private static void checkAndInsertDefaultValues(Connection connection) {
        // Check if there are no rows in the 'course' table
        String countQuery = "SELECT COUNT(*) FROM course";

        try (PreparedStatement countStatement = connection.prepareStatement(countQuery);
             ResultSet resultSet = countStatement.executeQuery()) {

            if (resultSet.next() && resultSet.getInt(1) == 0) {
                // No rows in 'course' table, insert default values
                insertDefaultValues(connection);
            } else {
                System.out.println("Default values are already present in 'course' table.");
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    // Method to check and create the "teacher" table
    private static void createTeacherTable() {
        try (Connection connection = getConnection()) {
            DatabaseMetaData metaData = connection.getMetaData();

            String catalog = connection.getCatalog();

            ResultSet resultSet = metaData.getTables(catalog, null, "teacher", null);

            if (!resultSet.next()) {
                // The "teacher" table does not exist, create it
            	String createTableQuery = "CREATE TABLE teacher ("
                        + "ID INT AUTO_INCREMENT PRIMARY KEY,"
                        + "username VARCHAR(255) NOT NULL,"
                        + "password VARCHAR(255) NOT NULL,"
                        + "AssignedModule VARCHAR(5000) NULL," 
                        + "email VARCHAR(255) NOT NULL"
                        + ")";
                try (PreparedStatement createStatement = connection.prepareStatement(createTableQuery)) {
                    createStatement.executeUpdate();
                    System.out.println("Table 'teacher' created successfully!");
                }
            } else {
                System.out.println("Table 'teacher' already exists.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    private static void createResultTable() {
        try (Connection connection = getConnection()) {
            DatabaseMetaData metaData = connection.getMetaData();

            String catalog = connection.getCatalog();

            ResultSet resultSet = metaData.getTables(catalog, null, "result", null);

            if (!resultSet.next()) {
                // The "result" table does not exist, create it
                String createTableQuery = "CREATE TABLE result ("
                        + "StudentId INT NOT NULL,"
                        + "Percentage DOUBLE NOT NULL,"
                        + "StudentName VARCHAR(255) NOT NULL,"
                        + "Grade VARCHAR(10) NOT NULL,"
                        + "ModuleName VARCHAR(255) NOT NULL"
                        + ")";
                try (PreparedStatement createStatement = connection.prepareStatement(createTableQuery)) {
                    createStatement.executeUpdate();
                    System.out.println("Table 'result' created successfully!");
                }
            } else {
                System.out.println("Table 'result' already exists.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    private static void createModuleTableIfNotExists() {
        try (Connection connection = getConnection()) {
            DatabaseMetaData metaData = connection.getMetaData();

            String catalog = connection.getCatalog();

            ResultSet resultSet = metaData.getTables(catalog, null, "module", null);

            if (!resultSet.next()) {
                // The "module" table does not exist, create it
                String createTableQuery = "CREATE TABLE module ("
                        + "id INT AUTO_INCREMENT PRIMARY KEY,"
                		+ "CourseID INT NOT NULL,"
                        + "Module1 VARCHAR(255),"
                        + "Module2 VARCHAR(255),"
                        + "Module3 VARCHAR(255),"
                        + "year INT,"
                        + "semester VARCHAR(255)"
                        + ")";
                try (PreparedStatement createStatement = connection.prepareStatement(createTableQuery)) {
                    createStatement.executeUpdate();
                    System.out.println("Table 'module' created successfully!");
                }
            } else {
                System.out.println("Table 'module' already exists.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    private static void insertDefaultModuleValues(Connection connection) {
        // Check if there are any modules already in the 'module' table
        String countQuery = "SELECT COUNT(*) FROM module";

        try (PreparedStatement countStatement = connection.prepareStatement(countQuery);
             ResultSet resultSet = countStatement.executeQuery()) {

            if (resultSet.next() && resultSet.getInt(1) == 0) {
                // No modules in 'module' table, insert default values

                String insertQuery = "INSERT INTO module (CourseID, module1, module2, module3, year, semester) VALUES (?, ?, ?, ?, ?, ?)";

                try (PreparedStatement insertStatement = connection.prepareStatement(insertQuery)) {
                    // Inserting modules for year 1, semester 1
                    insertStatement.setInt(1, 1);
                    insertStatement.setString(2, "Computational Mathematics");
                    insertStatement.setString(3, "Fundamentals of Computing");
                    insertStatement.setString(4, "Internet Software Architecture");
                    insertStatement.setInt(5, 1);
                    insertStatement.setString(6, "1");
                    insertStatement.executeUpdate();

                    // Inserting modules for year 1, semester 2
                    insertStatement.setInt(1, 1); 
                    insertStatement.setString(2, "Introduction to Games Technology for Serious Applications");
                    insertStatement.setString(3, "Introduction to Object-Oriented Programming");
                    insertStatement.setString(4, "Introductory Programming And Problem Solving");
                    insertStatement.setInt(5, 1); 
                    insertStatement.setString(6, "2");
                    insertStatement.executeUpdate();

                    insertStatement.setInt(1, 2);
                    insertStatement.setString(2, "21st Century Management");
                    insertStatement.setString(3, "Preparing for Success at University");
                    insertStatement.setString(4, ""); 
                    insertStatement.setInt(5, 1); 
                    insertStatement.setString(6, "1");
                    insertStatement.executeUpdate();

                    // Inserting modules for year 1, semester 2 for BIBM (CourseID 2)
                    insertStatement.setInt(1, 2); 
                    insertStatement.setString(2, "Principles of Business");
                    insertStatement.setString(3, "Project Based Learning");
                    insertStatement.setString(4, "");
                    insertStatement.setInt(5, 1); 
                    insertStatement.setString(6, "2");
                    insertStatement.executeUpdate();

                    insertStatement.setInt(1, 3); 
                    insertStatement.setString(2, "Strategic Global Marketing");
                    insertStatement.setString(3, "Financial Decision Making");
                    insertStatement.setString(4, ""); 
                    insertStatement.setInt(5, 1); 
                    insertStatement.setString(6, "1");
                    insertStatement.executeUpdate();

                    // Inserting modules for year 1, semester 2 for IMBA (CourseID 3)
                    insertStatement.setInt(1, 3);
                    insertStatement.setString(2, "The Masters Research Project");
                    insertStatement.setString(3, "The Masters Professional Project");
                    insertStatement.setString(4, ""); 
                    insertStatement.setInt(5, 1); 
                    insertStatement.setString(6, "2");
                    insertStatement.executeUpdate();

                    System.out.println("Default module values inserted into 'module' table successfully!");
                }
            } else {
                System.out.println("Default module values are already present in 'module' table.");
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}
