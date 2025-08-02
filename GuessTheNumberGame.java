import java.util.Random;
import java.util.Scanner;

public class GuessTheNumberGame {

    public static void main(String[] args) {
        final int LOWER_BOUND = 1;
        final int UPPER_BOUND = 100;
        final int MAX_ATTEMPTS = 7;

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int totalRounds = 0;
        int roundsWon = 0;

        System.out.println("🎮 Welcome to the Guess the Number Game!");

        boolean playAgain = true;

        while (playAgain) {
            int targetNumber = random.nextInt(UPPER_BOUND - LOWER_BOUND + 1) + LOWER_BOUND;
            int attemptsLeft = MAX_ATTEMPTS;
            boolean guessedCorrectly = false;

            totalRounds++;
            System.out.println("\n🔄 Round " + totalRounds + " begins!");
            System.out.println("Guess the number between " + LOWER_BOUND + " and " + UPPER_BOUND + ".");
            System.out.println("You have " + MAX_ATTEMPTS + " attempts.");

            while (attemptsLeft > 0) {
                System.out.print("Enter your guess: ");
                int guess;

                // Validate input
                if (!scanner.hasNextInt()) {
                    System.out.println("❌ Invalid input. Please enter a number.");
                    scanner.next(); // discard invalid input
                    continue;
                }

                guess = scanner.nextInt();

                if (guess < LOWER_BOUND || guess > UPPER_BOUND) {
                    System.out.println("❌ Out of bounds! Guess a number between " + LOWER_BOUND + " and " + UPPER_BOUND + ".");
                    continue;
                }

                attemptsLeft--;

                if (guess == targetNumber) {
                    System.out.println("✅ Correct! You guessed it in " + (MAX_ATTEMPTS - attemptsLeft) + " attempts.");
                    guessedCorrectly = true;
                    roundsWon++;
                    break;
                } else if (guess < targetNumber) {
                    System.out.println("🔼 Too low! Attempts left: " + attemptsLeft);
                } else {
                    System.out.println("🔽 Too high! Attempts left: " + attemptsLeft);
                }
            }

            if (!guessedCorrectly) {
                System.out.println("❌ You've run out of attempts! The number was: " + targetNumber);
            }

            // Ask to play again
            scanner.nextLine(); // clear buffer
            System.out.print("Do you want to play another round? (yes/no): ");
            String answer = scanner.nextLine().trim().toLowerCase();
            playAgain = answer.equals("yes") || answer.equals("y");
        }

        // Final Score
        System.out.println("\n🏁 Game Over!");
        System.out.println("Total Rounds Played: " + totalRounds);
        System.out.println("Rounds Won: " + roundsWon);
        System.out.println("Thanks for playing! 🎉");

        scanner.close();
    }
}
