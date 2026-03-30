package com.addressbook.AddressBook.repository;

import com.addressbook.AddressBook.model.Contact;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class AddressBookRepository {

    private final List<Contact> contactList = new ArrayList<>();

    public void save(Contact contact) {
        contactList.add(contact);
        System.out.println("Contact saved. Total contacts = " + contactList.size());
    }

    public List<Contact> findAll() {
        return contactList;
    }

    public Contact findByFirstName(String firstName) {
        for (Contact contact : contactList) {
            if (contact.getFirstName().equalsIgnoreCase(firstName)) {
                return contact;
            }
        }
        return null;
    }

    public boolean deleteByFirstName(String firstName) {
        Contact contact = findByFirstName(firstName);
        if (contact != null) {
            contactList.remove(contact);
            return true;
        }
        return false;
    }
}