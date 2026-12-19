package com.springproject.dao;

import java.util.Iterator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.springproject.beans.Users;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class UsersDaoImpl implements UsersDao{
	
	@Autowired
	Environment env;
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	String sqlCreateUser;
	String sqlGetAllUsers;
	String sqlGetUser;

	
	
	@PostConstruct
	public void initialize() {
		sqlCreateUser=env.getProperty("sql.createUser");
		sqlGetAllUsers=env.getProperty("sql.getAllUsers");
		sqlGetUser=env.getProperty("sql.getUser");
	}
	
	@PreDestroy
	public void destroy() {
		
	}
	
	@Override
	public void createNewUser(Users objUser) {
		jdbcTemplate.update(sqlCreateUser, objUser.getUserName(), objUser.getPassword(), objUser.getName());
	}

	@Override
	public Iterator<Users> getAllUsers() {
		
		return jdbcTemplate.query(sqlGetAllUsers, (rs,rowNo)->{
																Users objUser = new Users();
																objUser.setUserName(rs.getString(1));
																objUser.setPassword(rs.getString(2));
																objUser.setName(rs.getString(3));
																return objUser;
																}).iterator();
	}

	@Override
	public Users getUser(String userName) {
		return jdbcTemplate.queryForObject(sqlGetUser, (rs,rowNo)->{
			Users objUser = new Users();
			objUser.setUserName(rs.getString(1));
			objUser.setPassword(rs.getString(2));
			objUser.setName(rs.getString(3));
			return objUser;
			}, userName);
	}
	
}
