package com.shoppingapp.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import com.shoppingapp.beans.ProductId;
import com.shoppingapp.beans.Products;

import jakarta.servlet.ServletContext;

public class ProductDaoImpl implements ProductDao {
	
	ServletContext application;

	public ProductDaoImpl(ServletContext application) {
		this.application=application;
	}

	@Override
	public List<Products> getAllProduct() {
//		SessionFactory hibernateFactory = (SessionFactory) application.getAttribute("hibernateFactory");
//		try(Session hibernateSession = hibernateFactory.openSession()){
//			Query allProducts = hibernateSession.createNamedQuery("getAllProduct", Products.class);
//			List<Products> resultProducts = allProducts.getResultList();
//			return resultProducts;
//		}
		return null;
	}
	
	
	public List<Products> getProductsByCategory(int categoryId) {
	    SessionFactory hibernateFactory = (SessionFactory) application.getAttribute("hibernateFactory");
	    try (Session hibernateSession = hibernateFactory.openSession()) {
	        Query<Products> query = hibernateSession.createNamedQuery("getProduct", Products.class);
	        query.setParameter(1, categoryId);
	        return query.getResultList();
	    }
	}

	@Override
	public Products getProduct(ProductId productId) {
		return null;
	}

	@Override
	public void addProduct(Products product) {

	}

	@Override
	public void removeProduct(ProductId productId) {

	}

}
