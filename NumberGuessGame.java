import java.util.Random;
import java.util.Scanner;

public class NumberGuessGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        boolean playAgain = true;
        int round = 0;
        int totalScore = 0;

        System.out.println("Welcome to the Number Guessing Game!");

        while (playAgain) {
            int targetNumber = random.nextInt(100) + 1; // 1 to 100
            int attemptsLeft = 5;
            boolean guessedCorrectly = false;
            round++;

            System.out.println("\nRound " + round + " - Guess the number between 1 and 100!");
            
            while (attemptsLeft > 0) {
                System.out.print("Enter your guess: ");
                int guess;

                // Input validation
                if (!scanner.hasNextInt()) {
                    System.out.println("Invalid input. Please enter a number.");
                    scanner.next(); // discard invalid input
                    continue;
                }

                guess = scanner.nextInt();

                if (guess < 1 || guess > 100) {
                    System.out.println("Your guess is out of range. Try again.");
                    continue;
                }

                if (guess == targetNumber) {
                    System.out.println("Correct! You guessed the number!");
                    guessedCorrectly = true;
                    totalScore += attemptsLeft * 10; // More attempts left = higher score
                    break;
                } else if (guess < targetNumber) {
                    System.out.println("Too low!");
                } else {
                    System.out.println("Too high!");
                }

                attemptsLeft--;
                System.out.println("Attempts left: " + attemptsLeft);
            }

            if (!guessedCorrectly) {
                System.out.println("Out of attempts! The correct number was: " + targetNumber);
            }

            // Ask to play again
            System.out.print("\nDo you want to play another round? (yes/no): ");
            scanner.nextLine(); // consume leftover newline
            String response = scanner.nextLine().trim().toLowerCase();

            if (!response.equals("yes") && !response.equals("y")) {
                playAgain = false;
            }
        }

        System.out.println("\nGame Over! You played " + round + " rounds.");
        System.out.println("Your final score: " + totalScore);
        scanner.close();
    }
}
