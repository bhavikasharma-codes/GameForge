import java.util.Scanner;

/** Selected tier controls game rules as well as the final score multiplier. */
public enum DifficultyLevel {
    EASY(1.0, 10, 7, 3), MEDIUM(1.25, 50, 6, 4), HARD(1.5, 100, 4, 5);
    private final double multiplier; private final int numberRange, numberAttempts, memoryRounds;
    private static DifficultyLevel current = MEDIUM;
    DifficultyLevel(double multiplier,int range,int attempts,int rounds) { this.multiplier=multiplier; this.numberRange=range; this.numberAttempts=attempts; this.memoryRounds=rounds; }
    public int apply(int rawScore) { return (int)Math.round(rawScore*multiplier); }
    public double getMultiplier(){return multiplier;}
    public int getNumberRange(){return numberRange;}
    public int getNumberAttempts(){return numberAttempts;}
    public int getMemoryRounds(){return memoryRounds;}
    public static DifficultyLevel current(){return current;}
    public static DifficultyLevel choose(Scanner sc) {
        while(true) {
            System.out.println("\n===== SELECT DIFFICULTY =====");
            System.out.println("1. Easy - smaller number range, more attempts, shorter memory sequence");
            System.out.println("2. Medium - moderate challenge");
            System.out.println("3. Hard - larger number range, fewer attempts, longer memory sequence");
            System.out.print("Choose difficulty: "); String input=sc.nextLine().trim();
            if("1".equals(input)) return current=EASY;
            if("2".equals(input)) return current=MEDIUM;
            if("3".equals(input)) return current=HARD;
            System.out.println("Invalid choice. Enter 1, 2 or 3.");
        }
    }
}

