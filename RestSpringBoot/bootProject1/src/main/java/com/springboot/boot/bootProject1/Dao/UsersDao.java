package com.springboot.boot.bootProject1.Dao;

import java.util.Iterator;
import java.util.Optional;

import com.springboot.boot.bootProject1.entity.Users;

public interface UsersDao {

	public void addNewUser(Users objUsers);
	public Users getUser(String username);
	public Iterator<Users> getAllUsers();
	
	
}
