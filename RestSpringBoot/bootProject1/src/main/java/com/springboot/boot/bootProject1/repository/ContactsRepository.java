package com.springboot.boot.bootProject1.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springboot.boot.bootProject1.entity.Contacts;

public interface ContactsRepository extends JpaRepository<Contacts, Integer> {
	
}
