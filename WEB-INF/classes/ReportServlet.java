import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class ReportServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                           HttpServletResponse response)
            throws ServletException, IOException {

        String wasteType = request.getParameter("waste_type");
        String quantity = request.getParameter("quantity");
        String pickupAddress = request.getParameter("pickup_address");
        String latitude = request.getParameter("latitude");
        String longitude = request.getParameter("longitude");
        String preferredDate = request.getParameter("preferred_date");

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user_id") == null) {
            response.sendRedirect(
                "/EwasteProject/frontend/login.html"
            );
            return;
        }

        int userId = (Integer) session.getAttribute("user_id");

        String sql =
            "INSERT INTO ewaste_requests " +
            "(user_id, waste_type, quantity, pickup_address, " +
            "latitude, longitude, preferred_date, status) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?, 'PENDING')";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setString(2, wasteType);
            ps.setDouble(3, Double.parseDouble(quantity));
            ps.setString(4, pickupAddress);
            ps.setDouble(5, Double.parseDouble(latitude));
            ps.setDouble(6, Double.parseDouble(longitude));
            ps.setDate(7, java.sql.Date.valueOf(preferredDate));

            int rows = ps.executeUpdate();

            if (rows > 0) {
                response.sendRedirect(
                    "/EwasteProject/frontend/my-requests.html"
                );
            } else {
                response.getWriter().println(
                    "<h2>Request submission failed</h2>"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(
                "<h2>Request failed: " + e.getMessage() + "</h2>"
            );
        }
    }
}