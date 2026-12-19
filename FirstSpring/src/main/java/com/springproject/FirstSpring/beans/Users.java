package com.springproject.FirstSpring.beans;

import org.springframework.stereotype.Component;

@Component("objUser")
public class Users {
	String username = "cdac";
	String password;
	String name="cdac";
	String email = "test@mail.com";
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public Users(String username, String password, String name, String email) {
		super();
		this.username = username;
		this.password = password;
		this.name = name;
		this.email = email;
	}
	public Users() {
		super();
		// TODO Auto-generated constructor stub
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
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	@Override
	public String toString() {
		return "Users [username=" + username + ", password=" + password + ", name=" + name + ", email=" + email + "]";
	}
	

}
