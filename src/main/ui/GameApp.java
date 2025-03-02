package ui;

import model.*;

import java.util.List;
import java.util.Scanner;
import java.util.HashSet;
import java.util.Set;

/**
 * GameUI handles the console-based user interaction.
 * It initializes the game and manages user input.
 */
public class GameApp {
    private GameMap gameMap;
    private Scanner scanner;

    public GameApp() {
        this.gameMap = new GameMap();
        this.scanner = new Scanner(System.in);
    }

    public void startGame() {
        System.out.println("🔥 Welcome to Dragon Tamer!");
        displayGameState();

        while (!gameMap.checkWinCondition() && !gameMap.checkLoseCondition()) {
            System.out.print(
                    "➡️ Enter move (W/A/S/D to move, Q to quit, ADD DRAGON to add a dragon, REVIEW COLLECTED DRAGONS to check collected dragons): ");
            String input = scanner.nextLine().trim().toUpperCase();

            if (input.equals("Q")) {
                System.out.println("💀 Game Over! You quit the game.");
                break;
            } else if (input.equals("ADD DRAGON")) {
                addDragonManually();
                displayGameState();
                continue;
            } else if (input.equals("REVIEW COLLECTED DRAGONS")) {
                List<Dragon> collectedDragons = gameMap.getTamer().getCollectedDragons();
                if (collectedDragons.isEmpty()) {
                    System.out.println("You have not collected any dragons yet.");
                } else {
                    System.out.println("=== Collected Dragons ===");
                    System.out.println("Total Collected: " + collectedDragons.size());
                    for (Dragon dragon : collectedDragons) {
                        System.out.println(" - " + dragon.getType() +
                                " | Power: " + dragon.getPower() +
                                " | Position: (" + dragon.getPosX() + ", " + dragon.getPosY() + ")");
                    }
                }
                continue;
            }

            handleMove(input);
            checkInteractions();
            displayGameState();

            if (gameMap.checkWinCondition()) {
                System.out.println("🎉 Congratulations! You have defeated the empire!");
            } else if (gameMap.checkLoseCondition()) {
                System.out.println("💀 Game Over! You were defeated.");
            }
        }

        scanner.close();
    }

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

    private void handleMove(String input) {
        int dx = 0, dy = 0;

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

    private void displayGameState() {
        DragonTamer tamer = gameMap.getTamer();
        System.out.println("\n=== 🗺️ Current Game State ===");
        System.out.println("🚶 Tamer Position: (" + tamer.getPosX() + ", " + tamer.getPosY() + ")");
        System.out.println("🐉 Collected Dragons: " + tamer.getCollectedDragons().size());
        System.out.println("💪 Total Power: " + tamer.getTotalPower());
        System.out.println("🏰 Empire Power: " + gameMap.getEmpire().getBattlePower());
        System.out.println("🏰 Empire Location: (" + gameMap.getEmpire().getPosX() + ", " + gameMap.getEmpire().getPosY() + ")");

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
        System.out.print("📝 Enter dragon type: ");
        String type = scanner.nextLine().trim();

        System.out.print("⚡ Enter dragon power (10-50): ");
        int power;
        try {
            power = Integer.parseInt(scanner.nextLine().trim());
            if (power < 10 || power > 50) {
                System.out.println("❌ Invalid power! Power must be between 10 and 50.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid input! Enter a number between 10 and 50.");
            return;
        }

        Set<String> occupiedPositions = new HashSet<>();
        for (Dragon dragon : gameMap.getDragons()) {
            occupiedPositions.add(dragon.getPosX() + "," + dragon.getPosY());
        }
        for (Soldier soldier : gameMap.getSoldiers()) {
            occupiedPositions.add(soldier.getPosX() + "," + soldier.getPosY());
        }

        Dragon newDragon;
        do {
            newDragon = new Dragon(type, power);
        } while (occupiedPositions.contains(newDragon.getPosX() + "," + newDragon.getPosY()));

        gameMap.addDragon(newDragon);
        System.out.println("✅ Dragon added: " + type + " (Power: " + power + ") at (" + newDragon.getPosX() + ", "
                + newDragon.getPosY() + ")");
    }
}
