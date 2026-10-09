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

public class CollectorDashboardServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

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

        String collectorName =
            (String) session.getAttribute("collector_name");

        String sql =
            "SELECT id, user_id, waste_type, quantity, " +
            "pickup_address, latitude, longitude, " +
            "preferred_date, status " +
            "FROM ewaste_requests " +
            "WHERE collector_id = ? " +
            "ORDER BY id ASC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, collectorId);

            ResultSet rs = ps.executeQuery();

            PrintWriter out = response.getWriter();

            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");

            out.println("<meta charset='UTF-8'>");

            out.println(
                "<meta name='viewport' " +
                "content='width=device-width, initial-scale=1.0'>"
            );

            out.println("<title>Collector Dashboard</title>");

            // ================= CSS =================

            out.println("<style>");

            out.println("* {");
            out.println("box-sizing: border-box;");
            out.println("}");

            out.println("body {");
            out.println("margin: 0;");
            out.println("font-family: Arial, Helvetica, sans-serif;");
            out.println("background: #e8f5e9;");
            out.println("color: #222;");
            out.println("}");

            // Header

            out.println(".header {");
            out.println("background: #2e7d32;");
            out.println("color: white;");
            out.println("padding: 25px;");
            out.println("text-align: center;");
            out.println("box-shadow: 0 3px 10px rgba(0,0,0,0.15);");
            out.println("}");

            out.println(".header h1 {");
            out.println("margin: 0;");
            out.println("font-size: 36px;");
            out.println("}");

            // Main container

            out.println(".container {");
            out.println("width: 95%;");
            out.println("max-width: 1450px;");
            out.println("margin: 35px auto;");
            out.println("}");

            // Welcome card

            out.println(".welcome-card {");
            out.println("background: white;");
            out.println("border-radius: 18px;");
            out.println("padding: 30px;");
            out.println("text-align: center;");
            out.println("box-shadow: 0 5px 18px rgba(0,0,0,0.12);");
            out.println("margin-bottom: 30px;");
            out.println("}");

            out.println(".welcome-card h2 {");
            out.println("color: #1b5e20;");
            out.println("margin: 0 0 10px 0;");
            out.println("font-size: 28px;");
            out.println("}");

            out.println(".welcome-card p {");
            out.println("font-size: 17px;");
            out.println("color: #555;");
            out.println("margin: 0;");
            out.println("}");

            // Requests card

            out.println(".requests-card {");
            out.println("background: white;");
            out.println("border-radius: 18px;");
            out.println("padding: 25px;");
            out.println("box-shadow: 0 5px 18px rgba(0,0,0,0.12);");
            out.println("overflow-x: auto;");
            out.println("}");

            out.println(".requests-title {");
            out.println("text-align: center;");
            out.println("color: #1b5e20;");
            out.println("font-size: 26px;");
            out.println("margin: 0 0 25px 0;");
            out.println("}");

            // Table

            out.println("table {");
            out.println("width: 100%;");
            out.println("border-collapse: collapse;");
            out.println("min-width: 1100px;");
            out.println("}");

            out.println("th {");
            out.println("background: #2e7d32;");
            out.println("color: white;");
            out.println("padding: 14px 10px;");
            out.println("font-size: 14px;");
            out.println("}");

            out.println("td {");
            out.println("padding: 13px 10px;");
            out.println("border-bottom: 1px solid #ddd;");
            out.println("text-align: center;");
            out.println("font-size: 14px;");
            out.println("}");

            out.println("tr:nth-child(even) {");
            out.println("background: #f1f8f2;");
            out.println("}");

            out.println("tr:hover {");
            out.println("background: #e0f2e1;");
            out.println("}");

            // Status badges

            out.println(".status {");
            out.println("display: inline-block;");
            out.println("padding: 7px 13px;");
            out.println("border-radius: 20px;");
            out.println("font-weight: bold;");
            out.println("font-size: 12px;");
            out.println("}");

            out.println(".status-accepted {");
            out.println("background: #fff3cd;");
            out.println("color: #856404;");
            out.println("}");

            out.println(".status-collected {");
            out.println("background: #d4edda;");
            out.println("color: #155724;");
            out.println("}");

            out.println(".status-pending {");
            out.println("background: #e2e3e5;");
            out.println("color: #383d41;");
            out.println("}");

            out.println(".status-other {");
            out.println("background: #d1ecf1;");
            out.println("color: #0c5460;");
            out.println("}");

            // Collect button

            out.println(".collect-btn {");
            out.println("background: #2e7d32;");
            out.println("color: white;");
            out.println("border: none;");
            out.println("padding: 10px 16px;");
            out.println("border-radius: 7px;");
            out.println("font-size: 13px;");
            out.println("font-weight: bold;");
            out.println("cursor: pointer;");
            out.println("}");

            out.println(".collect-btn:hover {");
            out.println("background: #1b5e20;");
            out.println("}");

            // Completed text

            out.println(".completed {");
            out.println("color: #2e7d32;");
            out.println("font-weight: bold;");
            out.println("}");

            // No data

            out.println(".no-data {");
            out.println("padding: 35px;");
            out.println("font-size: 18px;");
            out.println("color: #777;");
            out.println("text-align: center;");
            out.println("}");

            // Back button

            out.println(".back-area {");
            out.println("text-align: center;");
            out.println("margin-top: 30px;");
            out.println("}");

            out.println(".back-btn {");
            out.println("display: inline-block;");
            out.println("background: #2e7d32;");
            out.println("color: white;");
            out.println("text-decoration: none;");
            out.println("padding: 13px 28px;");
            out.println("border-radius: 8px;");
            out.println("font-weight: bold;");
            out.println("}");

            out.println(".back-btn:hover {");
            out.println("background: #1b5e20;");
            out.println("}");

            // Responsive

            out.println("@media (max-width: 700px) {");

            out.println(".header h1 {");
            out.println("font-size: 27px;");
            out.println("}");

            out.println(".container {");
            out.println("width: 98%;");
            out.println("}");

            out.println(".welcome-card {");
            out.println("padding: 22px;");
            out.println("}");

            out.println(".requests-card {");
            out.println("padding: 15px;");
            out.println("}");

            out.println("}");

            out.println("</style>");

            out.println("</head>");

            out.println("<body>");

            // ================= HEADER =================

            out.println("<div class='header'>");

            out.println(
                "<h1>Collector Dashboard</h1>"
            );

            out.println("</div>");

            // ================= MAIN =================

            out.println("<div class='container'>");

            // Welcome

            out.println("<div class='welcome-card'>");

            out.println(
                "<h2>Welcome, " +
                escapeHtml(collectorName) +
                "</h2>"
            );

            out.println(
                "<p>Manage your assigned e-waste collection requests.</p>"
            );

            out.println("</div>");

            // Requests

            out.println("<div class='requests-card'>");

            out.println(
                "<div class='requests-title'>" +
                "My Assigned Requests" +
                "</div>"
            );

            out.println("<table>");

            out.println("<tr>");

            out.println("<th>ID</th>");
            out.println("<th>User ID</th>");
            out.println("<th>Waste Type</th>");
            out.println("<th>Quantity</th>");
            out.println("<th>Pickup Address</th>");
            out.println("<th>Latitude</th>");
            out.println("<th>Longitude</th>");
            out.println("<th>Preferred Date</th>");
            out.println("<th>Status</th>");
            out.println("<th>Action</th>");

            out.println("</tr>");

            boolean found = false;

            while (rs.next()) {

                found = true;

                int requestId =
                    rs.getInt("id");

                String status =
                    rs.getString("status");

                out.println("<tr>");

                // ID

                out.println(
                    "<td><b>" +
                    requestId +
                    "</b></td>"
                );

                // User ID

                out.println(
                    "<td>" +
                    rs.getInt("user_id") +
                    "</td>"
                );

                // Waste Type

                out.println(
                    "<td><b>" +
                    escapeHtml(
                        rs.getString("waste_type")
                    ) +
                    "</b></td>"
                );

                // Quantity

                out.println(
                    "<td>" +
                    rs.getDouble("quantity") +
                    "</td>"
                );

                // Pickup Address

                out.println(
                    "<td>" +
                    escapeHtml(
                        rs.getString("pickup_address")
                    ) +
                    "</td>"
                );

                // Latitude

                out.println(
                    "<td>" +
                    rs.getDouble("latitude") +
                    "</td>"
                );

                // Longitude

                out.println(
                    "<td>" +
                    rs.getDouble("longitude") +
                    "</td>"
                );

                // Preferred Date

                out.println(
                    "<td>" +
                    rs.getDate("preferred_date") +
                    "</td>"
                );

                // ================= STATUS =================

                out.println("<td>");

                if ("ACCEPTED".equalsIgnoreCase(status)) {

                    out.println(
                        "<span class='status status-accepted'>" +
                        "ACCEPTED" +
                        "</span>"
                    );

                } else if ("COLLECTED".equalsIgnoreCase(status)) {

                    out.println(
                        "<span class='status status-collected'>" +
                        "COLLECTED" +
                        "</span>"
                    );

                } else if ("PENDING".equalsIgnoreCase(status)) {

                    out.println(
                        "<span class='status status-pending'>" +
                        "PENDING" +
                        "</span>"
                    );

                } else {

                    out.println(
                        "<span class='status status-other'>" +
                        escapeHtml(status) +
                        "</span>"
                    );
                }

                out.println("</td>");

                // ================= ACTION =================

                out.println("<td>");

                if ("ACCEPTED".equalsIgnoreCase(status)) {

                    out.println(
                        "<form " +
                        "action='/EwasteProject/collector-request-status' " +
                        "method='post'>"
                    );

                    out.println(
                        "<input type='hidden' " +
                        "name='request_id' " +
                        "value='" +
                        requestId +
                        "'>"
                    );

                    out.println(
                        "<input type='hidden' " +
                        "name='status' " +
                        "value='COLLECTED'>"
                    );

                    out.println(
                        "<button " +
                        "type='submit' " +
                        "class='collect-btn'>" +
                        "Mark as Collected" +
                        "</button>"
                    );

                    out.println("</form>");

                } else if (
                    "COLLECTED".equalsIgnoreCase(status)
                ) {

                    out.println(
                        "<span class='completed'>" +
                        "Collection Completed" +
                        "</span>"
                    );

                } else {

                    out.println(
                        "<span style='color:#777;'>" +
                        "No action" +
                        "</span>"
                    );
                }

                out.println("</td>");

                out.println("</tr>");
            }

            // ================= NO DATA =================

            if (!found) {

                out.println("<tr>");

                out.println(
                    "<td colspan='10' class='no-data'>" +
                    "No requests assigned to you." +
                    "</td>"
                );

                out.println("</tr>");
            }

            out.println("</table>");

            out.println("</div>");

            // ================= BACK BUTTON =================

            out.println("<div class='back-area'>");

            out.println(
                "<a class='back-btn' " +
                "href='/EwasteProject/frontend/collector-dashboard.html'>" +
                "Back to Dashboard" +
                "</a>"
            );

            out.println("</div>");

            out.println("</div>");

            out.println("</body>");

            out.println("</html>");

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(
                "<h2>Error loading requests: " +
                escapeHtml(e.getMessage()) +
                "</h2>"
            );
        }
    }

    // ================= HTML ESCAPE =================

    private String escapeHtml(String value) {

        if (value == null) {
            return "";
        }

        return value
            .replace("&", "&amp;")
            .replace("<", "&lt;")
            .replace(">", "&gt;")
            .replace("\"", "&quot;")
            .replace("'", "&#39;");
    }
}