package com.springproject.FirstSpring.dao;

import java.util.Iterator;

import com.springproject.FirstSpring.beans.Products;

public interface ProductsDao {

	
	public void addProduct(Products objProduct);
	public Iterator<Products> getAllProducts();
	
	
}
