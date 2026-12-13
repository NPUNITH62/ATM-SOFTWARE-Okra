/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package atmsoftware;
import java.util.Date;

public class Ministatement extends Transaction {
    public Ministatement(Date date) {
        super(date, "Mini Statement", 0);
    }

    public void printStatement(Account account) {
        System.out.println("Mini Statement:");
        account.displayBalance();
    }
}

