package com.example.BirthdayApp.service;

import com.example.BirthdayApp.model.Contact;
import com.example.BirthdayApp.repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class BirthdayService {
    private final ContactRepository contactRepository;
//    @Autowired
//    private JavaMailSender mailSender;


    @Autowired
    public BirthdayService(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    @Scheduled(cron = "0 0 10 * * ?")
    public void sendBirthdayGreetings() {

    }

    @Scheduled(cron = "0 0 10 * * ?")
    public void sendBirthdayGreetingsCMD() {

        List<Contact> allContacts = contactRepository.findAll();
        LocalDate today = LocalDate.now();

        for(Contact contact : allContacts){
            if(contact.getBirthday() != null && contact.getBirthday().getMonth() == today.getMonth() && contact.getBirthday().getDayOfMonth() == today.getDayOfMonth()){
                System.out.println("Gefeliciteerd " + contact.getName() + ", je bent vandaag jarig!");
            }
        }
    }
}
