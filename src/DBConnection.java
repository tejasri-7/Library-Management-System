import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection
{
    // Provides centralized database connection
    public static Connection getConnection()
    throws Exception
    {
        Class.forName(
        "com.mysql.cj.jdbc.Driver");

        return DriverManager.getConnection(
        "jdbc:mysql://localhost:3306/library",
        "root",
        "YOUR_PASSWORD");
    }
}