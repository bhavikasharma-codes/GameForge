import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/** CSV export/import demonstrates collections integration and validation. */
public class CSVManager {
    public static final String CSV_FILE = "data/leaderboard.csv";

    public static void exportScores(List<ScoreRecord> scores) throws IOException {
        try (FileWriter writer = new FileWriter(CSV_FILE)) {
            writer.write("username,gameName,score\n");
            for (ScoreRecord score : scores) {
                writer.write(escape(score.getUsername()) + "," +
                             escape(score.getGameName()) + "," +
                             score.getScore() + "\n");
            }
        }
        System.out.println("CSV exported to " + CSV_FILE);
    }

    public static ArrayList<ScoreRecord> importScores() throws IOException {
        ArrayList<ScoreRecord> imported = new ArrayList<ScoreRecord>();
        try (BufferedReader reader = new BufferedReader(new FileReader(CSV_FILE))) {
            String line;
            boolean header = true;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (header) { header = false; continue; }
                if (line.trim().isEmpty()) continue;
                List<String> columns = parseLine(line);
                if (columns.size() != 3) {
                    System.out.println("Skipping invalid CSV row " + lineNumber);
                    continue;
                }
                String username = columns.get(0).trim();
                String game = columns.get(1).trim();
                try {
                    int score = Integer.parseInt(columns.get(2).trim());
                    if (username.isEmpty() || game.isEmpty() || score < 0) {
                        System.out.println("Skipping invalid CSV row " + lineNumber);
                        continue;
                    }
                    imported.add(new ScoreRecord(username, game, score));
                } catch (NumberFormatException ex) {
                    System.out.println("Skipping non-numeric score at row " + lineNumber);
                }
            }
        }
        return imported;
    }

    private static String escape(String value) {
        return "\"" + value.replace("\"", "\"\"") + "\"";
    }

    /** Small CSV parser supporting quoted commas and escaped quote characters. */
    private static List<String> parseLine(String line) {
        List<String> result = new ArrayList<String>();
        StringBuilder field = new StringBuilder();
        boolean quoted = false;
        for (int i = 0; i < line.length(); i++) {
            char ch = line.charAt(i);
            if (ch == '"') {
                if (quoted && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                    field.append('"');
                    i++;
                } else {
                    quoted = !quoted;
                }
            } else if (ch == ',' && !quoted) {
                result.add(field.toString());
                field.setLength(0);
            } else {
                field.append(ch);
            }
        }
        result.add(field.toString());
        return result;
    }
}
