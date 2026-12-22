package com.springboot.boot.bootProject1.Dao;

import java.util.Iterator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import com.springboot.boot.bootProject1.entity.Contacts;
import com.springboot.boot.bootProject1.repository.ContactsRepository;

@Component
public class ContactsDaoImpl implements ContactsDao {
	
	@Autowired
	ContactsRepository contactsRepository;
	
	@Override
	public Iterator<Contacts> allContacts(int pageNo, int size) {
		Pageable page = PageRequest.of(pageNo, size,Sort.by("contactName"));
		return contactsRepository.findAll(page).iterator();
	}

	@Override
	public void createContact(Contacts contact) {
		
		contactsRepository.save(contact);
	}

	

}
