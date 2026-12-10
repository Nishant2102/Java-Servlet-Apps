package com.shopping.beans;

public class Product {
	int productId;
	int categoryId;
	float price;
	
	public Product(int productId, int categoryId, float price) {
		this.productId = productId;
		this.categoryId = categoryId;
		this.price = price;
	}
	
	public int getProductId() {
		return productId;
	}
	public void setProductId(int productId) {
		this.productId = productId;
	}
	public int getCategoryId() {
		return categoryId;
	}
	
	public void setCategoryId(int categoryId) {
		this.categoryId = categoryId;
	}
	public float getPrice() {
		return price;
	}
	public void setPrice(float price) {
		this.price = price;
	}
	
	
}
