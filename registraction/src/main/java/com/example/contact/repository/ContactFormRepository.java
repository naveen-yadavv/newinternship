package com.example.contact.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.contact.entity.ContactForm;

public interface ContactFormRepository extends JpaRepository<ContactForm, Long> {
}
