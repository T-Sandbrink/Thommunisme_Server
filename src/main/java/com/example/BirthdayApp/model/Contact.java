package com.example.BirthdayApp.model;

import java.time.LocalDate;
import java.util.Date;

public class Contact {
    private Long id;
    private String name;
    private LocalDate birthday;

    public Contact() {
    }

    public Contact(String name, LocalDate birthday) {
        this.name = name;
        this.birthday = birthday;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id){
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getBirthday() {
        return birthday;
    }

    public void setBirthday(LocalDate birthday) {
        this.birthday = birthday;
    }
}
