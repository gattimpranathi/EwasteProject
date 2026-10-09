import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class RequestSearchServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        response.setCharacterEncoding("UTF-8");

        String requestId = request.getParameter("request_id");
        String userId = request.getParameter("user_id");
        String status = request.getParameter("status");
        String wasteType = request.getParameter("waste_type");

        StringBuilder sql = new StringBuilder(
            "SELECT id, user_id, waste_type, quantity, " +
            "pickup_address, preferred_date, status " +
            "FROM ewaste_requests WHERE 1=1"
        );

        if (requestId != null && !requestId.trim().isEmpty()) {
            sql.append(" AND id = ?");
        }

        if (userId != null && !userId.trim().isEmpty()) {
            sql.append(" AND user_id = ?");
        }

        if (status != null && !status.trim().isEmpty()) {
            sql.append(" AND status = ?");
        }

        if (wasteType != null && !wasteType.trim().isEmpty()) {
            sql.append(" AND waste_type LIKE ?");
        }

        sql.append(" ORDER BY id ASC");

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                 con.prepareStatement(sql.toString())) {

            int index = 1;

            if (requestId != null && !requestId.trim().isEmpty()) {
                ps.setInt(index++, Integer.parseInt(requestId));
            }

            if (userId != null && !userId.trim().isEmpty()) {
                ps.setInt(index++, Integer.parseInt(userId));
            }

            if (status != null && !status.trim().isEmpty()) {
                ps.setString(index++, status);
            }

            if (wasteType != null && !wasteType.trim().isEmpty()) {
                ps.setString(index++, "%" + wasteType + "%");
            }

            ResultSet rs = ps.executeQuery();

            PrintWriter out = response.getWriter();

            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
            out.println("<title>Search Requests</title>");

            out.println("<style>");

            out.println("body{");
            out.println("margin:0;");
            out.println("font-family:Arial,sans-serif;");
            out.println("background:linear-gradient(135deg,#e8f5e9,#c8e6c9);");
            out.println("color:#333;");
            out.println("}");

            out.println("header{");
            out.println("background:#2e7d32;");
            out.println("color:white;");
            out.println("padding:25px;");
            out.println("text-align:center;");
            out.println("}");

            out.println("header h1{");
            out.println("margin:0;");
            out.println("}");

            out.println(".container{");
            out.println("max-width:1150px;");
            out.println("margin:35px auto;");
            out.println("padding:20px;");
            out.println("}");

            out.println(".card{");
            out.println("background:white;");
            out.println("padding:25px;");
            out.println("margin-bottom:25px;");
            out.println("border-radius:15px;");
            out.println("box-shadow:0 5px 15px rgba(0,0,0,0.12);");
            out.println("}");

            out.println(".filters{");
            out.println("display:flex;");
            out.println("flex-wrap:wrap;");
            out.println("gap:10px;");
            out.println("align-items:center;");
            out.println("}");

            out.println("label{");
            out.println("font-weight:bold;");
            out.println("}");

            out.println("input,select{");
            out.println("padding:10px;");
            out.println("border:1px solid #bbb;");
            out.println("border-radius:6px;");
            out.println("font-size:14px;");
            out.println("}");

            out.println("button{");
            out.println("padding:10px 20px;");
            out.println("background:#2e7d32;");
            out.println("color:white;");
            out.println("border:none;");
            out.println("border-radius:6px;");
            out.println("cursor:pointer;");
            out.println("font-weight:bold;");
            out.println("}");

            out.println("button:hover{");
            out.println("background:#1b5e20;");
            out.println("}");

            out.println(".clear{");
            out.println("display:inline-block;");
            out.println("padding:10px 20px;");
            out.println("background:#777;");
            out.println("color:white;");
            out.println("text-decoration:none;");
            out.println("border-radius:6px;");
            out.println("font-weight:bold;");
            out.println("}");

            out.println(".clear:hover{");
            out.println("background:#555;");
            out.println("}");

            out.println("table{");
            out.println("width:100%;");
            out.println("border-collapse:collapse;");
            out.println("}");

            out.println("th{");
            out.println("background:#2e7d32;");
            out.println("color:white;");
            out.println("padding:12px;");
            out.println("}");

            out.println("td{");
            out.println("padding:12px;");
            out.println("border-bottom:1px solid #ddd;");
            out.println("text-align:center;");
            out.println("}");

            out.println(".status{");
            out.println("font-weight:bold;");
            out.println("}");

            out.println(".back{");
            out.println("display:inline-block;");
            out.println("margin-top:20px;");
            out.println("padding:12px 20px;");
            out.println("background:#2e7d32;");
            out.println("color:white;");
            out.println("text-decoration:none;");
            out.println("border-radius:6px;");
            out.println("}");

            out.println(".back:hover{");
            out.println("background:#1b5e20;");
            out.println("}");

            out.println("@media(max-width:800px){");

            out.println(".container{");
            out.println("padding:10px;");
            out.println("}");

            out.println(".card{");
            out.println("padding:15px;");
            out.println("}");

            out.println("table{");
            out.println("font-size:12px;");
            out.println("}");

            out.println("th,td{");
            out.println("padding:7px;");
            out.println("}");

            out.println("input,select,button,.clear{");
            out.println("width:100%;");
            out.println("box-sizing:border-box;");
            out.println("}");

            out.println("}");

            out.println("</style>");

            out.println("</head>");

            out.println("<body>");

            out.println("<header>");
            out.println("<h1>Search E-Waste Requests</h1>");
            out.println("</header>");

            out.println("<div class='container'>");

            // SEARCH CARD
            out.println("<div class='card'>");

            out.println("<h2>Search and Filter Requests</h2>");

            out.println(
                "<form method='get' " +
                "action='/EwasteProject/request-search'>"
            );

            out.println("<div class='filters'>");

            // Request ID
            out.println("<label>Request ID:</label>");

            out.println(
                "<input type='number' " +
                "name='request_id' " +
                "value='" +
                (requestId == null ? "" : requestId) +
                "' " +
                "placeholder='Example: 1' min='1'>"
            );

            // User ID
            out.println("<label>User ID:</label>");

            out.println(
                "<input type='number' " +
                "name='user_id' " +
                "value='" +
                (userId == null ? "" : userId) +
                "' " +
                "placeholder='Example: 11' min='1'>"
            );

            // Status
            out.println("<label>Status:</label>");

            out.println("<select name='status'>");

            out.println(
                "<option value=''>All Status</option>"
            );

            out.println(
                "<option value='PENDING' " +
                ("PENDING".equals(status) ? "selected" : "") +
                ">PENDING</option>"
            );

            out.println(
                "<option value='ACCEPTED' " +
                ("ACCEPTED".equals(status) ? "selected" : "") +
                ">ACCEPTED</option>"
            );

            out.println(
                "<option value='COLLECTED' " +
                ("COLLECTED".equals(status) ? "selected" : "") +
                ">COLLECTED</option>"
            );

            out.println(
                "<option value='REJECTED' " +
                ("REJECTED".equals(status) ? "selected" : "") +
                ">REJECTED</option>"
            );

            out.println("</select>");

            // Waste Type
            out.println("<label>Waste Type:</label>");

            out.println(
                "<input type='text' " +
                "name='waste_type' " +
                "value='" +
                (wasteType == null ? "" : wasteType) +
                "' " +
                "placeholder='Example: Mobile'>"
            );

            // Search Button
            out.println(
                "<button type='submit'>Search</button>"
            );

            // Clear Button
            out.println(
                "<a class='clear' " +
                "href='/EwasteProject/request-search'>" +
                "Clear Filters</a>"
            );

            out.println("</div>");

            out.println("</form>");

            out.println("</div>");

            // RESULTS CARD
            out.println("<div class='card'>");

            out.println("<h2>Request Results</h2>");

            out.println("<table>");

            out.println("<tr>");

            out.println("<th>Request ID</th>");
            out.println("<th>User ID</th>");
            out.println("<th>Waste Type</th>");
            out.println("<th>Quantity</th>");
            out.println("<th>Pickup Address</th>");
            out.println("<th>Preferred Date</th>");
            out.println("<th>Status</th>");

            out.println("</tr>");

            boolean found = false;

            while (rs.next()) {

                found = true;

                out.println("<tr>");

                out.println(
                    "<td>" +
                    rs.getInt("id") +
                    "</td>"
                );

                out.println(
                    "<td>" +
                    rs.getInt("user_id") +
                    "</td>"
                );

                out.println(
                    "<td>" +
                    rs.getString("waste_type") +
                    "</td>"
                );

                out.println(
                    "<td>" +
                    rs.getDouble("quantity") +
                    "</td>"
                );

                out.println(
                    "<td>" +
                    rs.getString("pickup_address") +
                    "</td>"
                );

                out.println(
                    "<td>" +
                    rs.getDate("preferred_date") +
                    "</td>"
                );

                out.println(
                    "<td class='status'>" +
                    rs.getString("status") +
                    "</td>"
                );

                out.println("</tr>");
            }

            if (!found) {

                out.println("<tr>");

                out.println(
                    "<td colspan='7'>" +
                    "No requests found." +
                    "</td>"
                );

                out.println("</tr>");
            }

            out.println("</table>");

            out.println(
                "<a class='back' " +
                "href='/EwasteProject/frontend/admin.html'>" +
                "Back to Admin Dashboard</a>"
            );

            out.println("</div>");

            out.println("</div>");

            out.println("</body>");

            out.println("</html>");

        } catch (NumberFormatException e) {

            response.getWriter().println(
                "<h2>Please enter valid numeric " +
                "Request ID or User ID.</h2>"
            );

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(
                "<h2>Error searching requests: " +
                e.getMessage() +
                "</h2>"
            );
        }
    }
}