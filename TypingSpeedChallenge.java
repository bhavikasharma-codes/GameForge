import java.util.Scanner;

public class TypingSpeedChallenge {
    private static final String[] SENTENCES = {
        "Java makes programming logical and creative.",
        "Practice every day to improve your typing speed.",
        "GameForge turns learning into an enjoyable challenge."
    };

    public int play(Scanner sc) {
        String target = SENTENCES[(int)(Math.random() * SENTENCES.length)];
        System.out.println("\n===== TYPING SPEED CHALLENGE =====");
        System.out.println("Type this sentence exactly as shown:");
        System.out.println("\n" + target);
        System.out.println("Press ENTER when ready, then type the sentence and press ENTER.");
        sc.nextLine();
        long start = System.nanoTime();
        String typed = sc.nextLine();
        long end = System.nanoTime();
        double minutes = Math.max((end - start) / 60000000000.0, 1.0 / 60.0);
        int words = typed.trim().isEmpty() ? 0 : typed.trim().split("\\s+").length;
        double wpm = words / minutes;
        int correct = 0;
        for (int i = 0; i < Math.min(target.length(), typed.length()); i++) if (target.charAt(i) == typed.charAt(i)) correct++;
        double accuracy = target.length() == 0 ? 0 : correct * 100.0 / target.length();
        int score = (int)Math.round(wpm * accuracy / 100.0);
        System.out.printf("\nTime: %.1f seconds%n", (end - start) / 1_000_000_000.0);
        System.out.printf("Typing speed: %.1f WPM%n", wpm);
        System.out.printf("Accuracy: %.1f%%%n", accuracy);
        System.out.println("Score: " + score);
        if (typed.equals(target)) System.out.println("Perfect typing!");
        else System.out.println("Keep practising. Match spaces and punctuation too.");
        return score;
    }
}
