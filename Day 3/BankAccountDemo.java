import java.util.*;

class BankAccount {

    private String name, accNo, accType;
    private double balance;

    BankAccount(String name, String accNo, String accType, double balance) {
        this.name = name;
        this.accNo = accNo;
        this.accType = accType;

        if(balance >= 0) {
            this.balance = balance;
        }
        else {
            this.balance = 0;
        }
    }

    public String getName() {
        return name;
    }

    public String getAccNo() {
        return accNo;
    }

    public String getAccType() {
        return accType;
    }

    public double getBalance() {
        return balance;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void deposit(double amount) {
        if(amount > 0) {
            balance = balance + amount;
            System.out.println("Amount deposited successfully");
        }
        else {
            System.out.println("Invalid amount");
        }
    }

    public void withdraw(double amount) {
        if(amount <= 0) {
            System.out.println("Invalid amount");
        }
        else if(amount > balance) {
            System.out.println("Insufficient balance");
        }
        else {
            balance = balance - amount;
            System.out.println("Amount withdrawn successfully");
        }
    }

    public void display() {
        System.out.println("\nAccount Holder: " + name);
        System.out.println("Account Number: " + accNo);
        System.out.println("Account Type: " + accType);
        System.out.println("Balance: " + balance);
    }
}

public class BankAccountDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String name, accNo, accType;
        double balance, amount;
        int choice;

        System.out.print("Enter Account Holder Name: ");
        name = sc.nextLine();

        System.out.print("Enter Account Number: ");
        accNo = sc.nextLine();

        System.out.print("Enter Account Type: ");
        accType = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        balance = sc.nextDouble();

        BankAccount b = new BankAccount(name, accNo, accType, balance);

        do {
            System.out.println("\n1. Display Account Details");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch(choice) {

                case 1:
                    b.display();
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: ");
                    amount = sc.nextDouble();
                    b.deposit(amount);
                    System.out.println("Balance: " + b.getBalance());
                    break;

                case 3:
                    System.out.print("Enter amount to withdraw: ");
                    amount = sc.nextDouble();
                    b.withdraw(amount);
                    System.out.println("Balance: " + b.getBalance());
                    break;

                case 4:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while(choice != 4);

        sc.close();
    }
}
