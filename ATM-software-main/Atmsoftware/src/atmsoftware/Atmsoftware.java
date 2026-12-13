package atmsoftware;
import java.util.Date;
 
public class Atmsoftware {
    public static void main(String[] args) {
        // Create Bank and ATM
        Bank abcBank = new Bank("ABC Bank", "Downtown");
        ATM atm1 = new ATM(1234, "Downtown ATM", "ABC Bank");
        // Authorize ATM
        if (abcBank.authorizeATM(atm1)) {
            System.out.println("ATM authorized successfully.");
        }
        // Create accounts and perform operations
        Checkings checkings = new Checkings("CHK123", "ABC Bank", 5000);
        Savings savings = new Savings("SAV456", "ABC Bank", 10000);
        // Customer interaction with ATM
        if (atm1.validatePin(1234)) {
            atm1.selectLanguage("English");
            atm1.displayOptions();
        // Transactions
            Withdrawal withdrawal = new Withdrawal(new Date(), 1000);
            Deposit deposit = new Deposit(new Date(), 2000);

            abcBank.manageTransaction(withdrawal, checkings);
            withdrawal.executeWithdrawal(checkings);

            abcBank.manageTransaction(deposit, savings);
            deposit.executeDeposit(savings);
        // Mini Statement
            Ministatement miniStatement = new Ministatement(new Date());
            miniStatement.printStatement(checkings);
        } else {
            System.out.println("Failed to validate PIN. Ending session.");
        }
    }
}
