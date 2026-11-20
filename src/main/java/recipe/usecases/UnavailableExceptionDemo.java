package recipe.usecases;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.UnavailableException;

public class UnavailableExceptionDemo extends HttpServlet {

    public void init() throws ServletException {
        try {
            // Uncomment any of the below lines to see how each constructor works

            // Constructor taking Servlet and message parameters
             throw new UnavailableException(this, "Servlet temporarily unavailable");

             //throw new UnavailableException(30, this, "Servlet temporarily unavailable");

             //throw new UnavailableException("Servlet temporarily unavailable");
        } catch (UnavailableException e) {
            e.printStackTrace();
        }
    }
}
