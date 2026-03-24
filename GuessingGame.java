
import java.util.*;

public class GuessingGame {

    public String playerName;
    public int secretNumber;
    public int attempts;
    public final int MAX_ATTEMPTS = 10;
    public final int MIN = 1;
    public final int MAX = 100;

    Scanner scanner = new Scanner(System.in);
    Random random = new Random();
    
    public void displayWelcome() {
        System.out.println("========================================");
        System.out.println("    WELCOME TO THE GUESSING GAME!");
        System.out.println("========================================");
        System.out.println("Hello, " + playerName + "!");
        System.out.println("\nI'm thinking of a number between 1 and 100.");
        System.out.println("You have 10 attempts to guess it.");
        System.out.println("I'll give you a hint after each guess.");
        System.out.println("\nLet's begin!");
        System.out.println("========================================");
    }
    
    public int generateSecretNumber() {
        return random.nextInt(MAX - MIN + 1) + MIN;
    }
    
    public int getUserGuess() {
        int guess;

        while (true) {
            System.out.print("Enter your guess (1-100): ");
            guess = scanner.nextInt();

            if (guess >= MIN && guess <= MAX) {
                break;
            } else {
                System.out.println("Invalid! Please enter a number between 1 and 100.");
            }
        }

        return guess;
    }
    
    public boolean giveHint(int guess) {
        if (guess < secretNumber) {
            System.out.println("Too low! Try a higher number.");
            return false;
        } else if (guess > secretNumber) {
            System.out.println("Too high! Try a lower number.");
            return false;
        } else {
            return true;
        }
    }
    
    public void playGame() {
        attempts = 0;
        secretNumber = generateSecretNumber();
        boolean guessedCorrectly = false;

        while (attempts < MAX_ATTEMPTS) {
            attempts++;
            System.out.println("\n--- Attempt #" + attempts + " ---");

            int guess = getUserGuess();

            if (giveHint(guess)) {
                System.out.println("\nCongratulations " + playerName + "!");
                System.out.println("You guessed the number " + secretNumber + " in " + attempts + " attempts!");
                guessedCorrectly = true;
                break;
            }
        }

        if (!guessedCorrectly) {
            System.out.println("\nGAME OVER!");
            System.out.println("You've used all 10 attempts.");
            System.out.println("The secret number was " + secretNumber + ".");
            System.out.println("Better luck next time, " + playerName + "!");
        }

        displayStats();
    }

    
    public void displayStats() {
        String rating;

        if (attempts == 1) {
            rating = "Perfect!";
        } else if (attempts <= 3) {
            rating = "Excellent!";
        } else if (attempts <= 6) {
            rating = "Good job!";
        } else if (attempts <= 10) {
            rating = "Nice try!";
        } else {
            rating = "Better luck next time!";
        }

        System.out.println("\n========================================");
        System.out.println("            GAME STATISTICS");
        System.out.println("========================================");
        System.out.println("Player: " + playerName);
        System.out.println("Secret Number: " + secretNumber);
        System.out.println("Attempts Used: " + attempts);
        System.out.println("Rating: " + rating);
        System.out.println("========================================");
    }
    
    public boolean askPlayAgain() {
        System.out.print("\nWould you like to play again, " + playerName + "? (Y/N): ");
        char choice = scanner.next().toLowerCase().charAt(0);
        return choice == 'y';
    }
    
    public void startGame() {
        System.out.println("========================================");
        System.out.println("    WELCOME TO THE GUESSING GAME!");
        System.out.println("========================================");

        System.out.print("Enter your name: ");
        playerName = scanner.nextLine();

        boolean playAgain;

        do {
            displayWelcome();
            playGame();
            playAgain = askPlayAgain();
        } while (playAgain);

        System.out.println("\n========================================");
        System.out.println("Thanks for playing, " + playerName + "!");
        System.out.println("See you next time!");
        System.out.println("========================================");
    }
    
    public static void main(String[] args) {
        GuessingGame game = new GuessingGame();
        game.startGame();
    }
}