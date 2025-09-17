package com.example.BirthdayApp.service;

import com.example.BirthdayApp.model.Contact;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
public class ContactService {

    private final List<Contact> contacts = new ArrayList<>();
    private static Long nextId = 1L;

    public ContactService(){
        Contact firstContact = new Contact("Thom",
                LocalDate.parse("1999-04-12", DateTimeFormatter.ISO_LOCAL_DATE));
        firstContact.setId(nextId++);
        contacts.add(firstContact);

    }

    public List<Contact> getAllContacts(){
        return contacts;
    }

    public Contact getContactById(Long id){
        return this.contacts.stream()
                .filter(c -> c.getId().equals(id)).findFirst().orElse(null);
    }

    public Contact addContact(Contact contact) {
        contact.setId(nextId++);
        this.contacts.add(contact);
        return contact;
    }

}
