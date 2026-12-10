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

/**
 * Servlet implementation class RegisterUser
 */
@WebServlet("/RegisterUser")
public class RegisterUser extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
	
	
	Connection connection = null;
	PreparedStatement psRegister = null;
	
	@Override
	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		ServletContext application = getServletContext();
		connection = (Connection) application.getAttribute("globalConnection");
		
		try {
			psRegister = connection.prepareStatement("INSERT INTO users VALUES (?, ?, ?)");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	@Override
	public void destroy() {
		super.destroy();
		try {
			if(psRegister!=null) psRegister.close();
			if(connection!=null) connection.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String userName = request.getParameter("userName");
		String password = request.getParameter("password");
		String name = request.getParameter("name");
		String cPassword = request.getParameter("cPassword");
		
		
		PrintWriter  out = response.getWriter();
		ResultSet result =null;
		
		
		if(password != null && password.equals(cPassword)) {
			
			try {
				
				psRegister.setString(1, userName);
				psRegister.setString(2, password);
				psRegister.setString(3, name);
				
				int rowsInserted = psRegister.executeUpdate();
				
			} catch (SQLException e) {
				e.printStackTrace();
			}
			
			out.println("User created successfully");
			response.sendRedirect("login.html");
			return;
		}
		else {
			out.println("Password MisMatch");
			response.sendRedirect("RegisterUser");
			return;
		}
		
		
		
	}
}
