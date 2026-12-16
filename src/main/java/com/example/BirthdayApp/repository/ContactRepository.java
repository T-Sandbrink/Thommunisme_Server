package com.example.BirthdayApp.repository;

import com.example.BirthdayApp.model.Contact;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.stereotype.Repository;
import org.springframework.beans.factory.annotation.Value;

import jakarta.annotation.PostConstruct;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class ContactRepository {
    
    @Value("${contacts.file:src/main/resources/contacts.json}")
    private String filePath;
    
    private final ObjectMapper objectMapper = new ObjectMapper();
    private List<Contact> contacts = new ArrayList<>();
    private Long nextId = 1L;
    
    public ContactRepository() {
        objectMapper.registerModule(new JavaTimeModule());
    }
    
    @PostConstruct
    public void init() {
        loadContacts();
    }
    
    private void loadContacts() {
        File file = new File(filePath);
        if (file.exists()) {
            try {
                contacts = objectMapper.readValue(file, new TypeReference<List<Contact>>() {});
                nextId = contacts.stream()
                        .mapToLong(Contact::getId)
                        .max()
                        .orElse(0L) + 1;
            } catch (IOException e) {
                contacts = new ArrayList<>();
            }
        }
    }
    
    private void saveContacts() {
        try {
            objectMapper.writeValue(new File(filePath), contacts);
        } catch (IOException e) {
            throw new RuntimeException("Failed to save contacts", e);
        }
    }
    
    public List<Contact> findAll() {
        return new ArrayList<>(contacts);
    }
    
    public Optional<Contact> findById(Long id) {
        return contacts.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();
    }
    
    public Contact save(Contact contact) {
        if (contact.getId() == null) {
            contact.setId(nextId++);
            contacts.add(contact);
        } else {
            contacts.removeIf(c -> c.getId().equals(contact.getId()));
            contacts.add(contact);
        }
        saveContacts();
        return contact;
    }
    
    public void deleteById(Long id) {
        contacts.removeIf(c -> c.getId().equals(id));
        saveContacts();
    }
}
