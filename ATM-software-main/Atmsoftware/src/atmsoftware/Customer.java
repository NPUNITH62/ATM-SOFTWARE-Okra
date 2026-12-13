/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package atmsoftware;

public class Customer {
    private String customerName;
    private int customerPhoneNumber;
    private String customerEmail;
    private String userID;

    public Customer(String customerName, int customerPhoneNumber, String customerEmail, String userID) {
        this.customerName = customerName;
        this.customerPhoneNumber = customerPhoneNumber;
        this.customerEmail = customerEmail;
        this.userID = userID;
    }

    public String selectOptions(String option) {
        return "Option selected: " + option;
    }

    public void updateInformation(String newEmail) {
        this.customerEmail = newEmail;
        System.out.println("Email updated to: " + newEmail);
    }

    public void depositOrWithdraw(int amount) {
        System.out.println("Amount processed: " + amount);
    }
}
