package com.addressbook.AddressBook.service;



import com.addressbook.AddressBook.model.Contact;
import com.addressbook.AddressBook.repository.AddressBookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AddressBookService {

    private final AddressBookRepository repository;

    public AddressBookService(AddressBookRepository repository) {
        this.repository = repository;
    }

    public void addContact(Contact contact) {
        repository.save(contact);
    }

    public List<Contact> getAllContacts() {
        return repository.findAll();
    }

    public Contact getContactByFirstName(String firstName) {
        return repository.findByFirstName(firstName);
    }

    public boolean editContactByFirstName(String firstName, Contact updatedContact) {
        Contact existingContact = repository.findByFirstName(firstName);

        if (existingContact != null) {
            existingContact.setFirstName(updatedContact.getFirstName());
            existingContact.setLastName(updatedContact.getLastName());
            existingContact.setAddress(updatedContact.getAddress());
            existingContact.setCity(updatedContact.getCity());
            existingContact.setState(updatedContact.getState());
            existingContact.setZip(updatedContact.getZip());
            existingContact.setPhoneNumber(updatedContact.getPhoneNumber());
            existingContact.setEmail(updatedContact.getEmail());
            return true;
        }

        return false;
    }

    public boolean deleteContactByFirstName(String firstName) {
        return repository.deleteByFirstName(firstName);
    }
}