package com.shoppingapp.servlets;

import java.io.IOException;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import com.shoppingapp.beans.Users;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/Authenticate")
public class Authenticate extends HttpServlet {
	private static final long serialVersionUID = 1L;

	
	
	@Override
	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		
	}


	public void destroy() {
		
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		ServletContext application = request.getServletContext();
		SessionFactory hibernateFactory = (SessionFactory) application.getAttribute("hibernateFactory");
		
		try(Session hibernateSession = hibernateFactory.openSession()){
			String userName = request.getParameter("userName");
			String password = request.getParameter("password");
			
			Query queryAuthenticate = hibernateSession.createNamedQuery("Authenticate",Users.class);
			queryAuthenticate.setParameter(1, userName);
			queryAuthenticate.setParameter(2, password);
			
			if(queryAuthenticate.getSingleResultOrNull()!=null) response.sendRedirect("category.jsp"); 
			else response.sendRedirect("login.jsp");
		}
		
	}

}
