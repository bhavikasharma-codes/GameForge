import java.io.*;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.*;

/** Persistent player progression: missions, wallet, XP, shop and profile cosmetics. */
public class ProgressionService {
    private final Scanner sc;
    private final String username;
    private final Properties data = new Properties();
    private final File saveFile;
    private final Random random = new Random();

    private static final String[][] SHOP = {
        {"1", "Cyan Neon Theme", "theme", "cyan", "60"},
        {"2", "Purple Galaxy Theme", "theme", "purple", "90"},
        {"3", "Golden Arcade Theme", "theme", "gold", "130"},
        {"4", "Pixel Hero Avatar", "avatar", "[PIXEL HERO]", "70"},
        {"5", "Cyber Ninja Avatar", "avatar", "[CYBER NINJA]", "110"},
        {"6", "Arcade Champion Title", "title", "Arcade Champion", "100"},
        {"7", "Legend Player Title", "title", "Legend Player", "180"}
    };

    public ProgressionService(Scanner sc, String username) {
        this.sc = sc;
        this.username = username;
        File directory = new File("data");
        if (!directory.exists()) directory.mkdirs();
        String safeName = username.replaceAll("[^A-Za-z0-9_-]", "_");
        saveFile = new File(directory, "gameforge_" + safeName + "_progress.properties");
        load();
        refreshPeriods();
    }

    private void load() {
        if (saveFile.isFile()) {
            try (FileInputStream in = new FileInputStream(saveFile)) { data.load(in); }
            catch (IOException e) { ConsoleColors.error("Could not load player progress: " + e.getMessage()); }
        }
        setDefault("coins", "100"); setDefault("xp", "0"); setDefault("level", "1");
        setDefault("dailyGames", "0"); setDefault("dailyScore", "0");
        setDefault("weeklyGames", "0"); setDefault("weeklyScore", "0");
        setDefault("uniqueGames", ""); setDefault("owned", "");
        setDefault("theme", "default"); setDefault("avatar", "[PLAYER]"); setDefault("title", "Rookie Gamer");
    }

    private void setDefault(String key, String value) { if (!data.containsKey(key)) data.setProperty(key, value); }
    private int number(String key) { try { return Integer.parseInt(data.getProperty(key, "0")); } catch (NumberFormatException e) { return 0; } }
    private void save() {
        try (FileOutputStream out = new FileOutputStream(saveFile)) {
            data.store(out, "GameForge persistent player progression");
        } catch (IOException e) { ConsoleColors.error("Could not save progress: " + e.getMessage()); }
    }

    private void refreshPeriods() {
        String today = LocalDate.now().toString();
        String monday = LocalDate.now().with(DayOfWeek.MONDAY).toString();
        if (!today.equals(data.getProperty("dailyDate"))) {
            data.setProperty("dailyDate", today); data.setProperty("dailyGames", "0"); data.setProperty("dailyScore", "0");
        }
        if (!monday.equals(data.getProperty("weeklyDate"))) {
            data.setProperty("weeklyDate", monday); data.setProperty("weeklyGames", "0"); data.setProperty("weeklyScore", "0");
        }
        save();
    }

    /** Called once after each completed game. */
    public void recordGame(String gameName, int score) {
        refreshPeriods();
        int coinsEarned = 5 + Math.max(0, score) / 20;
        int xpEarned = 10 + Math.max(0, score) / 10;
        addCoins(coinsEarned); addXp(xpEarned);
        data.setProperty("dailyGames", String.valueOf(number("dailyGames") + 1));
        data.setProperty("dailyScore", String.valueOf(number("dailyScore") + Math.max(0, score)));
        data.setProperty("weeklyGames", String.valueOf(number("weeklyGames") + 1));
        data.setProperty("weeklyScore", String.valueOf(number("weeklyScore") + Math.max(0, score)));
        Set<String> games = new TreeSet<String>();
        String saved = data.getProperty("uniqueGames", "");
        if (!saved.isEmpty()) games.addAll(Arrays.asList(saved.split("\\|")));
        games.add(gameName); data.setProperty("uniqueGames", join(games, "|"));
        System.out.println(ConsoleColors.paint(ConsoleColors.GOLD, "+" + coinsEarned + " coins  |  +" + xpEarned + " XP"));
        checkMission("daily_games", number("dailyGames") >= 2, "Play 2 games today", 25, 20, "dailyDate");
        checkMission("daily_score", number("dailyScore") >= 100, "Score 100 points today", 30, 25, "dailyDate");
        checkMission("weekly_games", number("weeklyGames") >= 10, "Play 10 games this week", 100, 80, "weeklyDate");
        checkMission("weekly_score", number("weeklyScore") >= 500, "Earn 500 score this week", 120, 100, "weeklyDate");
        checkMission("special_games", games.size() >= 5, "Try 5 different games", 75, 60, "special");
        save();
    }

    private void checkMission(String id, boolean complete, String label, int coinReward, int xpReward, String periodKey) {
        String stamp = data.getProperty(periodKey, "all");
        String completionKey = "claimed_" + id;
        if (complete && !stamp.equals(data.getProperty(completionKey, ""))) {
            data.setProperty(completionKey, stamp);
            addCoins(coinReward); addXp(xpReward);
            System.out.println(ConsoleColors.paint(ConsoleColors.GREEN, "\n[QUEST COMPLETE] " + label + "! +" + coinReward + " coins, +" + xpReward + " XP"));
        }
    }

    private void addCoins(int amount) { data.setProperty("coins", String.valueOf(number("coins") + amount)); }
    private void addXp(int amount) {
        int xp = number("xp") + amount;
        int level = number("level");
        while (xp >= level * 100) { xp -= level * 100; level++; System.out.println(ConsoleColors.paint(ConsoleColors.GOLD, "\n*** LEVEL UP! You are now Level " + level + " ***")); }
        data.setProperty("xp", String.valueOf(xp)); data.setProperty("level", String.valueOf(level));
    }
    private String join(Collection<String> values, String separator) {
        StringBuilder b = new StringBuilder(); for (String value : values) { if (b.length() > 0) b.append(separator); b.append(value); } return b.toString();
    }

    public void showMissions() {
        refreshPeriods();
        System.out.println(ConsoleColors.paint(ConsoleColors.CYAN, "\n============== MISSIONS & QUESTS =============="));
        showMission("Daily", "Play 2 games", number("dailyGames"), 2);
        showMission("Daily", "Score 100 points", number("dailyScore"), 100);
        showMission("Weekly", "Play 10 games", number("weeklyGames"), 10);
        showMission("Weekly", "Earn 500 score", number("weeklyScore"), 500);
        int unique = data.getProperty("uniqueGames", "").isEmpty() ? 0 : data.getProperty("uniqueGames").split("\\|").length;
        showMission("Special", "Try 5 different games", unique, 5);
        System.out.println("Complete quests to earn bonus coins and XP. Daily and weekly quests reset automatically.");
    }
    private void showMission(String type, String name, int progress, int target) {
        int shown = Math.min(progress, target);
        String status = progress >= target ? ConsoleColors.GREEN + "COMPLETE" + ConsoleColors.RESET : ConsoleColors.YELLOW + "IN PROGRESS" + ConsoleColors.RESET;
        System.out.println(String.format("%-8s %-25s %d/%d  %s", type, name, shown, target, status));
    }


    // ---------------- INDIVIDUAL GAME LEVELS ----------------
    private static final String[] STAGE_NAMES = {"Rookie", "Challenger", "Pro", "Expert", "Master"};
    private static final String[] LEVEL_GAMES = {
        "Quiz", "Word Scramble", "Memory Game", "Number Guessing",
        "Rock Paper Scissors", "Tic Tac Toe", "Hangman", "Maze Game",
        "Snake Game", "Connect Four", "Typing Speed", "Treasure Hunt", "Blackjack"
    };

    private String stageKey(String gameName) {
        return "gameStage_" + gameName.replaceAll("[^A-Za-z0-9]", "").toLowerCase();
    }

    private int maxStages(String gameName) {
        if ("Memory Game".equals(gameName)) return 3;
        if ("Quiz".equals(gameName)) return 4;
        return 5;
    }

    public int getCurrentGameStage(String gameName) {
        return number(stageKey(gameName)) == 0 ? 1 : number(stageKey(gameName));
    }

    private String stageObjective(String gameName, int stage) {
        if ("Quiz".equals(gameName)) return "Answer at least " + stage + " questions correctly";
        if ("Word Scramble".equals(gameName)) return "Unscramble at least " + stage + " words";
        if ("Memory Game".equals(gameName)) return "Complete at least " + stage + " memory rounds";
        if ("Snake Game".equals(gameName)) return "Collect at least " + (stage * 10) + " points";
        if ("Typing Speed".equals(gameName)) return "Reach a score of " + (20 + (stage - 1) * 10) + " or higher";
        if ("Rock Paper Scissors".equals(gameName)) return "Win the match (first to 3 points)";
        if ("Tic Tac Toe".equals(gameName) || "Connect Four".equals(gameName)) return "Win the match (a draw does not clear the stage)";
        if ("Blackjack".equals(gameName)) return "Beat the dealer (a draw does not clear the stage)";
        if ("Number Guessing".equals(gameName)) return "Guess the hidden number";
        if ("Hangman".equals(gameName)) return "Guess the hidden word";
        if ("Maze Game".equals(gameName)) return "Reach the maze exit";
        if ("Treasure Hunt".equals(gameName)) return "Find the hidden treasure";
        return "Win the game to unlock the next stage";
    }

    public void showGameStage(String gameName) {
        int current = getCurrentGameStage(gameName);
        int max = maxStages(gameName);
        System.out.println(ConsoleColors.paint(ConsoleColors.PURPLE, "\n========== " + gameName.toUpperCase() + " LEVEL PROGRESSION =========="));
        if (current > max) {
            System.out.println(ConsoleColors.paint(ConsoleColors.GOLD, "All " + max + " stages completed! You are a Game Master."));
            return;
        }
        System.out.println(ConsoleColors.paint(ConsoleColors.GREEN, "Unlocked: Stage " + current + " - " + STAGE_NAMES[current - 1]));
        System.out.println("Objective: " + stageObjective(gameName, current));
        System.out.println("Progress: " + (current - 1) + "/" + max + " stages cleared");
        System.out.println("Win this game to unlock Stage " + (current == max ? "completion reward" : (current + 1)) + ".");
    }

    private boolean clearedStage(String gameName, int score, int stage) {
        if ("Quiz".equals(gameName)) return score >= stage;
        if ("Word Scramble".equals(gameName)) return score >= stage;
        if ("Memory Game".equals(gameName)) return score >= stage;
        if ("Snake Game".equals(gameName)) return score >= stage * 10;
        if ("Typing Speed".equals(gameName)) return score >= 20 + (stage - 1) * 10;
        if ("Rock Paper Scissors".equals(gameName)) return score == 3;
        if ("Tic Tac Toe".equals(gameName)) return score == 10 || score == 20;
        if ("Connect Four".equals(gameName)) return score >= 10; // draw returns 5
        if ("Blackjack".equals(gameName)) return score == 20; // draw returns 10
        if ("Number Guessing".equals(gameName)) return score == 10;
        if ("Hangman".equals(gameName) || "Maze Game".equals(gameName)) return score >= 10;
        if ("Treasure Hunt".equals(gameName)) return score > 0;
        return score > 0;
    }

    /** Advances only the selected game's stage when its current stage objective is won. */
    public boolean recordGameLevelResult(String gameName, int rawScore) {
        int stage = getCurrentGameStage(gameName);
        int max = maxStages(gameName);
        if (stage > max) {
            System.out.println(ConsoleColors.paint(ConsoleColors.GOLD, "\n[LEVEL COMPLETE] All stages for " + gameName + " are already cleared."));
            return false;
        }
        if (clearedStage(gameName, rawScore, stage)) {
            int next = stage + 1;
            data.setProperty(stageKey(gameName), String.valueOf(next));
            save();
            if (next > max) {
                System.out.println(ConsoleColors.paint(ConsoleColors.GOLD, "\n*** GAME MASTER! You cleared all " + max + " stages of " + gameName + "! ***"));
            } else {
                System.out.println(ConsoleColors.paint(ConsoleColors.GREEN, "\n[STAGE CLEARED] " + gameName + " Stage " + stage + " completed! Stage " + next + " - " + STAGE_NAMES[next - 1] + " is now UNLOCKED."));
            }
            return true;
        } else {
            System.out.println(ConsoleColors.paint(ConsoleColors.YELLOW, "\n[STAGE NOT CLEARED] " + stageObjective(gameName, stage) + ". Replay this game to try again."));
            return false;
        }
    }

    public boolean hasNextGameStage(String gameName) {
        return getCurrentGameStage(gameName) <= maxStages(gameName);
    }

    public void showAllGameLevels() {
        System.out.println(ConsoleColors.paint(ConsoleColors.CYAN, "\n=============== INDIVIDUAL GAME LEVELS ==============="));
        for (String game : LEVEL_GAMES) {
            int current = getCurrentGameStage(game);
            int max = maxStages(game);
            String status = current > max ? ConsoleColors.GOLD + "COMPLETED" + ConsoleColors.RESET
                    : ConsoleColors.GREEN + "STAGE " + current + " UNLOCKED" + ConsoleColors.RESET;
            System.out.printf("%-22s %s (%d/%d cleared)%n", game, status, Math.min(current - 1, max), max);
        }
        System.out.println("Win a game's current stage to unlock its next stage. Each game tracks progress separately.");
    }

    public String getTheme() { return data.getProperty("theme", "default"); }
    public String getProfileLabel() { return data.getProperty("avatar", "[PLAYER]") + " [" + data.getProperty("title", "Rookie Gamer") + "]"; }

    public void showWallet() {
        int level = number("level"), xp = number("xp"), next = level * 100;
        System.out.println(ConsoleColors.paint(ConsoleColors.CYAN, "\n=============== GAMEFORGE WALLET ==============="));
        System.out.println("Player : " + username + "  " + data.getProperty("avatar") + "  [" + data.getProperty("title") + "]");
        System.out.println(ConsoleColors.paint(ConsoleColors.GOLD, "Coins  : " + number("coins")));
        System.out.println(ConsoleColors.paint(ConsoleColors.GREEN, "Level  : " + level));
        System.out.println("XP     : " + xp + "/" + next + " to next level");
        System.out.println("Theme  : " + data.getProperty("theme"));
    }

    public void openMysteryBox() {
        System.out.println(ConsoleColors.paint(ConsoleColors.PURPLE, "\n=============== MYSTERY BOX ==============="));
        System.out.println("1. Common Box     - 30 coins");
        System.out.println("2. Rare Box       - 60 coins");
        System.out.println("3. Epic Box       - 100 coins");
        System.out.println("4. Legendary Box  - 160 coins");
        System.out.println("0. Back");
        int choice = readChoice("Choose a box: ");
        int cost = choice == 1 ? 30 : choice == 2 ? 60 : choice == 3 ? 100 : choice == 4 ? 160 : 0;
        if (choice == 0) return;
        if (cost == 0) { ConsoleColors.error("Invalid box selection."); return; }
        if (number("coins") < cost) { ConsoleColors.error("Not enough coins! Play games and complete quests to earn more."); return; }
        data.setProperty("coins", String.valueOf(number("coins") - cost));
        String rarity = choice == 1 ? "COMMON" : choice == 2 ? "RARE" : choice == 3 ? "EPIC" : "LEGENDARY";
        int roll = random.nextInt(100);
        int reward = choice == 1 ? 10 + random.nextInt(31) : choice == 2 ? 25 + random.nextInt(61) : choice == 3 ? 50 + random.nextInt(101) : 100 + random.nextInt(201);
        if (roll < (choice == 4 ? 35 : choice == 3 ? 25 : choice == 2 ? 15 : 8)) {
            String bonus = choice == 4 ? "Legend Player Title" : choice == 3 ? "Golden Arcade Theme" : choice == 2 ? "Cyan Neon Theme" : "Pixel Hero Avatar";
            String id = choice == 4 ? "7" : choice == 3 ? "3" : choice == 2 ? "1" : "4";
            if (ownedItems().contains(id)) {
                addCoins(reward);
                System.out.println(ConsoleColors.paint(ConsoleColors.GREEN, "\nDuplicate cosmetic converted into " + reward + " coins!"));
            } else {
                own(id);
                System.out.println(ConsoleColors.paint(ConsoleColors.GOLD, "\n*** " + rarity + " DROP! *** You unlocked: " + bonus));
            }
        } else {
            addCoins(reward);
            System.out.println(ConsoleColors.paint(ConsoleColors.GREEN, "\n*** " + rarity + " BOX OPENED! *** You found " + reward + " coins!"));
        }
        data.setProperty("lastBox", rarity + " | " + LocalDate.now()); save();
    }

    private void own(String id) {
        Set<String> owned = ownedItems(); owned.add(id); data.setProperty("owned", join(owned, ","));
    }
    private Set<String> ownedItems() {
        Set<String> result = new HashSet<String>(); String value = data.getProperty("owned", "");
        if (!value.isEmpty()) result.addAll(Arrays.asList(value.split(","))); return result;
    }

    public void showShop() {
        while (true) {
            System.out.println(ConsoleColors.paint(ConsoleColors.CYAN, "\n================ REWARD SHOP ================"));
            System.out.println("Your coins: " + number("coins"));
            for (String[] item : SHOP) {
                String state = ownedItems().contains(item[0]) ? "OWNED" : item[4] + " coins";
                System.out.println(item[0] + ". " + item[1] + " - " + state);
            }
            System.out.println("8. Equip an owned item"); System.out.println("0. Back");
            int choice = readChoice("Choose: ");
            if (choice == 0) return;
            if (choice == 8) { equipItem(); continue; }
            if (choice < 1 || choice > SHOP.length) { ConsoleColors.error("Invalid selection."); continue; }
            String[] item = SHOP[choice - 1];
            if (ownedItems().contains(item[0])) { ConsoleColors.error("You already own this item."); continue; }
            int cost = Integer.parseInt(item[4]);
            if (number("coins") < cost) { ConsoleColors.error("Not enough coins."); continue; }
            data.setProperty("coins", String.valueOf(number("coins") - cost)); own(item[0]);
            System.out.println(ConsoleColors.paint(ConsoleColors.GREEN, "Purchased " + item[1] + "! Use option 8 to equip it.")); save();
        }
    }

    private void equipItem() {
        System.out.println("Owned items:"); boolean found = false;
        for (String[] item : SHOP) if (ownedItems().contains(item[0])) { System.out.println(item[0] + ". " + item[1]); found = true; }
        if (!found) { System.out.println("No shop items owned yet."); return; }
        int choice = readChoice("Enter item number to equip (0 to cancel): ");
        if (choice == 0) return;
        if (choice < 1 || choice > SHOP.length || !ownedItems().contains(String.valueOf(choice))) { ConsoleColors.error("That item is not owned."); return; }
        String[] item = SHOP[choice - 1]; data.setProperty(item[2], item[3]); save();
        System.out.println(ConsoleColors.paint(ConsoleColors.GREEN, "Equipped: " + item[1]));
    }

    private int readChoice(String prompt) {
        System.out.print(ConsoleColors.paint(ConsoleColors.PURPLE, prompt));
        try { return Integer.parseInt(sc.nextLine().trim()); }
        catch (NumberFormatException e) { return -1; }
    }

    public void showProfile() {
        System.out.println(ConsoleColors.paint(ConsoleColors.CYAN, "\n============== PLAYER CUSTOMIZATION =============="));
        System.out.println("1. Change avatar (choose from owned avatars)");
        System.out.println("2. Change title (choose from owned titles)");
        System.out.println("3. Change theme (choose from owned themes)");
        System.out.println("4. View current profile"); System.out.println("0. Back");
        int choice = readChoice("Choose: ");
        if (choice == 4) { showWallet(); return; }
        if (choice == 0) return;
        String category = choice == 1 ? "avatar" : choice == 2 ? "title" : choice == 3 ? "theme" : "";
        if (category.isEmpty()) { ConsoleColors.error("Invalid selection."); return; }
        List<String[]> options = new ArrayList<String[]>();
        for (String[] item : SHOP) if (item[2].equals(category) && ownedItems().contains(item[0])) options.add(item);
        if (options.isEmpty()) { System.out.println("No " + category + " items unlocked. Visit the Reward Shop first."); return; }
        for (int i = 0; i < options.size(); i++) System.out.println((i + 1) + ". " + options.get(i)[1]);
        int selected = readChoice("Select item (0 to cancel): ");
        if (selected == 0) return;
        if (selected < 1 || selected > options.size()) { ConsoleColors.error("Invalid selection."); return; }
        String[] item = options.get(selected - 1); data.setProperty(category, item[3]); save();
        System.out.println(ConsoleColors.paint(ConsoleColors.GREEN, category + " updated!"));
    }
}
