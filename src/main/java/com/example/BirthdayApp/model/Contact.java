package com.example.BirthdayApp.model;

import java.time.LocalDate;

import jakarta.validation.constraints.Pattern;

public class Contact {
    private Long id;
    private String name;
    private LocalDate birthday;
    @Pattern(regexp = "^(06|\\+316)\\d{8}$", message = "Ongeldig mobiel nummer.")
    private String mobile;

    public Contact() {}

    public Contact(String name, LocalDate birthday, String mobileNumber) {
        this.name = name;
        this.birthday = birthday;
        this.mobile = mobileNumber;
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

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }
}
