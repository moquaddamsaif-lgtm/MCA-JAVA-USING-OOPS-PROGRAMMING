
package bank_Applications;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Bank bank = new Bank();

        int choice;

        do {

            System.out.println("\n========== BANKING APPLICATION ==========");
            System.out.println("1. Create Savings Account");
            System.out.println("2. Create Current Account");
            System.out.println("3. Create Loan Account");
            System.out.println("4. Deposit Money");
            System.out.println("5. Withdraw Money");
            System.out.println("6. Transfer Money");
            System.out.println("7. View Account Details");
            System.out.println("8. Mini Statement");
            System.out.println("9. Calculate Loan Interest");
            System.out.println("10. Display All Accounts");
            System.out.println("0. Exit");

            System.out.print("\nEnter your choice: ");

            choice = sc.nextInt();

            try {

                switch (choice) {

                    case 1:

                        System.out.print("Enter Account Number: ");
                        int sNo = sc.nextInt();

                        System.out.print("Enter Holder Name: ");
                        String sName = sc.next();

                        System.out.print("Enter Initial Balance: ");
                        double sBalance = sc.nextDouble();

                        bank.addAccount(
                            new SavingsAccount(sNo, sName, sBalance)
                        );

                        break;

                    case 2:

                        System.out.print("Enter Account Number: ");
                        int cNo = sc.nextInt();

                        System.out.print("Enter Holder Name: ");
                        String cName = sc.next();

                        System.out.print("Enter Initial Balance: ");
                        double cBalance = sc.nextDouble();

                        bank.addAccount(
                            new CurrentAccount(cNo, cName, cBalance)
                        );

                        break;

                    case 3:

                        System.out.print("Enter Account Number: ");
                        int lNo = sc.nextInt();

                        System.out.print("Enter Holder Name: ");
                        String lName = sc.next();

                        System.out.print("Enter Initial Loan Amount: ");
                        double lBalance = sc.nextDouble();

                        bank.addAccount(
                            new LoanAccount(lNo, lName, lBalance)
                        );

                        break;

                    case 4:

                        System.out.print("Enter Account Number: ");
                        int dNo = sc.nextInt();

                        System.out.print("Enter Deposit Amount: ");
                        double dAmount = sc.nextDouble();

                        bank.findAccount(dNo).deposit(dAmount);

                        System.out.println("Deposit Successful!");

                        break;

                    case 5:

                        System.out.print("Enter Account Number: ");
                        int wNo = sc.nextInt();

                        System.out.print("Enter Withdrawal Amount: ");
                        double wAmount = sc.nextDouble();

                        bank.findAccount(wNo).withdraw(wAmount);

                        break;

                    case 6:

                        System.out.print("Enter Sender Account Number: ");
                        int from = sc.nextInt();

                        System.out.print("Enter Receiver Account Number: ");
                        int to = sc.nextInt();

                        System.out.print("Enter Transfer Amount: ");
                        double amount = sc.nextDouble();

                        bank.transferMoney(from, to, amount);

                        break;

                    case 7:

                        System.out.print("Enter Account Number: ");
                        int viewNo = sc.nextInt();

                        bank.findAccount(viewNo).displayAccountDetails();

                        break;

                    case 8:

                        System.out.print("Enter Account Number: ");
                        int mNo = sc.nextInt();

                        bank.findAccount(mNo).showMiniStatement();

                        break;

                    case 9:

                        System.out.print("Enter Loan Account Number: ");
                        int loanNo = sc.nextInt();

                        Account account = bank.findAccount(loanNo);

                        if (account instanceof LoanAccount) {

                            LoanAccount loan = (LoanAccount) account;

                            loan.showLoanDetails();

                        } else {

                            System.out.println("This is not a Loan Account!");
                        }

                        break;

                    case 10:

                        bank.displayAllAccounts();

                        break;

                    case 0:

                        System.out.println("Thank you for using our Banking Application!");

                        break;

                    default:

                        System.out.println("Invalid Choice!");
                }

            } catch (IllegalArgumentException e) {

                System.out.println("Error: " + e.getMessage());

            } catch (Exception e) {

                System.out.println("Something went wrong: " + e.getMessage());

            }

        } while (choice != 0);

        sc.close();
    }
}
