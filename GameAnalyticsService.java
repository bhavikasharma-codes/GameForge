import java.util.LinkedHashMap;
import java.util.Map;
import java.util.List;

/** Calculates per-game performance using the player's score history. */
public class GameAnalyticsService {
    private static class Stats {
        int plays, total, best;
        void add(int score) { plays++; total += score; if (score > best) best = score; }
    }
    public static void show(User user) {
        List<ScoreRecord> history = user.getScoreHistory();
        if (history.isEmpty()) { System.out.println("Play some games to generate analytics."); return; }
        Map<String, Stats> byGame = new LinkedHashMap<String, Stats>();
        for (ScoreRecord record : history) {
            Stats stats = byGame.get(record.getGameName());
            if (stats == null) { stats = new Stats(); byGame.put(record.getGameName(), stats); }
            stats.add(record.getScore());
        }
        System.out.println("\n============= ADVANCED GAME ANALYTICS =============");
        System.out.printf("%-23s %8s %10s %10s %10s%n", "GAME", "PLAYS", "TOTAL", "AVERAGE", "BEST");
        System.out.println("---------------------------------------------------");
        String mostPlayed = "-"; int maxPlays = 0;
        String highestAverage = "-"; double maxAverage = -1;
        for (Map.Entry<String, Stats> entry : byGame.entrySet()) {
            Stats s = entry.getValue(); double avg = (double) s.total / s.plays;
            System.out.printf("%-23s %8d %10d %10.2f %10d%n", entry.getKey(), s.plays, s.total, avg, s.best);
            if (s.plays > maxPlays) { maxPlays = s.plays; mostPlayed = entry.getKey(); }
            if (avg > maxAverage) { maxAverage = avg; highestAverage = entry.getKey(); }
        }
        System.out.println("---------------------------------------------------");
        System.out.println("Most played game       : " + mostPlayed + " (" + maxPlays + " plays)");
        System.out.println("Best average performer : " + highestAverage + " (" + String.format("%.2f", maxAverage) + ")");
        System.out.println("Unique games played    : " + byGame.size());
        System.out.println("===================================================");
    }
}

