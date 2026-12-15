import java.util.Scanner;
import java.util.Random;

public class GuessTheSecretNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        String playAgain;

        System.out.println("Welcome to the Number Guessing Game!");

        do {
            int secretNumber = random.nextInt(100) + 1;
            int guess = 0;
            int attempts = 0;

            System.out.println("I have chosen a number between 1 and 100. Try to guess it!");

            while (guess != secretNumber) {
                System.out.print("Enter your guess: ");

                try {
                    guess = sc.nextInt();
                    attempts++;

                    if (guess < 1 || guess > 100) {
                        System.out.println("Please enter a number between 1 and 100.");
                        continue;
                    }

                    if (guess < secretNumber) {
                        System.out.println("Too Low! Try again.");
                    } else if (guess > secretNumber) {
                        System.out.println("Too High! Try again.");
                    } else {
                        System.out.println("Correct! You guessed it in " + attempts + " attempts.");
                    }
                } catch (java.util.InputMismatchException e) {
                    System.out.println("Invalid input! Please enter an integer.");
                    sc.next();
                }
            }

            System.out.print("Do you want to play again? (yes/no): ");
            playAgain = sc.next();
        } while (playAgain.equalsIgnoreCase("yes"));

        System.out.println("Thanks for playing!");
        sc.close();
    }
}
