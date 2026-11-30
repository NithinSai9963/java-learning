package com.javaproject;
class ATM {

    // Static variable (common for all users)
    static String bankName = "State Bank of India";

    // Instance variables (different for each account)
    long accountNumber;
    double balance;

    // Method to deposit money
    void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Deposited Amount: " + amount);
    }

    // Method to withdraw money
    void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawn Amount: " + amount);
        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    // Method to check balance
    void checkBalance() {
        System.out.println("Bank Name: " + bankName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Current Balance: " + balance);
    }

    // Main method
    public static void main(String[] args) {

        // Create first ATM account object
        ATM account1 = new ATM();
        account1.accountNumber = 12345678901L;
        account1.balance = 10000.0;

        // Create second ATM account object
        ATM account2 = new ATM();
        account2.accountNumber = 98765432101L;
        account2.balance = 20000.0;

        // Operations on Account 1
        System.out.println("----- Account 1 Operations -----");
        account1.deposit(5000);
        account1.withdraw(3000);
        account1.checkBalance();

        // Operations on Account 2
        System.out.println("\n----- Account 2 Operations -----");
        account2.deposit(2000);
        account2.withdraw(7000);
        account2.checkBalance();
    }
}