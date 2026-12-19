/** One score entry shared by the leaderboard, JDBC and file modules. */
public class ScoreRecord {
    private final String username;
    private final String gameName;
    private final int score;

    public ScoreRecord(String username, String gameName, int score) {
        this.username = username;
        this.gameName = gameName;
        this.score = score;
    }

    public String getUsername() { return username; }
    public String getGameName() { return gameName; }
    public int getScore() { return score; }

    @Override
    public String toString() {
        return username + " | " + gameName + " | " + score;
    }
}
