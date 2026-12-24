import java.util.*;

public class Calculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;
        int num1, num2, result;

        do {
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            if (choice >= 1 && choice <= 4) {
                System.out.print("Enter first number: ");
                num1 = sc.nextInt();

                System.out.print("Enter second number: ");
                num2 = sc.nextInt();

                switch (choice) {
                    case 1:
                        result = num1 + num2;
                        System.out.println("Result: " + result);
                        break;

                    case 2:
                        result = num1 - num2;
                        System.out.println("Result: " + result);
                        break;

                    case 3:
                        result = num1 * num2;
                        System.out.println("Result: " + result);
                        break;

                    case 4:
                        if (num2 == 0) {
                            System.out.println("Cannot divide by zero!");
                        } else {
                            result = num1 / num2;
                            System.out.println("Result: " + result);
                        }
                        break;
                }
            } else if (choice == 5) {
                System.out.println("Exiting Program");
            } else {
                System.out.println("Invalid choice!");
            }

        } while (choice != 5);
        sc.close();
    }
}
