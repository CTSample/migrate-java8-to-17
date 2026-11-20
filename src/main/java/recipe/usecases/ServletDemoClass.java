package recipe.usecases;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpServletRequestWrapper;
import javax.servlet.http.HttpServletResponseWrapper;
import javax.servlet.http.HttpSession;
import javax.servlet.ServletContext;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/servletdemo")
public class ServletDemoClass extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // HttpServletRequest
        String method = request.getMethod();
        String uri = request.getRequestURI();
        String protocol = request.getProtocol();

        // HttpServletRequestWrapper
        HttpServletRequestWrapper requestWrapper = new HttpServletRequestWrapper(request);
        String characterEncoding = requestWrapper.getCharacterEncoding();

        // HttpServletResponse
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h1>Servlet Demo</h1>");
        out.println("<p>Method: " + method + "</p>");
        out.println("<p>URI: " + uri + "</p>");
        out.println("<p>Protocol: " + protocol + "</p>");

        // HttpServletResponseWrapper
        HttpServletResponseWrapper responseWrapper = new HttpServletResponseWrapper(response);
        responseWrapper.setHeader("Custom-Header", "Value");

        // HttpSession
        HttpSession session = request.getSession();
        session.setAttribute("username", "john_doe");

        // ServletContext
        ServletContext servletContext = getServletContext();
        String serverInfo = servletContext.getServerInfo();
        out.println("<p>Server Info: " + serverInfo + "</p>");

        out.println("</body></html>");
    }
}
