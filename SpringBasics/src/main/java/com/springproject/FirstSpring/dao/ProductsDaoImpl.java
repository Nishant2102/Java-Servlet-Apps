package com.springproject.FirstSpring.dao;

import java.util.Iterator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.springproject.FirstSpring.beans.Products;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class ProductsDaoImpl implements ProductsDao {
	
	@Autowired
	Environment env;
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	String sqlAddProduct;
	String sqlGetAllProducts;
	
	

	public ProductsDaoImpl() {
		
	}
	@PostConstruct
	public void initialize() {
		sqlAddProduct = env.getProperty("sql.insertProduct");
		sqlGetAllProducts = env.getProperty("sql.getAllProducts");
	}
	
	@PreDestroy
	public void destroy() {
		System.out.println("destruct product");
	}
	@Override
	public void addProduct(Products objProduct) {
		jdbcTemplate.update(sqlAddProduct, objProduct.getProductID(), objProduct.getCategoryID(),  objProduct.getPrice(), objProduct.getName(),objProduct.getImageUrl());
		
	}

	@Override
	public Iterator<Products> getAllProducts() {
		return jdbcTemplate.query(sqlGetAllProducts, (rs,rowNo)->{ Products objProduct = new Products();
									objProduct.setProductID(rs.getInt(1));
									objProduct.setCategoryID(rs.getInt(2));
									objProduct.setPrice(rs.getFloat(3));
									objProduct.setName(rs.getString(4));
									objProduct.setImageUrl(rs.getString(5));
									return objProduct;}).iterator();

	}

}
