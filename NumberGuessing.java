
import java.util.Random;
import java.util.Scanner;

public class NumberGuessing {

    public int play(Scanner sc) {

        Random random = new Random();

        int range = DifficultyLevel.current().getNumberRange();
        int attempts = DifficultyLevel.current().getNumberAttempts();
        int number = random.nextInt(range) + 1;
        boolean guessed = false;

        System.out.println("\n================================");
        System.out.println("       NUMBER GUESSING GAME");
        System.out.println("================================");

        System.out.println("Guess a number between 1 and " + range + ".");
        System.out.println("You have " + attempts + " attempts.");

        for (int i = 1; i <= attempts; i++) {

            System.out.print("\nAttempt " + i + ": ");

            try {
                int guess = Integer.parseInt(sc.nextLine().trim());

                if (guess < 1 || guess > range) {
                    System.out.println("Enter a number between 1 and " + range + ".");
                    i--;
                    continue;
                }

                if (guess == number) {
                    System.out.println("Excellent! You guessed correctly!");
                    guessed = true;
                    break;
                } else if (guess < number) {
                    System.out.println("Too low! Try a higher number.");
                } else {
                    System.out.println("Too high! Try a lower number.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                i--;
            }
        }

        if (!guessed) {
            System.out.println("\nGame Over!");
            System.out.println("The correct number was: " + number);
        }
        return guessed ? 10 : 0;
    }
}
