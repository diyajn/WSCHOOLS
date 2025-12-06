package com.example.wschools.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.wschools.entity.Contact;
import com.example.wschools.repository.ContactRepository;

@Service
public class ContactService {

	
	@Autowired
	private ContactRepository contactRepository;

    public Contact saveContact(Contact contact) {

        // Auto set current date & time
        contact.setDateTime(LocalDateTime.now());
        // Save to DB
        return contactRepository.save(contact);
    }
	
	
}
