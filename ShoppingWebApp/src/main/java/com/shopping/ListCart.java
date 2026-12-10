package com.shopping;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Iterator;

import com.shopping.beans.Product;
import com.shopping.carts.ShoppingCart;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * Servlet implementation class ListCart
 */
@WebServlet("/ListCart")
public class ListCart extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession(false);
		if(session==null) {
			response.sendRedirect("login.html");
			return;
		}
		
		PrintWriter out = response.getWriter();
		
		ShoppingCart cart = (ShoppingCart) session.getAttribute("cart");
		Iterator<Product> iter = cart.getAllProducts();
		
		float total=0;
		
		out.println("<html>");
		out.println("<body>");
		out.println("<table border=1>");
		out.println("<tr>");
		out.println("<td>productId</td>");
		out.println("<td>categoryId</td>");
		out.println("<td>Price</td>");
		while(iter.hasNext()) {
			Product product=iter.next();
			out.println("<tr>");
			out.println("<td>" + product.getProductId() + "</td>");
			out.println("<td>" + product.getCategoryId() + "</td>");
			out.println("<td>" + product.getPrice() + "</td>");
			out.println("</tr>");
			total+=(product.getPrice());
		}
		out.println("<tr>");
		out.println("<td> Total: "+ total+"</td>");
		session.setAttribute("total", total);
		out.println("</tr>");
		out.println("</table>");
		out.println("<button><a href='Category'>Back To Category</a></button></br>");
		out.println("<button><a href='Logout'>Logout</a></button></br>");
		out.println("<button><a href='Pay.html'>Pay</a></button>");
		out.println("</body>");
		out.println("</html>");
	}

}
