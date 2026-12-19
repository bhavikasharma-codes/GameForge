
import java.util.List;

/** Presents a quick overview of the current player's progress. */
public class DashboardService {
    public static void show(User user, AchievementService achievements) {
        List<ScoreRecord> history = user.getScoreHistory();
        int best = 0;
        String bestGame = "-";
        for (ScoreRecord record : history) {
            if (record.getScore() > best) { best = record.getScore(); bestGame = record.getGameName(); }
        }
        System.out.println("\n" + ConsoleColors.paint(ConsoleColors.CYAN, "============================================"));
        System.out.println(ConsoleColors.paint(ConsoleColors.PURPLE, "             PLAYER DASHBOARD"));
        System.out.println(ConsoleColors.paint(ConsoleColors.CYAN, "============================================"));
        System.out.println(ConsoleColors.paint(ConsoleColors.BLUE, "Player             : " + user.getUsername()));
        System.out.println(ConsoleColors.paint(ConsoleColors.CYAN, "Games played       : " + user.getGamesPlayed()));
        System.out.println(ConsoleColors.paint(ConsoleColors.GREEN, "Total score        : " + user.getTotalScore()));
        System.out.println(ConsoleColors.paint(ConsoleColors.YELLOW, "Average game score : " + (history.isEmpty() ? "0.00" : String.format("%.2f", (double) historyScore(history) / history.size()))));
        System.out.println(ConsoleColors.paint(ConsoleColors.GOLD, "Highest game score : " + best + " (" + bestGame + ")"));
        System.out.println(ConsoleColors.paint(ConsoleColors.PURPLE, "Achievements       : " + achievements.getUnlockedCount()));
        System.out.println(ConsoleColors.paint(ConsoleColors.GREEN, "Reward points      : " + achievements.getRewardPoints()));
        System.out.println(ConsoleColors.paint(ConsoleColors.CYAN, "============================================"));
    }
    private static int historyScore(List<ScoreRecord> history) {
        int sum = 0; for (ScoreRecord r : history) sum += r.getScore(); return sum;
    }
}
