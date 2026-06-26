import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    static Scanner scanner = new Scanner(System.in);
    static Random random = new Random();

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════╗");
        System.out.println("║     NUMBER GUESSING GAME 🎯      ║");
        System.out.println("╚══════════════════════════════════╝");

        int totalScore = 0;
        int roundsWon = 0;
        int roundNumber = 1;

        while (true) {
            System.out.println("\n--- Round " + roundNumber + " ---");
            int result = playRound();
            if (result > 0) {
                roundsWon++;
                totalScore += result;
                System.out.println("✅ Points earned this round: " + result);
            } else {
                System.out.println("❌ No points this round.");
            }

            System.out.println("\nPlay again? (yes/no): ");
            String choice = scanner.next().trim().toLowerCase();
            if (!choice.equals("yes")) {
                break;
            }
            roundNumber++;
        }

        System.out.println("\n╔══════════════════════════════════╗");
        System.out.println("║           GAME OVER!             ║");
        System.out.println("╠══════════════════════════════════╣");
        System.out.println("║  Rounds Played  : " + roundNumber + "              ║");
        System.out.println("║  Rounds Won     : " + roundsWon + "              ║");
        System.out.println("║  Total Score    : " + totalScore + "           ║");
        System.out.println("╚══════════════════════════════════╝");
        System.out.println("Thanks for playing! 👋");
    }

    static int playRound() {
        int numberToGuess = random.nextInt(100) + 1;
        int maxAttempts = 7;
        int attemptsLeft = maxAttempts;

        System.out.println("I'm thinking of a number between 1 and 100.");
        System.out.println("You have " + maxAttempts + " attempts. Good luck!");

        while (attemptsLeft > 0) {
            System.out.print("\nAttempts left: " + attemptsLeft + " → Enter your guess: ");
            int guess;

            try {
                guess = Integer.parseInt(scanner.next().trim());
            } catch (NumberFormatException e) {
                System.out.println("⚠️  Please enter a valid number!");
                continue;
            }

            if (guess < 1 || guess > 100) {
                System.out.println("⚠️  Please guess between 1 and 100!");
                continue;
            }

            attemptsLeft--;

            if (guess == numberToGuess) {
                System.out.println("🎉 Correct! The number was " + numberToGuess + "!");
                int score = (attemptsLeft + 1) * 10;
                return score;
            } else if (guess < numberToGuess) {
                System.out.println("📈 Too Low!");
            } else {
                System.out.println("📉 Too High!");
            }
        }

        System.out.println("💀 Out of attempts! The number was " + numberToGuess + ".");
        return 0;
    }
}