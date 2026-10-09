import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

class CollectorInfo {
    int id;
    String name;
    String vehicle;

    CollectorInfo(int id, String name, String vehicle) {
        this.id = id;
        this.name = name;
        this.vehicle = vehicle;
    }
}

public class AcceptedRequestsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        String requestSql =
            "SELECT r.id, r.user_id, r.waste_type, r.quantity, " +
            "r.pickup_address, r.preferred_date, r.status, r.collector_id, " +
            "c.name AS collector_name, " +
            "c.vehicle_number AS collector_vehicle " +
            "FROM ewaste_requests r " +
            "LEFT JOIN collectors c ON r.collector_id = c.id " +
            "WHERE r.status = 'ACCEPTED' " +
            "ORDER BY r.id ASC";

        String collectorSql =
            "SELECT id, name, vehicle_number " +
            "FROM collectors " +
            "WHERE status = 'AVAILABLE' " +
            "ORDER BY id ASC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement requestPs =
                 con.prepareStatement(requestSql);
             PreparedStatement collectorPs =
                 con.prepareStatement(collectorSql);
             ResultSet rs = requestPs.executeQuery();
             ResultSet collectors = collectorPs.executeQuery()) {

            List<CollectorInfo> availableCollectors =
                new ArrayList<CollectorInfo>();

            while (collectors.next()) {

                availableCollectors.add(
                    new CollectorInfo(
                        collectors.getInt("id"),
                        collectors.getString("name"),
                        collectors.getString("vehicle_number")
                    )
                );
            }

            PrintWriter out = response.getWriter();

            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");

            out.println("<meta charset='UTF-8'>");
            out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
            out.println("<title>Accepted Requests</title>");

            // CSS
            out.println("<style>");

            out.println("* {");
            out.println("box-sizing: border-box;");
            out.println("margin: 0;");
            out.println("padding: 0;");
            out.println("font-family: Arial, sans-serif;");
            out.println("}");

            out.println("body {");
            out.println("background: linear-gradient(135deg, #e8f5e9, #c8e6c9);");
            out.println("color: #263238;");
            out.println("min-height: 100vh;");
            out.println("}");

            out.println(".header {");
            out.println("background: linear-gradient(135deg, #1b5e20, #43a047);");
            out.println("color: white;");
            out.println("padding: 25px 40px;");
            out.println("text-align: center;");
            out.println("box-shadow: 0 4px 12px rgba(0,0,0,0.20);");
            out.println("}");

            out.println(".header h1 {");
            out.println("font-size: 32px;");
            out.println("margin-bottom: 8px;");
            out.println("}");

            out.println(".header p {");
            out.println("font-size: 15px;");
            out.println("}");

            out.println(".container {");
            out.println("max-width: 1250px;");
            out.println("margin: 40px auto;");
            out.println("padding: 0 20px;");
            out.println("}");

            out.println(".title-section {");
            out.println("text-align: center;");
            out.println("margin-bottom: 25px;");
            out.println("}");

            out.println(".title-section h2 {");
            out.println("color: #1b5e20;");
            out.println("font-size: 28px;");
            out.println("margin-bottom: 8px;");
            out.println("}");

            out.println(".title-section p {");
            out.println("color: #546e7a;");
            out.println("font-size: 15px;");
            out.println("}");

            out.println(".table-card {");
            out.println("background: white;");
            out.println("border-radius: 15px;");
            out.println("padding: 20px;");
            out.println("box-shadow: 0 6px 20px rgba(0,0,0,0.12);");
            out.println("overflow-x: auto;");
            out.println("}");

            out.println("table {");
            out.println("width: 100%;");
            out.println("border-collapse: collapse;");
            out.println("min-width: 1050px;");
            out.println("}");

            out.println("th {");
            out.println("background: #2e7d32;");
            out.println("color: white;");
            out.println("padding: 14px 10px;");
            out.println("text-align: center;");
            out.println("font-size: 14px;");
            out.println("}");

            out.println("td {");
            out.println("padding: 13px 10px;");
            out.println("text-align: center;");
            out.println("border-bottom: 1px solid #e0e0e0;");
            out.println("font-size: 14px;");
            out.println("}");

            out.println("tr:nth-child(even) {");
            out.println("background: #f1f8f4;");
            out.println("}");

            out.println("tr:hover {");
            out.println("background: #e8f5e9;");
            out.println("}");

            out.println(".status {");
            out.println("display: inline-block;");
            out.println("background: #dcedc8;");
            out.println("color: #33691e;");
            out.println("padding: 6px 12px;");
            out.println("border-radius: 20px;");
            out.println("font-weight: bold;");
            out.println("font-size: 12px;");
            out.println("}");

            out.println(".collector-name {");
            out.println("color: #1b5e20;");
            out.println("font-weight: bold;");
            out.println("font-size: 14px;");
            out.println("}");

            out.println(".vehicle {");
            out.println("color: #607d8b;");
            out.println("font-size: 13px;");
            out.println("margin-top: 5px;");
            out.println("}");

            out.println("select {");
            out.println("padding: 9px 10px;");
            out.println("border: 1px solid #a5d6a7;");
            out.println("border-radius: 6px;");
            out.println("background: white;");
            out.println("color: #263238;");
            out.println("min-width: 190px;");
            out.println("}");

            out.println("select:focus {");
            out.println("outline: none;");
            out.println("border-color: #2e7d32;");
            out.println("}");

            out.println(".assign-btn {");
            out.println("background: #2e7d32;");
            out.println("color: white;");
            out.println("border: none;");
            out.println("padding: 10px 16px;");
            out.println("border-radius: 6px;");
            out.println("cursor: pointer;");
            out.println("font-weight: bold;");
            out.println("}");

            out.println(".assign-btn:hover {");
            out.println("background: #1b5e20;");
            out.println("}");

            out.println(".no-requests {");
            out.println("padding: 25px;");
            out.println("color: #607d8b;");
            out.println("font-weight: bold;");
            out.println("}");

            out.println(".back-area {");
            out.println("text-align: center;");
            out.println("margin-top: 30px;");
            out.println("}");

            out.println(".back-btn {");
            out.println("display: inline-block;");
            out.println("background: #546e7a;");
            out.println("color: white;");
            out.println("text-decoration: none;");
            out.println("padding: 11px 22px;");
            out.println("border-radius: 7px;");
            out.println("font-weight: bold;");
            out.println("}");

            out.println(".back-btn:hover {");
            out.println("background: #37474f;");
            out.println("}");

            out.println("@media(max-width: 700px) {");

            out.println(".header {");
            out.println("padding: 20px;");
            out.println("}");

            out.println(".header h1 {");
            out.println("font-size: 25px;");
            out.println("}");

            out.println(".container {");
            out.println("margin: 25px auto;");
            out.println("}");

            out.println(".title-section h2 {");
            out.println("font-size: 22px;");
            out.println("}");

            out.println(".table-card {");
            out.println("padding: 10px;");
            out.println("}");

            out.println("}");

            out.println("</style>");

            out.println("</head>");

            out.println("<body>");

            // Header
            out.println("<div class='header'>");
            out.println("<h1>E-Waste Management System</h1>");
            out.println("<p>Admin Panel - Accepted Requests</p>");
            out.println("</div>");

            // Container
            out.println("<div class='container'>");

            out.println("<div class='title-section'>");
            out.println("<h2>Accepted E-Waste Requests</h2>");
            out.println("<p>Assign available collectors to accepted pickup requests.</p>");
            out.println("</div>");

            out.println("<div class='table-card'>");

            out.println("<table>");

            out.println("<tr>");
            out.println("<th>ID</th>");
            out.println("<th>User ID</th>");
            out.println("<th>Waste Type</th>");
            out.println("<th>Quantity</th>");
            out.println("<th>Pickup Address</th>");
            out.println("<th>Preferred Date</th>");
            out.println("<th>Status</th>");
            out.println("<th>Collector</th>");
            out.println("</tr>");

            boolean found = false;

            while (rs.next()) {

                found = true;

                int requestId = rs.getInt("id");

                out.println("<tr>");

                out.println("<td>");
                out.println(requestId);
                out.println("</td>");

                out.println("<td>");
                out.println(rs.getInt("user_id"));
                out.println("</td>");

                out.println("<td>");
                out.println(rs.getString("waste_type"));
                out.println("</td>");

                out.println("<td>");
                out.println(rs.getDouble("quantity"));
                out.println("</td>");

                out.println("<td>");
                out.println(rs.getString("pickup_address"));
                out.println("</td>");

                out.println("<td>");
                out.println(rs.getDate("preferred_date"));
                out.println("</td>");

                out.println("<td>");
                out.println("<span class='status'>");
                out.println(rs.getString("status"));
                out.println("</span>");
                out.println("</td>");

                out.println("<td>");

                int assignedCollectorId =
                    rs.getInt("collector_id");

                boolean alreadyAssigned =
                    !rs.wasNull();

                if (alreadyAssigned) {

                    String collectorName =
                        rs.getString("collector_name");

                    String collectorVehicle =
                        rs.getString("collector_vehicle");

                    out.println("<div class='collector-name'>");
                    out.println(collectorName);
                    out.println("</div>");

                    out.println("<div class='vehicle'>");
                    out.println("Vehicle: " + collectorVehicle);
                    out.println("</div>");

                } else {

                    out.println(
                        "<form action='/EwasteProject/assign-collector' " +
                        "method='post'>"
                    );

                    out.println(
                        "<input type='hidden' name='request_id' " +
                        "value='" + requestId + "'>"
                    );

                    out.println(
                        "<select name='collector_id' required>"
                    );

                    out.println(
                        "<option value=''>" +
                        "Select Collector" +
                        "</option>"
                    );

                    for (CollectorInfo collector :
                         availableCollectors) {

                        out.println(
                            "<option value='" +
                            collector.id + "'>" +
                            collector.name + " - " +
                            collector.vehicle +
                            "</option>"
                        );
                    }

                    out.println("</select>");

                    out.println("<br><br>");

                    out.println(
                        "<button type='submit' class='assign-btn'>" +
                        "Assign Collector" +
                        "</button>"
                    );

                    out.println("</form>");
                }

                out.println("</td>");

                out.println("</tr>");
            }

            if (!found) {

                out.println("<tr>");

                out.println(
                    "<td colspan='8' class='no-requests'>" +
                    "No accepted requests." +
                    "</td>"
                );

                out.println("</tr>");
            }

            out.println("</table>");

            out.println("</div>");

            // Back button
            out.println("<div class='back-area'>");

            out.println(
                "<a href='/EwasteProject/frontend/admin.html' " +
                "class='back-btn'>" +
                "Back to Admin Dashboard" +
                "</a>"
            );

            out.println("</div>");

            out.println("</div>");

            out.println("</body>");
            out.println("</html>");

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(
                "<h2>Error loading accepted requests: " +
                e.getMessage() +
                "</h2>"
            );
        }
    }
}