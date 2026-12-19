package com.springproject.beans;

import org.springframework.stereotype.Component;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

@Component
public class Users {
	
	@NotEmpty(message = "User Name cannot be blank")
	@Size(min=4, max=8, message="username must be between 4 and 8 characters")
	private String userName;
	
	@NotEmpty(message="User Name cannot be blank")
	private String password;
	
	private String name;
	
	public Users(String userName, String password, String name) {
		this.userName = userName;
		this.password = password;
		this.name = name;
	}
	public Users() {
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	@Override
	public String toString() {
		return "Users [userName=" + userName + ", password=" + password + ", name=" + name + "]";
	}
	
	
	
	
	
	
}
