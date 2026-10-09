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

public class MyRequestsServlet extends HttpServlet {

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

        String userName =
            (String) session.getAttribute("name");

        String sql =
            "SELECT r.id, r.waste_type, r.quantity, " +
            "r.pickup_address, r.preferred_date, r.status, " +
            "c.name AS collector_name, " +
            "c.vehicle_number AS collector_vehicle " +
            "FROM ewaste_requests r " +
            "LEFT JOIN collectors c " +
            "ON r.collector_id = c.id " +
            "WHERE r.user_id = ? " +
            "ORDER BY r.id ASC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            PrintWriter out = response.getWriter();

            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");

            out.println("<meta charset='UTF-8'>");
            out.println("<meta name='viewport' " +
                        "content='width=device-width, initial-scale=1.0'>");

            out.println("<title>My Requests</title>");

            out.println("<style>");

            out.println("* {");
            out.println("box-sizing:border-box;");
            out.println("margin:0;");
            out.println("padding:0;");
            out.println("font-family:Arial,sans-serif;");
            out.println("}");

            out.println("body {");
            out.println("background:linear-gradient(135deg,#e8f5e9,#c8e6c9);");
            out.println("color:#263238;");
            out.println("min-height:100vh;");
            out.println("}");

            out.println(".header {");
            out.println("background:linear-gradient(135deg,#1b5e20,#43a047);");
            out.println("color:white;");
            out.println("padding:25px 50px;");
            out.println("text-align:center;");
            out.println("box-shadow:0 4px 15px rgba(0,0,0,0.18);");
            out.println("}");

            out.println(".header h1 {");
            out.println("font-size:32px;");
            out.println("margin-bottom:8px;");
            out.println("}");

            out.println(".header p {");
            out.println("font-size:15px;");
            out.println("opacity:.9;");
            out.println("}");

            out.println(".container {");
            out.println("max-width:1200px;");
            out.println("margin:40px auto;");
            out.println("padding:20px;");
            out.println("}");

            out.println(".welcome {");
            out.println("background:white;");
            out.println("padding:22px;");
            out.println("border-radius:15px;");
            out.println("box-shadow:0 6px 20px rgba(0,0,0,.10);");
            out.println("margin-bottom:25px;");
            out.println("}");

            out.println(".welcome h2 {");
            out.println("color:#1b5e20;");
            out.println("margin-bottom:8px;");
            out.println("}");

            out.println(".welcome p {");
            out.println("color:#607d8b;");
            out.println("}");

            out.println(".table-card {");
            out.println("background:white;");
            out.println("padding:20px;");
            out.println("border-radius:15px;");
            out.println("box-shadow:0 6px 20px rgba(0,0,0,.10);");
            out.println("overflow-x:auto;");
            out.println("}");

            out.println("table {");
            out.println("width:100%;");
            out.println("border-collapse:collapse;");
            out.println("min-width:900px;");
            out.println("}");

            out.println("th {");
            out.println("background:#2e7d32;");
            out.println("color:white;");
            out.println("padding:14px 12px;");
            out.println("text-align:left;");
            out.println("font-size:14px;");
            out.println("}");

            out.println("td {");
            out.println("padding:13px 12px;");
            out.println("border-bottom:1px solid #e0e0e0;");
            out.println("font-size:14px;");
            out.println("}");

            out.println("tr:hover td {");
            out.println("background:#f1f8e9;");
            out.println("}");

            out.println(".request-id {");
            out.println("font-weight:bold;");
            out.println("color:#1b5e20;");
            out.println("}");

            out.println(".status {");
            out.println("display:inline-block;");
            out.println("padding:6px 10px;");
            out.println("border-radius:20px;");
            out.println("font-weight:bold;");
            out.println("font-size:12px;");
            out.println("}");

            out.println(".pending {");
            out.println("background:#fff3cd;");
            out.println("color:#856404;");
            out.println("}");

            out.println(".accepted {");
            out.println("background:#dcedc8;");
            out.println("color:#33691e;");
            out.println("}");

            out.println(".collected {");
            out.println("background:#c8e6c9;");
            out.println("color:#1b5e20;");
            out.println("}");

            out.println(".rejected {");
            out.println("background:#ffcdd2;");
            out.println("color:#b71c1c;");
            out.println("}");

            out.println(".collector {");
            out.println("color:#2e7d32;");
            out.println("font-weight:bold;");
            out.println("}");

            out.println(".empty {");
            out.println("text-align:center;");
            out.println("padding:35px;");
            out.println("color:#607d8b;");
            out.println("}");

            out.println(".back {");
            out.println("text-align:center;");
            out.println("margin-top:30px;");
            out.println("}");

            out.println(".back a {");
            out.println("display:inline-block;");
            out.println("background:#2e7d32;");
            out.println("color:white;");
            out.println("text-decoration:none;");
            out.println("padding:11px 22px;");
            out.println("border-radius:8px;");
            out.println("font-weight:bold;");
            out.println("}");

            out.println(".back a:hover {");
            out.println("background:#1b5e20;");
            out.println("}");

            out.println("</style>");
            out.println("</head>");

            out.println("<body>");

            out.println("<div class='header'>");
            out.println("<h1>My E-Waste Requests</h1>");
            out.println("<p>Track your collection requests</p>");
            out.println("</div>");

            out.println("<div class='container'>");

            out.println("<div class='welcome'>");
            out.println("<h2>Welcome, " +
                        (userName == null ? "User" : userName) +
                        "</h2>");
            out.println("<p>Here you can view the status of your " +
                        "e-waste collection requests.</p>");
            out.println("</div>");

            out.println("<div class='table-card'>");

            out.println("<table>");

            out.println("<tr>");
            out.println("<th>Request ID</th>");
            out.println("<th>Waste Type</th>");
            out.println("<th>Quantity</th>");
            out.println("<th>Pickup Address</th>");
            out.println("<th>Preferred Date</th>");
            out.println("<th>Status</th>");
            out.println("<th>Collector</th>");
            out.println("<th>Vehicle</th>");
            out.println("</tr>");

            boolean found = false;

            while (rs.next()) {

                found = true;

                int requestId =
                    rs.getInt("id");

                String wasteType =
                    rs.getString("waste_type");

                double quantity =
                    rs.getDouble("quantity");

                String pickupAddress =
                    rs.getString("pickup_address");

                String preferredDate =
                    String.valueOf(
                        rs.getDate("preferred_date")
                    );

                String status =
                    rs.getString("status");

                String collectorName =
                    rs.getString("collector_name");

                String vehicle =
                    rs.getString("collector_vehicle");

                if (collectorName == null) {
                    collectorName = "Not Assigned";
                }

                if (vehicle == null) {
                    vehicle = "Not Assigned";
                }

                String statusClass = "pending";

                if ("ACCEPTED".equals(status)) {
                    statusClass = "accepted";
                } else if ("COLLECTED".equals(status)) {
                    statusClass = "collected";
                } else if ("REJECTED".equals(status)) {
                    statusClass = "rejected";
                }

                out.println("<tr>");

                out.println(
                    "<td class='request-id'>" +
                    requestId +
                    "</td>"
                );

                out.println("<td>" +
                            wasteType +
                            "</td>");

                out.println("<td>" +
                            quantity +
                            "</td>");

                out.println("<td>" +
                            pickupAddress +
                            "</td>");

                out.println("<td>" +
                            preferredDate +
                            "</td>");

                out.println(
                    "<td><span class='status " +
                    statusClass +
                    "'>" +
                    status +
                    "</span></td>"
                );

                out.println(
                    "<td class='collector'>" +
                    collectorName +
                    "</td>"
                );

                out.println(
                    "<td>" +
                    vehicle +
                    "</td>"
                );

                out.println("</tr>");
            }

            if (!found) {

                out.println("<tr>");

                out.println(
                    "<td colspan='8' class='empty'>" +
                    "No e-waste requests found." +
                    "</td>"
                );

                out.println("</tr>");
            }

            out.println("</table>");

            out.println("</div>");

            out.println("<div class='back'>");

            out.println(
                "<a href='/EwasteProject/frontend/user.html'>" +
                "← Back to User Dashboard" +
                "</a>"
            );

            out.println("</div>");

            out.println("</div>");

            out.println("</body>");
            out.println("</html>");

            rs.close();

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