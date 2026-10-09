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

        // Local development defaults.
        // Online hosting should set all three environment variables.
        if (url == null || url.trim().isEmpty()) {
            url = DEFAULT_URL;
        }

        if (user == null || user.trim().isEmpty()) {
            user = "root";
        }

        if (password == null || password.isEmpty()) {
            System.err.println(
                    "Database password missing. Set DB_PASSWORD.");
            return null;
        }

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con =
                    DriverManager.getConnection(url, user, password);

            System.out.println("Database connected successfully!");
            return con;

        } catch (ClassNotFoundException | SQLException e) {
            System.err.println("Database connection failed: "
                    + e.getMessage());
            return null;
        }
    }
}
