import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.StreamTokenizer;
import java.util.List;

/** Text, character-stream, byte-stream and tokenizer demonstrations. */
public class FileManager {
    public static final String HISTORY_FILE = "data/game-history.txt";
    public static final String BACKUP_FILE = "data/game-history-backup.bin";

    public static synchronized void appendHistory(ScoreRecord score) throws IOException {
        try (FileWriter writer = new FileWriter(HISTORY_FILE, true)) {
            writer.write(score.getUsername() + " | " + score.getGameName() +
                         " | " + score.getScore() + System.lineSeparator());
        }
    }

    public static void exportText(List<ScoreRecord> scores) throws IOException {
        try (FileWriter writer = new FileWriter(HISTORY_FILE)) {
            for (ScoreRecord score : scores) {
                writer.write(score.getUsername() + " | " + score.getGameName() +
                             " | " + score.getScore() + System.lineSeparator());
            }
        }
        System.out.println("Text history saved to " + HISTORY_FILE);
    }

    public static void readText() throws IOException {
        try (FileReader reader = new FileReader(HISTORY_FILE)) {
            char[] buffer = new char[512];
            int count;
            while ((count = reader.read(buffer)) != -1) {
                System.out.print(new String(buffer, 0, count));
            }
        }
    }

    /** Byte streams copy the text file byte-for-byte into a backup file. */
    public static void createByteBackup() throws IOException {
        try (FileInputStream input = new FileInputStream(HISTORY_FILE);
             FileOutputStream output = new FileOutputStream(BACKUP_FILE)) {
            byte[] buffer = new byte[1024];
            int count;
            while ((count = input.read(buffer)) != -1) {
                output.write(buffer, 0, count);
            }
        }
        System.out.println("Byte-stream backup created at " + BACKUP_FILE);
    }

    /** StreamTokenizer is demonstrated on the saved text file. */
    public static void tokenizeHistory() throws IOException {
        try (FileReader reader = new FileReader(HISTORY_FILE)) {
            StreamTokenizer tokenizer = new StreamTokenizer(reader);
            tokenizer.resetSyntax();
            tokenizer.wordChars('a', 'z');
            tokenizer.wordChars('A', 'Z');
            tokenizer.wordChars('0', '9');
            tokenizer.wordChars('_', '_');
            tokenizer.whitespaceChars(' ', ' ');
            tokenizer.whitespaceChars('|', '|');
            tokenizer.whitespaceChars('\n', '\n');
            tokenizer.whitespaceChars('\r', '\r');
            int token;
            while ((token = tokenizer.nextToken()) != StreamTokenizer.TT_EOF) {
                if (token == StreamTokenizer.TT_WORD) {
                    System.out.println("Token: " + tokenizer.sval);
                }
            }
        }
    }
}
