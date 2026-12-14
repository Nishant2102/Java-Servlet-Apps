package com.shoppingapp.beans;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

@NamedQueries({
	@NamedQuery(name="getProduct",query = "SELECT objProduct FROM Products objProduct WHERE objProduct.pid.categoryId = ?1"),
	@NamedQuery(name="getAllProduct", query="from Products")
})	

@Entity
@Table(name="products")
public class Products {
	@ManyToOne
	@JoinColumn(name="categoryId", insertable=false, updatable=false, nullable=false)
	Categories primaryCategory;
	
	
	@EmbeddedId
	private ProductId pid;
	
	@Column(name="Name")
	private String productName;
	
	@Column(name="productprice")
	private float price;
	
	@Column(name="image")
	private String imageURL;
	
	public Products() {
	
	}
	
	public Products(ProductId pid, String productName, float price, String imageURL) {
		super();
		this.pid = pid;
		this.productName = productName;
		this.price = price;
		this.imageURL = imageURL;
	}

	public ProductId getPid() {
		return pid;
	}
	public void setPid(ProductId pid) {
		this.pid = pid;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public float getPrice() {
		return price;
	}
	public void setPrice(float price) {
		this.price = price;
	}
	public String getImageURL() {
		return imageURL;
	}
	public void setImageURL(String imageURL) {
		this.imageURL = imageURL;
	}
	public Categories getPrimaryCategory() {
		return primaryCategory;
	}

	public void setPrimaryCategory(Categories primaryCategory) {
		this.primaryCategory = primaryCategory;
	}
	
	
}
