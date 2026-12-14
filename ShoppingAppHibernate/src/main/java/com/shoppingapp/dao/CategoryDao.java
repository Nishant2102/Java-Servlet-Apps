package com.shoppingapp.dao;

import java.util.List;

import com.shoppingapp.beans.Categories;

public interface CategoryDao {
	public void addCategory(Categories category);
	public void removeCategory(int cateoryId);
	public List<Categories> getAllCategory();
	public Categories getCategory(int categoryId);
}
