package com.webapp.tags;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import jakarta.servlet.http.HttpSession;
import jakarta.servlet.jsp.JspException;
import jakarta.servlet.jsp.JspWriter;
import jakarta.servlet.jsp.tagext.TagSupport;

public class SqlConnect extends TagSupport {
	
	private String driver;
	private String url;
	private String dbUser;
	private String dbPassword;
	Connection connection = null;
	public String getDriver() {
		return driver;
	}

	public void setDriver(String driver) {
		this.driver = driver;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public String getDbUser() {
		return dbUser;
	}

	public void setDbUser(String dbUser) {
		this.dbUser = dbUser;
	}

	public String getDbPassword() {
		return dbPassword;
	}

	public void setDbPassword(String dbPassword) {
		this.dbPassword = dbPassword;
	}

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public int doEndTag() throws JspException {
		HttpSession session = pageContext.getSession();
		if(connection!=null) {
			try {
				connection.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}finally {
				connection = null;
				if (session != null) {
					session.removeAttribute("globalConnection");
				}
			}
		}
		
		return EVAL_PAGE;
	}

	@Override
	public int doStartTag() throws JspException {
		
		HttpSession session = pageContext.getSession();
		
		
		
		try {
			Class.forName(driver);
			connection = DriverManager.getConnection(url,dbUser,dbPassword);
			session.setAttribute("globalConnection", connection);
			
		} catch (ClassNotFoundException | SQLException e) {
			throw new JspException("Failed to open SQL connection: " + e.getMessage(), e);
		} 
		return EVAL_BODY_INCLUDE;
	}
	
	

}
