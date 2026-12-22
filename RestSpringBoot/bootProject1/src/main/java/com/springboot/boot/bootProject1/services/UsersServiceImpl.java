package com.springboot.boot.bootProject1.services;


import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.boot.bootProject1.Dao.UsersDao;
import com.springboot.boot.bootProject1.Dto.UsersDto;
import com.springboot.boot.bootProject1.entity.Users;
import com.springboot.boot.bootProject1.exception.LoginException;

@Service
public class UsersServiceImpl implements UsersService {

	

	@Autowired
	UsersDao usersDao;
	
	@Override
	public boolean authenticateUser(String username, String password) {
		Users dbObjUsers = usersDao.getUser(username);
		if (dbObjUsers == null || !password.equals(dbObjUsers.getPassword())) {
	        throw new LoginException("Invalid Login Details");
	    }
	    return true;
		
	}

	@Override
	public void createUser(UsersDto dto) {
		
		Users objUsers = new Users();
		BeanUtils.copyProperties(dto, objUsers);
		
		usersDao.addNewUser(objUsers);
		
	}
	
	@Override
	public UsersDto getUserByName(String userName) {
		Users objUser = usersDao.getUser(userName);
		if(objUser==null) {
			throw new LoginException("No such User");
		}
		UsersDto dto = new UsersDto();
		BeanUtils.copyProperties(objUser, dto);
		return dto;
	}
	
	

}
