package com.shopping;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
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
 * Servlet implementation class Payment
 */
@WebServlet("/Payment")
public class Payment extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	Connection connection=null;
	PreparedStatement psPayment = null;
	
	@Override
	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		ServletContext application = getServletContext();
		connection = (Connection) application.getAttribute("globalConnection");
		
		try {
			psPayment = connection.prepareStatement("select * from cards where cardNo=?");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void destroy() {
		try {
			if(psPayment!=null) psPayment.close();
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
		
		PrintWriter out = response.getWriter();
		ResultSet result = null;
		
		int cardNo = (int) request.getAttribute("cardNo");
		String exp = (String) request.getAttribute("exp");
		int cvv = (int) request.getAttribute("cvv");
		float balance = (float) request.getAttribute("balance");
		
		// Add new ps statemnent to update this data in cards database
		
		try {
			psPayment.setInt(1, cardNo);
			result=psPayment.executeQuery();
			
			if(result.next()) {
				float total = (float) session.getAttribute("total");
				float balanceS = Float.parseFloat(result.getString(4));
				if(total<balanceS) {
					out.println("Payment Done");
				}
				else {
					out.println("Payment Failed");
				}
			}
			else {
				out.println("User Not Exist");
			}
			
			// add database connectivity to transaction data
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		
		
		
		
	}

	
}
