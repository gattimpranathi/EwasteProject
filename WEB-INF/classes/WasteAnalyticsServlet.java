import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class WasteAnalyticsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        try (Connection con = DBConnection.getConnection()) {

            String sql =
                "SELECT waste_type, " +
                "COUNT(*) AS request_count, " +
                "SUM(quantity) AS total_quantity " +
                "FROM ewaste_requests " +
                "GROUP BY waste_type " +
                "ORDER BY request_count DESC";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            PrintWriter out = response.getWriter();

            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
            out.println("<title>E-Waste Analytics</title>");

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
            out.println("padding: 25px 50px;");
            out.println("text-align: center;");
            out.println("box-shadow: 0 4px 15px rgba(0,0,0,0.18);");
            out.println("}");

            out.println(".header h1 {");
            out.println("font-size: 32px;");
            out.println("margin-bottom: 8px;");
            out.println("}");

            out.println(".header p {");
            out.println("font-size: 15px;");
            out.println("opacity: 0.9;");
            out.println("}");

            out.println(".container {");
            out.println("max-width: 1050px;");
            out.println("margin: 40px auto;");
            out.println("padding: 20px;");
            out.println("}");

            out.println(".title {");
            out.println("text-align: center;");
            out.println("color: #1b5e20;");
            out.println("font-size: 25px;");
            out.println("margin-bottom: 25px;");
            out.println("}");

            out.println(".table-card {");
            out.println("background: white;");
            out.println("border-radius: 15px;");
            out.println("padding: 25px;");
            out.println("box-shadow: 0 6px 20px rgba(0,0,0,0.10);");
            out.println("overflow-x: auto;");
            out.println("}");

            out.println("table {");
            out.println("width: 100%;");
            out.println("border-collapse: collapse;");
            out.println("}");

            out.println("th {");
            out.println("background: #2e7d32;");
            out.println("color: white;");
            out.println("padding: 15px;");
            out.println("text-align: left;");
            out.println("font-size: 15px;");
            out.println("}");

            out.println("td {");
            out.println("padding: 14px 15px;");
            out.println("border-bottom: 1px solid #e0e0e0;");
            out.println("font-size: 14px;");
            out.println("}");

            out.println("tr:hover td {");
            out.println("background: #f1f8e9;");
            out.println("}");

            out.println(".waste {");
            out.println("font-weight: bold;");
            out.println("color: #1b5e20;");
            out.println("}");

            out.println(".number {");
            out.println("font-weight: bold;");
            out.println("color: #2e7d32;");
            out.println("}");

            out.println(".back {");
            out.println("text-align: center;");
            out.println("margin-top: 35px;");
            out.println("}");

            out.println(".back a {");
            out.println("display: inline-block;");
            out.println("text-decoration: none;");
            out.println("background: #2e7d32;");
            out.println("color: white;");
            out.println("padding: 12px 22px;");
            out.println("border-radius: 8px;");
            out.println("font-weight: bold;");
            out.println("}");

            out.println(".back a:hover {");
            out.println("background: #1b5e20;");
            out.println("}");

            out.println(".empty {");
            out.println("text-align: center;");
            out.println("padding: 25px;");
            out.println("color: #607d8b;");
            out.println("}");

            out.println("@media(max-width: 700px) {");

            out.println(".header {");
            out.println("padding: 22px 15px;");
            out.println("}");

            out.println(".header h1 {");
            out.println("font-size: 27px;");
            out.println("}");

            out.println(".container {");
            out.println("margin: 20px auto;");
            out.println("padding: 12px;");
            out.println("}");

            out.println(".table-card {");
            out.println("padding: 12px;");
            out.println("}");

            out.println("}");

            out.println("</style>");
            out.println("</head>");

            out.println("<body>");

            out.println("<div class='header'>");
            out.println("<h1>E-Waste Analytics</h1>");
            out.println("<p>Waste Type and Quantity Analysis</p>");
            out.println("</div>");

            out.println("<div class='container'>");

            out.println("<h2 class='title'>Waste Type Analysis</h2>");

            out.println("<div class='table-card'>");

            out.println("<table>");

            out.println("<tr>");
            out.println("<th>Waste Type</th>");
            out.println("<th>Number of Requests</th>");
            out.println("<th>Total Quantity</th>");
            out.println("</tr>");

            boolean found = false;

            while (rs.next()) {

                found = true;

                String wasteType =
                    rs.getString("waste_type");

                int requestCount =
                    rs.getInt("request_count");

                double totalQuantity =
                    rs.getDouble("total_quantity");

                out.println("<tr>");

                out.println(
                    "<td class='waste'>"
                    + wasteType
                    + "</td>"
                );

                out.println(
                    "<td class='number'>"
                    + requestCount
                    + "</td>"
                );

                out.println(
                    "<td class='number'>"
                    + totalQuantity
                    + "</td>"
                );

                out.println("</tr>");
            }

            if (!found) {

                out.println("<tr>");
                out.println(
                    "<td colspan='3' class='empty'>"
                    + "No e-waste requests found."
                    + "</td>"
                );
                out.println("</tr>");
            }

            out.println("</table>");

            out.println("</div>");

            out.println("<div class='back'>");

            out.println(
                "<a href='/EwasteProject/frontend/admin.html'>"
                + "Back to Admin Dashboard"
                + "</a>"
            );

            out.println("</div>");

            out.println("</div>");

            out.println("</body>");
            out.println("</html>");

            rs.close();
            ps.close();

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(
                "<h2>Error loading analytics: "
                + e.getMessage()
                + "</h2>"
            );
        }
    }
}