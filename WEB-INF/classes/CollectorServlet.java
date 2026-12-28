
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.mindrot.jbcrypt.BCrypt;

@WebServlet("/collectors")
public class CollectorServlet extends HttpServlet {

    // ==============================
    // DO GET - DISPLAY COLLECTORS
    // ==============================
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Collector Management</title>");

        out.println("<style>");
        out.println("* { box-sizing: border-box; }");
        out.println("body { margin: 0; padding: 30px; font-family: Arial, Helvetica, sans-serif; background: linear-gradient(135deg, #e8f5e9, #e3f2fd); }");
        out.println(".container { width: 95%; max-width: 1200px; margin: auto; background: white; padding: 35px; border-radius: 18px; box-shadow: 0 8px 25px rgba(0,0,0,0.15); }");
        out.println("h1 { text-align: center; color: #0d47a1; margin-bottom: 30px; font-size: 42px; }");
        out.println(".top-buttons { display: flex; justify-content: space-between; margin-bottom: 25px; gap: 10px; flex-wrap: wrap; }");
        out.println(".btn { padding: 12px 20px; border: none; border-radius: 8px; text-decoration: none; color: white; font-weight: bold; cursor: pointer; display: inline-block; }");
        out.println(".add-btn { background: #198754; }");
        out.println(".add-btn:hover { background: #146c43; }");
        out.println(".back-btn { background: #0d6efd; }");
        out.println(".back-btn:hover { background: #084298; }");
        out.println(".table-wrapper { width: 100%; overflow-x: auto; }");
        out.println("table { width: 100%; border-collapse: collapse; margin-top: 10px; background: white; }");
        out.println("th { background: #343a40; color: white; padding: 16px 12px; border: 1px solid #ddd; font-size: 18px; }");
        out.println("td { padding: 16px 12px; border: 1px solid #ddd; text-align: center; font-size: 17px; }");
        out.println("tr:nth-child(even) { background: #f8f9fa; }");
        out.println("tr:hover { background: #e8f4ff; }");
        out.println(".status-available { display: inline-block; background-color: #198754; color: white; padding: 7px 15px; border-radius: 20px; font-weight: bold; font-size: 14px; min-width: 100px; }");
        out.println(".status-busy { display: inline-block; background-color: #dc3545; color: white; padding: 7px 15px; border-radius: 20px; font-weight: bold; font-size: 14px; min-width: 100px; }");
        out.println(".action-btn { padding: 8px 14px; border: none; border-radius: 6px; color: white; background: #ff9800; cursor: pointer; font-weight: bold; }");
        out.println(".action-btn:hover { background: #e68900; }");
        out.println("</style>");

        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container'>");
        out.println("<h1>Collector Management</h1>");

        out.println("<div class='top-buttons'>");
        out.println("<a class='btn back-btn' href='" +
                request.getContextPath() +
                "/frontend/admin.html'>Back to Admin</a>");

        out.println("<a class='btn add-btn' href='" +
                request.getContextPath() +
                "/frontend/collectors.html'>+ Add New Collector</a>");
        out.println("</div>");

        out.println("<div class='table-wrapper'>");
        out.println("<table>");
        out.println("<tr>");
        out.println("<th>ID</th>");
        out.println("<th>Name</th>");
        out.println("<th>Email</th>");
        out.println("<th>Phone</th>");
        out.println("<th>Vehicle Number</th>");
        out.println("<th>Status</th>");
        out.println("<th>Action</th>");
        out.println("</tr>");

        String sql =
                "SELECT id, name, email, phone, vehicle_number, status " +
                "FROM collectors ORDER BY id";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                throw new Exception("Database connection failed.");
            }

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                boolean found = false;

                while (rs.next()) {
                    found = true;

                    int id = rs.getInt("id");
                    String name = rs.getString("name");
                    String email = rs.getString("email");
                    String phone = rs.getString("phone");
                    String vehicle = rs.getString("vehicle_number");
                    String status = rs.getString("status");

                    if (name == null) name = "";
                    if (email == null) email = "";
                    if (phone == null) phone = "";

                    if (vehicle == null || vehicle.trim().isEmpty()) {
                        vehicle = "NOT ASSIGNED";
                    }

                    if (status == null || status.trim().isEmpty()) {
                        status = "AVAILABLE";
                    }

                    boolean busy = "BUSY".equalsIgnoreCase(status);
                    String statusClass = busy
                            ? "status-busy"
                            : "status-available";
                    status = busy ? "BUSY" : "AVAILABLE";

                    out.println("<tr>");
                    out.println("<td>" + id + "</td>");
                    out.println("<td>" + escapeHtml(name) + "</td>");
                    out.println("<td>" + escapeHtml(email) + "</td>");
                    out.println("<td>" + escapeHtml(phone) + "</td>");
                    out.println("<td>" + escapeHtml(vehicle) + "</td>");

                    out.println("<td><span class='" + statusClass + "'>" +
                            escapeHtml(status) + "</span></td>");

                    out.println("<td>");
                    out.println("<form action='" +
                            request.getContextPath() +
                            "/collector-status' method='post' style='margin:0;'>");

                    out.println("<input type='hidden' name='collector_id' value='" +
                            id + "'>");

                    if (busy) {
                        out.println("<input type='hidden' name='status' value='AVAILABLE'>");
                        out.println("<button class='action-btn' type='submit'>Set Available</button>");
                    } else {
                        out.println("<input type='hidden' name='status' value='BUSY'>");
                        out.println("<button class='action-btn' type='submit'>Set Busy</button>");
                    }

                    out.println("</form>");
                    out.println("</td>");
                    out.println("</tr>");
                }

                if (!found) {
                    out.println("<tr><td colspan='7' style='padding:30px;'>No collectors found.</td></tr>");
                }
            }

        } catch (Exception e) {
            getServletContext().log("Error loading collectors", e);
            out.println("<tr><td colspan='7' style='color:red;padding:25px;'>");
            out.println("Unable to load collectors. Please check the database connection.");
            out.println("</td></tr>");
        }

        out.println("</table>");
        out.println("</div>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }

    // ==============================
    // DO POST - ADD COLLECTOR
    // ==============================
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String phone = request.getParameter("phone");
        String vehicleNumber = request.getParameter("vehicle_number");

        if (name == null || name.trim().isEmpty()
                || email == null || email.trim().isEmpty()
                || password == null || password.isEmpty()) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Name, email and password are required."
            );
            return;
        }

        if (vehicleNumber == null || vehicleNumber.trim().isEmpty()) {
            vehicleNumber = "NOT ASSIGNED";
        }

        // Hash password using BCrypt
        String hashedPassword = BCrypt.hashpw(
                password, BCrypt.gensalt(12)
        );

        String sql =
                "INSERT INTO collectors " +
                "(name, email, password, phone, vehicle_number, status) " +
                "VALUES (?, ?, ?, ?, ?, 'AVAILABLE')";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                throw new Exception("Database connection failed.");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, name.trim());
                ps.setString(2, email.trim());
                ps.setString(3, hashedPassword);
                ps.setString(4, phone);
                ps.setString(5, vehicleNumber.trim());

                ps.executeUpdate();
            }

            response.sendRedirect(request.getContextPath() + "/collectors");

        } catch (Exception e) {
            getServletContext().log("Error adding collector", e);

            response.setContentType("text/html;charset=UTF-8");
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);

            PrintWriter out = response.getWriter();
            out.println("<!DOCTYPE html><html><head><meta charset='UTF-8'>");
            out.println("<title>Collector Error</title>");
            out.println("<style>");
            out.println("body {font-family:Arial;background:#f8f9fa;padding:50px;}");
            out.println(".error-box {max-width:700px;margin:auto;background:white;padding:30px;border-radius:12px;box-shadow:0 5px 20px rgba(0,0,0,0.15);}");
            out.println("h2 {color:#dc3545;}");
            out.println(".back {display:inline-block;margin-top:20px;padding:10px 18px;background:#0d6efd;color:white;text-decoration:none;border-radius:6px;}");
            out.println("</style></head><body><div class='error-box'>");
            out.println("<h2>Collector could not be added.</h2>");
            out.println("<p>Please verify the collector details and database connection.</p>");
            out.println("<a class='back' href='" + request.getContextPath() +
                    "/frontend/collectors.html'>Back to Add Collector</a>");
            out.println("</div></body></html>");
        }
    }

    // ==============================
    // HTML ESCAPE METHOD
    // ==============================
    private String escapeHtml(String text) {
        if (text == null) {
            return "";
        }

        return text
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
}
