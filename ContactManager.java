import java.io.*;
import java.util.*;

class Contact {
    String name;
    String phone;
    String email;

    Contact(String name, String phone, String email) {
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    public String toString() {
        return name + "," + phone + "," + email;
    }

    public static Contact fromString(String line) {
        String[] parts = line.split(",");
        if (parts.length == 3) {
            return new Contact(parts[0], parts[1], parts[2]);
        }
        return null;
    }

    public void display() {
        System.out.println("Name : " + name);
        System.out.println("Phone: " + phone);
        System.out.println("Email: " + email);
        System.out.println("--------------------------");
    }
}

public class ContactManager {
    static final String FILE_NAME = "contacts.txt";
    static List<Contact> contactList = new ArrayList<>();

    public static void main(String[] args) {
        loadContacts();

        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n---- Contact Manager ----");
            System.out.println("1. Add Contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Edit Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1 -> addContact(scanner);
                case 2 -> viewContacts();
                case 3 -> editContact(scanner);
                case 4 -> deleteContact(scanner);
                case 5 -> {
                    saveContacts();
                    System.out.println("Exiting program. Goodbye!");
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 5);

        scanner.close();
    }

    static void addContact(Scanner scanner) {
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Phone Number: ");
        String phone = scanner.nextLine();
        System.out.print("Enter Email Address: ");
        String email = scanner.nextLine();

        contactList.add(new Contact(name, phone, email));
        System.out.println("Contact added successfully!");
    }

    static void viewContacts() {
        if (contactList.isEmpty()) {
            System.out.println("No contacts found.");
        } else {
            for (Contact c : contactList) {
                c.display();
            }
        }
    }

    static void editContact(Scanner scanner) {
        System.out.print("Enter the name of the contact to edit: ");
        String nameToEdit = scanner.nextLine();

        for (Contact c : contactList) {
            if (c.name.equalsIgnoreCase(nameToEdit)) {
                System.out.print("New Phone Number: ");
                c.phone = scanner.nextLine();
                System.out.print("New Email Address: ");
                c.email = scanner.nextLine();
                System.out.println("Contact updated.");
                return;
            }
        }
        System.out.println("Contact not found.");
    }

    static void deleteContact(Scanner scanner) {
        System.out.print("Enter the name of the contact to delete: ");
        String nameToDelete = scanner.nextLine();

        Iterator<Contact> iterator = contactList.iterator();
        while (iterator.hasNext()) {
            Contact c = iterator.next();
            if (c.name.equalsIgnoreCase(nameToDelete)) {
                iterator.remove();
                System.out.println("Contact deleted.");
                return;
            }
        }
        System.out.println("Contact not found.");
    }

    static void loadContacts() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                Contact contact = Contact.fromString(line);
                if (contact != null) {
                    contactList.add(contact);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading contacts file.");
        }
    }

    static void saveContacts() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Contact c : contactList) {
                bw.write(c.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error writing to contacts file.");
        }
    }
}
