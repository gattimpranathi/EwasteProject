import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class CollectorRequestStatusServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                           HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("collector_id") == null) {

            response.sendRedirect(
                "/EwasteProject/frontend/collector-login.html"
            );
            return;
        }

        int collectorId =
            (Integer) session.getAttribute("collector_id");

        String requestId =
            request.getParameter("request_id");

        String status =
            request.getParameter("status");

        String sql =
            "UPDATE ewaste_requests " +
            "SET status = ? " +
            "WHERE id = ? AND collector_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, Integer.parseInt(requestId));
            ps.setInt(3, collectorId);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                response.sendRedirect(
                    "/EwasteProject/collector-dashboard"
                );

            } else {

                response.getWriter().println(
                    "<h2>Request status could not be updated.</h2>"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(
                "<h2>Error updating status: " +
                e.getMessage() +
                "</h2>"
            );
        }
    }
}