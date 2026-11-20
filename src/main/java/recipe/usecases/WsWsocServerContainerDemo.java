package recipe.usecases;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


import java.io.IOException;

public class WsWsocServerContainerDemo extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            // Obtain the WebSocket container instance from the WebSphere environment
            //WsWsocServerContainer container = (WsWsocServerContainer) //getServletContext().getAttribute("com.ibm.websphere.wsoc.WsWsocServerContainer");

            //if (container != null) {
                // Perform the WebSocket upgrade
                //container.doUpgrade(request, response); System.out.println("container missing");
            //} else {
                // Handle the case when the WebSocket container is not available
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                response.getWriter().println("WebSocket container not available.");
            
        } catch (Exception e) {
            e.printStackTrace();
            // Handle any exceptions that may occur during the upgrade process
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().println("Failed to upgrade connection to WebSocket: " + e.getMessage());
        }
    }
}
