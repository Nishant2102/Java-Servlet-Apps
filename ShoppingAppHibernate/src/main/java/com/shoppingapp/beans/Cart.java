package com.shoppingapp.beans;

import java.util.Iterator;

public interface Cart {
	public void addCart(Products objProduct);
	public void deleteProductFromCart(Products objProduct);
	public Iterator<Products> getAllProducts();
	public void deleteCart();
}
