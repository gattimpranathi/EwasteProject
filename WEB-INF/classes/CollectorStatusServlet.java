import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/collector-status")
public class CollectorStatusServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String collectorId = request.getParameter("collector_id");
        String status = request.getParameter("status");

        // Validate collector ID
        int id;

        try {
            if (collectorId == null || collectorId.trim().isEmpty()) {
                throw new NumberFormatException();
            }

            id = Integer.parseInt(collectorId.trim());

            if (id <= 0) {
                throw new NumberFormatException();
            }

        } catch (NumberFormatException e) {
            showError(response, "Invalid or missing collector ID.");
            return;
        }

        // Validate status
        if (status == null || status.trim().isEmpty()) {
            showError(response, "Status is missing.");
            return;
        }

        status = status.trim().toUpperCase();

        if (!status.equals("AVAILABLE") && !status.equals("BUSY")) {
            showError(response, "Invalid collector status.");
            return;
        }

        String sql =
                "UPDATE collectors SET status = ? WHERE id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                throw new Exception("Database connection failed.");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, status);
                ps.setInt(2, id);

                int rows = ps.executeUpdate();

                if (rows == 0) {
                    showError(response,
                            "Collector with ID " + id + " was not found.");
                    return;
                }
            }

            // Status updated successfully
            response.sendRedirect(
                    request.getContextPath() + "/collectors"
            );

        } catch (Exception e) {

            // Keep technical details in Tomcat logs, not on the public page
            getServletContext().log(
                    "Error changing collector status", e);

            showError(response,
                    "Could not update collector status. Please check the database connection and try again.");
        }
    }

    private void showError(HttpServletResponse response,
                           String message)
            throws IOException {

        response.setContentType("text/html;charset=UTF-8");
        response.setStatus(HttpServletResponse.SC_BAD_REQUEST);

        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<meta name='viewport' content='width=device-width, initial-scale=1'>");
        out.println("<title>Status Error</title>");

        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; background: #f5f5f5; padding: 30px; }");
        out.println(".box { max-width: 700px; margin: 40px auto; background: white; padding: 30px; border-radius: 12px; box-shadow: 0 5px 20px rgba(0,0,0,0.15); }");
        out.println("h2 { color: #dc3545; }");
        out.println(".back { display: inline-block; margin-top: 20px; padding: 12px 20px; background: #0d6efd; color: white; text-decoration: none; border-radius: 6px; }");
        out.println("</style>");

        out.println("</head>");
        out.println("<body>");
        out.println("<div class='box'>");
        out.println("<h2>Error changing collector status</h2>");
        out.println("<p>" + escapeHtml(message) + "</p>");

        out.println("<a class='back' href='" +
                getContextPath(response) +
                "/collectors'>Back to Collector Management</a>");

        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }

    private String getContextPath(HttpServletResponse response) {
        // This method is intentionally not used to infer the application path.
        // The caller's request context path is needed for a reliable link.
        return "";
    }

    private String escapeHtml(String text) {

        if (text == null) {
            return "Unknown error";
        }

        return text
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
}
