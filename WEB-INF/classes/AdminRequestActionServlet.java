import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class AdminRequestActionServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                           HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("id");
        String action = request.getParameter("action");

        String newStatus = null;

        if ("ACCEPT".equalsIgnoreCase(action)) {
            newStatus = "ACCEPTED";
        } else if ("REJECT".equalsIgnoreCase(action)) {
            newStatus = "REJECTED";
        } else {
            response.getWriter().println("Invalid action");
            return;
        }

        String sql =
            "UPDATE ewaste_requests SET status = ? WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, newStatus);
            ps.setInt(2, Integer.parseInt(id));

            int rows = ps.executeUpdate();

            if (rows > 0) {
                response.sendRedirect(
                    "/EwasteProject/pending-requests"
                );
            } else {
                response.getWriter().println(
                    "<h2>Request not found</h2>"
                );
            }

        } catch (Exception e) {
            e.printStackTrace();

            response.getWriter().println(
                "<h2>Error: " + e.getMessage() + "</h2>"
            );
        }
    }
}