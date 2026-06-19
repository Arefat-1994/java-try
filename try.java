package Try;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * 
 * @author Administrator
 */
public class try {

    // Fixed method signature and use of properties
    public static Connection getConnection(String url, Properties props) {
        Properties connectionProps = new Properties();
        connectionProps.put("user", "root");
        connectionProps.put("password", "arefat");
        
        // Corrected variable to use connectionProps and the passed URL
        try {
            Connection connection = DriverManager.getConnection(url, connectionProps);
            return connection;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return null;
        }
    }

    // Fixed the method signature and data types
    public Connection createConnection(String url, String user, String password) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, user, password);
            System.out.println("Successfully connected to the database.");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return connection;
    }

    public static void main(String[] args) {
        // Test connections (replace the database URL and credentials as necessary)
        Try tryObj = new Try();
        tryObj.createConnection("jdbc:postgresql://localhost/Student", "root", "arefat");

        Properties props = new Properties();
        props.put("user", "root");
        props.put("password", "arefat");
        getConnection("jdbc:postgresql://localhost/Student", props);
    }
}
