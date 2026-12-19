package com.springproject.FirstSpring.beans;

import org.springframework.stereotype.Component;

@Component("objCategory")
public class Category {
	
	int categoryID;
	String name;
	String description;
	String imageUrl;
	
	public Category() {
		
	}
	public int getCategoryID() {
		return categoryID;
	}
	public void setCategoryID(int categoryID) {
		this.categoryID = categoryID;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getImageUrl() {
		return imageUrl;
	}
	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}
	@Override
	public String toString() {
		return "Category [categoryID=" + categoryID + ", name=" + name + ", description=" + description + ", imageUrl="
				+ imageUrl + "]";
	}
	
}
