import java.util.*;

public class GameManager {

    private Scanner sc;

    public GameManager(Scanner sc) {
        this.sc = sc;
    }

    // WORD SCRAMBLE GAME
    public int playWordScramble() {

        String[] words = DifficultyLevel.current() == DifficultyLevel.EASY
            ? new String[]{"JAVA", "GAME", "CODE"}
            : DifficultyLevel.current() == DifficultyLevel.MEDIUM
                ? new String[]{"COMPUTER", "GAMING", "PROGRAM", "KEYBOARD"}
                : new String[]{"SYNCHRONIZATION", "POLYMORPHISM", "ENCAPSULATION", "CONCURRENCY", "INHERITANCE"};

        Random random = new Random();
        int score = 0;

        System.out.println("\n===== WORD SCRAMBLE =====");

        for (int i = 0; i < words.length; i++) {

            String word = words[i];
            List<Character> letters = new ArrayList<>();

            for (char c : word.toCharArray()) {
                letters.add(c);
            }

            Collections.shuffle(letters);

            StringBuilder scrambled = new StringBuilder();

            for (char c : letters) {
                scrambled.append(c);
            }

            // Avoid showing the original word
            if (scrambled.toString().equals(word)) {
                Collections.rotate(letters, 1);
                scrambled.setLength(0);

                for (char c : letters) {
                    scrambled.append(c);
                }
            }

            System.out.println("\nUnscramble this word: " + scrambled);
            System.out.print("Your answer: ");

            String answer = sc.nextLine().trim();

            if (answer.equalsIgnoreCase(word)) {
                System.out.println("Correct answer!");
                score++;
            } else {
                System.out.println("Wrong! Correct word: " + word);
            }
        }

        System.out.println("\nGame Over!");
        System.out.println(ConsoleColors.paint(ConsoleColors.GREEN, "Your Score: " + score + "/" + words.length));

        System.out.println("\n" + ConsoleColors.paint(ConsoleColors.CYAN, "===== WORD SCRAMBLE SCOREBOARD ====="));
        System.out.println(ConsoleColors.paint(ConsoleColors.GREEN, "Player Score: " + score));
        System.out.println(ConsoleColors.paint(ConsoleColors.BLUE, "Maximum Score: " + words.length));

        return score;
    }

    // MEMORY GAME
    public int playMemoryGame() {

        Random random = new Random();
        int score = 0;

        System.out.println("\n===== MEMORY GAME =====");
        System.out.println("Remember the number sequence!");

        int rounds = DifficultyLevel.current().getMemoryRounds();
        for (int round = 1; round <= rounds; round++) {

            int length = round + (DifficultyLevel.current() == DifficultyLevel.EASY ? 1 : DifficultyLevel.current() == DifficultyLevel.MEDIUM ? 2 : 3);
            StringBuilder sequence = new StringBuilder();

            for (int i = 0; i < length; i++) {
                sequence.append(random.nextInt(10));
            }

            System.out.println("\nRound " + round);
            System.out.println("Remember: " + sequence);

            System.out.println("Press ENTER when you are ready.");
            sc.nextLine();

            System.out.println("\nEnter the sequence from memory:");
            String answer = sc.nextLine().trim();

            if (answer.equals(sequence.toString())) {
                System.out.println("Excellent! Correct!");
                score++;
            } else {
                System.out.println("Incorrect!");
                System.out.println("Correct sequence: " + sequence);
            }
        }

        System.out.println("\n===== MEMORY GAME RESULT =====");
        System.out.println(ConsoleColors.paint(ConsoleColors.GREEN, "Your Score: " + score + "/" + rounds));
        System.out.println("\n" + ConsoleColors.paint(ConsoleColors.CYAN, "===== MEMORY GAME SCOREBOARD ====="));
        System.out.println(ConsoleColors.paint(ConsoleColors.GREEN, "Player Score: " + score));
        System.out.println("Maximum Score: 3");
        
        return score;
    }


public void createCustomGame() {

    System.out.println("\n===== CREATE YOUR OWN GAME =====");

    System.out.print("Enter your game name: ");
    String gameName = sc.nextLine();

    System.out.print("How many questions do you want? ");
    int count;

    try {
        count = Integer.parseInt(sc.nextLine().trim());

        if (count <= 0 || count > 20) {
            System.out.println("Please enter between 1 and 20 questions.");
            return;
        }
    } catch (NumberFormatException e) {
        System.out.println("Invalid number!");
        return;
    }

    String[][] questions = new String[count][6];

    for (int i = 0; i < count; i++) {

        System.out.println("\nQuestion " + (i + 1));

        System.out.print("Enter question: ");
        questions[i][0] = sc.nextLine();

        for (int j = 1; j <= 4; j++) {
            System.out.print("Enter option " + (char)('A' + j - 1) + ": ");
            questions[i][j] = sc.nextLine();
        }

        while (true) {
            System.out.print("Enter correct option (A/B/C/D): ");
            String answer = sc.nextLine().trim().toUpperCase();

            if (answer.matches("[ABCD]")) {
                questions[i][5] = answer;
                break;
            }

            System.out.println("Please enter A, B, C or D.");
        }
    }

    System.out.println("\n===== " + gameName + " =====");
    System.out.println("Your custom game is ready!");

    int score = 0;

    for (int i = 0; i < count; i++) {

        System.out.println("\n" + (i + 1) + ". " + questions[i][0]);

        for (int j = 1; j <= 4; j++) {
            System.out.println((char)('A' + j - 1) + ". " + questions[i][j]);
        }

        System.out.print("Your answer: ");
        String answer = sc.nextLine().trim().toUpperCase();

        if (answer.equals(questions[i][5])) {
            System.out.println("Correct!");
            score++;
        } else {
            System.out.println("Wrong!");
            System.out.println("Correct answer: " + questions[i][5]);
        }
    }

    System.out.println("\n===== GAME RESULT =====");
    System.out.println("Game: " + gameName);
    System.out.println("Your score: " + score + "/" + count);

}

public int playNumberGuessing() { return new NumberGuessing().play(sc); }
public int playRockPaperScissors() { return new RockPaperScissors().play(sc); }
public int playTicTacToe() { return new TicTacToe().play(sc); }
public int playHangman() { return new Hangman().play(sc); }
public int playMazeGame() { return new MazeGame().play(sc); }
public int playSnakeGame() { return new SnakeGame().play(sc); }
public int playConnectFour() { return new ConnectFour().play(sc); }
public int playTypingSpeedChallenge() { return new TypingSpeedChallenge().play(sc); }
public int playTreasureHunt() { return new TreasureHunt().play(sc); }
public int playBlackjack() { return new Blackjack().play(sc); }
}
