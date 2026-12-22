package com.springboot.boot.bootProject1.services;

import com.springboot.boot.bootProject1.Dto.UsersDto;

public interface UsersService {

	public boolean authenticateUser(String username, String password);
	
	public void createUser(UsersDto dto);
	
	public UsersDto getUserByName(String userName);
	
}
