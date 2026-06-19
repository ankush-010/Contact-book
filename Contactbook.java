import java.util.ArrayList;
import java.util.Scanner;

class Contact {
    private String name;
    private String phone;
    private String email;

    public Contact(String name, String phone, String email) {
        this.name  = name;
        this.phone = phone;
        this.email = email;
    }

    public String getName()  { return name;  }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }

    @Override
    public String toString() {
        return String.format("  Name : %-20s | Phone : %-15s | Email : %s",
                name, phone, email);
    }
}

public class Contactbook {
    static ArrayList<Contact> contacts = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("           Contact Book App             ");
        System.out.println("========================================");

        // Pre-load some sample contacts
        contacts.add(new Contact("Alice Johnson", "9876543210", "alice@email.com"));
        contacts.add(new Contact("Bob Smith",     "9123456789", "bob@email.com"));

        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1: addContact();    break;
                case 2: viewContacts();  break;
                case 3: searchContact(); break;
                case 4: deleteContact(); break;
                case 5:
                    System.out.println("\nThank you for using Contact Book. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option! Please try again.\n");
            }
        }
        scanner.close();
    }

    static void printMenu() {
        System.out.println("\n----------------------------------------");
        System.out.println("  1. Add Contact");
        System.out.println("  2. View All Contacts");
        System.out.println("  3. Search Contact");
        System.out.println("  4. Delete Contact");
        System.out.println("  5. Exit");
        System.out.println("----------------------------------------");
    }

    static void addContact() {
        System.out.println("\n--- Add New Contact ---");
        System.out.print("Enter Name  : ");
        String name  = scanner.nextLine();
        System.out.print("Enter Phone : ");
        String phone = scanner.nextLine();
        System.out.print("Enter Email : ");
        String email = scanner.nextLine();

        contacts.add(new Contact(name, phone, email));
        System.out.println("Contact \"" + name + "\" added successfully!");
    }

    static void viewContacts() {
        System.out.println("\n--- All Contacts (" + contacts.size() + ") ---");
        if (contacts.isEmpty()) {
            System.out.println("No contacts found.");
            return;
        }
        for (int i = 0; i < contacts.size(); i++) {
            System.out.printf("[%d] %s%n", i + 1, contacts.get(i));
        }
    }

    static void searchContact() {
        System.out.print("\nEnter name to search: ");
        String keyword = scanner.nextLine().toLowerCase();
        boolean found = false;

        System.out.println("--- Search Results ---");
        for (Contact c : contacts) {
            if (c.getName().toLowerCase().contains(keyword)) {
                System.out.println(c);
                found = true;
            }
        }
        if (!found) System.out.println("No contact found with name: " + keyword);
    }

    static void deleteContact() {
        System.out.print("\nEnter name to delete: ");
        String name = scanner.nextLine().toLowerCase();
        Contact toRemove = null;

        for (Contact c : contacts) {
            if (c.getName().toLowerCase().equals(name)) {
                toRemove = c;
                break;
            }
        }

        if (toRemove != null) {
            contacts.remove(toRemove);
            System.out.println("Contact \"" + toRemove.getName() + "\" deleted successfully!");
        } else {
            System.out.println("Contact not found.");
        }
    }
}