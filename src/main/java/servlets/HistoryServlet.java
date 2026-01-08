package servlets;

import entity.SequenceRecord;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.URLDecoder;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.SequenceRecordService;
import java.util.List;

/**
 * The {@code HistoryServlet} servlet displays the full calculation history.
 * <p>
 * It shows both the records retrieved from the database and the history stored in cookies.
 * Additionally, it provides a button to clear the cookie history.
 * </p>
 * 
 * @author Jakub Boduch
 * @version 1.0
 */
@WebServlet(name = "HistoryServlet", urlPatterns = {"/HistoryServlet"})
public class HistoryServlet extends HttpServlet {

    /**
     * The SequenceRecordService bean is injected for database access.
     */
    @EJB
    private SequenceRecordService sequenceRecordService;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        displayHistory(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Clear the "history" cookie by setting its max age to 0.
        Cookie historyCookie = new Cookie("history", "");
        historyCookie.setMaxAge(0);
        response.addCookie(historyCookie);
        response.sendRedirect("HistoryServlet");
    }

    private void displayHistory(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Calculation History - Task 8</title>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h1>Full Calculation History</h1>");

        // Display records from the database.
        try {
            List<SequenceRecord> records = sequenceRecordService.getAllSequenceRecords();
            if (records != null && !records.isEmpty()) {
                out.println("<h3>Database Records:</h3>");
                out.println("<ul>");
                for (SequenceRecord record : records) {
                    out.println("<li>" + record.getSequence() + " - " + record.getSequenceType().getName() + "</li>");
                }
                out.println("</ul>");
            } else {
                out.println("<p>No records found in the database.</p>");
            }
        } catch (Exception e) {
            out.println("<p>Error retrieving data from the database: " + e.getMessage() + "</p>");
        }

        // Display cookie history.
        out.println("<h3>Cookie History:</h3>");
        Cookie[] cookies = request.getCookies();
        String historyEncoded = null;
        if (cookies != null) {
            for (Cookie c : cookies) {
                if ("history".equals(c.getName())) {
                    historyEncoded = c.getValue();
                    break;
                }
            }
        }
        if (historyEncoded != null && !historyEncoded.trim().isEmpty()) {
            String history = URLDecoder.decode(historyEncoded, "UTF-8");
            String[] entries = history.split("\\|\\|");
            out.println("<ul>");
            for (String entry : entries) {
                out.println("<li>" + entry + "</li>");
            }
            out.println("</ul>");
            // Provide a button to clear cookie history.
            out.println("<form action='HistoryServlet' method='post'>");
            out.println("<button type='submit'>Clear Cookie History</button>");
            out.println("</form>");
        } else {
            out.println("<p>No cookie history available.</p>");
        }
        
        // Link to return to the main form.
        out.println("<p><a href='SequenceController'>Return to the main form</a></p>");
        
        out.println("</body>");
        out.println("</html>");
    }
}
