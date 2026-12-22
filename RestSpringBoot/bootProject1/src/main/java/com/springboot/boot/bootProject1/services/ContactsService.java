package com.springboot.boot.bootProject1.services;

import java.util.Iterator;

import com.springboot.boot.bootProject1.Dto.ContactDto;

public interface ContactsService {
	
	public void createContact(ContactDto dto);
	
	public Iterator<ContactDto> getAllContacts(int pageNo, int size);

}
