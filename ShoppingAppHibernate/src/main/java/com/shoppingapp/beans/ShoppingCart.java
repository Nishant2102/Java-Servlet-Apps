package com.shoppingapp.beans;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ShoppingCart implements Cart{
	
	private List<Products> productList = new ArrayList<>();

	@Override
	public void addCart(Products objProduct) {
		productList.add(objProduct);
		
	}

	@Override
	public void deleteProductFromCart(Products objProduct) {
		productList.remove(objProduct);
		
	}

	@Override
	public Iterator<Products> getAllProducts() {
		Iterator<Products> iter = productList.iterator();
		return iter;
	}

	@Override
	public void deleteCart() {
		productList.removeAll(productList);
		
	}
	
	
	
	
}
