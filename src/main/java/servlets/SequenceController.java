package servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.URLDecoder;
import java.net.URLEncoder;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.SequenceChecker;
import service.SequenceRecordService;

/**
 * The {@code SequenceController} servlet processes user requests to check if a sequence
 * of numbers is arithmetic or geometric and maintains a history of calculations using cookies.
 * Additionally, it saves the calculated sequence information into the database.
 *
 * <p>
 * In the view, instructions are provided on what to enter in the text field. The cookie history
 * is displayed at the bottom, and a link is provided to view the database records.
 * </p>
 * 
 * @author Jakub Boduch
 * @version 1.0
 */
@WebServlet(name = "SequenceController", urlPatterns = {"/SequenceController"})
public class SequenceController extends HttpServlet {

    /**
     * The singleton SequenceChecker bean is injected.
     */
    @EJB
    private SequenceChecker sequenceChecker;

    /**
     * The SequenceRecordService is injected for database operations.
     */
    @EJB
    private SequenceRecordService sequenceRecordService;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {        
        displayForm(request, response, "");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {        
        handleRequest(request, response);
    }

    /**
     * Handles the incoming POST request by validating, checking the sequence, and saving it to the database.
     *
     * @param request  the HttpServletRequest object
     * @param response the HttpServletResponse object
     * @throws IOException if an I/O error occurs
     */
    private void handleRequest(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String numbersStr = request.getParameter("numbers");

        if (numbersStr == null || numbersStr.trim().isEmpty()) {
            displayForm(request, response, "Please enter a sequence of numbers to check its type.");
            return;
        }

        String[] numbersArray = numbersStr.trim().split("\\s+");

        // Validate that at least two numbers are provided.
        if (numbersArray.length < 2) {
            displayForm(request, response, "Please enter at least two numbers separated by a space.");
            return;
        }

        int[] numbers = new int[numbersArray.length];

        try {
            for (int i = 0; i < numbersArray.length; i++) {
                numbers[i] = Integer.parseInt(numbersArray[i]);
            }

            // Use the injected singleton SequenceChecker
            String result = sequenceChecker.checkSequence(numbers);
            // Prepare history entry in the format: "{numbers} - {sequence type}"
            String historyEntry = numbersStr + " - " + result;
            
            // Determine the type name for DB storage (using uppercase names)
            String sequenceTypeName;
            if (result.contains("Arithmetic")) {
                sequenceTypeName = "ARITHMETIC";
            } else if (result.contains("Geometric")) {
                sequenceTypeName = "GEOMETRIC";
            } else {
                sequenceTypeName = "NEITHER";
            }
            
            // Save record into the database, handling potential exceptions
            try {
                sequenceRecordService.saveSequenceRecord(numbersStr, sequenceTypeName);
            } catch (Exception e) {
                // Log exception if needed and show a message (for simplicity, appending message to result)
                displayForm(request, response, "Result: " + result + "<br/>Warning: Could not save the record to the database.");
                return;
            }

            // Update history cookie
            updateHistoryCookie(request, response, historyEntry);

            // Display form with the result message (informing that the cookie history is shown below)
            displayForm(request, response, "Result: " + result + "<br/><i>(Cookie history is displayed below)</i>");
        } catch (NumberFormatException e) {
            displayForm(request, response, "Invalid data entered. Please enter only integer numbers.");
        }
    }

    /**
     * Updates the history cookie with a new entry.
     *
     * @param request      the HttpServletRequest object
     * @param response     the HttpServletResponse object
     * @param historyEntry the entry to add to the history
     */
    private void updateHistoryCookie(HttpServletRequest request, HttpServletResponse response, String newEntry) throws IOException {
        Cookie[] cookies = request.getCookies();
        Cookie historyCookie = null;
        if (cookies != null) {
            for (Cookie c : cookies) {
                if ("history".equals(c.getName())) {
                    historyCookie = c;
                    break;
                }
            }
        }
        if (historyCookie == null) {
            historyCookie = new Cookie("history", URLEncoder.encode(newEntry, "UTF-8"));
        } else {
            String currentHistory = URLDecoder.decode(historyCookie.getValue(), "UTF-8");
            currentHistory += "||" + newEntry;
            historyCookie.setValue(URLEncoder.encode(currentHistory, "UTF-8"));
        }
        // Set cookie lifetime to 7 days
        historyCookie.setMaxAge(7 * 24 * 60 * 60);
        response.addCookie(historyCookie);
    }

    /**
     * Displays the input form and optionally a message.
     *
     * @param request  the HttpServletRequest object
     * @param response the HttpServletResponse object
     * @param message  the message to display on the form
     * @throws IOException if an I/O error occurs
     */
    private void displayForm(HttpServletRequest request, HttpServletResponse response, String message) throws IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Build the HTML page.
        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Sequence Checker - Task 8</title>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h1>Check if a sequence of numbers is arithmetic or geometric</h1>");
        out.println("<p><b>Instructions:</b> Please enter a sequence of numbers separated by spaces in the field below.</p>");
        if (!message.isEmpty()) {
            out.println("<p style='color: red;'>" + message + "</p>");
        }
        out.println("<form action='SequenceController' method='post'>");
        out.println("Sequence: <input type='text' name='numbers' required>");
        out.println("<button type='submit'>Check</button>");
        out.println("</form>");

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
            // Also provide a button to clear the cookie history
            out.println("<form action='HistoryServlet' method='post'>");
            out.println("<button type='submit'>Clear Cookie History</button>");
            out.println("</form>");
        } else {
            out.println("<p>No cookie history available.</p>");
        }

        // Link to view full database history.
        out.println("<p><a href='HistoryServlet'>View full history from the database</a></p>");

        out.println("</body>");
        out.println("</html>");
    }
}