
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class PendingRequestsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        String sql =
            "SELECT id, user_id, waste_type, quantity, " +
            "pickup_address, preferred_date, status " +
            "FROM ewaste_requests " +
            "WHERE status = 'PENDING' " +
            "ORDER BY id ASC";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {
            PrintWriter out = response.getWriter();

            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
            out.println("<title>Pending Requests</title>");

            out.println("<style>");
            out.println("* { box-sizing: border-box; margin: 0; padding: 0; font-family: Arial, sans-serif; }");
            out.println("body { background: linear-gradient(135deg, #e8f5e9, #c8e6c9); color: #263238; min-height: 100vh; }");
            out.println(".header { background: linear-gradient(135deg, #1b5e20, #43a047); color: white; padding: 25px 20px; text-align: center; box-shadow: 0 4px 12px rgba(0,0,0,0.20); }");
            out.println(".header h1 { font-size: 32px; margin-bottom: 8px; }");
            out.println(".header p { font-size: 15px; }");
            out.println(".container { max-width: 1200px; margin: 40px auto; padding: 0 20px; }");
            out.println(".title-section { text-align: center; margin-bottom: 25px; }");
            out.println(".title-section h2 { color: #1b5e20; font-size: 26px; margin-bottom: 8px; }");
            out.println(".title-section p { color: #546e7a; }");
            out.println(".search-area { margin: 20px 0; text-align: center; }");
            out.println("#requestSearch { width: 90%; max-width: 600px; padding: 12px; border: 1px solid #81c784; border-radius: 8px; font-size: 15px; outline-color: #2e7d32; }");
            out.println(".table-card { background: white; border-radius: 15px; padding: 20px; box-shadow: 0 6px 20px rgba(0,0,0,0.12); overflow-x: auto; }");
            out.println("table { width: 100%; border-collapse: collapse; min-width: 950px; }");
            out.println("th { background: #2e7d32; color: white; padding: 14px 10px; text-align: center; font-size: 14px; }");
            out.println("td { padding: 13px 10px; text-align: center; border-bottom: 1px solid #e0e0e0; font-size: 14px; }");
            out.println("tr:nth-child(even) { background: #f1f8f4; }");
            out.println("tbody tr:hover { background: #e8f5e9; }");
            out.println(".status { display: inline-block; background: #fff3cd; color: #856404; padding: 6px 12px; border-radius: 20px; font-weight: bold; font-size: 12px; }");
            out.println(".accept-btn { background: #2e7d32; color: white; border: none; padding: 9px 15px; border-radius: 6px; cursor: pointer; font-weight: bold; }");
            out.println(".accept-btn:hover { background: #1b5e20; }");
            out.println(".reject-btn { background: #c62828; color: white; border: none; padding: 9px 15px; border-radius: 6px; cursor: pointer; font-weight: bold; }");
            out.println(".reject-btn:hover { background: #8e0000; }");
            out.println(".empty-message { padding: 25px; color: #607d8b; font-weight: bold; text-align: center; }");
            out.println("#searchMessage { display: none; text-align: center; padding: 15px; color: #607d8b; }");
            out.println(".back-area { text-align: center; margin-top: 30px; }");
            out.println(".back-btn { display: inline-block; background: #546e7a; color: white; text-decoration: none; padding: 11px 22px; border-radius: 7px; font-weight: bold; }");
            out.println(".back-btn:hover { background: #37474f; }");
            out.println("@media(max-width: 700px) { .header { padding: 20px; } .header h1 { font-size: 25px; } .container { margin: 25px auto; padding: 0 10px; } .title-section h2 { font-size: 22px; } .table-card { padding: 10px; } }");
            out.println("</style>");
            out.println("</head>");
            out.println("<body>");

            out.println("<div class='header'>");
            out.println("<h1>E-Waste Management System</h1>");
            out.println("<p>Admin Panel - Pending Requests</p>");
            out.println("</div>");

            out.println("<div class='container'>");

            out.println("<div class='title-section'>");
            out.println("<h2>Pending E-Waste Requests</h2>");
            out.println("<p>Review and manage newly submitted collection requests.</p>");
            out.println("</div>");

            out.println("<div class='search-area'>");
            out.println("<input type='text' id='requestSearch' placeholder='Search by Request ID, User ID, waste type or address...'>");
            out.println("</div>");

            out.println("<div class='table-card'>");
            out.println("<table>");
            out.println("<thead><tr>");
            out.println("<th>ID</th>");
            out.println("<th>User ID</th>");
            out.println("<th>Waste Type</th>");
            out.println("<th>Quantity</th>");
            out.println("<th>Pickup Address</th>");
            out.println("<th>Preferred Date</th>");
            out.println("<th>Status</th>");
            out.println("<th>Action</th>");
            out.println("</tr></thead>");

            out.println("<tbody id='requestRows'>");

            boolean found = false;

            while (rs.next()) {
                found = true;

                int id = rs.getInt("id");

                out.println("<tr>");

                out.println("<td>" + id + "</td>");
                out.println("<td>" + rs.getInt("user_id") + "</td>");
                out.println("<td>" + rs.getString("waste_type") + "</td>");
                out.println("<td>" + rs.getDouble("quantity") + "</td>");
                out.println("<td>" + rs.getString("pickup_address") + "</td>");
                out.println("<td>" + rs.getDate("preferred_date") + "</td>");

                out.println("<td><span class='status'>");
                out.println(rs.getString("status"));
                out.println("</span></td>");

                out.println("<td>");

                out.println("<form action='/EwasteProject/admin-request-action' method='post' style='display:inline;'>");
                out.println("<input type='hidden' name='id' value='" + id + "'>");
                out.println("<input type='hidden' name='action' value='ACCEPT'>");
                out.println("<button type='submit' class='accept-btn'>Accept</button>");
                out.println("</form>");

                out.println("&nbsp;");

                out.println("<form action='/EwasteProject/admin-request-action' method='post' style='display:inline;'>");
                out.println("<input type='hidden' name='id' value='" + id + "'>");
                out.println("<input type='hidden' name='action' value='REJECT'>");
                out.println("<button type='submit' class='reject-btn'>Reject</button>");
                out.println("</form>");

                out.println("</td>");
                out.println("</tr>");
            }

            out.println("</tbody>");
            out.println("</table>");

            if (!found) {
                out.println("<p id='noPending' class='empty-message'>No pending requests.</p>");
            } else {
                out.println("<p id='noPending' class='empty-message' style='display:none;'>No pending requests.</p>");
            }

            out.println("<p id='searchMessage'>No matching requests found.</p>");
            out.println("</div>");

            out.println("<script>");
            out.println("(function() {");
            out.println("var search = document.getElementById('requestSearch');");
            out.println("var tbody = document.getElementById('requestRows');");
            out.println("var message = document.getElementById('searchMessage');");
            out.println("var noPending = document.getElementById('noPending');");
            out.println("function filterRows() {");
            out.println("  var term = search.value.trim().toLowerCase();");
            out.println("  var rows = tbody.querySelectorAll('tr');");
            out.println("  var visible = 0;");
            out.println("  for (var i = 0; i < rows.length; i++) {");
            out.println("    var match = rows[i].textContent.toLowerCase().includes(term);");
            out.println("    rows[i].style.display = match ? '' : 'none';");
            out.println("    if (match) visible++;");
            out.println("  }");
            out.println("  message.style.display = (term !== '' && visible === 0) ? 'block' : 'none';");
            out.println("  if (noPending) noPending.style.display = (rows.length === 0) ? 'block' : 'none';");
            out.println("}");
            out.println("search.addEventListener('input', filterRows);");
            out.println("filterRows();");
            out.println("})();");
            out.println("</script>");

            out.println("<div class='back-area'>");
            out.println("<a href='/EwasteProject/frontend/admin.html' class='back-btn'>Back to Admin Dashboard</a>");
            out.println("</div>");

            out.println("</div>");
            out.println("</body>");
            out.println("</html>");

        } catch (Exception e) {
            e.printStackTrace();

            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().println(
                "<h2>Error loading pending requests. Please check server logs.</h2>"
            );
        }
    }
}
