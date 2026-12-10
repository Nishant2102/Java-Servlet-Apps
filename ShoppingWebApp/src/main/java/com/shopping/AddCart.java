package com.shopping;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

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
 * Servlet implementation class AddCart
 */
@WebServlet("/AddCart")
public class AddCart extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	Connection connection=null;
	PreparedStatement psAddCart = null;
	
	
	@Override
	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		ServletContext application = getServletContext();
		connection = (Connection) application.getAttribute("globalConnection");
		try {
			psAddCart = connection.prepareStatement("Select * from products where Product_id=?");
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void destroy() {
		super.destroy();
		try {
			if(psAddCart!=null) psAddCart.close();
			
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
		ResultSet  resultAdd =null;
		
		
		String productId = request.getParameter("productId");
		try {
			psAddCart.setString(1, productId);
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		ShoppingCart objCart=(ShoppingCart) session.getAttribute("cart");
		
		if(objCart==null) {
			session.setAttribute("cart", new ShoppingCart());
			objCart=(ShoppingCart) session.getAttribute("cart");
		}
		
		try {
			resultAdd=psAddCart.executeQuery();
			while(resultAdd.next()) {
				Product newProduct = new Product(Integer.parseInt(resultAdd.getString(1)),Integer.parseInt(resultAdd.getString(2)), Float.parseFloat(resultAdd.getString(3)));
				objCart.addCart(newProduct);
			}
		} catch (NumberFormatException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		response.sendRedirect("Category");
		
		
		
		
		
		
		
	}

	

}
