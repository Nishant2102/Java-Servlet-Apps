package com.springproject.FirstSpring.dao;

import java.util.Iterator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.springproject.FirstSpring.beans.Category;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class CategoryDaoImpl implements CategoryDao {

	
	@Autowired
	Environment env;

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	String sqlCreateCategory;
	String sqlFindById;
	String sqlGetAllCategories;
	
	public CategoryDaoImpl() {
		
	}
	
	@PostConstruct 
	public void initialize() {
		sqlCreateCategory = env.getProperty("sql.insertCategory");
		sqlFindById = env.getProperty("sql.findById");
		sqlGetAllCategories = env.getProperty("sql.getAllCategories");
	}
	
	@PreDestroy
	public void destroy() {
		System.out.println("destruction");
	}
	
	@Override
	public void createCategory(Category objCategory) {
		
		jdbcTemplate.update(sqlCreateCategory, objCategory.getCategoryID(), objCategory.getName(), objCategory.getDescription(), objCategory.getImageUrl());
		
	}

	@Override
	public Category findCategoryById(int categoryID) {
		
		return jdbcTemplate.queryForObject(sqlFindById, (rs,rowNo)->{ Category objCategory = new Category();
																objCategory.setCategoryID(categoryID);
																objCategory.setName(rs.getString(2));
																objCategory.setDescription(rs.getString(3));
																objCategory.setImageUrl(rs.getString(4));
																return objCategory;}, categoryID);
		
	}

	@Override
	public Iterator<Category> getAllCategories() {
		
		return jdbcTemplate.query(sqlGetAllCategories, (rs,rowNo)->{ Category objCategory = new Category();
																objCategory.setCategoryID(rs.getInt(1));
																objCategory.setName(rs.getString(2));
																objCategory.setDescription(rs.getString(3));
																objCategory.setImageUrl(rs.getString(4));
																return objCategory;}).iterator();
	}
	

}
