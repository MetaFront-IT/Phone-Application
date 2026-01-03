public class PhoneNumber {
    private final String phoneNumber;
    private final boolean isIn;

    public PhoneNumber(String phoneNumber, boolean isIn) {
        this.phoneNumber = phoneNumber;
        this.isIn = isIn;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String isIn() {
        if (isIn) {
            return "In";
        } else {
            return "Out";
        }
    }

    public String toString() {
        return phoneNumber + " " + isIn();
    }
}
