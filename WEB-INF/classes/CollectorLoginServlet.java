
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.mindrot.jbcrypt.BCrypt;

public class CollectorLoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        if (email == null || password == null ||
            email.trim().isEmpty() || password.isEmpty()) {

            response.getWriter().println("Email and password are required.");
            return;
        }

        String sql = "SELECT id, name, password FROM collectors WHERE email = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                response.getWriter().println("Database connection failed.");
                return;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, email);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        int id = rs.getInt("id");
                        String name = rs.getString("name");
                        String storedPassword = rs.getString("password");

                        boolean validPassword = false;

                        if (storedPassword != null &&
                            (storedPassword.startsWith("$2a$") ||
                             storedPassword.startsWith("$2b$") ||
                             storedPassword.startsWith("$2y$"))) {

                            validPassword = BCrypt.checkpw(
                                password, storedPassword
                            );

                        } else if (storedPassword != null &&
                                   storedPassword.equals(password)) {

                            validPassword = true;

                            String hashedPassword = BCrypt.hashpw(
                                password, BCrypt.gensalt(12)
                            );

                            String updateSql =
                                "UPDATE collectors SET password = ? WHERE id = ?";

                            try (PreparedStatement update =
                                     con.prepareStatement(updateSql)) {

                                update.setString(1, hashedPassword);
                                update.setInt(2, id);
                                update.executeUpdate();
                            }
                        }

                        if (validPassword) {

                            HttpSession session = request.getSession();

                            session.setAttribute("collector_id", id);
                            session.setAttribute("collector_name", name);

                            response.sendRedirect(
                                "frontend/collector-dashboard.html"
                            );

                        } else {
                            response.getWriter().println(
                                "Invalid email or password."
                            );
                        }

                    } else {
                        response.getWriter().println(
                            "Invalid email or password."
                        );
                    }
                }
            }

        } catch (Exception e) {
            response.getWriter().println("Login failed.");
            e.printStackTrace();
        }
    }
}
