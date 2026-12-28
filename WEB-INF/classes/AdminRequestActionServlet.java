
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class AdminRequestActionServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("id");
        String action = request.getParameter("action");
        String newStatus;

        if ("ACCEPT".equalsIgnoreCase(action)) {
            newStatus = "ACCEPTED";
        } else if ("REJECT".equalsIgnoreCase(action)) {
            newStatus = "REJECTED";
        } else {
            response.sendError(400, "Invalid action");
            return;
        }

        String updateSql =
            "UPDATE ewaste_requests SET status = ? WHERE id = ?";
        String historySql =
            "INSERT INTO request_status_history " +
            "(request_id, old_status, new_status) VALUES (?, ?, ?)";

        try {
            int requestId = Integer.parseInt(id);

            try (Connection con = DBConnection.getConnection()) {
                con.setAutoCommit(false);

                try {
                    String oldStatus = null;

                    try (PreparedStatement check = con.prepareStatement(
                            "SELECT status FROM ewaste_requests WHERE id = ? FOR UPDATE")) {
                        check.setInt(1, requestId);

                        try (ResultSet rs = check.executeQuery()) {
                            if (!rs.next()) {
                                con.rollback();
                                response.sendError(404, "Request not found");
                                return;
                            }
                            oldStatus = rs.getString("status");
                        }
                    }

                    try (PreparedStatement update = con.prepareStatement(updateSql)) {
                        update.setString(1, newStatus);
                        update.setInt(2, requestId);
                        update.executeUpdate();
                    }

                    try (PreparedStatement history = con.prepareStatement(historySql)) {
                        history.setInt(1, requestId);
                        history.setString(2, oldStatus);
                        history.setString(3, newStatus);
                        history.executeUpdate();
                    }

                    con.commit();
                } catch (Exception e) {
                    con.rollback();
                    throw e;
                } finally {
                    con.setAutoCommit(true);
                }
            }

            response.sendRedirect("/EwasteProject/pending-requests");

        } catch (NumberFormatException e) {
            response.sendError(400, "Invalid request ID");
        } catch (Exception e) {
            throw new ServletException("Unable to update request status", e);
        }
    }
}
