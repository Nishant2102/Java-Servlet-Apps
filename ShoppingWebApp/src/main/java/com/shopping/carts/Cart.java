package com.shopping.carts;

import java.util.Iterator;
import java.util.List;

import com.shopping.beans.Product;

public interface Cart {
	public void addCart(Product objProduct);
	public void deleteProductFromCart(Product objProduct);
	public Iterator<Product> getAllProducts();
	public void deleteCart();
}
