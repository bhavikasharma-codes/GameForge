
import java.util.Scanner;

public class Hangman {

    public int play(Scanner sc) {

        String[] words = DifficultyLevel.current() == DifficultyLevel.EASY
            ? new String[]{"JAVA", "GAME", "CODE"}
            : DifficultyLevel.current() == DifficultyLevel.MEDIUM
                ? new String[]{"COMPUTER", "GAMING", "PROGRAM", "KEYBOARD"}
                : new String[]{"SYNCHRONIZATION", "POLYMORPHISM", "ENCAPSULATION", "CONCURRENCY"};

        String word = words[(int)(Math.random() * words.length)];

        char[] guessedWord = new char[word.length()];

        for (int i = 0; i < guessedWord.length; i++) {
            guessedWord[i] = '_';
        }

        int attempts = DifficultyLevel.current() == DifficultyLevel.EASY ? 8 : DifficultyLevel.current() == DifficultyLevel.MEDIUM ? 6 : 4;
        boolean won = false;
        int score = 0;

        System.out.println("\n===== HANGMAN GAME =====");
        System.out.println("Guess the hidden word!");
        System.out.println("You have 6 incorrect attempts.");

        while (attempts > 0) {

            System.out.print("\nWord: ");

            for (char c : guessedWord) {
                System.out.print(c + " ");
            }

            System.out.println("\nAttempts remaining: " + attempts);
            System.out.print("Enter a letter: ");

            String input = sc.nextLine().trim().toUpperCase();

            if (input.length() != 1 ||
                !Character.isLetter(input.charAt(0))) {

                System.out.println("Please enter a single letter.");
                continue;
            }

            char guess = input.charAt(0);
            boolean found = false;

            for (int i = 0; i < word.length(); i++) {

                if (word.charAt(i) == guess &&
                    guessedWord[i] == '_') {

                    guessedWord[i] = guess;
                    found = true;
                }
            }

            if (found) {
                System.out.println("Correct guess!");
            } else {
                System.out.println("Incorrect guess!");
                attempts--;
            }

            won = true;

            for (char c : guessedWord) {
                if (c == '_') {
                    won = false;
                    break;
                }
            }

            if (won) {
                break;
            }
        }

        // Final result
        if (won) {
            System.out.println("\nCongratulations! You guessed: " + word);
            score = 10;
        } else {
            System.out.println("\nGame Over!");
            System.out.println("The correct word was: " + word);
        }

        // Scoreboard
        System.out.println("\n" + ConsoleColors.paint(ConsoleColors.CYAN, "===== HANGMAN SCOREBOARD ====="));
        System.out.println(ConsoleColors.paint(ConsoleColors.GREEN, "Your Score: " + score));
        System.out.println("Maximum Score: 10");

        return score;
    }
}
