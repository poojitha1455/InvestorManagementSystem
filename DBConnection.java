import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    public static Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/inventory_db";
        String user = "root"; // change if your username is different
        String password = ""; // add your MySQL password if any

        return DriverManager.getConnection(url, user, password);
    }
}
