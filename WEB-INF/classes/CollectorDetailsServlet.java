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

public class CollectorDetailsServlet extends HttpServlet {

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

        String sql =
            "SELECT name, phone, vehicle_number, status " +
            "FROM collectors " +
            "ORDER BY id ASC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            PrintWriter out = response.getWriter();

            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<title>Collector Details</title>");

            out.println("<style>");
            out.println("body{font-family:Arial;margin:0;background:#f0fdf4;}");
            out.println(".header{background:#166534;color:white;padding:25px;text-align:center;}");
            out.println(".container{width:90%;margin:30px auto;background:white;padding:25px;border-radius:12px;box-shadow:0 4px 12px rgba(0,0,0,.1);}");
            out.println("table{width:100%;border-collapse:collapse;}");
            out.println("th{background:#16a34a;color:white;padding:12px;}");
            out.println("td{padding:12px;border-bottom:1px solid #ddd;text-align:center;}");
            out.println(".available{color:#166534;font-weight:bold;}");
            out.println(".busy{color:#991b1b;font-weight:bold;}");
            out.println(".back{display:inline-block;margin-top:20px;padding:10px 18px;background:#166534;color:white;text-decoration:none;border-radius:8px;}");
            out.println("</style>");

            out.println("</head>");
            out.println("<body>");

            out.println("<div class='header'>");
            out.println("<h1>Collector Details</h1>");
            out.println("<p>Available e-waste collectors</p>");
            out.println("</div>");

            out.println("<div class='container'>");

            out.println("<table>");

            out.println("<tr>");
            out.println("<th>Collector Name</th>");
            out.println("<th>Phone</th>");
            out.println("<th>Vehicle Number</th>");
            out.println("<th>Status</th>");
            out.println("</tr>");

            boolean found = false;

            while (rs.next()) {

                found = true;

                String status = rs.getString("status");

                String statusClass =
                    "AVAILABLE".equalsIgnoreCase(status)
                    ? "available"
                    : "busy";

                out.println("<tr>");

                out.println("<td>" +
                    rs.getString("name") +
                    "</td>");

                out.println("<td>" +
                    rs.getString("phone") +
                    "</td>");

                out.println("<td>" +
                    rs.getString("vehicle_number") +
                    "</td>");

                out.println(
                    "<td class='" +
                    statusClass +
                    "'>" +
                    status +
                    "</td>"
                );

                out.println("</tr>");
            }

            if (!found) {
                out.println("<tr>");
                out.println(
                    "<td colspan='4'>No collectors found.</td>"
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
                "<h2>Error loading collector details: " +
                e.getMessage() +
                "</h2>"
            );
        }
    }
}