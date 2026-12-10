
package bank_Applications;

public class SavingsAccount extends Account {

    private double minimumBalance = 1000;

    // Constructor
    public SavingsAccount(int accountNumber, String holderName, double balance) {

        super(accountNumber, holderName, balance);

        if (balance < minimumBalance) {
            throw new IllegalArgumentException("Minimum balance should be 1000");
        }
    }

    // Getter
    public double getMinimumBalance() {
        return minimumBalance;
    }

    // Withdraw Method
    @Override
    public void withdraw(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid withdrawal amount");
        }

        if (getBalance() - amount < minimumBalance) {
            throw new IllegalArgumentException("Minimum balance must be maintained");
        }

        deductBalance(amount);

        addTransaction("Withdrawn: " + amount);

        System.out.println("Withdrawal successful!");
    }
}
