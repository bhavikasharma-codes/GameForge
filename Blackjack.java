import java.util.Random;
import java.util.Scanner;

public class Blackjack {
    private final Random random = new Random();
    public int play(Scanner sc) {
        System.out.println("\n===== BLACKJACK (21) =====");
        int player = draw() + draw();
        int dealer = draw() + draw();
        System.out.println("Your starting total: " + player);
        System.out.println("Dealer shows: " + dealer);
        while (player < 21) {
            System.out.print("Choose Hit (H) or Stand (S): ");
            String choice = sc.nextLine().trim().toUpperCase();
            if (choice.equals("H")) {
                int card = draw(); player += card;
                System.out.println("You drew " + card + ". Your total: " + player);
            } else if (choice.equals("S")) break;
            else System.out.println("Please enter H or S.");
        }
        if (player > 21) {
            System.out.println("Bust! Dealer wins. Your total: " + player);
            return 0;
        }
        while (dealer < 17) dealer += draw();
        System.out.println("Dealer's final total: " + dealer);
        if (dealer > 21 || player > dealer) { System.out.println("You win!"); return 20; }
        if (player == dealer) { System.out.println("It's a draw!"); return 10; }
        System.out.println("Dealer wins!");
        return 0;
    }
    private int draw() { int card = random.nextInt(13) + 1; return card > 10 ? 10 : card; }
}
