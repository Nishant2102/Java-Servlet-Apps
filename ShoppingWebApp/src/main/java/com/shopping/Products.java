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

/**
 * Servlet implementation class Products
 */
@WebServlet("/Products")
public class Products extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	Connection connection = null;
	PreparedStatement psCategory = null;
	
	@Override
	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		ServletContext application = getServletContext();
		connection = (Connection) application.getAttribute("globalConnection");
		
		try {
			psCategory = connection.prepareStatement("select * from Products where Category_id=?");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	@Override
	public void destroy() {
		super.destroy();
		try {
			if(psCategory!=null) psCategory.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
       
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session = request.getSession(false);
		if(session==null) {
			response.sendRedirect("login.html");
			return;
		}
		
		ResultSet result = null;
		
		
		try {
			
			
			String categoryId = request.getParameter("categoryId");
			psCategory.setString(1, categoryId);
			result = psCategory.executeQuery();
			
			PrintWriter out = response.getWriter();
			out.println("<html>");
			out.println("<body>");
			out.println("<table border=1>");
			out.println("<tr>");
			out.println("<td>Name</td>");
			out.println("<td>Price</td>");
			out.println("<td>Image</td>");
			out.println("<td></td>");
			while(result.next()) {
				
				out.println("<tr>");
				out.println("<td>" + result.getString(4) + "</td>");
				out.println("<td>" + result.getString(3) + "</td>");
				out.println("<td> <img src='Images/" + result.getString(5) +"' height='60px' width='60px'/> </td>");
				out.println("<td> <a href='AddCart?productId="+result.getInt(1) +"'> <img src='Images/AddCart.jpg' height='30px' width='60px'/></a> </td>");
				
			}
			out.println("</table>");
			out.println("<button><a href='Logout'>Logout</a></button>");
			out.println("</body>");
			out.println("</html>");
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}finally {
			try {
				if(result!=null) result.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}

	

}
