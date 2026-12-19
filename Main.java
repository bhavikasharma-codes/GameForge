import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GameManager manager = new GameManager(sc);
        System.out.println(ConsoleColors.paint(ConsoleColors.CYAN, "========================================"));
        System.out.println(ConsoleColors.paint(ConsoleColors.PURPLE, "              GAMEFORGE"));
        System.out.println(ConsoleColors.paint(ConsoleColors.GOLD, "       ULTIMATE CONSOLE GAMING PLATFORM"));
        System.out.println(ConsoleColors.paint(ConsoleColors.CYAN, "========================================"));
        String playerName = new AuthenticationService(sc).authenticate();
        if (playerName == null) { System.out.println("Goodbye!"); sc.close(); return; }

        User user = new User(playerName);
        ScoreProcessingService scoreProcessing = new ScoreProcessingService();
        ProjectFeatureMenu featureMenu = new ProjectFeatureMenu(sc, user);
        AchievementService achievements = new AchievementService();
        DailyChallengeService dailyChallenge = new DailyChallengeService();
        ProgressionService progression = new ProgressionService(sc, playerName);
        ConsoleColors.setTheme(progression.getTheme());
        int choice = -1;

        while (choice != 0) {
            System.out.println(ConsoleColors.paint(ConsoleColors.CYAN, "\n=============== GAMEFORGE MAIN MENU ==============="));
            System.out.println(ConsoleColors.paint(ConsoleColors.GREEN, "Player: " + user.getUsername() + "  " + progression.getProfileLabel()));
            System.out.println(ConsoleColors.paint(ConsoleColors.PURPLE, "------------------- PLAYER ZONE --------------------"));
            System.out.println("1. Player Dashboard");
            System.out.println("2. Achievements & Rewards");
            System.out.println("3. Daily Challenge");
            System.out.println(ConsoleColors.paint(ConsoleColors.PURPLE, "--------------------- PLAY GAMES -------------------"));
            System.out.println("4. Quiz Game");
            System.out.println("5. Word Scramble");
            System.out.println("6. Memory Game");
            System.out.println("7. Number Guessing");
            System.out.println("8. Rock Paper Scissors");
            System.out.println("9. Tic Tac Toe");
            System.out.println("10. Hangman");
            System.out.println("11. Maze Game");
            System.out.println("12. Snake Game");
            System.out.println("13. Connect Four");
            System.out.println("14. Typing Speed Challenge");
            System.out.println("15. Treasure Hunt");
            System.out.println("16. Blackjack (21)");
            System.out.println("17. Create Your Own Game");
            System.out.println(ConsoleColors.paint(ConsoleColors.PURPLE, "------------------- PERFORMANCE --------------------"));
            System.out.println("18. Advanced Game Analytics");
            System.out.println("19. Smart Leaderboard (Lambda + Streams)");
            System.out.println(ConsoleColors.paint(ConsoleColors.PURPLE, "------------------- PROGRESSION --------------------"));
            System.out.println("20. Missions & Quests");
            System.out.println("21. Mystery Box");
            System.out.println("22. GameForge Wallet (Coins & XP)");
            System.out.println("23. Virtual Reward Shop");
            System.out.println("24. Player Customization");
            System.out.println("25. Individual Game Levels");
            System.out.println("0. Exit");
            ConsoleColors.prompt("Enter your choice: ");
            try { choice = Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { ConsoleColors.error("Please enter a valid number."); continue; }

            switch (choice) {
                case 1: DashboardService.show(user, achievements); break;
                case 2: achievements.show(); break;
                case 3: dailyChallenge.show(); break;
                case 4: playAndRecord(sc, user, scoreProcessing, achievements, dailyChallenge, progression, "Quiz", 1, () -> new Quiz().startQuiz(sc)); break;
                case 5: playAndRecord(sc, user, scoreProcessing, achievements, dailyChallenge, progression, "Word Scramble", 2, () -> manager.playWordScramble()); break;
                case 6: playAndRecord(sc, user, scoreProcessing, achievements, dailyChallenge, progression, "Memory Game", 3, () -> manager.playMemoryGame()); break;
                case 7: playAndRecord(sc, user, scoreProcessing, achievements, dailyChallenge, progression, "Number Guessing", 4, () -> manager.playNumberGuessing()); break;
                case 8: playAndRecord(sc, user, scoreProcessing, achievements, dailyChallenge, progression, "Rock Paper Scissors", 5, () -> manager.playRockPaperScissors()); break;
                case 9: playAndRecord(sc, user, scoreProcessing, achievements, dailyChallenge, progression, "Tic Tac Toe", 6, () -> manager.playTicTacToe()); break;
                case 10: playAndRecord(sc, user, scoreProcessing, achievements, dailyChallenge, progression, "Hangman", 7, () -> manager.playHangman()); break;
                case 11: playAndRecord(sc, user, scoreProcessing, achievements, dailyChallenge, progression, "Maze Game", 8, () -> manager.playMazeGame()); break;
                case 12: playAndRecord(sc, user, scoreProcessing, achievements, dailyChallenge, progression, "Snake Game", 9, () -> manager.playSnakeGame()); break;
                case 13: playAndRecord(sc, user, scoreProcessing, achievements, dailyChallenge, progression, "Connect Four", 10, () -> manager.playConnectFour()); break;
                case 14: playAndRecord(sc, user, scoreProcessing, achievements, dailyChallenge, progression, "Typing Speed", 11, () -> manager.playTypingSpeedChallenge()); break;
                case 15: playAndRecord(sc, user, scoreProcessing, achievements, dailyChallenge, progression, "Treasure Hunt", 12, () -> manager.playTreasureHunt()); break;
                case 16: playAndRecord(sc, user, scoreProcessing, achievements, dailyChallenge, progression, "Blackjack", 13, () -> manager.playBlackjack()); break;
                case 17:
                    showInstructions(sc, 14);
                    manager.createCustomGame();
                    break;
                case 18: GameAnalyticsService.show(user); break;
                case 19: featureMenu.showStreamMenu(); break;
                case 20: progression.showMissions(); break;
                case 21: progression.openMysteryBox(); break;
                case 22: progression.showWallet(); break;
                case 23: progression.showShop(); break;
                case 24: progression.showProfile(); break;
                case 25: progression.showAllGameLevels(); break;
                case 0:
                    System.out.println(ConsoleColors.paint(ConsoleColors.GOLD, "\nThanks for playing GameForge, " + user.getUsername() + "!"));
                    DashboardService.show(user, achievements);
                    scoreProcessing.shutdown();
                    break;
                default: ConsoleColors.error("Invalid choice. Select an option from the menu.");
            }
        }
        sc.close();
    }

    private interface GameAction { int play(); }

    private static void playAndRecord(Scanner sc, User user, ScoreProcessingService processor,
            AchievementService achievements, DailyChallengeService challenge, ProgressionService progression,
            String gameName, int instructionNumber, GameAction action) {
        boolean continueStages;
        do {
            progression.showGameStage(gameName);
            showInstructions(sc, instructionNumber);
            DifficultyLevel difficulty = DifficultyLevel.choose(sc);
            int rawScore = action.play();
            int finalScore = difficulty.apply(rawScore);
            boolean stageWon = progression.recordGameLevelResult(gameName, rawScore);
            System.out.println("\nDifficulty: " + difficulty + " | Raw score: " + rawScore + " | Final score: " + finalScore);
            user.addScore(gameName, finalScore);
            processor.submit(new ScoreRecord(user.getUsername(), gameName, finalScore));
            Database.saveScore(user.getUsername(), gameName, finalScore);
            challenge.check(gameName, finalScore, user);
            progression.recordGame(gameName, finalScore);
            achievements.checkAndAward(user);
            user.displayScoreboard();

            continueStages = false;
            if (stageWon && progression.hasNextGameStage(gameName)) {
                while (true) {
                    System.out.println(ConsoleColors.paint(ConsoleColors.CYAN,
                            "\nDo you want to enter Stage " + progression.getCurrentGameStage(gameName) + " or exit?"));
                    System.out.println(ConsoleColors.paint(ConsoleColors.GREEN, "1. Continue to Stage " + progression.getCurrentGameStage(gameName)));
                    System.out.println(ConsoleColors.paint(ConsoleColors.YELLOW, "0. Exit Game"));
                    ConsoleColors.prompt("Enter your choice: ");
                    String nextChoice = sc.nextLine().trim();
                    if ("1".equals(nextChoice)) {
                        continueStages = true;
                        break;
                    }
                    if ("0".equals(nextChoice)) break;
                    ConsoleColors.error("Please enter 1 to continue or 0 to exit.");
                }
            }
        } while (continueStages);
    }

public static void showInstructions(Scanner sc, int choice) {

    System.out.println(ConsoleColors.paint(ConsoleColors.CYAN, "\n========== HOW TO PLAY =========="));

    switch (choice) {

        case 1:
            System.out.println("QUIZ GAME");
            System.out.println("- Read each question carefully.");
            System.out.println("- Select the correct answer.");
            System.out.println("- Score points for correct answers.");
            break;

        case 2:
            System.out.println("WORD SCRAMBLE");
            System.out.println("- A scrambled word will appear.");
            System.out.println("- Rearrange the letters.");
            System.out.println("- Type the correct word.");
            break;

        case 3:
            System.out.println("MEMORY GAME");
            System.out.println("- Remember the displayed number sequence.");
            System.out.println("- Enter the same sequence from memory.");
            System.out.println("- Complete all three rounds.");
            break;

        case 4:
            System.out.println("NUMBER GUESSING");
            System.out.println("- Guess a number between 1 and 100.");
            System.out.println("- You have 7 attempts.");
            System.out.println("- Follow the higher or lower hints.");
            break;

        case 5:
            System.out.println("ROCK PAPER SCISSORS");
            System.out.println("- Choose Rock, Paper or Scissors.");
            System.out.println("- Rock beats Scissors.");
            System.out.println("- Scissors beats Paper.");
            System.out.println("- Paper beats Rock. First to 3 points wins.");
            break;

        case 6:
            System.out.println("TIC TAC TOE");
            System.out.println("- Two players play using X and O.");
            System.out.println("- Enter a position from 1 to 9.");
            System.out.println("- Get three marks in a row to win.");
            break;

        case 7:
            System.out.println("HANGMAN");
            System.out.println("- Guess the hidden word one letter at a time.");
            System.out.println("- Each incorrect guess reduces an attempt.");
            System.out.println("- Guess the complete word to win.");
            break;

        case 8:
            System.out.println("MAZE GAME");
            System.out.println("- Find your way from S to E.");
            System.out.println("- Use W, A, S and D to move.");
            System.out.println("- Avoid walls marked with #.");
            break;

        case 9:
            System.out.println("SNAKE GAME");
            System.out.println("- Use W, A, S and D to move.");
            System.out.println("- Collect food marked with *.");
            System.out.println("- Each food item gives 10 points.");
            System.out.println("- Enter Q to quit.");
            break;

        case 10:
            System.out.println("CONNECT FOUR");
            System.out.println("- Two players take turns choosing a column from 1 to 7.");
            System.out.println("- First player to connect four tokens horizontally, vertically or diagonally wins.");
            System.out.println("- X and O represent the two players.");
            break;

        case 11:
            System.out.println("TYPING SPEED CHALLENGE");
            System.out.println("- Type the displayed sentence as quickly and accurately as possible.");
            System.out.println("- Your words per minute and accuracy determine your score.");
            break;

        case 12:
            System.out.println("TREASURE HUNT");
            System.out.println("- Find the hidden treasure on a 5x5 map.");
            System.out.println("- Enter row and column coordinates from 1 to 5.");
            System.out.println("- Use hot, warm and cold clues. You have 7 attempts.");
            break;

        case 13:
            System.out.println("BLACKJACK (21)");
            System.out.println("- Try to get closer to 21 than the dealer without going over.");
            System.out.println("- Choose H to draw another card or S to stand.");
            System.out.println("- Face cards count as 10; aces count as 1 in this version.");
            break;

        case 14:
            System.out.println("CREATE YOUR OWN GAME");
            System.out.println("- Enter a name for your custom quiz.");
            System.out.println("- Add questions and four options.");
            System.out.println("- Select the correct answer for each question.");
            break;

        case 15:
            System.out.println("PLAYER STATISTICS");
            System.out.println("- View your player profile.");
            System.out.println("- Check your total score.");
            System.out.println("- See how many games you have played.");
            break;
    }

    ConsoleColors.prompt("\nPress ENTER to start the game...");
    sc.nextLine();
}

}
