package recipe.usecases;

import jakarta.servlet.SessionCookieConfig;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class CookieDemoServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) {
        // Creating a cookie
        Cookie cookie = new Cookie("myCookie", "cookieValue");
        
        // Setting comment and version for the cookie
        cookie.setComment("This is a cookie comment");
        cookie.setVersion(1);

        // Getting comment and version of the cookie
        String comment = cookie.getComment();
        int version = cookie.getVersion();

        System.out.println("Cookie Comment: " + comment);
        System.out.println("Cookie Version: " + version);

        // Getting session cookie config
        SessionCookieConfig sessionCookieConfig = request.getServletContext().getSessionCookieConfig();
        
        // Setting comment for session cookie config
        sessionCookieConfig.setComment("This is a session cookie config comment");

        // Getting comment from session cookie config
        String sessionComment = sessionCookieConfig.getComment();

        System.out.println("Session Cookie Config Comment: " + sessionComment);
    }
}
