package com.springboot.boot.bootProject1.entity;

import org.springframework.stereotype.Component;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Component
@Entity
@Table(name="users")
public class Users {
	
	@Id
	@Column(name="username")
	String username;
	
	@Column(name="password")
	String password;
	
	@Column(name="name")
	String name;
	
	@Override
	public String toString() {
		return "Users [username=" + username + ", password=" + password + ", name=" + name + "]";
	}
	
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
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
	public Users() {
		super();	
	}
	
	
	
	
}
