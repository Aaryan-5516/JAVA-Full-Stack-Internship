import java.util.*;

public class GuessGame{

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        int score = 0;
        char choice;
        do {
            int number = random.nextInt(100) + 1;
            int guess;
            int attempts = 5;
            boolean won = false;

            System.out.println("Guess a number between 1 and 100");
            System.out.println("You have 5 attempts.");

            while (attempts > 0) {

                System.out.print("Enter your guess: ");
                guess = sc.nextInt();

                if (guess == number) {
                    System.out.println("Correct! You won!");
                    score += attempts;
                    won = true;
                    break;
                }
                else if (guess > number) {
                    System.out.println("Too high!");
                }
                else {
                    System.out.println("Too low!");
                }

                attempts--;
                System.out.println("Attempts remaining: " + attempts);
            }

            if (!won) {
                System.out.println("Game Over!");
                System.out.println("Correct number was: " + number);
            }

            System.out.println("Your score: " + score);

            System.out.print("Do you want to play again? (Y/N): ");
            choice = sc.next().charAt(0);

        } while (choice == 'Y' || choice == 'y');

        System.out.println("Final Score: " + score);
        System.out.println("Thanks for playing!");
        sc.close();
    }
}
