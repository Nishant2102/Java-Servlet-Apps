package com.browser;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class GetBrowserHeader extends HttpServlet{

	/**
	 * 
	 */
	private static final long serialVersionUID = 9033886320101942414L;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		String browserName = request.getHeader("user-agent");
		
		
		out.println("<html>");
		out.println("<body>");
		out.println(browserName);
		out.println("</body>");
		out.println("</html>");
	}

}