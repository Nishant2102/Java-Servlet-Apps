package com.shoppingapp.beans;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

@NamedQueries({
		@NamedQuery(name="Authenticate", query="Select OBJECT(objUser) from Users objUser where objUser.userName=?1 and objUser.password=?2"),
		@NamedQuery(name="AllUsers", query="from Users")
})

@Entity
@Table(name="users")
public class Users {
	
	@Id
	@Column(name="username")
	private String userName;
	
	@Column(name="name")
	private String name;
	
	@Column(name="password")
	private String password;
	
	
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public Users(String userName, String name, String password) {
		super();
		this.userName = userName;
		this.name = name;
		this.password = password;
	}
	public Users() {
		
	}
	
}
