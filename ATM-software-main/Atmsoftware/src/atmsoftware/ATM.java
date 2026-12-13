package atmsoftware;
public class ATM {
    private int atmPin;
    private String location;
    private String bankName;

    public ATM(int atmPin, String location, String bankName) {
        this.atmPin = atmPin;
        this.location = location;
        this.bankName = bankName;
    }
    public boolean validatePin(int enteredPin) {
        if (this.atmPin == enteredPin) {
            System.out.println("PIN validated successfully.");
            return true;}
        else {
            System.out.println("Invalid PIN.");
            return false; }
    }
    public void selectLanguage(String language) {
        System.out.println("Language selected: " + language);
    }
    public void displayOptions() {
        System.out.println("1. Withdraw Cash");
        System.out.println("2. Deposit Cash");
        System.out.println("3. Mini Statement");
    }
    public String getLocation() {
        return location;
    }
    public String getBankName() {
        return bankName;
    } }
