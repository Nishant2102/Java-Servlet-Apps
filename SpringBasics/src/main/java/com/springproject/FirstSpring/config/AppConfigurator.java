package com.springproject.FirstSpring.config;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import com.springproject.FirstSpring.beans.Category;
import com.springproject.FirstSpring.beans.Products;
import com.springproject.FirstSpring.dao.CategoryDaoImpl;
import com.springproject.FirstSpring.dao.ProductsDaoImpl;

@Configuration
@PropertySource("classpath:db.properties")
public class AppConfigurator {
	
	@Autowired
	Environment env;
	
//	
//	@Bean
//	public Users objUser() {
//		return new Users();
//	}
//	@Bean
//	@Scope("prototype")
//	public Users defaultUser() {
//		return new Users("def", "deff", "defff", "deffff");
//	}
//	
//	@Bean
//	public Users secondUser() {
//		return new Users();
//	}
//	
//	@Bean
//	public Account facebookAccount() {
//		return new FacebookAccount();
//	}
	@Bean
	public Category objCategory() {
		return new Category();
	}
	@Bean
	public CategoryDaoImpl categoryDaoImpl() {
		return new CategoryDaoImpl();
	}
	
	@Bean
	public Products objProduct() {
		return new Products();
	}
	@Bean
	public ProductsDaoImpl ProductsDaoImpl() {
		return new ProductsDaoImpl();
	}
	
	@Bean
	public DataSource dataSource(
			 @Value("${db.url}") String url,
			 @Value("${db.username}") String userName,
			 @Value("${db.password}") String password) {
		
		DriverManagerDataSource dataSource = new DriverManagerDataSource();
		dataSource.setUsername(userName);
		dataSource.setUrl(url);
		dataSource.setPassword(password);
	
		return dataSource;
	}
	
	@Bean
	public JdbcTemplate jdbcTemplate(DataSource dataSource) {
		
		return new JdbcTemplate(dataSource);
		
	}
}
