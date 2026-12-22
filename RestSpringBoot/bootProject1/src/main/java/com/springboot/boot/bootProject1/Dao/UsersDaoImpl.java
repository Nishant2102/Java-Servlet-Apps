package com.springboot.boot.bootProject1.Dao;

import java.util.Iterator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.springboot.boot.bootProject1.entity.Users;
import com.springboot.boot.bootProject1.repository.UsersRepository;


@Component
public class UsersDaoImpl implements UsersDao {

	@Autowired
	UsersRepository usersRepository;
	
	
	
	@Override
	public void addNewUser(Users objUsers) {
		usersRepository.save(objUsers);
	}

	@Override
	public Users getUser(String username) {
		return usersRepository.findById(username).orElse(null);
		
	}

	@Override
	public Iterator<Users> getAllUsers() {
		return usersRepository.findAll().iterator();
	}

}
