import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/** Unlocks achievements once and awards bonus points. */
public class AchievementService {
    private final Map<String, Integer> achievements = new LinkedHashMap<String, Integer>();
    private final Set<String> unlocked = new LinkedHashSet<String>();
    private int rewardPoints;
    public AchievementService() {
        achievements.put("First Steps - play your first game", 10);
        achievements.put("Game Explorer - play 5 different games", 25);
        achievements.put("Dedicated Gamer - play 10 games", 30);
        achievements.put("Rising Star - reach 100 total points", 40);
        achievements.put("High Scorer - score 10 or more in one game", 25);
    }
    public void checkAndAward(User user) {
        Set<String> games = new LinkedHashSet<String>();
        boolean highScore = false;
        for (ScoreRecord r : user.getScoreHistory()) { games.add(r.getGameName()); if (r.getScore() >= 10) highScore = true; }
        unlockIf(user, "First Steps - play your first game", user.getGamesPlayed() >= 1);
        unlockIf(user, "Game Explorer - play 5 different games", games.size() >= 5);
        unlockIf(user, "Dedicated Gamer - play 10 games", user.getGamesPlayed() >= 10);
        unlockIf(user, "Rising Star - reach 100 total points", user.getTotalScore() >= 100);
        unlockIf(user, "High Scorer - score 10 or more in one game", highScore);
    }
    private void unlockIf(User user, String name, boolean condition) {
        if (condition && unlocked.add(name)) {
            int reward = achievements.get(name); rewardPoints += reward; user.addBonusPoints(reward);
            System.out.println("\n*** ACHIEVEMENT UNLOCKED: " + name + " ***");
            System.out.println("Reward: +" + reward + " points!");
        }
    }
    public void show() {
        System.out.println("\n========== ACHIEVEMENTS & REWARDS ==========");
        for (Map.Entry<String, Integer> e : achievements.entrySet()) {
            System.out.println((unlocked.contains(e.getKey()) ? "[UNLOCKED] " : "[LOCKED]   ") + e.getKey() + " | Reward: " + e.getValue());
        }
        System.out.println("Total reward points earned: " + rewardPoints);
        System.out.println("============================================");
    }
    public int getUnlockedCount() { return unlocked.size(); }
    public int getRewardPoints() { return rewardPoints; }
}
