package com.addressbook.AddressBook.controller;



import com.addressbook.AddressBook.model.Contact;
import com.addressbook.AddressBook.service.AddressBookService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contacts")
public class AddressBookController { 

    private final AddressBookService service;

    public AddressBookController(AddressBookService service) {
        this.service = service;
    }

    @GetMapping
    public List<Contact> getAllContacts() {
        return service.getAllContacts();
    }

    @PostMapping
    public String addContact(@RequestBody Contact contact) {
        service.addContact(contact);
        return "Contact added successfully";
    }

    @PutMapping("/{firstName}")
    public String editContact(@PathVariable String firstName, @RequestBody Contact contact) {
        boolean updated = service.editContactByFirstName(firstName, contact);
        return updated ? "Contact updated successfully" : "Contact not found";
    }

    @DeleteMapping("/{firstName}")
    public String deleteContact(@PathVariable String firstName) {
        boolean deleted = service.deleteContactByFirstName(firstName);
        return deleted ? "Contact deleted successfully" : "Contact not found";
    }
}