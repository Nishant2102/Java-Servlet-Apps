package com.springboot.boot.bootProject1.Dao;

import java.util.Iterator;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.springboot.boot.bootProject1.entity.Users;


@Component
public class UsersDaoImpl implements UsersDao {

	@Autowired
	SessionFactory hibernateFactory;
	
	
	
	@Override
	public void addNewUser(Users objUsers) {
		
		try (Session hibernateSession = hibernateFactory.openSession()) {
			
			hibernateSession.beginTransaction();
			hibernateSession.persist(objUsers);
			hibernateSession.getTransaction().commit();
		}
	}

	@Override
	public Users getUser(String username) {
		try(Session hibernateSession =hibernateFactory.openSession()){
			Users objUsers = hibernateSession.find(Users.class, username);
			
			return objUsers;
		}
		
	}

	@SuppressWarnings("unchecked")
	@Override
	public Iterator<Users> getAllUsers() {
		
		try(Session hibernateSession = hibernateFactory.openSession()){
			Query query = hibernateSession.createQuery("from Users", Users.class);
			return query.getResultList().iterator();
		}
	
	}

}
