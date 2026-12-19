package com.springproject.FirstSpring.beans;

import org.springframework.stereotype.Component;

@Component("objProduct")
public class Products {
	
	
	int categoryID;
	int productID;
	float price;
	String name;
	String imageUrl;
	
	public Products() {
		
		
	}
	@Override
	public String toString() {
		return "Products [categoryID=" + categoryID + ", productID=" + productID + ", name=" + name + ", price=" + price
				+ ", imageUrl=" + imageUrl + "]";
	}
	public int getCategoryID() {
		return categoryID;
	}
	public void setCategoryID(int categoryID) {
		this.categoryID = categoryID;
	}
	public int getProductID() {
		return productID;
	}
	public void setProductID(int productID) {
		this.productID = productID;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public float getPrice() {
		return price;
	}
	public void setPrice(float price) {
		this.price = price;
	}
	public String getImageUrl() {
		return imageUrl;
	}
	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}
	

}
