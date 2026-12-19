import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

/** Daily game is date-based; completion is saved so restarting the app won't reset it. */
public class DailyChallengeService {
    private static final String STATE_FILE = "daily_challenge_state.txt";
    private final LocalDate today = LocalDate.now();
    private final List<String> games = Arrays.asList("Quiz", "Word Scramble", "Memory Game", "Number Guessing", "Rock Paper Scissors", "Tic Tac Toe", "Hangman", "Maze Game", "Snake Game", "Connect Four", "Typing Speed", "Treasure Hunt", "Blackjack");
    private final String challengeGame = games.get((today.getDayOfYear() - 1) % games.size());
    private boolean completed;

    public DailyChallengeService() { loadStatus(); }

    public void show() {
        System.out.println("\n============= DAILY CHALLENGE =============");
        System.out.println("Date          : " + today);
        System.out.println("Today's game  : " + challengeGame);
        System.out.println("Goal          : Play this game and earn at least 1 point.");
        System.out.println("Reward        : 25 bonus points");
        System.out.println("Status        : " + (completed ? "COMPLETED" : "NOT COMPLETED"));
        System.out.println("===========================================");
    }

    public void check(String gameName, int score, User user) {
        if (!completed && challengeGame.equals(gameName) && score >= 1) {
            completed = true;
            user.addBonusPoints(25);
            saveStatus();
            System.out.println("\n*** DAILY CHALLENGE COMPLETED! +25 BONUS POINTS ***");
        }
    }

    private void loadStatus() {
        File file = new File(STATE_FILE);
        if (!file.exists()) return;
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String savedDate = reader.readLine();
            String savedStatus = reader.readLine();
            completed = today.toString().equals(savedDate) && "true".equalsIgnoreCase(savedStatus);
        } catch (IOException e) {
            System.out.println("Could not read daily challenge status: " + e.getMessage());
        }
    }

    private void saveStatus() {
        try (FileWriter writer = new FileWriter(STATE_FILE)) {
            writer.write(today.toString() + System.lineSeparator());
            writer.write(Boolean.toString(completed));
        } catch (IOException e) {
            System.out.println("Could not save daily challenge status: " + e.getMessage());
        }
    }
}
