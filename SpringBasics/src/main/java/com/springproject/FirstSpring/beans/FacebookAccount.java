package com.springproject.FirstSpring.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class FacebookAccount implements Account {

	@Autowired(required = true)
	@Qualifier("secondUser") 
	Users objUser;
	@Override
	public Users getUserProfile() {
		// TODO Auto-generated method stub
		return null;
	}
	public Users getObjUser() {
		return objUser;
	}
	public void setObjUser(Users objUser) {
		this.objUser = objUser;
	}
	

}
