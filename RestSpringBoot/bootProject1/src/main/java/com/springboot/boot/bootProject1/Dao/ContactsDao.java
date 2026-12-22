package com.springboot.boot.bootProject1.Dao;

import java.util.Iterator;

import com.springboot.boot.bootProject1.entity.Contacts;

public interface ContactsDao {
	
	public void createContact(Contacts contact);
	
	public Iterator<Contacts> allContacts(int pageNo, int size);

}
