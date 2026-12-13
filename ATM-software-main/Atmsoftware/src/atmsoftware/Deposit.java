/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package atmsoftware;
import java.util.Date;

public class Deposit extends Transaction {
    public Deposit(Date date, int amount) {
        super(date, "Deposit", amount);
    }

    public void executeDeposit(Account account) {
        account.cashDeposit(amount);
    }
}

