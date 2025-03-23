package ui;

import model.*;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;
import java.util.HashSet;
import java.util.Set;

/**
 * Class GameApp
 * Handles the console-based user interaction.
 * Initializes the game and manages user input.
 */
public class GameApp {
    private static final String SAVE_FILE = "./data/gameSave.json";
    private GameMap gameMap;
    private Scanner scanner;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    /**
     * Constructs a new GameApp.
     * Requires: None
     * Modifies: this
     * Effects: Initializes the game map, scanner, json writer, and json reader.
     */
    public GameApp() {
        this.gameMap = new GameMap();
        this.scanner = new Scanner(System.in);
        this.jsonWriter = new JsonWriter(SAVE_FILE);
        this.jsonReader = new JsonReader(SAVE_FILE);
    }

    /**
     * Starts the game loop.
     * Requires: None
     * Modifies: this
     * Effects: Continuously processes player input until the game is won or lost.
     */
    public void startGame() {
        System.out.println("🔥 Welcome to Dragon Tamer!");
        initializeGame();
        displayGameState();

        while (!gameMap.checkWinCondition() && !gameMap.checkLoseCondition()) {
            processPlayerInput();
            if (gameMap.checkWinCondition()) {
                System.out.println("🎉 Congratulations! You have defeated the empire!");
            } else if (gameMap.checkLoseCondition()) {
                System.out.println("💀 Game Over! You were defeated.");
            }
        }

        scanner.close();
    }

    /**
     * Initializes the game.
     * Requires: None
     * Modifies: gameMap
     * Effects: Initializes a new game map or loads a saved game.
     */
    private void initializeGame() {
        while (true) {
            System.out.print("➡️ Enter (NEW to start new game, LOAD to load saved game, Q to quit): ");
            String input = scanner.nextLine().trim().toUpperCase();

            if (input.equals("NEW")) {
                gameMap = new GameMap();
                break;
            } else if (input.equals("LOAD")) {
                loadGame();
                break;
            } else if (input.equals("Q")) {
                System.out.println("💀 Exiting game.");
                System.exit(0);
            } else {
                System.out.println("❌ Invalid input! Choose NEW or LOAD.");
            }
        }
    }

    /**
     * Processes player's input during the game.
     * Requires: None
     * Modifies: gameMap
     * Effects: Processes movement commands, saves game, or adds new dragons.
     */
    private void processPlayerInput() {
        System.out.print(
                "➡️ Enter move (W/A/S/D to move, Q to quit, SAVE to save game, ADD DRAGON to add a dragon, "
                        + "REVIEW COLLECTED DRAGONS to check collected dragons): ");
        String input = scanner.nextLine().trim().toUpperCase();

        if (handleSpecialCommands(input)) {
            return;
        }

        handleMove(input);
        checkInteractions();
        displayGameState();
    }

    /**
     * Handles special game commands.
     * Requires: None
     * Modifies: gameMap
     * Effects: Executes special commands like saving or adding dragons.
     */
    private boolean handleSpecialCommands(String input) {
        switch (input) {
            case "Q":
                System.out.println("💀 Game Over! You quit the game.");
                System.exit(0);
                return true;
            case "SAVE":
                saveGame();
                return true;
            case "ADD DRAGON":
                addDragonManually();
                displayGameState();
                return true;
            case "REVIEW COLLECTED DRAGONS":
                reviewCollectedDragons();
                return true;
            default:
                return false;
        }
    }

    /**
     * Saves the game to a file.
     * Requires: None
     * Modifies: File system
     * Effects: Writes the game state to a JSON file.
     */
    private void saveGame() {
        try {
            jsonWriter.open();
            jsonWriter.writeGameMap(gameMap);
            jsonWriter.close();
            System.out.println("💾 Game saved successfully!");
        } catch (IOException e) {
            System.out.println("❌ Error saving game.");
        }
    }

    /**
     * Loads the game from a file.
     * Requires: None
     * Modifies: gameMap
     * Effects: Reads the game state from a JSON file.
     */
    private void loadGame() {
        try {
            gameMap = jsonReader.readGameMap();
            System.out.println("📂 Game loaded successfully!");
        } catch (IOException e) {
            System.out.println("❌ Error loading game. Starting a new game.");
            gameMap = new GameMap();
        }

    }

    /**
     * Reviews collected dragons.
     * Requires: None
     * Modifies: None
     * Effects: Displays a list of collected dragons.
     */
    private void reviewCollectedDragons() {
        List<Dragon> collectedDragons = gameMap.getTamer().getCollectedDragons();
        if (collectedDragons.isEmpty()) {
            System.out.println("You have not collected any dragons yet.");
        } else {
            System.out.println("=== Collected Dragons ===");
            System.out.println("Total Collected: " + collectedDragons.size());
            for (Dragon dragon : collectedDragons) {
                System.out.println(" - " + dragon.getType()
                        +
                        " | Power: " + dragon.getPower()
                        +
                        " | Position: (" + dragon.getPosX() + ", " + dragon.getPosY() + ")");
            }
        }
    }

    /**
     * Checks interactions with dragons and soldiers.
     * Requires: None
     * Modifies: gameMap
     * Effects: Updates game state based on interactions.
     */
    private void checkInteractions() {
        int tamerX = gameMap.getTamer().getPosX();
        int tamerY = gameMap.getTamer().getPosY();

        for (Dragon dragon : gameMap.getDragons()) {
            if (!dragon.isSummoned() && dragon.getPosX() == tamerX && dragon.getPosY() == tamerY) {
                gameMap.getTamer().summonDragon(dragon);
                System.out.println("🔥 Collected a Dragon (" + dragon.getType() + ")! Power: " + dragon.getPower());
            }
        }

        for (Soldier soldier : gameMap.getSoldiers()) {
            if (soldier.getPosX() == tamerX && soldier.getPosY() == tamerY) {
                int tamerPower = gameMap.getTamer().getTotalPower();
                int soldierPower = soldier.getPower();

                System.out.println("\n⚔️ You encountered a Soldier! (Power: " + soldierPower + ")");
                System.out.println("🏋️ Your current power: " + tamerPower);

                if (tamerPower < soldierPower) {
                    System.out.println("💀 Captured by the soldier! Game Over!");
                    gameMap.setGameOver();
                } else {
                    System.out.println("⚔️ Defeated the soldier! You continue your journey.");
                }
            }
        }
    }

    /**
     * Moves the tamer based on input.
     * Requires: input is one of W, A, S, D.
     * Modifies: gameMap
     * Effects: Changes the position of the tamer.
     */
    private void handleMove(String input) {
        int dx = 0;
        int dy = 0;

        switch (input) {
            case "W":
                dy = 1;
                break;
            case "S":
                dy = -1;
                break;
            case "A":
                dx = -1;
                break;
            case "D":
                dx = 1;
                break;
            default:
                System.out.println("❌ Invalid move! Use W, A, S, or D.");
                return;
        }

        gameMap.getTamer().move(dx, dy);
    }

    /**
     * Displays the current game state.
     * Requires: None
     * Modifies: None
     * Effects: Prints the state of the game to the console.
     */
    private void displayGameState() {
        DragonTamer tamer = gameMap.getTamer();
        System.out.println("\n=== 🗺️ Current Game State ===");
        System.out.println("🚶 Tamer Position: (" + tamer.getPosX() + ", " + tamer.getPosY() + ")");
        System.out.println("🐉 Collected Dragons: " + tamer.getCollectedDragons().size());
        System.out.println("💪 Total Power: " + tamer.getTotalPower());
        System.out.println("🏰 Empire Power: " + gameMap.getEmpire().getBattlePower());
        System.out.println(
                "🏰 Empire Location: (" + gameMap.getEmpire().getPosX() + ", " + gameMap.getEmpire().getPosY() + ")");

        System.out.println("\n** 🐲 Dragons on the Map **");
        for (Dragon dragon : gameMap.getDragons()) {
            System.out.println("   - " + dragon.getType() + " at (" + dragon.getPosX() + ", " + dragon.getPosY()
                    + "), Power: " + dragon.getPower());
        }

        System.out.println("\n** 🏹 Soldiers on the Map **");
        for (Soldier soldier : gameMap.getSoldiers()) {
            System.out.println("   - Soldier at (" + soldier.getPosX() + ", " + soldier.getPosY() + "), Power: "
                    + soldier.getPower());
        }
        System.out.println("==========================\n");
    }

    private void addDragonManually() {
        String type = getDragonType();
        int power = getDragonPower();
        if (power == -1) {
            return;
        }

        Set<String> occupiedPositions = getOccupiedPositions();
        Dragon newDragon = generateUniqueDragon(type, power, occupiedPositions);

        gameMap.addDragon(newDragon);
        System.out.printf("✅ Dragon added: %s (Power: %d) at (%d, %d)%n",
                type, power, newDragon.getPosX(), newDragon.getPosY());
    }

    private String getDragonType() {
        System.out.print("📝 Enter dragon type: ");
        return scanner.nextLine().trim();
    }

    /**
     * Prompts the user to enter dragon power and validates it.
     * Returns the power if valid, or -1 if invalid.
     */
    private int getDragonPower() {
        System.out.print("⚡ Enter dragon power (10-50): ");
        try {
            int power = Integer.parseInt(scanner.nextLine().trim());
            if (power < 10 || power > 50) {
                System.out.println("❌ Invalid power! Power must be between 10 and 50.");
                return -1;
            }
            return power;
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid input! Enter a number between 10 and 50.");
            return -1;
        }
    }

    /**
     * Collects all occupied positions by existing dragons and soldiers.
     */
    private Set<String> getOccupiedPositions() {
        Set<String> occupiedPositions = new HashSet<>();
        for (Dragon dragon : gameMap.getDragons()) {
            occupiedPositions.add(dragon.getPosX() + "," + dragon.getPosY());
        }
        for (Soldier soldier : gameMap.getSoldiers()) {
            occupiedPositions.add(soldier.getPosX() + "," + soldier.getPosY());
        }
        return occupiedPositions;
    }

    /**
     * Generates a unique dragon that does not overlap with existing positions.
     * Requires: occupiedPositions contains all currently occupied positions on the
     * map.
     * Modifies: gameMap
     * Effects: Returns a new Dragon object with a unique position not found in
     * occupiedPositions.
     */
    private Dragon generateUniqueDragon(String type, int power, Set<String> occupiedPositions) {
        Dragon newDragon;
        do {
            newDragon = new Dragon(type, power);
        } while (occupiedPositions.contains(newDragon.getPosX() + "," + newDragon.getPosY()));
        return newDragon;
    }

}