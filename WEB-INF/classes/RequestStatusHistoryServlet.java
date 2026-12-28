
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class RequestStatusHistoryServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        String sql =
            "SELECT r.id AS request_id, r.status AS current_status, " +
            "h.old_status, h.new_status, h.changed_at " +
            "FROM ewaste_requests r " +
            "LEFT JOIN request_status_history h ON r.id = h.request_id " +
            "ORDER BY r.id ASC, h.changed_at ASC";

        Connection con = DBConnection.getConnection();

        if (con == null) {
            throw new ServletException("Database connection failed.");
        }

        try (
            Connection connection = con;
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {

            PrintWriter out = response.getWriter();

            out.println("<!DOCTYPE html>");
            out.println("<html><head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<meta name='viewport' content='width=device-width, initial-scale=1'>");
            out.println("<title>Request Status History</title>");

            out.println("<style>");
            out.println("*{box-sizing:border-box}");
            out.println("body{font-family:Arial,sans-serif;background:#e8f5e9;margin:0;color:#263238}");
            out.println("header{background:#2e7d32;color:white;text-align:center;padding:24px}");
            out.println(".container{max-width:1100px;margin:35px auto;padding:15px}");
            out.println(".card{background:white;padding:20px;border-radius:12px;overflow-x:auto;box-shadow:0 4px 15px rgba(0,0,0,.1)}");

            out.println("table{width:100%;border-collapse:collapse;table-layout:fixed}");
            out.println("th,td{padding:10px 6px;text-align:center;border-bottom:1px solid #ddd;overflow-wrap:anywhere;font-size:14px}");
            out.println("th:nth-child(1),td:nth-child(1){width:10%}");
            out.println("th:nth-child(2),td:nth-child(2){width:19%}");
            out.println("th:nth-child(3),td:nth-child(3){width:17%}");
            out.println("th:nth-child(4),td:nth-child(4){width:17%}");
            out.println("th:nth-child(5),td:nth-child(5){width:37%;font-size:12px}");

            out.println("th{background:#2e7d32;color:white}");
            out.println("tr:nth-child(even){background:#f1f8f4}");
            out.println(".status{font-weight:bold}");
            out.println(".missing{color:#b45309;font-weight:bold}");
            out.println(".back{display:inline-block;margin-top:20px;background:#546e7a;color:white;padding:11px 18px;text-decoration:none;border-radius:6px}");

            out.println("@media(max-width:600px){header{padding:18px}.container{padding:10px}.card{padding:8px}th,td{padding:8px 3px;font-size:11px}th:nth-child(5),td:nth-child(5){font-size:10px}}");
            out.println("</style></head><body>");

            out.println("<header>");
            out.println("<h1>E-Waste Management System</h1>");
            out.println("<p>Admin Panel - Request Status History</p>");
            out.println("</header>");

            out.println("<div class='container'><div class='card'>");
            out.println("<table>");
            out.println("<thead><tr>");
            out.println("<th>Request ID</th>");
            out.println("<th>Current Status</th>");
            out.println("<th>Old Status</th>");
            out.println("<th>New Status</th>");
            out.println("<th>Changed At</th>");
            out.println("</tr></thead><tbody>");

            boolean found = false;

            while (rs.next()) {

                found = true;

                out.println("<tr>");

                out.println("<td>" + rs.getInt("request_id") + "</td>");

                out.println("<td class='status'>" +
                    escape(rs.getString("current_status")) + "</td>");

                String oldStatus = rs.getString("old_status");
                String newStatus = rs.getString("new_status");

                if (newStatus == null) {

                    out.println("<td colspan='2' class='missing'>No history available</td>");
                    out.println("<td>-</td>");

                } else {

                    out.println("<td>" + escape(oldStatus) + "</td>");
                    out.println("<td>" + escape(newStatus) + "</td>");
                    out.println("<td>" + rs.getTimestamp("changed_at") + "</td>");
                }

                out.println("</tr>");
            }

            if (!found) {
                out.println("<tr><td colspan='5'>No requests found.</td></tr>");
            }

            out.println("</tbody></table>");
            out.println("</div>");

            out.println("<a class='back' href='/EwasteProject/frontend/admin.html'>Back to Admin Dashboard</a>");
            out.println("</div></body></html>");

        } catch (Exception e) {

            throw new ServletException(
                "Unable to load request status history", e
            );
        }
    }

    private String escape(String value) {

        if (value == null) {
            return "-";
        }

        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
}
