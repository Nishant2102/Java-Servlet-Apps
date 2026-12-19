package com.springboot.boot.bootProject1.services;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.boot.bootProject1.Dao.UsersDao;
import com.springboot.boot.bootProject1.Dto.UsersDto;
import com.springboot.boot.bootProject1.entity.Users;

@Service
public class UsersServiceImpl implements UsersService {

	@Autowired
	UsersDao usersDao;
	
	@Override
	public boolean authenticateUser(String username, String password) {
		Users dbObjUsers = usersDao.getUser(username);
		if(dbObjUsers.getPassword().equals(password)){
			return true;
		}else {
			return false;
		}
		
	}

	@Override
	public void createUser(UsersDto dto) {
		
		Users objUsers = new Users();
		BeanUtils.copyProperties(dto, objUsers);
		
		usersDao.addNewUser(objUsers);
		
	}

}
