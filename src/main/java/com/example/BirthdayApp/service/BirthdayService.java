package com.example.BirthdayApp.service;

import com.example.BirthdayApp.model.Contact;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class BirthdayService {
    private final ContactService contactService;

    public BirthdayService(ContactService contactService) {
        this.contactService = contactService;
    }

    @Scheduled(cron = "0 0 9 * * *")
    public void sendBirthdayGreetings() {
        List<Contact> allContacts = contactService.getAllContacts();
        LocalDate today = LocalDate.now();

        for(Contact contact : allContacts){
            if(contact.getBirthday() != null && contact.getBirthday().getMonth() == today.getMonth() && contact.getBirthday().getDayOfMonth() == today.getDayOfMonth()){
                System.out.println("Gefeliciteerd " + contact.getName() + ", je bent vandaag jarig!");
            }
        }
    }
}
