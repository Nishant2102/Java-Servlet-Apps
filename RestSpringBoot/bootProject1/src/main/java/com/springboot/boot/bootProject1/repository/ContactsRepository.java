package com.springboot.boot.bootProject1.repository;

import org.springframework.data.repository.CrudRepository;

import com.springboot.boot.bootProject1.entity.Contacts;

public interface ContactsRepository extends CrudRepository<Contacts, Integer> {

	
	
}
