package com.springboot.boot.bootProject1.Dao;

import java.util.Iterator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.springboot.boot.bootProject1.entity.Contacts;
import com.springboot.boot.bootProject1.repository.ContactsRepository;

@Component
public class ContactsDaoImpl implements ContactsDao {
	
	@Autowired
	ContactsRepository contactsRepository;
	
	@Override
	public Iterator<Contacts> allContacts() {
		
		return contactsRepository.findAll().iterator();
	}

	@Override
	public void createContact(Contacts contact) {
		
		contactsRepository.save(contact);
	}

}
