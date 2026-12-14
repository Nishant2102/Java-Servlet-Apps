package com.shoppingapp.dao;

import java.util.List;

import com.shoppingapp.beans.ProductId;
import com.shoppingapp.beans.Products;

public interface ProductDao {
	public List<Products> getAllProduct();
	public List<Products> getProductsByCategory(int categoryId);
	public Products getProduct(ProductId productId);
	public void addProduct(Products product);
	public void removeProduct(ProductId productId);
}
