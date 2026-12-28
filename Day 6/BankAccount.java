
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.io.IOException;

public class BankAccount {

    private int accountNumber;
    private double balance;

    private Path filePath = Path.of("audit.txt");

    public BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;

        System.out.println("Account Created Successfully!");
        logTransaction("Account Created: " + accountNumber);
    }

    public void deposit(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid deposit amount!");
            return;
        }

        balance = balance + amount;

        System.out.println("Deposited: " + amount);
        System.out.println("Current Balance: " + balance);

        logTransaction("Deposited: " + amount);
    }

    public void withdraw(double amount)
            throws InsufficientBalanceException {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Withdrawal amount must be positive!"
            );
        }

        if (amount > balance) {
            logTransaction("Failed Withdrawal: " + amount);

            throw new InsufficientBalanceException(
                "Insufficient Balance!"
            );
        }

        balance = balance - amount;

        System.out.println("Withdrawn: " + amount);
        System.out.println("Current Balance: " + balance);

        logTransaction("Withdrawn: " + amount);
    }

    public void logTransaction(String message) {

        try {
            Files.writeString(
                filePath,
                message + System.lineSeparator(),
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND
            );

        } catch (IOException e) {
            System.out.println("Error writing audit file: " + e.getMessage());
        }
    }

    public double getBalance() {
        return balance;
    }
}