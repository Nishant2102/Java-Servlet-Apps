package com.springboot.boot.bootProject1.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Component;

import com.springboot.boot.bootProject1.entity.Users;

@Component
public interface UsersRepository  extends CrudRepository<Users, String>{
	
}
