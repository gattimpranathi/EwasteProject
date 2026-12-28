
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String DEFAULT_URL =
            "jdbc:mysql://localhost:3306/ewaste_db";

    public static Connection getConnection() {

        String url = System.getenv("DB_URL");
        String user = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        // Default database URL
        if (url == null || url.trim().isEmpty()) {
            url = DEFAULT_URL;
        }

        // Check database username
        if (user == null || user.trim().isEmpty()) {
            System.err.println(
                "Database username missing. Set DB_USER."
            );
            return null;
        }

        // Check database password
        if (password == null || password.isEmpty()) {
            System.err.println(
                "Database password missing. Set DB_PASSWORD."
            );
            return null;
        }

        try {
            // Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish database connection
            Connection con =
                DriverManager.getConnection(url, user, password);

            System.out.println(
                "Database connected successfully!"
            );

            return con;

        } catch (ClassNotFoundException | SQLException e) {

            System.err.println(
                "Database connection failed: " + e.getMessage()
            );

            return null;
        }
    }
}
