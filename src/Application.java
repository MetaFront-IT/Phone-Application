import java.util.ArrayList;
import java.util.Scanner;

public class Application {
    private final ArrayList<PhoneNumber> phoneNumberCalls = new ArrayList<>();
    private final ArrayList<Contacts> contacts = new ArrayList<>();
    private final Scanner sc = new Scanner(System.in);

    //    Fake Data
    public void insertFakeData() {// Fake contacts
        contacts.add(new Contacts("9929849211", "Alice"));
        contacts.add(new Contacts("9812345678", "Bob"));
        contacts.add(new Contacts("9876543210", "Charlie"));
        contacts.add(new Contacts("9123456789", "Diana"));
        contacts.add(new Contacts("9001122334", "Ethan"));

        // Fake call history
        phoneNumberCalls.add(new PhoneNumber("9929849211", false)); // outgoing
        phoneNumberCalls.add(new PhoneNumber("9812345678", true));  // incoming
        phoneNumberCalls.add(new PhoneNumber("9001122334", false));
        phoneNumberCalls.add(new PhoneNumber("9876543210", true));
        phoneNumberCalls.add(new PhoneNumber("9123456789", false));
    }

    //    fake Date
    public Application() {
        menu();
    }

    public void menu() {
        insertFakeData();
        loop:
        while (true) {
            System.out.println("1. Create a new Contact");
            System.out.println("2. Call a new Phone number");
            System.out.println("3. Get called by a phone number(BETA)");
            System.out.println("4. Show Contacts");
            System.out.println("5. Show History");
            System.out.println("0. Exit");

            int choice = sc.nextInt();
            switch (choice) {
                case 1 -> {
                    System.out.print("Name: ");
                    String name = sc.next();
                    System.out.print("Phone number: ");
                    String phoneNumber = sc.next();
                    Contacts newContact = new Contacts(phoneNumber, name);
                    contacts.add(newContact);
                }
                case 2 -> {
                    System.out.print("Phone number: ");
                    String callingPhoneNumber = sc.next();
                    PhoneNumber calling = new PhoneNumber(callingPhoneNumber, false);
                    phoneNumberCalls.add(calling);
                }
                case 3 -> {
                    System.out.print("Phone number Or Contact: ");
                    String callingPhoneNumber = sc.next();
                    PhoneNumber calling = new PhoneNumber(callingPhoneNumber, true);
                    phoneNumberCalls.add(calling);
                }
                case 4 -> showContacts();
                case 5 -> showHistory();
                case 0 -> {
                    break loop;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    public void showHistory() {
        System.out.println();
        System.out.println("History: ");
        int i = 0;
        searcher:
        for (PhoneNumber phoneNumber : phoneNumberCalls) {
            i++;
            for (Contacts contacts : contacts) {
                if (contacts.getPhoneNumber().equals(phoneNumber.getPhoneNumber())) {
                    System.out.println(i + ". " + contacts.getName() + " " + phoneNumber);
                    continue searcher;
                }
            }
            System.out.println(phoneNumber);
        }
        System.out.println();
    }

    public void showContacts() {
        System.out.println();
        System.out.println("Contacts: ");
        int i = 0;
        for (Contacts contacts : contacts) {
            i++;
            System.out.println(i + ": " + contacts);
        }
        System.out.println();
    }
}
