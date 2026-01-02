package com.example.contact.controller;

import org.springframework.web.bind.annotation.*;
import com.example.contact.entity.ContactForm;
import com.example.contact.service.ContactFormService;

@RestController
@RequestMapping("/api/contact")
@CrossOrigin(origins = "*")
public class ContactFormController {

    private final ContactFormService service;

    public ContactFormController(ContactFormService service) {
        this.service = service;
    }

    @PostMapping("/submit")
    public ContactForm submitForm(@RequestBody ContactForm form) {
        return service.saveForm(form);
    }
}
