package com.shopping;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/Category")
public class Category extends HttpServlet{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	Connection connection = null;
	PreparedStatement psCategory = null;
	

	@Override
	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		ServletContext application = getServletContext();
		connection = (Connection) application.getAttribute("globalConnection");
		
		try {
			psCategory = connection.prepareStatement("select * from Category");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}



	@Override
	public void destroy() {
		try {
			if(psCategory!=null) psCategory.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}



	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session = request.getSession(false);
		if(session==null) {
			response.sendRedirect("login.html");
			return;
		}
		
		ResultSet result = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			
			result = psCategory.executeQuery();
			
			PrintWriter out = response.getWriter();
			out.println("<html>");
			out.println("<body>");
			out.println("<table border=1>");
			out.println("<tr>");
			out.println("<td>Name</td>");
			out.println("<td>Description</td>");
			out.println("<td>Images</td>");
			out.println("</tr>");
			
			while(result.next()) {
				out.println("<tr>");
				out.println("<td><a href='Products?categoryId=" + result.getInt("categoryId") + "'>" +result.getString(2) + "</a></td>");
				out.println("<td>"+ result.getString(3) + "</td>");
				out.println("<td><img src='Images/" + result.getString(4) + "' height='60px' width='60px'/></td>");
				out.println("</tr>");
			}
			
			out.println("</table>");
			out.println("<button><a href='ListCart'>Cart</a></button></br>");
			out.println("<button><a href='Logout'>Logout</a></button>");
			out.println("</body>");
			out.println("</html>");
			
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		finally {
			try {
				if(result!=null) result.close();
				
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		
	}
	
	

}
