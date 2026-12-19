import java.util.Random;
import java.util.Scanner;

public class TreasureHunt {
    public int play(Scanner sc) {
        final int size = 5;
        Random random = new Random();
        int treasureRow = random.nextInt(size), treasureCol = random.nextInt(size);
        int score = 0;
        System.out.println("\n===== TREASURE HUNT =====");
        System.out.println("A treasure is hidden on a 5x5 map. Find it in 7 attempts.");
        System.out.println("Enter row and column numbers from 1 to 5.");
        for (int attempt = 1; attempt <= 7; attempt++) {
            System.out.print("Attempt " + attempt + "/7 - Row: ");
            int row;
            int col;
            try {
                row = Integer.parseInt(sc.nextLine().trim()) - 1;
                System.out.print("Column: ");
                col = Integer.parseInt(sc.nextLine().trim()) - 1;
            } catch (NumberFormatException e) { System.out.println("Please enter valid numbers."); attempt--; continue; }
            if (row < 0 || row >= size || col < 0 || col >= size) {
                System.out.println("Coordinates must be between 1 and 5."); attempt--; continue;
            }
            if (row == treasureRow && col == treasureCol) {
                score = (8 - attempt) * 10;
                System.out.println("You found the treasure! Score: " + score);
                return score;
            }
            int distance = Math.abs(row - treasureRow) + Math.abs(col - treasureCol);
            if (distance <= 1) System.out.println("Very hot! The treasure is extremely close.");
            else if (distance <= 3) System.out.println("Warm! You are getting closer.");
            else System.out.println("Cold! Try another location.");
        }
        System.out.println("Out of attempts! Treasure was at row " + (treasureRow + 1) + ", column " + (treasureCol + 1) + ".");
        return 0;
    }
}
