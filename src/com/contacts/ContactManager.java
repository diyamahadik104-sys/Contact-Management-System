package com.contacts;

import java.util.List;
import java.util.Scanner;

/**
 * Orchestrates the Contact Management System.
 * Handles the console menu, user input, and delegates work to ContactDAO.
 */
public class ContactManager {

    private final ContactDAO dao;
    private final Scanner scanner;

    public ContactManager() {
        this.dao = new ContactDAO();
        this.scanner = new Scanner(System.in);
    }

    // ------------------------------------------------------------------
    // Application entry point
    // ------------------------------------------------------------------

    public void run() {
        System.out.println("Welcome to Contact Management System!");
        System.out.println("------------------------------------");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> addContact();
                case 2 -> viewContacts();
                case 3 -> searchContact();
                case 4 -> updateContact();
                case 5 -> deleteContact();
                case 6 -> backupContacts();
                case 7 -> {
                    System.out.println("Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid choice. Please enter a number between 1 and 7.\n");
            }
        }
        scanner.close();
    }

    // ------------------------------------------------------------------
    // Menu
    // ------------------------------------------------------------------

    private void printMenu() {
        System.out.println();
        System.out.println("1. Add Contact");
        System.out.println("2. View Contacts");
        System.out.println("3. Search Contact");
        System.out.println("4. Update Contact");
        System.out.println("5. Delete Contact");
        System.out.println("6. Backup Contacts");
        System.out.println("7. Exit");
    }

    // ------------------------------------------------------------------
    // Operations
    // ------------------------------------------------------------------

    /** Prompts user for details and adds a new contact. */
    private void addContact() {
        System.out.println();
        String name  = readString("Enter Name: ");
        String phone = readString("Enter Phone Number: ");
        String email = readStringOptional("Enter Email (leave blank to skip): ");

        Contact contact = new Contact(name, phone, email.isEmpty() ? null : email);

        if (dao.addContact(contact)) {
            System.out.printf("Contact '%s' added successfully!%n", name);
        } else {
            System.out.println("Failed to add contact. Please try again.");
        }
    }

    /** Retrieves and displays all contacts. */
    private void viewContacts() {
        List<Contact> contacts = dao.getAllContacts();
        System.out.println();
        System.out.println("--- Contact List ---");
        if (contacts.isEmpty()) {
            System.out.println("No contacts found.");
        } else {
            for (Contact c : contacts) {
                System.out.println(c);
            }
        }
        System.out.println("--------------------");
    }

    /** Searches contacts by name and displays results. */
    private void searchContact() {
        System.out.println();
        String name = readString("Enter name to search: ");
        List<Contact> contacts = dao.searchByName(name);

        System.out.println();
        System.out.println("--- Search Results ---");
        if (contacts.isEmpty()) {
            System.out.printf("No contacts found matching '%s'.%n", name);
        } else {
            for (Contact c : contacts) {
                System.out.println(c);
            }
        }
        System.out.println("----------------------");
    }

    /** Prompts user to choose a contact by ID, then updates its fields. */
    private void updateContact() {
        viewContacts();
        System.out.println();
        int id = readInt("Enter the ID of the contact to update: ");

        Contact existing = dao.getContactById(id);
        if (existing == null) {
            System.out.printf("No contact found with ID %d.%n", id);
            return;
        }

        System.out.println("Updating: " + existing);
        System.out.println("(Press Enter to keep the current value)");

        String name  = readStringOptional("New Name [" + existing.getName() + "]: ");
        String phone = readStringOptional("New Phone [" + existing.getPhoneNumber() + "]: ");
        String email = readStringOptional("New Email [" + (existing.getEmail() != null ? existing.getEmail() : "") + "]: ");

        // Keep existing values if user pressed Enter
        existing.setName(name.isEmpty()  ? existing.getName()        : name);
        existing.setPhoneNumber(phone.isEmpty() ? existing.getPhoneNumber() : phone);
        existing.setEmail(email.isEmpty() ? existing.getEmail()       : email);

        if (dao.updateContact(existing)) {
            System.out.println("Contact updated successfully!");
        } else {
            System.out.println("Failed to update contact. Please try again.");
        }
    }

    /** Prompts user to choose a contact by ID and deletes it. */
    private void deleteContact() {
        viewContacts();
        System.out.println();
        int id = readInt("Enter the ID of the contact to delete: ");

        Contact existing = dao.getContactById(id);
        if (existing == null) {
            System.out.printf("No contact found with ID %d.%n", id);
            return;
        }

        System.out.printf("Are you sure you want to delete '%s'? (yes/no): ", existing.getName());
        String confirm = scanner.nextLine().trim();

        if (confirm.equalsIgnoreCase("yes") || confirm.equalsIgnoreCase("y")) {
            if (dao.deleteContact(id)) {
                System.out.printf("Contact '%s' deleted successfully!%n", existing.getName());
            } else {
                System.out.println("Failed to delete contact. Please try again.");
            }
        } else {
            System.out.println("Delete cancelled.");
        }
    }

    /** Triggers the backup operation. */
    private void backupContacts() {
        System.out.println();
        dao.backupContacts();
    }

    // ------------------------------------------------------------------
    // Input helpers
    // ------------------------------------------------------------------

    /** Reads a non-empty string from the console. Reprompts if blank. */
    private String readString(String prompt) {
        String value = "";
        while (value.isEmpty()) {
            System.out.print(prompt);
            value = scanner.nextLine().trim();
            if (value.isEmpty()) {
                System.out.println("This field cannot be empty. Please try again.");
            }
        }
        return value;
    }

    /** Reads a string from the console; returns empty string if user presses Enter. */
    private String readStringOptional(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    /**
     * Reads an integer from the console. Reprompts if the input is not a valid integer.
     */
    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
