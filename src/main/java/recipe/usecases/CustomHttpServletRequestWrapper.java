package recipe.usecases;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletRequestWrapper;

public class CustomHttpServletRequestWrapper extends HttpServletRequestWrapper {

	public CustomHttpServletRequestWrapper(HttpServletRequest request) {
		super(request);
	}

	@Override
	public boolean isRequestedSessionIdFromUrl() {
		// Your implementation here
		return false; // Example implementation
	}

	public static void main(String[] args) {
		char ch = 'A';

		// Use supported methods
		System.out.println("Is Java Identifier Start: " + Character.isJavaIdentifierStart(ch));
		System.out.println("Is Java Identifier Part: " + Character.isJavaIdentifierPart(ch));
		System.out.println("Is Whitespace: " + Character.isWhitespace(ch));

		// Get Java version in a compatible way
		String javaVersion = System.getProperty("java.version");
		System.out.println("Java version: " + javaVersion);
	}
}
