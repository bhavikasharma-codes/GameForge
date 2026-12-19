
import java.util.Scanner;

public class TicTacToe {

    public int play(Scanner sc) {

        char[][] board = {
            {'1', '2', '3'},
            {'4', '5', '6'},
            {'7', '8', '9'}
        };

        char currentPlayer = 'X';
        int moves = 0;
        int score = 0;
        boolean gameOver = false;
        char winner = ' ';

        System.out.println(ConsoleColors.paint(ConsoleColors.CYAN, "\n===== TIC TAC TOE ====="));
        ConsoleColors.prompt("Enter Player 1 name (X): ");
        String player1 = sc.nextLine().trim();
        if (player1.isEmpty()) player1 = "Player 1";

        ConsoleColors.prompt("Enter Player 2 name (O): ");
        String player2 = sc.nextLine().trim();
        if (player2.isEmpty()) player2 = "Player 2";

        System.out.println(ConsoleColors.paint(ConsoleColors.BLUE, "\n" + player1 + " = X"));
        System.out.println(ConsoleColors.paint(ConsoleColors.YELLOW, player2 + " = O"));

        while (!gameOver && moves < 9) {

            displayBoard(board);

            System.out.print("\nPlayer " + currentPlayer +
                             ", enter position (1-9): ");

            int position;

            try {
                position = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                ConsoleColors.error("Enter a valid number!");
                continue;
            }

            if (position < 1 || position > 9) {
                ConsoleColors.error("Choose a position between 1 and 9.");
                continue;
            }

            int row = (position - 1) / 3;
            int col = (position - 1) % 3;

            if (board[row][col] == 'X' || board[row][col] == 'O') {
                ConsoleColors.error("Position already occupied!");
                continue;
            }

            board[row][col] = currentPlayer;
            moves++;

            if (checkWinner(board, currentPlayer)) {
                winner = currentPlayer;
                displayBoard(board);
                if (currentPlayer == 'X') {
                    score = 10;
                    System.out.println("\n" + player1 + " WON!");
                    System.out.println(ConsoleColors.paint(ConsoleColors.RED, player2 + " LOST!"));
                } else {
                    score = 20;
                    System.out.println("\n" + player2 + " WON!");
                    System.out.println(ConsoleColors.paint(ConsoleColors.RED, player1 + " LOST!"));
                }
                gameOver = true;
            } else if (moves == 9) {
                displayBoard(board);
                System.out.println("\nIt's a DRAW! No player won or lost.");
                gameOver = true;
            } else {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
        }

        System.out.println(ConsoleColors.paint(ConsoleColors.CYAN, "\n===== TIC TAC TOE FINAL RESULT ====="));
        if (winner == 'X') {
            System.out.println(player1 + " (X): WON");
            System.out.println(player2 + " (O): LOST");
        } else if (winner == 'O') {
            System.out.println(player1 + " (X): LOST");
            System.out.println(player2 + " (O): WON");
        } else {
            System.out.println(player1 + " (X): DRAW");
            System.out.println(player2 + " (O): DRAW");
        }
        System.out.println("Winner score recorded: " + score + " (10 for X / 20 for O; 0 for draw)");

        return score;
    }

    private void displayBoard(char[][] board) {

        System.out.println();

        for (int i = 0; i < 3; i++) {

            System.out.println(
                " " + board[i][0] + " | " +
                board[i][1] + " | " +
                board[i][2]
            );

            if (i < 2) {
                System.out.println("---+---+---");
            }
        }
    }

    private boolean checkWinner(char[][] b, char p) {

        for (int i = 0; i < 3; i++) {

            if (b[i][0] == p && b[i][1] == p && b[i][2] == p)
                return true;

            if (b[0][i] == p && b[1][i] == p && b[2][i] == p)
                return true;
        }

        return
            (b[0][0] == p && b[1][1] == p && b[2][2] == p) ||
            (b[0][2] == p && b[1][1] == p && b[2][0] == p);
    }
}

