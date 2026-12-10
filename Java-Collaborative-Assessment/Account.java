package bank_Applications;

import java.util.ArrayList;

public abstract class Account {

    private int accountNumber;
    private String holderName;
    private double balance;

    private ArrayList<String> transactions;

    // Constructor
    public Account(int accountNumber, String holderName, double balance) {

        if (accountNumber <= 0 || holderName == null || holderName.trim().isEmpty() || balance < 0) {
            throw new IllegalArgumentException("Invalid account details");
        }

        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;

        transactions = new ArrayList<>();
        transactions.add("Account created with balance: " + balance);
    }

    // Getters
    public int getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    // Deposit
    public void deposit(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than zero");
        }

        balance += amount;
        transactions.add("Deposited: " + amount);
    }

    // Protected method for subclasses
    protected void deductBalance(double amount) {

        balance -= amount;
    }

    protected void addTransaction(String message) {
        transactions.add(message);
    }

    protected void addBalance(double amount) {
    	balance += amount;
    }	


    // Abstract withdrawal method
    public abstract void withdraw(double amount);

    // Mini Statement
    public void showMiniStatement() {

        System.out.println("\n--- MINI STATEMENT ---");

        for (String transaction : transactions) {
            System.out.println(transaction);
        }

        System.out.println("Current Balance: " + balance);
    }

    // Account Details
    public void displayAccountDetails() {

        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }
}



