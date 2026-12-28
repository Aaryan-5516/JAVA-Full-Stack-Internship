
public class Main {

    public static void main(String[] args) {

        BankAccount account = new BankAccount(101, 5000);

        System.out.println("Account Number: 101");
        System.out.println("Initial Balance: " + account.getBalance());

        System.out.println();

        account.deposit(2000);

        System.out.println();

        try {

            account.withdraw(1000);

            System.out.println();

            account.withdraw(8000);

        } catch (InsufficientBalanceException e) {

            System.out.println(e.getMessage());
            System.out.println("Withdrawal failed.");

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());

        } finally {

            System.out.println();
            System.out.println("Transaction process completed.");
        }
    }
}