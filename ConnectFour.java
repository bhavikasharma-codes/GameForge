import java.util.Scanner;

public class ConnectFour {
    private static final int ROWS = 6;
    private static final int COLS = 7;
    private final char[][] board = new char[ROWS][COLS];

    public int play(Scanner sc) {
        for (int r = 0; r < ROWS; r++) for (int c = 0; c < COLS; c++) board[r][c] = '.';
        System.out.println(ConsoleColors.paint(ConsoleColors.CYAN, "\n===== CONNECT FOUR ====="));
        ConsoleColors.prompt("Enter Player 1 name (X): ");
        String player1 = sc.nextLine().trim();
        if (player1.isEmpty()) player1 = "Player 1";

        ConsoleColors.prompt("Enter Player 2 name (O): ");
        String player2 = sc.nextLine().trim();
        if (player2.isEmpty()) player2 = "Player 2";

        System.out.println(ConsoleColors.paint(ConsoleColors.BLUE, player1 + " = X"));
        System.out.println(ConsoleColors.paint(ConsoleColors.YELLOW, player2 + " = O"));

        char player = 'X';
        int moves = 0;
        while (moves < ROWS * COLS) {
            printBoard();
            String currentName = player == 'X' ? player1 : player2;
            System.out.print(currentName + " (" + player + "), choose a column (1-7): ");
            int col;
            try { col = Integer.parseInt(sc.nextLine().trim()) - 1; }
            catch (NumberFormatException e) { ConsoleColors.error("Enter a number from 1 to 7."); continue; }
            if (col < 0 || col >= COLS || board[0][col] != '.') {
                ConsoleColors.error("That column is invalid or full. Try again."); continue;
            }
            int row = ROWS - 1;
            while (row >= 0 && board[row][col] != '.') row--;
            board[row][col] = player;
            moves++;
            if (hasWon(row, col, player)) {
                printBoard();
                String winner = player == 'X' ? player1 : player2;
                String loser = player == 'X' ? player2 : player1;
                System.out.println(ConsoleColors.paint(ConsoleColors.CYAN, "\n===== CONNECT FOUR FINAL RESULT ====="));
                System.out.println(ConsoleColors.paint(ConsoleColors.GREEN, "🏆 " + winner + " WON!"));
                System.out.println(ConsoleColors.paint(ConsoleColors.RED, loser + " LOST!"));
                return player == 'X' ? 20 : 10;
            }
            player = player == 'X' ? 'O' : 'X';
        }
        printBoard();
        System.out.println(ConsoleColors.paint(ConsoleColors.CYAN, "\n===== CONNECT FOUR FINAL RESULT ====="));
        System.out.println("It's a DRAW! No player won or lost.");
        System.out.println(player1 + ": DRAW");
        System.out.println(player2 + ": DRAW");
        return 5;
    }

    private boolean hasWon(int r, int c, char p) {
        return count(r,c,0,1,p) + count(r,c,0,-1,p) - 1 >= 4 ||
               count(r,c,1,0,p) + count(r,c,-1,0,p) - 1 >= 4 ||
               count(r,c,1,1,p) + count(r,c,-1,-1,p) - 1 >= 4 ||
               count(r,c,1,-1,p) + count(r,c,-1,1,p) - 1 >= 4;
    }
    private int count(int r, int c, int dr, int dc, char p) {
        int n = 0;
        while (r >= 0 && r < ROWS && c >= 0 && c < COLS && board[r][c] == p) { n++; r += dr; c += dc; }
        return n;
    }
    private void printBoard() {
        System.out.println("\n  1 2 3 4 5 6 7");
        for (char[] row : board) {
            System.out.print("| ");
            for (char cell : row) System.out.print(cell + " ");
            System.out.println("|");
        }
        System.out.println("-----------------");
    }
}
