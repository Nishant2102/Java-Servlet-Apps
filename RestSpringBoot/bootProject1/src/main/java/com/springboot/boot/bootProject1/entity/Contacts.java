package com.springboot.boot.bootProject1.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="contact")
public class Contacts {
	
	public int getContactId() {
		return contactId;
	}

	public void setContactId(int contactId) {
		this.contactId = contactId;
	}

	public String getContactName() {
		return contactName;
	}

	public void setContactName(String contactName) {
		this.contactName = contactName;
	}

	public String getContactAddress1() {
		return contactAddress1;
	}

	public void setContactAddress1(String contactAddress1) {
		this.contactAddress1 = contactAddress1;
	}

	public String getContactAddress2() {
		return contactAddress2;
	}

	public void setContactAddress2(String contactAddress2) {
		this.contactAddress2 = contactAddress2;
	}

	public String getContactEmail() {
		return contactEmail;
	}

	public void setContactEmail(String contactEmail) {
		this.contactEmail = contactEmail;
	}

	public String getContactMobile() {
		return contactMobile;
	}

	public void setContactMobile(String contactMobile) {
		this.contactMobile = contactMobile;
	}

	public String getContactPincode() {
		return contactPincode;
	}

	public void setContactPincode(String contactPincode) {
		this.contactPincode = contactPincode;
	}

	@Id
	@Column(name="contactid")
	int contactId;
	
	@Column(name="contactname")
	String contactName;
	
	@Column(name="contactaddress1")
	String contactAddress1;
	
	@Column(name="contactaddress2")
	String contactAddress2;
	
	@Column(name="email")
	String contactEmail;
	
	@Column(name="mobile")
	String contactMobile;
	
	@Column(name="pincode")
	String contactPincode;
	
}
