
package atmsoftware;


public class Checkings extends Account {
    public Checkings(String accountNumber, String bankName, int balance) {
        super(accountNumber, bankName, balance);
    }

    public void checkTransactionHistory() {
        System.out.println("Displaying transaction history for Checkings account.");
    }
}
