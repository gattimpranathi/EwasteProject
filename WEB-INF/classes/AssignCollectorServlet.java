import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class AssignCollectorServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                           HttpServletResponse response)
            throws ServletException, IOException {

        String requestId =
            request.getParameter("request_id");

        String collectorId =
            request.getParameter("collector_id");

        String sql =
            "UPDATE ewaste_requests " +
            "SET collector_id = ? " +
            "WHERE id = ? AND status = 'ACCEPTED'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, Integer.parseInt(collectorId));
            ps.setInt(2, Integer.parseInt(requestId));

            int rows = ps.executeUpdate();

            if (rows > 0) {

                response.sendRedirect(
                    "/EwasteProject/accepted-requests"
                );

            } else {

                response.getWriter().println(
                    "<h2>Request could not be assigned.</h2>"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(
                "<h2>Error assigning collector: " +
                e.getMessage() + "</h2>"
            );
        }
    }
}