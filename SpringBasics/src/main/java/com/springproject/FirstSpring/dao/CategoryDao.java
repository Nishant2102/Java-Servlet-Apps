package com.springproject.FirstSpring.dao;

import java.util.Iterator;

import com.springproject.FirstSpring.beans.Category;

public interface CategoryDao {
	
	
	public void createCategory(Category objCategory);
	
	public Category findCategoryById(int categoryID);
	
	public Iterator<Category> getAllCategories();
	

}
