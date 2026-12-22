package com.springboot.boot.bootProject1.Controller;

import java.util.Iterator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.boot.bootProject1.Dto.ContactDto;
import com.springboot.boot.bootProject1.services.ContactsService;

@RestController
public class ContactsController {

	@Autowired
	ContactsService contactsService;
	
	
	@GetMapping("/Contacts/{paNo}/{size}")
	public Iterator<ContactDto> allContacts(@PathVariable("paNo") int pageNo, @PathVariable("size") int size){
		return contactsService.getAllContacts(pageNo,size);
	}
	
	@PostMapping("/newContact")
	public void createNewContact(@RequestBody ContactDto dto) {
		contactsService.createContact(dto);
	}
}
