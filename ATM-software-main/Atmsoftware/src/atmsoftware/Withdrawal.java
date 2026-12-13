/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package atmsoftware;
import java.util.Date;

public class Withdrawal extends Transaction {
    public Withdrawal(Date date, int amount) {
        super(date, "Withdrawal", amount);
    }

    public void executeWithdrawal(Account account) {
        account.cashWithdraw(amount);
    }
}
