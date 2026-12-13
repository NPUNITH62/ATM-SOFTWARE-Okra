/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package atmsoftware;

public class Savings extends Account {
    public Savings(String accountNumber, String bankName, int balance) {
        super(accountNumber, bankName, balance);
    }

    public void calculateInterest() {
        System.out.println("Calculating interest for Savings account.");
    }
}
