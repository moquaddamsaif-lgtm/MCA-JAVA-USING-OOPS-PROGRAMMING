
package bank_Applications;

import java.util.ArrayList;

public class Bank {

    private ArrayList<Account> accounts;

    // Constructor
    public Bank() {
        accounts = new ArrayList<>();
    }

    // Add Account
    public void addAccount(Account account) {

        for (Account acc : accounts) {

            if (acc.getAccountNumber() == account.getAccountNumber()) {
                throw new IllegalArgumentException("Account already exists");
            }
        }

        accounts.add(account);

        System.out.println("Account created successfully!");
    }

    // Search Account
    public Account findAccount(int accountNumber) {

        for (Account acc : accounts) {

            if (acc.getAccountNumber() == accountNumber) {
                return acc;
            }
        }

        throw new IllegalArgumentException("Account not found");
    }

    // Transfer Money
    public void transferMoney(int fromAccount, int toAccount, double amount) {

        if (fromAccount == toAccount) {
            throw new IllegalArgumentException("Cannot transfer to the same account");
        }

        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid transfer amount");
        }

        Account sender = findAccount(fromAccount);
        Account receiver = findAccount(toAccount);

        sender.withdraw(amount);
        receiver.deposit(amount);

        System.out.println("Money transferred successfully!");
    }

    // Display All Accounts
    public void displayAllAccounts() {

        if (accounts.isEmpty()) {
            System.out.println("No accounts available");
            return;
        }

        for (Account acc : accounts) {

            System.out.println("--------------------");

            acc.displayAccountDetails();
        }
    }
}
