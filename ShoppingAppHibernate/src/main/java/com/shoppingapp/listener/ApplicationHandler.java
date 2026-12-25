package com.shoppingapp.listener;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.shoppingapp.beans.Categories;
import com.shoppingapp.beans.Products;
import com.shoppingapp.beans.Users;
import com.shoppingapp.dao.CategoryDao;
import com.shoppingapp.dao.CategoryDaoImpl;
import com.shoppingapp.dao.ProductDao;
import com.shoppingapp.dao.ProductDaoImpl;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class ApplicationHandler implements ServletContextListener{

	SessionFactory hibernateFactory;
	
	@Override
	public void contextInitialized(ServletContextEvent sce) {
		Configuration hibernateConfiguration=new Configuration();
		
		Properties props = new Properties();
		
		
		try (InputStream input = Thread.currentThread().getContextClassLoader().getResourceAsStream("Hibernate.properties")) {
		    if (input != null) {
		        props.load(input);
		    } else {
		        System.err.println("Hibernate.properties not found on classpath");
		    }
		} catch (IOException e) {
		    e.printStackTrace();
		}
		
		for (String key : new String[]{"DB_USER", "DB_PASSWORD"}) {
            String value = System.getenv(key);
            if (value == null || value.isBlank()) throw new IllegalStateException("Set " + key);
            props.setProperty("hibernate.connection." + (key.equals("DB_USER") ? "username" : "password"), value);
        }
        hibernateConfiguration.setProperties(props);
		
		hibernateConfiguration.addAnnotatedClass(Users.class);
		hibernateConfiguration.addAnnotatedClass(Categories.class);
		hibernateConfiguration.addAnnotatedClass(Products.class);
		
		
		ServletContext application=sce.getServletContext();
		
		hibernateFactory = hibernateConfiguration.buildSessionFactory();
		application.setAttribute("hibernateFactory", hibernateFactory);
		
		CategoryDao categoryDao = new CategoryDaoImpl(application);
		application.setAttribute("categoryDao", categoryDao);
		
		ProductDao productDao = new ProductDaoImpl(application);
		application.setAttribute("productDao", productDao);
		
		
		
	}

	@Override
	public void contextDestroyed(ServletContextEvent sce) {
		if(hibernateFactory!=null) hibernateFactory.close();
	}
	
}
