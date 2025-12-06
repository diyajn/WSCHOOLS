package com.example.wschools.repository;




import org.springframework.data.jpa.repository.JpaRepository;

import com.example.wschools.entity.Contact;


public interface ContactRepository extends JpaRepository<Contact, Long> {}

