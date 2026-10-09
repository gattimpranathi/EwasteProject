import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class TrackRequestServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("user_id") == null) {

            response.sendRedirect(
                "/EwasteProject/frontend/login.html"
            );
            return;
        }

        int userId =
            (Integer) session.getAttribute("user_id");

        String sql =
            "SELECT id, waste_type, quantity, " +
            "pickup_address, preferred_date, status " +
            "FROM ewaste_requests " +
            "WHERE user_id = ? " +
            "ORDER BY id ASC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            PrintWriter out = response.getWriter();

            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<title>Track Request</title>");

            out.println("<style>");
            out.println("body{font-family:Arial;margin:0;background:#f0fdf4;}");
            out.println(".header{background:#166534;color:white;padding:25px;text-align:center;}");
            out.println(".container{width:90%;margin:30px auto;background:white;padding:25px;border-radius:12px;box-shadow:0 4px 12px rgba(0,0,0,.1);}");
            out.println("table{width:100%;border-collapse:collapse;}");
            out.println("th{background:#16a34a;color:white;padding:12px;}");
            out.println("td{padding:12px;border-bottom:1px solid #ddd;text-align:center;}");
            out.println(".status{font-weight:bold;padding:6px 10px;border-radius:15px;}");
            out.println(".pending{background:#fef3c7;color:#92400e;}");
            out.println(".accepted{background:#dbeafe;color:#1e40af;}");
            out.println(".collected{background:#dcfce7;color:#166534;}");
            out.println(".rejected{background:#fee2e2;color:#991b1b;}");
            out.println(".back{display:inline-block;margin-top:20px;padding:10px 18px;background:#166534;color:white;text-decoration:none;border-radius:8px;}");
            out.println("</style>");

            out.println("</head>");
            out.println("<body>");

            out.println("<div class='header'>");
            out.println("<h1>Track E-Waste Request</h1>");
            out.println("</div>");

            out.println("<div class='container'>");

            out.println("<table>");

            out.println("<tr>");
            out.println("<th>Request ID</th>");
            out.println("<th>Waste Type</th>");
            out.println("<th>Quantity</th>");
            out.println("<th>Pickup Address</th>");
            out.println("<th>Preferred Date</th>");
            out.println("<th>Status</th>");
            out.println("</tr>");

            boolean found = false;

            while (rs.next()) {

                found = true;

                int id = rs.getInt("id");
                String status = rs.getString("status");

                String statusClass =
                    status.toLowerCase();

                out.println("<tr>");

                out.println("<td>" + id + "</td>");
                out.println("<td>" +
                    rs.getString("waste_type") +
                    "</td>");
                out.println("<td>" +
                    rs.getDouble("quantity") +
                    "</td>");
                out.println("<td>" +
                    rs.getString("pickup_address") +
                    "</td>");
                out.println("<td>" +
                    rs.getDate("preferred_date") +
                    "</td>");

                out.println(
                    "<td><span class='status " +
                    statusClass +
                    "'>" +
                    status +
                    "</span></td>"
                );

                out.println("</tr>");
            }

            if (!found) {

                out.println("<tr>");
                out.println(
                    "<td colspan='6'>No requests found.</td>"
                );
                out.println("</tr>");
            }

            out.println("</table>");

            out.println(
                "<a class='back' href='/EwasteProject/frontend/user.html'>" +
                "Back to Dashboard</a>"
            );

            out.println("</div>");

            out.println("</body>");
            out.println("</html>");

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(
                "<h2>Error loading requests: " +
                e.getMessage() +
                "</h2>"
            );
        }
    }
}