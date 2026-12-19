
import java.util.Scanner;
import java.util.Random;

public class SnakeGame {

    public int play(Scanner sc) {

        int size = 8;

        int snakeRow = 4;
        int snakeCol = 4;

        Random random = new Random();

        int foodRow = random.nextInt(size);
        int foodCol = random.nextInt(size);

        int score = 0;

        System.out.println("\n===== SNAKE GAME =====");
        System.out.println("W = Up, S = Down, A = Left, D = Right");
        System.out.println("Collect food (*) to increase your score.");
        System.out.println("Enter Q to quit.");

        while (true) {

            System.out.println();

            for (int i = 0; i < size; i++) {

                for (int j = 0; j < size; j++) {

                    if (i == snakeRow && j == snakeCol) {
                        System.out.print("S ");
                    } else if (i == foodRow && j == foodCol) {
                        System.out.print("* ");
                    } else {
                        System.out.print(". ");
                    }
                }

                System.out.println();
            }

            System.out.println("Score: " + score);
            System.out.print("Enter direction: ");

            String input = sc.nextLine().trim().toUpperCase();

            if (input.equals("Q")) {
                break;
            }

            int newRow = snakeRow;
            int newCol = snakeCol;

            switch (input) {

                case "W": newRow--; break;
                case "S": newRow++; break;
                case "A": newCol--; break;
                case "D": newCol++; break;

                default:
                    System.out.println("Invalid direction!");
                    continue;
            }

            if (newRow < 0 || newRow >= size ||
                newCol < 0 || newCol >= size) {

                System.out.println("Game Over! You hit the wall.");
                break;
            }

            snakeRow = newRow;
            snakeCol = newCol;

            if (snakeRow == foodRow && snakeCol == foodCol) {

                score += 10;

                System.out.println("Food collected! +10 points");

                foodRow = random.nextInt(size);
                foodCol = random.nextInt(size);
            }
        }

                System.out.println("\n===== SNAKE GAME RESULT =====");
                System.out.println(ConsoleColors.paint(ConsoleColors.GREEN, "Final Score: " + score));
                System.out.println("Thanks for playing!");

                System.out.println("\n" + ConsoleColors.paint(ConsoleColors.CYAN, "===== SNAKE GAME SCOREBOARD ====="));
                System.out.println(ConsoleColors.paint(ConsoleColors.GREEN, "Your Score: " + score));
                System.out.println("Points per food: 10");

                return score;
    }
}
