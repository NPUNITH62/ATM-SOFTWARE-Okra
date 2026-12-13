/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package atmsoftware;

import java.util.Date;

public class Transaction {
    protected Date date;
    protected String type;
    protected int amount;

    public Transaction(Date date, String type, int amount) {
        this.date = date;
        this.type = type;
        this.amount = amount;
    }

    public void printTransactionDetails() {
        System.out.println("Transaction Date: " + date);
        System.out.println("Transaction Type: " + type);
        System.out.println("Transaction Amount: " + amount);
    }
}

