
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

public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        String sql =
            "SELECT id, name, role, password FROM users WHERE email = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                response.sendError(500, "Database connection failed");
                return;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, email);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        String storedPassword = rs.getString("password");

                        boolean validPassword = false;
                        boolean oldPassword = false;

                        if (storedPassword.startsWith("$2a$")
                                || storedPassword.startsWith("$2b$")
                                || storedPassword.startsWith("$2y$")) {

                            validPassword =
                                BCrypt.checkpw(password, storedPassword);

                        } else if (storedPassword.equals(password)) {

                            validPassword = true;
                            oldPassword = true;
                        }

                        if (validPassword) {

                            if (oldPassword) {
                                String hashedPassword =
                                    BCrypt.hashpw(password, BCrypt.gensalt(12));

                                try (PreparedStatement update =
                                    con.prepareStatement(
                                        "UPDATE users SET password = ? WHERE id = ?")) {

                                    update.setString(1, hashedPassword);
                                    update.setInt(2, rs.getInt("id"));
                                    update.executeUpdate();
                                }
                            }

                            String role = rs.getString("role");

                            HttpSession session = request.getSession();
                            session.setAttribute("user_id", rs.getInt("id"));
                            session.setAttribute("name", rs.getString("name"));
                            session.setAttribute("role", role);

                            if ("ADMIN".equalsIgnoreCase(role)) {
                                response.sendRedirect(
                                    "/EwasteProject/frontend/admin.html");
                            } else {
                                response.sendRedirect(
                                    "/EwasteProject/frontend/user.html");
                            }

                        } else {
                            response.getWriter().println(
                                "Invalid email or password");
                        }

                    } else {
                        response.getWriter().println(
                            "Invalid email or password");
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(500, "Login failed");
        }
    }
}
