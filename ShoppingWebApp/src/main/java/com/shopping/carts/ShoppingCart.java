package com.shopping.carts;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import com.shopping.beans.Product;

public class ShoppingCart implements Cart{
	
	private List<Product> productList = new ArrayList<>();
	
	@Override
	public void addCart(Product objProduct) {
		productList.add(objProduct);
	}

	@Override
	public void deleteProductFromCart(Product objProduct) {
		productList.remove(objProduct);
	}

	@Override
	public Iterator<Product> getAllProducts() {
		Iterator<Product> iter = productList.iterator();
		return iter;
	}

	@Override
	public void deleteCart() {
		productList.removeAll(productList);
	}
	
	
}
