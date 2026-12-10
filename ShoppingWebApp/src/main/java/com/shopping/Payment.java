package com.shopping;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

import com.shopping.carts.ShoppingCart;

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
	PreparedStatement psUpdateBalance = null;
	PreparedStatement psDeleteCart = null;
	PreparedStatement psTransaction = null;
	
	
	@Override
	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		ServletContext application = getServletContext();
		connection = (Connection) application.getAttribute("globalConnection");
		
		try {
			psPayment = connection.prepareStatement("select * from cards where cardNo=?");
			psUpdateBalance = connection.prepareStatement("UPDATE cards SET balance=? where cardNo=?");
			psDeleteCart = connection.prepareStatement("Delete from carts where userName=?");
			psTransaction = connection.prepareStatement("INSERT INTO transaction(cardNo, amount, date, status) VALUES (?,?,?,?)");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void destroy() {
		try {
			if(psPayment!=null) psPayment.close();
//			if(psWrite!=null) psWrite.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session = request.getSession(false);
		if(session==null) {
			response.sendRedirect("login.html");
			return;
		}
		
		PrintWriter out = response.getWriter();
		ResultSet result = null;
		ResultSet resultTransaction = null;
		
		String cardNoParam = request.getParameter("cardNo");
		if (cardNoParam == null || cardNoParam.isBlank()) {
			out.println("Invalid card number");
			return;
		}
		int cardNo = Integer.parseInt(cardNoParam);
//		String exp = (String) request.getAttribute("exp");
//		int cvv = (int) request.getAttribute("cvv");
//		float balance = (float) request.getAttribute("balance");
		
		
		
		try {
			psPayment.setInt(1, cardNo);
			result=psPayment.executeQuery();
			
			
			// Add new ps statemnent to update this data in cards database
			// psWrite
//			if(exp!=null && cvv && balance!=null) {
//				psWrite.setInt(1, cardNo);
//				psWrite.setString(2, exp);
//				psWrite.setInt(3, cvv);
//				psWrite.setFloat(4, balance);
//				psWrite.executeUpdate();
//			}
			
			
			if(result.next()) {
				float total = (float) session.getAttribute("total");
				float balanceS = Float.parseFloat(result.getString(4));
				Date date =java.sql.Date.valueOf(LocalDate.now());
				
				if(total<balanceS) {
					float newBalance=balanceS-total;
					psUpdateBalance.setFloat(1, newBalance);
					psUpdateBalance.setInt(2, cardNo);
					psUpdateBalance.executeUpdate();
					
					psTransaction.setInt(1,cardNo);
					psTransaction.setFloat(2,total);
					psTransaction.setDate(3,date);
					psTransaction.setInt(4,1);
					psTransaction.executeUpdate()
;					
					psDeleteCart.setString(1, (String) session.getAttribute("userName"));
					psDeleteCart.executeUpdate();
					ShoppingCart objCart = (ShoppingCart) session.getAttribute("cart");
					if (objCart != null) {
						objCart.deleteCart();
					}
					session.removeAttribute("total");
					out.println("Payment Done");
				}
				else {
					psTransaction.setInt(1,cardNo);
					psTransaction.setFloat(2,total);
					psTransaction.setDate(3,date);
					psTransaction.setInt(4,0);
					psTransaction.executeUpdate();
					
					out.println("Payment Failed");
				}
			}
			else {
				out.println("User Not Exist");
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		
		
		
		
	}

	
}
