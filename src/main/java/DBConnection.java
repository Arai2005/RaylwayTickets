import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static DBConnection instance;

    private static final String URL =
            "jdbc:postgresql://localhost:5432/railway_db";

    private static final String USER = "postgres";
    private static final String PASSWORD = "12345";

    private DBConnection() {
    }

    public static synchronized DBConnection getInstance() {

        if (instance == null) {
            instance = new DBConnection();
        }

        return instance;
    }

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}