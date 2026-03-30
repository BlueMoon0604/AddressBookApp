package com.addressbook.AddressBook.console;

import com.addressbook.AddressBook.model.Contact;
import com.addressbook.AddressBook.service.AddressBookService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
public class AddressBookConsole implements CommandLineRunner {

    private final AddressBookService service;

    public AddressBookConsole(AddressBookService service) {
        this.service = service;
    }

    @Override
    public void run(String... args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Address Book Menu =====");
            System.out.println("1. Add Contact");
            System.out.println("2. Show Contacts");
            System.out.println("3. Edit Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            switch (choice) {

                case 1:
                    System.out.print("First Name: ");
                    String firstName = sc.nextLine();

                    System.out.print("Last Name: ");
                    String lastName = sc.nextLine();

                    System.out.print("Address: ");
                    String address = sc.nextLine();

                    System.out.print("City: ");
                    String city = sc.nextLine();

                    System.out.print("State: ");
                    String state = sc.nextLine();

                    System.out.print("Zip: ");
                    String zip = sc.nextLine();

                    System.out.print("Phone Number: ");
                    String phone = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    Contact contact = new Contact(
                            firstName,
                            lastName,
                            address,
                            city,
                            state,
                            zip,
                            phone,
                            email
                    );

                    service.addContact(contact);
                    System.out.println("Contact Added Successfully!");
                    break;

                case 2:
                    List<Contact> contacts = service.getAllContacts();

                    if (contacts.isEmpty()) {
                        System.out.println("No Contacts Found.");
                    } else {
                        for (Contact c : contacts) {
                            System.out.println("\n----------------");
                            System.out.println("Name: " + c.getFirstName() + " " + c.getLastName());
                            System.out.println("Address: " + c.getAddress());
                            System.out.println("City: " + c.getCity());
                            System.out.println("State: " + c.getState());
                            System.out.println("Zip: " + c.getZip());
                            System.out.println("Phone: " + c.getPhoneNumber());
                            System.out.println("Email: " + c.getEmail());
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter First Name of Contact to Edit: ");
                    String editName = sc.nextLine();

                    Contact existing = service.getContactByFirstName(editName);

                    if (existing == null) {
                        System.out.println("Contact Not Found");
                        break;
                    }

                    System.out.print("New First Name: ");
                    String newFirst = sc.nextLine();

                    System.out.print("New Last Name: ");
                    String newLast = sc.nextLine();

                    System.out.print("New Address: ");
                    String newAddress = sc.nextLine();

                    System.out.print("New City: ");
                    String newCity = sc.nextLine();

                    System.out.print("New State: ");
                    String newState = sc.nextLine();

                    System.out.print("New Zip: ");
                    String newZip = sc.nextLine();

                    System.out.print("New Phone: ");
                    String newPhone = sc.nextLine();

                    System.out.print("New Email: ");
                    String newEmail = sc.nextLine();

                    Contact updated = new Contact(
                            newFirst,
                            newLast,
                            newAddress,
                            newCity,
                            newState,
                            newZip,
                            newPhone,
                            newEmail
                    );

                    boolean updatedResult = service.editContactByFirstName(editName, updated);

                    if (updatedResult) {
                        System.out.println("Contact Updated Successfully");
                    } else {
                        System.out.println("Update Failed");
                    }
                    break;

                case 4:
                    System.out.print("Enter First Name of Contact to Delete: ");
                    String deleteName = sc.nextLine();

                    boolean deleted = service.deleteContactByFirstName(deleteName);

                    if (deleted) {
                        System.out.println("Contact Deleted Successfully");
                    } else {
                        System.out.println("Contact Not Found");
                    }
                    break;

                case 5:
                    System.out.println("Exiting Program...");
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}