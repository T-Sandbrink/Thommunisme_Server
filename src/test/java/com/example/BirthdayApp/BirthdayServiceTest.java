package com.example.BirthdayApp;

import com.example.BirthdayApp.model.Contact;
import com.example.BirthdayApp.repository.ContactRepository;
import com.example.BirthdayApp.service.BirthdayService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class BirthdayServiceTest {

	@Mock
	private ContactRepository contactRepository;

	@InjectMocks
	private BirthdayService birthdayService;

	@Test
	void whenContactIsHavingBirthday_thenGreetingIsPrinted() {
		Contact jarigContact = new Contact("Thom", LocalDate.now(), "0612345678");
		List<Contact> contacts = Collections.singletonList(jarigContact);

		when(contactRepository.findAll()).thenReturn(contacts);

		birthdayService.sendBirthdayGreetings();

		verify(contactRepository, times(1)).findAll();
	}
}