/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package atmsoftware;

public class Bank{
   
    private String bankName;
    private String location;

    public Bank(String bankName, String location) {
        this.bankName = bankName;
        this.location = location;
    }

    public boolean authorizeATM(ATM atm) {
        System.out.println("Authorizing ATM located at: " + atm.getLocation());
        return true; 
    }
    public void manageTransaction(Transaction transaction, Account account) {
        System.out.println("Managing transaction for account: " + account.accountNumber);
        transaction.printTransactionDetails();
    }
    public String getBankName() {
        return bankName;
    }
    public String getLocation() {
        return location;
    }
}
