package com.shopping;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Iterator;

import com.shopping.beans.Product;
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
 * Servlet implementation class Logout
 */
@WebServlet("/Logout")
public class Logout extends HttpServlet {
	private static final long serialVersionUID = 1L;
      
	Connection connection=null;
	PreparedStatement psLogout = null;
    /**
     * @see HttpServlet#HttpServlet()
     */
    

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	
	@Override
	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		ServletContext application = getServletContext();
		connection = (Connection) application.getAttribute("globalConnection");
		
		try {
			psLogout = connection.prepareStatement("Insert into carts (userName, productId, categoryId, Price) values (?,?,?,?)");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}


	@Override
	public void destroy() {
		try {
			if(psLogout!=null) psLogout.close();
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
		String userName = (String) session.getAttribute("userName");
		ShoppingCart objCart =(ShoppingCart) session.getAttribute("cart");
		Iterator<Product> iter = objCart.getAllProducts();
		ResultSet result = null;
		try {
			while(iter.hasNext()) {
				Product product=iter.next();
				psLogout.setString(1, userName);
				psLogout.setInt(2, product.getProductId());
				psLogout.setInt(3, product.getCategoryId());
				psLogout.setFloat(4, product.getPrice());
				psLogout.executeUpdate();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				if(result!=null) result.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
			
		
		
		session.invalidate();
		response.sendRedirect("login.html");
		
	}


	

	
}
