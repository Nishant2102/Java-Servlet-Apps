package com.springproject.dao;

import java.util.Iterator;

import com.springproject.beans.Users;

public interface UsersDao {
	public void createNewUser(Users objUser);
	public Iterator<Users> getAllUsers();
	public Users getUser(String userName);
}
