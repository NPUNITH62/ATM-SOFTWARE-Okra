/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package atmsoftware;

public class Account {
    protected String accountNumber;
    protected String bankName;
    protected int balance;

    public Account(String accountNumber, String bankName, int balance) {
        this.accountNumber = accountNumber;
        this.bankName = bankName;
        this.balance = balance;
    }

    public void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }

    public void accountSelection(String type) {
        System.out.println("Account Type Selected: " + type);
    }

    public void cashWithdraw(int amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal of " + amount + " successful. Remaining Balance: " + balance);
        } else {
            System.out.println("Insufficient Balance.");
        }
    }

    public void cashDeposit(int amount) {
        balance += amount;
        System.out.println("Deposit of " + amount + " successful. Updated Balance: " + balance);
    }
}
