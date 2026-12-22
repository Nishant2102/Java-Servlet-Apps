package com.springboot.boot.bootProject1.services;

import java.util.ArrayList;
import java.util.Iterator;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.boot.bootProject1.Dao.ContactsDao;
import com.springboot.boot.bootProject1.Dto.ContactDto;
import com.springboot.boot.bootProject1.entity.Contacts;

@Service
public class ContactsServiceImpl implements ContactsService{

	@Autowired
	ContactsDao contactsDao;
	
	@Override
	public void createContact(ContactDto dto) {
		Contacts objContacts = new Contacts();
		BeanUtils.copyProperties(dto, objContacts);
		contactsDao.createContact(objContacts);
	}

	@Override
	public Iterator<ContactDto> getAllContacts(int pageNo, int size) {
		ArrayList<ContactDto> list = new ArrayList<>();
		Iterator<Contacts> iter = contactsDao.allContacts(pageNo, size);
		while(iter.hasNext()) {
			Contacts objContacts = iter.next();
			ContactDto dto = new ContactDto();
			BeanUtils.copyProperties(objContacts, dto);
			list.add(dto);
		}
		return list.iterator();
	}

}
