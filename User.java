import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class User {
    private String username;
    private int totalScore;
    private int gamesPlayed;
    private final ArrayList<ScoreRecord> scoreHistory;

    public User(String username) {
        this.username = username;
        this.totalScore = 0;
        this.gamesPlayed = 0;
        this.scoreHistory = new ArrayList<ScoreRecord>();
    }

    public String getUsername() { return username; }
    public int getTotalScore() { return totalScore; }
    public int getGamesPlayed() { return gamesPlayed; }

    public void addScore(String gameName, int score) {
        totalScore += score;
        gamesPlayed++;
        scoreHistory.add(new ScoreRecord(username, gameName, score));
    }

    /** Adds achievement/daily-challenge rewards without counting them as played games. */
    public void addBonusPoints(int points) {
        if (points > 0) totalScore += points;
    }

    /** Read-only view prevents outside code from accidentally changing history. */
    public List<ScoreRecord> getScoreHistory() {
        return Collections.unmodifiableList(scoreHistory);
    }

    public void displayStats() {
        System.out.println("\n========== PLAYER STATISTICS ==========");
        System.out.println("Player Name: " + username);
        System.out.println("Total Score: " + totalScore);
        System.out.println("Games Played: " + gamesPlayed);
        if (gamesPlayed > 0) {
            System.out.println("Average Score: " +
                String.format("%.2f", (double) totalScore / gamesPlayed));
        }
        System.out.println(ConsoleColors.paint(ConsoleColors.CYAN, "======================================="));
    }

    public void displayScoreboard() {
        System.out.println("\n" + ConsoleColors.paint(ConsoleColors.CYAN, "============= SCOREBOARD ============="));
        if (scoreHistory.isEmpty()) {
            System.out.println(ConsoleColors.paint(ConsoleColors.YELLOW, "No games played yet!"));
            return;
        }
        ArrayList<ScoreRecord> leaderboard = new ArrayList<ScoreRecord>(scoreHistory);
        Collections.sort(leaderboard,
            Comparator.comparingInt(ScoreRecord::getScore).reversed());
        System.out.println(ConsoleColors.paint(ConsoleColors.PURPLE, String.format("%-8s %-22s %-10s", "Rank", "Game", "Score")));
        System.out.println(ConsoleColors.paint(ConsoleColors.DIM, "---------------------------------------"));
        for (int i = 0; i < leaderboard.size(); i++) {
            ScoreRecord record = leaderboard.get(i);
            String row = String.format("%-8d %-22s %-10d", i + 1, record.getGameName(), record.getScore());
            String rowColor = i == 0 ? ConsoleColors.GOLD : (i == 1 ? ConsoleColors.CYAN : (i == 2 ? ConsoleColors.GREEN : ConsoleColors.BLUE));
            System.out.println(ConsoleColors.paint(rowColor, row));
        }
        System.out.println(ConsoleColors.paint(ConsoleColors.CYAN, "======================================="));
    }
}
