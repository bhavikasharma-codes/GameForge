import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/** Stream API examples used by the Smart Leaderboard menu. */
public class LeaderboardService {
    public static List<ScoreRecord> filterMinimum(List<ScoreRecord> scores, int minimum) {
        // Lambda expression and custom functional interface.
        ScoreRule rule = record -> record.getScore() >= minimum;
        return scores.stream()
            .filter(rule::test) // method reference to the functional interface method
            .sorted(Comparator.comparingInt(ScoreRecord::getScore).reversed())
            .collect(Collectors.toList());
    }

    public static List<ScoreRecord> topPlayers(List<ScoreRecord> scores, int count) {
        return scores.stream()
            .sorted(Comparator.comparingInt(ScoreRecord::getScore).reversed())
            .limit(count)
            .collect(Collectors.toList());
    }

    public static List<String> distinctGames(List<ScoreRecord> scores) {
        return scores.stream()
            .map(ScoreRecord::getGameName)
            .distinct()
            .sorted()
            .collect(Collectors.toList());
    }

    public static List<ScoreRecord> skipFirst(List<ScoreRecord> scores, int count) {
        return scores.stream()
            .sorted(Comparator.comparingInt(ScoreRecord::getScore).reversed())
            .skip(count)
            .collect(Collectors.toList());
    }

    public static void demonstrateLaziness(List<ScoreRecord> scores) {
        System.out.println("A stream pipeline is lazy: intermediate work starts at a terminal operation.");
        long count = scores.stream()
            .filter(s -> {
                System.out.println("Filtering: " + s);
                return s.getScore() >= 0;
            })
            .count(); // terminal operation triggers the pipeline
        System.out.println("Valid score records: " + count);
    }

    public static void print(List<ScoreRecord> scores) {
        if (scores.isEmpty()) {
            System.out.println(ConsoleColors.paint(ConsoleColors.YELLOW, "No matching score records."));
            return;
        }
        int rank = 1;
        for (ScoreRecord score : scores) {
            String color = rank == 1 ? ConsoleColors.GOLD : (rank == 2 ? ConsoleColors.CYAN : (rank == 3 ? ConsoleColors.GREEN : ConsoleColors.BLUE));
            System.out.println(ConsoleColors.paint(color, rank++ + ". " + score));
        }
    }
}
