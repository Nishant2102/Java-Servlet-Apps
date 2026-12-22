package com.springboot.boot.bootProject1.Dto;



public class ContactDto {

	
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

	int contactId;
	
	String contactName;
	
	String contactAddress1;
	
	String contactAddress2;
	
	String contactMobile;
	
	String contactPincode;
	
	
	
}
