package com.shoppingapp.beans;

import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@NamedQueries({
	@NamedQuery(name="getCategory", query="Select OBJECT(objCategory) from Categories objCategory where objCategory.categoryId=?1"),
	@NamedQuery(name="getAllCategories", query="from Categories")
	})

@Entity
@Table(name="category")
public class Categories {
	
	@OneToMany(mappedBy="primaryCategory", fetch=FetchType.EAGER)
	Set<Products> products;
	
	
	@Id
	@GeneratedValue(generator="increment")
	@Column(name="categoryid")
	private int categoryId;
	
	@Column(name="categoryname")
	private String categoryName;
	
	@Column(name="description")
	private String description;
	
	@Column(name="image")
	private String imageURL;
	
	
	public Categories() {
		
	}
	public Categories(int categoryId, String categoryName, String description, String imageURL) {
		super();
		this.categoryId = categoryId;
		this.categoryName = categoryName;
		this.description = description;
		this.imageURL = imageURL;
	}
	public int getCategoryId() {
		return categoryId;
	}
	public void setCategoryId(int categoryId) {
		this.categoryId = categoryId;
	}
	public String getCategoryName() {
		return categoryName;
	}
	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getImageURL() {
		return imageURL;
	}
	public void setImageURL(String imageURL) {
		this.imageURL = imageURL;
	}
	public Set<Products> getProducts() {
		return products;
	}
	public void setProducts(Set<Products> products) {
		this.products = products;
	}

}
