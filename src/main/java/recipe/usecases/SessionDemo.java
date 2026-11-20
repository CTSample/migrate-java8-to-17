package recipe.usecases;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/sessiondemo")
public class SessionDemo extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Get HttpSession object
        HttpSession session = request.getSession();

        // Put a value into the session
        session.putValue("name", "John Doe");

        // Get a value from the session
        String name = (String) session.getValue("name");

        // Get all value names stored in the session
        String[] valueNames = session.getValueNames();

        // Remove a value from the session
        session.removeValue("name");

        // Prepare HTML response
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h1>Session Demo</h1>");
        out.println("<p>Value retrieved from session: " + name + "</p>");
        out.println("<p>Value names stored in session:</p>");
        out.println("<ul>");
        for (String valueName : valueNames) {
            out.println("<li>" + valueName + "</li>");
        }
        out.println("</ul>");
        out.println("</body></html>");
    }
}
