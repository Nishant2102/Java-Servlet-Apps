package com.shoppingapp.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import com.shoppingapp.beans.Categories;

import jakarta.servlet.ServletContext; 

public class CategoryDaoImpl implements CategoryDao{
	
	ServletContext application;
	public CategoryDaoImpl (ServletContext application){
		super();
		this.application=application;
	}
	
	@Override
	public List<Categories> getAllCategory() {
		SessionFactory hibernateFactory = (SessionFactory) application.getAttribute("hibernateFactory");
		try(Session hibernateSession = hibernateFactory.openSession()){
			Query allCategories = hibernateSession.createNamedQuery("getAllCategories", Categories.class);
			List<Categories> resultCategory = allCategories.getResultList();
			return resultCategory;
		}
	}

	@Override
	public Categories getCategory(int categoryId) {
		
		return null;
		
	}
	
	@Override
	public void addCategory(Categories category) {
		
	}

	@Override
	public void removeCategory(int categoryId) {
		
	}

	

}
