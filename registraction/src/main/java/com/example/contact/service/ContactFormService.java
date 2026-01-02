package com.example.contact.service;

import org.springframework.stereotype.Service;
import com.example.contact.entity.ContactForm;
import com.example.contact.repository.ContactFormRepository;

@Service
public class ContactFormService {

    private final ContactFormRepository repo;

    public ContactFormService(ContactFormRepository repo) {
        this.repo = repo;
    }

    public ContactForm saveForm(ContactForm form) {
        return repo.save(form);
    }
}
