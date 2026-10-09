import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class AdminStatsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        int totalUsers = 0;
        int totalRequests = 0;
        int pendingRequests = 0;
        int acceptedRequests = 0;
        int collectedRequests = 0;
        int totalCollectors = 0;

        try (Connection con = DBConnection.getConnection()) {

            String sql1 =
                "SELECT COUNT(*) FROM users WHERE role = 'USER'";

            try (PreparedStatement ps = con.prepareStatement(sql1);
                 ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    totalUsers = rs.getInt(1);
                }
            }

            String sql2 =
                "SELECT COUNT(*) FROM ewaste_requests";

            try (PreparedStatement ps = con.prepareStatement(sql2);
                 ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    totalRequests = rs.getInt(1);
                }
            }

            String sql3 =
                "SELECT COUNT(*) FROM ewaste_requests " +
                "WHERE status = 'PENDING'";

            try (PreparedStatement ps = con.prepareStatement(sql3);
                 ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    pendingRequests = rs.getInt(1);
                }
            }

            String sql4 =
                "SELECT COUNT(*) FROM ewaste_requests " +
                "WHERE status = 'ACCEPTED'";

            try (PreparedStatement ps = con.prepareStatement(sql4);
                 ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    acceptedRequests = rs.getInt(1);
                }
            }

            String sql5 =
                "SELECT COUNT(*) FROM ewaste_requests " +
                "WHERE status = 'COLLECTED'";

            try (PreparedStatement ps = con.prepareStatement(sql5);
                 ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    collectedRequests = rs.getInt(1);
                }
            }

            String sql6 =
                "SELECT COUNT(*) FROM collectors";

            try (PreparedStatement ps = con.prepareStatement(sql6);
                 ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    totalCollectors = rs.getInt(1);
                }
            }

            PrintWriter out = response.getWriter();

            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
            out.println("<title>Admin Statistics</title>");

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
            out.println("max-width: 1100px;");
            out.println("margin: 40px auto;");
            out.println("padding: 20px;");
            out.println("}");

            out.println(".cards {");
            out.println("display: grid;");
            out.println("grid-template-columns: repeat(3, 1fr);");
            out.println("gap: 22px;");
            out.println("}");

            out.println(".card {");
            out.println("background: white;");
            out.println("padding: 28px;");
            out.println("border-radius: 15px;");
            out.println("text-align: center;");
            out.println("box-shadow: 0 6px 20px rgba(0,0,0,0.10);");
            out.println("transition: 0.3s;");
            out.println("}");

            out.println(".card:hover {");
            out.println("transform: translateY(-6px);");
            out.println("box-shadow: 0 12px 28px rgba(0,0,0,0.16);");
            out.println("}");

            out.println(".icon {");
            out.println("font-size: 38px;");
            out.println("margin-bottom: 12px;");
            out.println("}");

            out.println(".card h3 {");
            out.println("color: #2e7d32;");
            out.println("font-size: 18px;");
            out.println("margin-bottom: 12px;");
            out.println("}");

            out.println(".count {");
            out.println("font-size: 36px;");
            out.println("font-weight: bold;");
            out.println("color: #1b5e20;");
            out.println("}");

            out.println(".section-title {");
            out.println("text-align: center;");
            out.println("color: #1b5e20;");
            out.println("font-size: 25px;");
            out.println("margin-bottom: 25px;");
            out.println("}");

            out.println(".back {");
            out.println("text-align: center;");
            out.println("margin-top: 40px;");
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

            out.println("@media(max-width: 800px) {");
            out.println(".cards {");
            out.println("grid-template-columns: 1fr;");
            out.println("}");
            out.println(".header {");
            out.println("padding: 22px 20px;");
            out.println("}");
            out.println("}");

            out.println("</style>");
            out.println("</head>");

            out.println("<body>");

            out.println("<div class='header'>");
            out.println("<h1>📊 Admin Statistics</h1>");
            out.println("<p>E-Waste Management System Analytics</p>");
            out.println("</div>");

            out.println("<div class='container'>");

            out.println("<h2 class='section-title'>System Overview</h2>");

            out.println("<div class='cards'>");

            out.println("<div class='card'>");
            out.println("<div class='icon'>👥</div>");
            out.println("<h3>Total Users</h3>");
            out.println("<div class='count'>" + totalUsers + "</div>");
            out.println("</div>");

            out.println("<div class='card'>");
            out.println("<div class='icon'>📋</div>");
            out.println("<h3>Total Requests</h3>");
            out.println("<div class='count'>" + totalRequests + "</div>");
            out.println("</div>");

            out.println("<div class='card'>");
            out.println("<div class='icon'>⏳</div>");
            out.println("<h3>Pending Requests</h3>");
            out.println("<div class='count'>" + pendingRequests + "</div>");
            out.println("</div>");

            out.println("<div class='card'>");
            out.println("<div class='icon'>✅</div>");
            out.println("<h3>Accepted Requests</h3>");
            out.println("<div class='count'>" + acceptedRequests + "</div>");
            out.println("</div>");

            out.println("<div class='card'>");
            out.println("<div class='icon'>♻️</div>");
            out.println("<h3>Collected Requests</h3>");
            out.println("<div class='count'>" + collectedRequests + "</div>");
            out.println("</div>");

            out.println("<div class='card'>");
            out.println("<div class='icon'>🚚</div>");
            out.println("<h3>Total Collectors</h3>");
            out.println("<div class='count'>" + totalCollectors + "</div>");
            out.println("</div>");

            out.println("</div>");

            out.println("<div class='back'>");
            out.println(
                "<a href='/EwasteProject/frontend/admin.html'>"
                + "← Back to Admin Dashboard"
                + "</a>"
            );
            out.println("</div>");

            out.println("</div>");

            out.println("</body>");
            out.println("</html>");

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(
                "<h2>Error loading statistics: "
                + e.getMessage()
                + "</h2>"
            );
        }
    }
}