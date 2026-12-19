
import java.util.Random;
import java.util.Scanner;

public class RockPaperScissors {

    public int play(Scanner sc) {

        Random random = new Random();

        String[] choices = {"Rock", "Paper", "Scissors"};

        int playerScore = 0;
        int computerScore = 0;

        System.out.println("\n===== ROCK PAPER SCISSORS =====");
        System.out.println("First to 3 points wins!");

        while (playerScore < 3 && computerScore < 3) {

            System.out.println("\n1. Rock");
            System.out.println("2. Paper");
            System.out.println("3. Scissors");

            System.out.print("Enter your choice: ");

            int choice;

            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number!");
                continue;
            }

            if (choice < 1 || choice > 3) {
                System.out.println("Invalid choice!");
                continue;
            }

            int computer = random.nextInt(3) + 1;

            System.out.println("You chose: " + choices[choice - 1]);
            System.out.println("Computer chose: " + choices[computer - 1]);

            if (choice == computer) {
                System.out.println("It's a draw!");
            } else if (
                (choice == 1 && computer == 3) ||
                (choice == 2 && computer == 1) ||
                (choice == 3 && computer == 2)
            ) {
                System.out.println("You win this round!");
                playerScore++;
            } else {
                System.out.println("Computer wins this round!");
                computerScore++;
            }

            System.out.println("Your Score: " + playerScore);
            System.out.println("Computer Score: " + computerScore);
        }

        System.out.println("\n===== FINAL RESULT =====");

        if (playerScore == 3) {
            System.out.println("Congratulations! You won!");
        } else {
            System.out.println("Computer won the game!");
        }

        return playerScore;
    }
}
