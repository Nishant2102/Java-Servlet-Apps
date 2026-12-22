package com.springboot.boot.bootProject1.Controller;

import java.util.Iterator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.boot.bootProject1.Dto.ContactDto;
import com.springboot.boot.bootProject1.services.ContactsService;

@RestController
public class ContactsController {

	@Autowired
	ContactsService contactsService;
	
	
	@GetMapping("/allContacts")
	public Iterator<ContactDto> allContacts(){
		return contactsService.getAllContacts();
	}
	
	@PostMapping("/newContact")
	public void createNewContact(@RequestBody ContactDto dto) {
		contactsService.createContact(dto);
	}
}
