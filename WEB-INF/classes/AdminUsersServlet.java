import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class AdminUsersServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        response.setCharacterEncoding("UTF-8");

        String search = request.getParameter("search");

        StringBuilder sql = new StringBuilder(
            "SELECT id, name, email, phone, address, role, created_at " +
            "FROM users WHERE 1=1"
        );

        if (search != null && !search.trim().isEmpty()) {
            sql.append(" AND (name LIKE ? OR email LIKE ?)");
        }

        sql.append(" ORDER BY id ASC");

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                 con.prepareStatement(sql.toString())) {

            int index = 1;

            if (search != null && !search.trim().isEmpty()) {
                String searchValue = "%" + search.trim() + "%";

                ps.setString(index++, searchValue);
                ps.setString(index++, searchValue);
            }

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

            out.println("<title>User Management</title>");

            out.println("<style>");

            out.println("*{");
            out.println("box-sizing:border-box;");
            out.println("}");

            out.println("body{");
            out.println("margin:0;");
            out.println("font-family:Arial,sans-serif;");
            out.println(
                "background:linear-gradient(135deg,#e8f5e9,#c8e6c9);"
            );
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

            out.println("header p{");
            out.println("margin:8px 0 0;");
            out.println("}");

            out.println(".container{");
            out.println("max-width:1250px;");
            out.println("margin:35px auto;");
            out.println("padding:20px;");
            out.println("}");

            out.println(".card{");
            out.println("background:white;");
            out.println("padding:25px;");
            out.println("margin-bottom:25px;");
            out.println("border-radius:15px;");
            out.println(
                "box-shadow:0 5px 15px rgba(0,0,0,0.12);"
            );
            out.println("}");

            out.println(".search-box{");
            out.println("display:flex;");
            out.println("gap:10px;");
            out.println("flex-wrap:wrap;");
            out.println("align-items:center;");
            out.println("}");

            out.println(".search-box input{");
            out.println("padding:11px;");
            out.println("border:1px solid #bbb;");
            out.println("border-radius:7px;");
            out.println("width:300px;");
            out.println("font-size:14px;");
            out.println("}");

            out.println(".search-btn{");
            out.println("padding:11px 22px;");
            out.println("background:#2e7d32;");
            out.println("color:white;");
            out.println("border:none;");
            out.println("border-radius:7px;");
            out.println("font-weight:bold;");
            out.println("cursor:pointer;");
            out.println("}");

            out.println(".search-btn:hover{");
            out.println("background:#1b5e20;");
            out.println("}");

            out.println(".clear-btn{");
            out.println("padding:11px 22px;");
            out.println("background:#777;");
            out.println("color:white;");
            out.println("text-decoration:none;");
            out.println("border-radius:7px;");
            out.println("font-weight:bold;");
            out.println("}");

            out.println(".clear-btn:hover{");
            out.println("background:#555;");
            out.println("}");

            out.println(".table-container{");
            out.println("overflow-x:auto;");
            out.println("}");

            out.println("table{");
            out.println("width:100%;");
            out.println("border-collapse:collapse;");
            out.println("min-width:900px;");
            out.println("}");

            out.println("th{");
            out.println("background:#2e7d32;");
            out.println("color:white;");
            out.println("padding:13px;");
            out.println("text-align:center;");
            out.println("}");

            out.println("td{");
            out.println("padding:12px;");
            out.println("border-bottom:1px solid #ddd;");
            out.println("text-align:center;");
            out.println("}");

            out.println("tr:hover{");
            out.println("background:#f1f8f2;");
            out.println("}");

            out.println(".role{");
            out.println("display:inline-block;");
            out.println("padding:6px 12px;");
            out.println("border-radius:15px;");
            out.println("font-weight:bold;");
            out.println("font-size:12px;");
            out.println("}");

            out.println(".admin{");
            out.println("background:#fff3cd;");
            out.println("color:#856404;");
            out.println("}");

            out.println(".user{");
            out.println("background:#dcfce7;");
            out.println("color:#166534;");
            out.println("}");

            out.println(".back{");
            out.println("display:inline-block;");
            out.println("margin-top:20px;");
            out.println("padding:12px 20px;");
            out.println("background:#2e7d32;");
            out.println("color:white;");
            out.println("text-decoration:none;");
            out.println("border-radius:7px;");
            out.println("}");

            out.println(".back:hover{");
            out.println("background:#1b5e20;");
            out.println("}");

            out.println(".no-users{");
            out.println("padding:20px;");
            out.println("text-align:center;");
            out.println("font-weight:bold;");
            out.println("color:#666;");
            out.println("}");

            out.println("@media(max-width:700px){");

            out.println(".container{");
            out.println("padding:10px;");
            out.println("}");

            out.println(".card{");
            out.println("padding:15px;");
            out.println("}");

            out.println(".search-box input{");
            out.println("width:100%;");
            out.println("}");

            out.println(".search-btn,.clear-btn{");
            out.println("width:100%;");
            out.println("text-align:center;");
            out.println("}");

            out.println("}");

            out.println("</style>");

            out.println("</head>");

            out.println("<body>");

            out.println("<header>");
            out.println("<h1>User Management</h1>");
            out.println("<p>Registered Users</p>");
            out.println("</header>");

            out.println("<div class='container'>");

            out.println("<div class='card'>");

            out.println("<h2>Search Users</h2>");

            out.println(
                "<form method='get' " +
                "action='/EwasteProject/admin-users'>"
            );

            out.println("<div class='search-box'>");

            out.println(
                "<input type='text' " +
                "name='search' " +
                "value='" +
                (search == null ? "" : search) +
                "' " +
                "placeholder='Search by name or email'>"
            );

            out.println(
                "<button class='search-btn' " +
                "type='submit'>Search</button>"
            );

            out.println(
                "<a class='clear-btn' " +
                "href='/EwasteProject/admin-users'>" +
                "Clear Search</a>"
            );

            out.println("</div>");

            out.println("</form>");

            out.println("</div>");

            out.println("<div class='card'>");

            out.println("<h2>Registered Users</h2>");

            out.println("<div class='table-container'>");

            out.println("<table>");

            out.println("<tr>");

            out.println("<th>ID</th>");
            out.println("<th>Name</th>");
            out.println("<th>Email</th>");
            out.println("<th>Phone</th>");
            out.println("<th>Address</th>");
            out.println("<th>Role</th>");
            out.println("<th>Created At</th>");

            out.println("</tr>");

            boolean found = false;

            while (rs.next()) {

                found = true;

                String role = rs.getString("role");

                String roleClass =
                    "ADMIN".equalsIgnoreCase(role)
                    ? "admin"
                    : "user";

                out.println("<tr>");

                out.println(
                    "<td>" +
                    rs.getInt("id") +
                    "</td>"
                );

                out.println(
                    "<td>" +
                    rs.getString("name") +
                    "</td>"
                );

                out.println(
                    "<td>" +
                    rs.getString("email") +
                    "</td>"
                );

                out.println(
                    "<td>" +
                    rs.getString("phone") +
                    "</td>"
                );

                out.println(
                    "<td>" +
                    rs.getString("address") +
                    "</td>"
                );

                out.println(
                    "<td>" +
                    "<span class='role " +
                    roleClass +
                    "'>" +
                    role +
                    "</span>" +
                    "</td>"
                );

                out.println(
                    "<td>" +
                    rs.getTimestamp("created_at") +
                    "</td>"
                );

                out.println("</tr>");
            }

            if (!found) {

                out.println("<tr>");

                out.println(
                    "<td colspan='7' class='no-users'>" +
                    "No users found." +
                    "</td>"
                );

                out.println("</tr>");
            }

            out.println("</table>");

            out.println("</div>");

            out.println(
                "<a class='back' " +
                "href='/EwasteProject/frontend/admin.html'>" +
                "Back to Admin Dashboard</a>"
            );

            out.println("</div>");

            out.println("</div>");

            out.println("</body>");

            out.println("</html>");

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(
                "<h2>Error loading users: " +
                e.getMessage() +
                "</h2>"
            );
        }
    }
}