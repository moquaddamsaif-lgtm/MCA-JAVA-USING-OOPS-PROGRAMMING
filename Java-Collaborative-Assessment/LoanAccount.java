
package bank_Applications;

public class LoanAccount extends Account {

    private double interestRate = 10.0;

    // Constructor
    public LoanAccount(int accountNumber, String holderName, double balance) {

        super(accountNumber, holderName, balance);
    }

    // Getter
    public double getInterestRate() {
        return interestRate;
    }

    // Borrow Loan
    @Override
    public void withdraw(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid loan amount");
        }

        addBalance(amount);

        addTransaction("Loan Taken: " + amount);

        System.out.println("Loan amount added successfully!");
    }

    // Loan Repayment
    @Override
    public void deposit(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid repayment amount");
        }

        if (amount > getBalance()) {
            throw new IllegalArgumentException("Repayment exceeds outstanding loan");
        }

        deductBalance(amount);

        addTransaction("Loan Repaid: " + amount);

        System.out.println("Loan repayment successful!");
    }

    // Interest Calculation
    public double calculateInterest() {

        return getBalance() * interestRate / 100;
    }

    public void showLoanDetails() {

        System.out.println("Outstanding Loan: " + getBalance());
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Annual Interest: " + calculateInterest());
    }
}
