# GameForge Console Gaming Platform

A Java console arcade platform with 13+ games, neon CLI styling, scoreboards, achievements, analytics, file utilities and a persistent player progression/rewards system.

## Requirements
- JDK 8 or later
- Maven (optional; the project can also be compiled with `javac`)
- Windows PowerShell / Command Prompt

## Run with Maven
Open the `GameForge-clean` folder in VS Code, then run:

```powershell
mvn clean compile
mvn exec:java
```

## Run without Maven
```powershell
javac -encoding UTF-8 -d out src\*.java
java -cp out Main
```

## Main menu
1. Player Dashboard
2. Achievements & Rewards
3. Daily Challenge
4–16. Games
17. Create Your Own Game
18. Advanced Game Analytics
19. Smart Leaderboard
20. Missions & Quests
21. Mystery Box
22. GameForge Wallet (Coins & XP)
23. Virtual Reward Shop
24. Player Customization
0. Exit

## New progression features
- **Missions & Quests:** daily quests (play 2 games; score 100 points), weekly quests (play 10 games; earn 500 score), and a special quest (try 5 different games). Completed quests grant bonus coins and XP. Daily and weekly progress resets automatically.
- **Mystery Boxes:** Common, Rare, Epic and Legendary boxes can be opened using earned in-game coins. Rewards include coins and cosmetic unlocks. Duplicate cosmetic drops are converted into coins.
- **GameForge Wallet:** persistent coins, XP and player level. Completed games grant coins and XP; levelling up uses an increasing XP threshold.
- **Virtual Reward Shop:** purchase themes, avatars and player titles using earned coins.
- **Player Customization:** equip owned avatars, titles and themes. Selected themes change the CLI colour palette.
- **Persistent Progress:** progression is saved per player in `data/gameforge_<player>_progress.properties` and loaded the next time that player uses the same name.

## Existing platform features
- Player dashboard and score history
- Achievement and reward points system
- Difficulty selection (score multiplier)
- Daily featured challenge
- Advanced game analytics
- Smart leaderboard using Java collections, lambdas and streams
- CSV/file management and custom game creation
- Neon terminal colour formatting

## Notes
- The new wallet, XP, missions and cosmetic inventory are saved between runs.
- Existing score history and achievement progress remain session-based in this version; use the existing file export feature to keep a copy of score history.
- Mystery boxes use only earned in-game coins; there are no real-money purchases.
- The project uses the default Java package, so compile all files in `src` together.

## Individual Game Levels

Each built-in game now tracks its own stage progress for the current player. A game starts at Stage 1; completing that stage's win condition automatically unlocks the next stage. Progress is saved in the player's `data/gameforge_<player>_progress.properties` file and is retained when the application is restarted. Use **Main Menu → 25. Individual Game Levels** to view each game's unlocked stage and cleared-stage count. A draw or failed objective does not unlock the next stage.

Stages use game-specific objectives (for example, increasing correct-answer targets in Quiz, Word Scramble and Memory Game, and increasing score targets in Snake and Typing Speed). Memory Game has 3 stages, Quiz has 4, and the other built-in games have 5.
