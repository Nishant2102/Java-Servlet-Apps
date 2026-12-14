package com.shoppingapp.beans;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class ProductId implements Serializable {

	private static final long serialVersionUID = 1L;

	@Column(name = "productid")
	private int productID;

	@Column(name = "categoryid")
	private int categoryId;

	public ProductId(int productID, int categoryId) {
		super();
		this.productID = productID;
		this.categoryId = categoryId;
	}

	public ProductId() {

	}

	public int getProductID() {
		return productID;
	}

	public void setProductID(int productID) {
		this.productID = productID;
	}

	public int getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(int categoryId) {
		this.categoryId = categoryId;
	}

	@Override
	public int hashCode() {
		return Objects.hash(categoryId, productID);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null || getClass() != obj.getClass())
			return false;
		ProductId other = (ProductId) obj;
		return categoryId == other.categoryId && productID == other.productID;
	}

}