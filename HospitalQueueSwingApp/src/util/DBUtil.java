import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/hospital_queue_db?useSSL=false&serverTimezone=UTC";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "mysqlpassword@123";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
    }

    public static void handleSQLException(SQLException e) {
        System.err.println("SQL Error: " + e.getMessage());
        for (Throwable t : e) {
            t.printStackTrace();
        }
    }
}