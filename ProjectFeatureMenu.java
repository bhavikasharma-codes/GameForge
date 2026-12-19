import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ProjectFeatureMenu {
    private final Scanner scanner;
    private final User user;

    public ProjectFeatureMenu(Scanner scanner, User user) {
        this.scanner = scanner;
        this.user = user;
    }

    public void showStreamMenu() {
        List<ScoreRecord> history = user.getScoreHistory();
        if (history.isEmpty()) {
            System.out.println("Play at least one game first to populate the leaderboard.");
            return;
        }
        int minimum = readInt("Show scores greater than or equal to: ");
        System.out.println("\nFiltered and sorted leaderboard:");
        LeaderboardService.print(LeaderboardService.filterMinimum(history, minimum));
        System.out.println("\nTop 5 scores:");
        LeaderboardService.print(LeaderboardService.topPlayers(history, 5));
        System.out.println("\nDistinct games played:");
        GameDataManager.printItems(LeaderboardService.distinctGames(history));
        System.out.println("\nSkipping the highest score:");
        LeaderboardService.print(LeaderboardService.skipFirst(history, 1));
        System.out.println("\nStream laziness demonstration:");
        LeaderboardService.demonstrateLaziness(history);
    }

    public void showGenericsDemo() {
        GameDataManager<ScoreRecord> scoreData = new GameDataManager<ScoreRecord>();
        for (ScoreRecord record : user.getScoreHistory()) scoreData.add(record);
        System.out.println("\nGeneric GameDataManager<ScoreRecord> contents:");
        GameDataManager.printUnknownList(scoreData.getItems());

        GameDataManager<String> gameNames = new GameDataManager<String>();
        gameNames.add("Quiz");
        gameNames.add("Snake");
        gameNames.add("Hangman");
        System.out.println("\nGeneric GameDataManager<String> contents:");
        GameDataManager.printItems(gameNames.getItems());
        System.out.println("Bounded generic maximum of 12 and 25: " +
            GameDataManager.maximum(Integer.valueOf(12), Integer.valueOf(25)));

        List<Integer> sampleNumbers = new ArrayList<Integer>();
        sampleNumbers.add(10);
        sampleNumbers.add(20);
        sampleNumbers.add(30);
        System.out.println("Upper-bounded wildcard sum: " +
            GameDataManager.sumNumbers(sampleNumbers));
    }

    public void showFileMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n===== GAME SAVE / FILE FEATURES =====");
            System.out.println("1. Save current score history to text");
            System.out.println("2. Read text history (FileReader)");
            System.out.println("3. Create byte-stream backup");
            System.out.println("4. Tokenize text history (StreamTokenizer)");
            System.out.println("5. Export leaderboard to CSV");
            System.out.println("6. Import CSV into an ArrayList");
            System.out.println("0. Back");
            int choice = readInt("Choice: ");
            try {
                switch (choice) {
                    case 1:
                        FileManager.exportText(user.getScoreHistory());
                        break;
                    case 2:
                        ensureFile(FileManager.HISTORY_FILE);
                        FileManager.readText();
                        break;
                    case 3:
                        ensureFile(FileManager.HISTORY_FILE);
                        FileManager.createByteBackup();
                        break;
                    case 4:
                        ensureFile(FileManager.HISTORY_FILE);
                        FileManager.tokenizeHistory();
                        break;
                    case 5:
                        CSVManager.exportScores(user.getScoreHistory());
                        break;
                    case 6: {
                        ensureFile(CSVManager.CSV_FILE);
                        ArrayList<ScoreRecord> imported = CSVManager.importScores();
                        System.out.println("Valid rows imported into ArrayList: " + imported.size());
                        GameDataManager.printItems(imported);
                        break;
                    }
                    case 0: back = true; break;
                    default: System.out.println("Choose a listed option.");
                }
            } catch (IOException e) {
                System.out.println("File operation failed: " + e.getMessage());
            }
        }
    }

    private void ensureFile(String path) throws IOException {
        File file = new File(path);
        if (!file.exists()) throw new IOException("File does not exist yet. Save/export it first.");
    }

    private String readText(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private int readInt(String prompt) {
        System.out.print(prompt);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number. Using 0.");
            return 0;
        }
    }
}
