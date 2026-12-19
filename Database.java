import java.sql.*;

/** MySQL persistence through JDBC. Create the database first using sql/gameforge_schema.sql. */
public final class Database {
    private static final String DB_URL = System.getenv().getOrDefault(
            "GAMEFORGE_DB_URL", "jdbc:mysql://localhost:3306/gameforge?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC");
    private static final String DB_USER = System.getenv().getOrDefault("GAMEFORGE_DB_USER", "root");
    private static final String DB_PASSWORD = System.getenv().getOrDefault("GAMEFORGE_DB_PASSWORD", "");

    private Database() {}

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }

    public static void initialize() throws SQLException {
        try (Connection c = connect(); Statement s = c.createStatement()) {
            s.executeUpdate("CREATE TABLE IF NOT EXISTS users (" +
                    "id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY," +
                    "username VARCHAR(20) NOT NULL UNIQUE," +
                    "email VARCHAR(254) NOT NULL UNIQUE," +
                    "password_hash VARCHAR(256) NOT NULL," +
                    "salt VARCHAR(128) NOT NULL," +
                    "created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP" +
                    ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb4");
            s.executeUpdate("CREATE TABLE IF NOT EXISTS scores (" +
                    "id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY," +
                    "username VARCHAR(20) NOT NULL," +
                    "game_name VARCHAR(100) NOT NULL," +
                    "score INT NOT NULL," +
                    "played_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP," +
                    "INDEX idx_scores_username (username)," +
                    "CONSTRAINT fk_scores_user FOREIGN KEY (username) REFERENCES users(username) ON DELETE CASCADE" +
                    ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb4");
        }
    }

    public static void saveScore(String username, String game, int score) {
        String sql = "INSERT INTO scores(username, game_name, score) VALUES(?,?,?)";
        try (Connection c = connect(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, username);
            p.setString(2, game);
            p.setInt(3, score);
            p.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Could not save score to MySQL: " + e.getMessage());
        }
    }
}
