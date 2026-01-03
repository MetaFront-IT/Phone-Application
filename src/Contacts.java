public class Contacts {
    private final String name;
    private final String phoneNumber;

    public Contacts(String phoneNumber, String name) {

        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    public String getName() {
        return name;
    }


    public String getPhoneNumber() {
        return phoneNumber;
    }


    public String toString() {
        return name + " " + phoneNumber;
    }
}
