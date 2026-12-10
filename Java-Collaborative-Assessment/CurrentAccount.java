
package bank_Applications;

public class CurrentAccount extends Account {

    private double overdraftLimit = 5000;

    // Constructor
    public CurrentAccount(int accountNumber, String holderName, double balance) {

        super(accountNumber, holderName, balance);
    }

    // Getter
    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    // Withdraw Method
    @Override
    public void withdraw(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid withdrawal amount");
        }

        if (getBalance() - amount < -overdraftLimit) {
            throw new IllegalArgumentException("Overdraft limit exceeded");
        }

        deductBalance(amount);

        addTransaction("Withdrawn: " + amount);

        System.out.println("Withdrawal successful!");
    }
}
