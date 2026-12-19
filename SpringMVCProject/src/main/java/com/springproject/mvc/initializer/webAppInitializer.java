package com.springproject.mvc.initializer;

import org.springframework.web.WebApplicationInitializer;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

import com.springproject.mvc.configuration.AppConfig;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRegistration;

public class webAppInitializer implements WebApplicationInitializer {

	@Override
	public void onStartup(ServletContext application) throws ServletException {
		
		AnnotationConfigWebApplicationContext applicationContext = new AnnotationConfigWebApplicationContext();
		
		applicationContext.setServletContext(application);
		
		applicationContext.register(AppConfig.class);
		
		ServletRegistration.Dynamic dispatcher = application.addServlet("dispatcher", new DispatcherServlet(applicationContext));
		
		dispatcher.setLoadOnStartup(1);
		
		dispatcher.addMapping("/spring/*");
	}

}
