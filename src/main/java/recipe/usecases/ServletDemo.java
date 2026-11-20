package recipe.usecases;

import javax.servlet.ServletContext;
import javax.servlet.UnavailableException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.HttpServletRequestWrapper;
import jakarta.servlet.http.HttpServletResponseWrapper;

public class ServletDemo {

    public void handleRequest(HttpServletRequest request, HttpServletResponse response) throws UnavailableException {
        // Using HttpServletRequest methods
		boolean isSessionIdFromUrl = request.isRequestedSessionIdFromUrl();

		// Using HttpServletRequestWrapper methods
		HttpServletRequestWrapper requestWrapper = new HttpServletRequestWrapper(request);
		boolean isSessionIdFromUrlWrapper = requestWrapper.isRequestedSessionIdFromUrl();

		// Using HttpServletResponse methods
		String encodedUrl = response.encodeUrl("someUrl");

		// Using HttpServletResponseWrapper methods
		HttpServletResponseWrapper responseWrapper = new HttpServletResponseWrapper(response);
		String encodedRedirectUrl = responseWrapper.encodeRedirectUrl("redirectUrl");

		// Using HttpSession methods
		HttpSession session = request.getSession();
		Object value = session.getValue("someKey");
		String[] valueNames = session.getValueNames();
		session.putValue("someKey", "someValue");
		session.removeValue("someKey");

		// Using HttpServletResponse setStatus method with message
		response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Something went wrong");

		// Using HttpServletResponseWrapper setStatus method with message
		responseWrapper.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Something went wrong");

		// Using ServletContext log method
		ServletContext servletContext = (ServletContext) request.getServletContext();
		servletContext.log(new Exception("Something went wrong"), "An error occurred");
    }
}
