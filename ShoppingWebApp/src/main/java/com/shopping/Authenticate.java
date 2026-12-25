package com.shopping;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.shopping.beans.Product;
import com.shopping.carts.ShoppingCart;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;



//@WebServlet("/Authenticate")
public class Authenticate extends HttpServlet {
	private static final long serialVersionUID = 1L;
	Connection connection = null;
	PreparedStatement psAuthenticate = null;
	PreparedStatement psTakeCart = null;
	PreparedStatement psDelCart = null;
	
	
	
	
	@Override
	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		try {
			ServletContext application = getServletContext();
			
			String driver = application.getInitParameter("driverClass");
			String url = application.getInitParameter("url");
			String dbUser = System.getenv("DB_USER");
			String dbPwd = System.getenv("DB_PASSWORD");
            if (dbUser == null || dbPwd == null || dbPwd.isBlank()) {
                throw new ServletException("Set DB_USER and DB_PASSWORD");
            }
			
			Class.forName(driver);
			
			connection=DriverManager.getConnection(url,dbUser,dbPwd);
			
			application.setAttribute("globalConnection", connection);
			
			psAuthenticate = connection.prepareStatement("select * from users where userName=? and password=?");
			
		
			psTakeCart = connection.prepareStatement("Select * from carts where userName=?");
			psDelCart = connection.prepareStatement("Delete from carts where userName=?");
			
			
			
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}




	@Override
	public void destroy() {
		super.destroy();
		try {
			if(psAuthenticate!=null) psAuthenticate.close();
			if(psTakeCart!=null) psTakeCart.close();
			if(psDelCart!=null) psDelCart.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}




	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session = request.getSession(true);
		if(session==null) {
			response.sendRedirect("login.html");
			return;
		}
		
		ResultSet result = null;
		
		
		try {
			String userName = request.getParameter("userName");
			String password = request.getParameter("password");
			
			PrintWriter out = response.getWriter();
			
			if(userName == null || password == null) {
				out.println("Authentication failed");
				return;
			}
			
			
			psAuthenticate.setString(1, userName);
			psAuthenticate.setString(2, password);
			
			result = psAuthenticate.executeQuery();
			
			if (result.next()) {
				session.setAttribute("userName", userName);

				ShoppingCart objCart = (ShoppingCart) session.getAttribute("cart");
				if (objCart == null) {
					objCart = new ShoppingCart();
					session.setAttribute("cart", objCart);
				}

				psTakeCart.setString(1, userName);
				try (ResultSet resultTake = psTakeCart.executeQuery()) {
					while (resultTake.next()) {
						int productId = resultTake.getInt("productId");
						int categoryId = resultTake.getInt("categoryId");
						float price = resultTake.getFloat("Price");
						objCart.addCart(new Product(productId, categoryId, price));
					}
				}

				psDelCart.setString(1, userName);
				psDelCart.executeUpdate();

				response.sendRedirect("Category");
				return;
			} else {
				out.println("Authentication failed");
				return;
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
	
	}

}

