// TASK-8: Mini Assignment - Banking Application
// Withdraw amount with insufficient balance exception handling

import java.util.Scanner;

// Custom exception for insufficient balance
class InsufficientBalanceException extends Exception {
    private double shortfall;

    public InsufficientBalanceException(String msg, double shortfall) {
        super(msg);
        this.shortfall = shortfall;
    }

    public double getShortfall() {
        return shortfall;
    }
}

// Bank Account class
class BankAccount {
    private String accountHolder;
    private double balance;

    public BankAccount(String accountHolder, double initialBalance) {
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
    }

    public void deposit(double amount) throws IllegalArgumentException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than zero.");
        }
        balance += amount;
        System.out.println("✅ Deposited: ₹" + amount);
        System.out.println("   Updated Balance: ₹" + balance);
    }

    public void withdraw(double amount) throws InsufficientBalanceException, IllegalArgumentException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
        }
        if (amount > balance) {
            double shortfall = amount - balance;
            throw new InsufficientBalanceException(
                "Insufficient balance! You need ₹" + shortfall + " more to complete this transaction.", shortfall
            );
        }
        balance -= amount;
        System.out.println("✅ Withdrawn : ₹" + amount);
        System.out.println("   Remaining Balance: ₹" + balance);
    }

    public void displayBalance() {
        System.out.println("   Account Holder : " + accountHolder);
        System.out.println("   Current Balance: ₹" + balance);
    }

    public String getAccountHolder() {
        return accountHolder;
    }
}

// Main Banking Application
public class BankingApplication {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("============================================");
        System.out.println("       Welcome to Simple Banking App        ");
        System.out.println("============================================");

        // Create account with initial balance
        BankAccount account = new BankAccount("Ravi Kumar", 50000);
        System.out.println("\n📋 Account Created:");
        account.displayBalance();

        boolean running = true;
        while (running) {
            System.out.println("\n--------------------------------------------");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        System.out.print("Enter deposit amount: ₹");
                        double depositAmt = Double.parseDouble(scanner.nextLine());
                        account.deposit(depositAmt);
                        break;

                    case 2:
                        System.out.print("Enter withdrawal amount: ₹");
                        double withdrawAmt = Double.parseDouble(scanner.nextLine());
                        try {
                            account.withdraw(withdrawAmt);
                        } catch (InsufficientBalanceException e) {
                            System.out.println("❌ Transaction Failed: " + e.getMessage());
                            System.out.println("   Shortfall Amount : ₹" + e.getShortfall());
                        }
                        break;

                    case 3:
                        System.out.println("\n📋 Account Details:");
                        account.displayBalance();
                        break;

                    case 4:
                        running = false;
                        System.out.println("\nThank you for banking with us. Goodbye!");
                        break;

                    default:
                        System.out.println("❌ Invalid option. Please choose 1-4.");
                }

            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input! Please enter a valid number.");
            } catch (IllegalArgumentException e) {
                System.out.println("❌ Error: " + e.getMessage());
            }
        }

        scanner.close();
    }
}
