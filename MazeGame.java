import java.util.Scanner;

public class MazeGame {

    public int play(Scanner sc) {

        char[][] maze = {
            {'S', '.', '#', '.', '.'},
            {'#', '.', '#', '.', '#'},
            {'.', '.', '.', '.', '.'},
            {'.', '#', '#', '#', '.'},
            {'.', '.', '.', '#', 'E'}
        };

        int row = 0;
        int col = 0;
        int score = 0;

        System.out.println("\n===== MAZE GAME =====");
        System.out.println("Reach E from S.");
        System.out.println("W = Up, S = Down, A = Left, D = Right");

        while (true) {

            displayMaze(maze, row, col);

            if (row == 4 && col == 4) {
                System.out.println("\nCongratulations! You escaped the maze!");
                score = 10;
                break;
            }

            System.out.print("\nEnter your move (W/A/S/D): ");
            String input = sc.nextLine().trim().toUpperCase();

            if (input.length() != 1) {
                System.out.println("Enter only one direction.");
                continue;
            }

            int newRow = row;
            int newCol = col;

            switch (input.charAt(0)) {

                case 'W': newRow--; break;
                case 'S': newRow++; break;
                case 'A': newCol--; break;
                case 'D': newCol++; break;

                default:
                    System.out.println("Invalid direction!");
                    continue;
            }

            if (newRow < 0 || newRow >= 5 ||
                newCol < 0 || newCol >= 5 ||
                maze[newRow][newCol] == '#') {

                System.out.println("You cannot move there!");
                continue;
            }

            row = newRow;
            col = newCol;
        }

        System.out.println("\n" + ConsoleColors.paint(ConsoleColors.CYAN, "===== MAZE GAME SCOREBOARD ====="));
        System.out.println(ConsoleColors.paint(ConsoleColors.GREEN, "Your Score: " + score));
        System.out.println("Maximum Score: 10");

        return score;
    }

    private void displayMaze(char[][] maze, int playerRow, int playerCol) {

        System.out.println();

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {

                if (i == playerRow && j == playerCol) {
                    System.out.print("P ");
                } else {
                    System.out.print(maze[i][j] + " ");
                }
            }

            System.out.println();
        }
    }
}
