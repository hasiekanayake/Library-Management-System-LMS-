package Controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class DatabaseController {
    private static final String URL = "jdbc:mysql://localhost:3306/LMS";
    private static final String USER = "root";
    private static final String PASSWORD = "";
    
     public static Connection connect() {
        Connection connection = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(URL,USER, PASSWORD);  
            return connection;
        } catch (Exception ex) {
            //JOptionPane.showMessageDialog(null, "Database connection broken");
            System.out.println("Database connection broken");
        }
        return null;
     }
     
     
 
}

