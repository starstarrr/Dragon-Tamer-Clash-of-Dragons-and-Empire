package model;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

/**
 * Represents the game map, containing the tamer, dragons, soldiers, and the
 * empire.
 * It manages movement, interactions, win/loss conditions, and overall game
 * state.
 */
public class GameMap implements Writable {
    private DragonTamer tamer;
    private List<Dragon> dragons;
    private List<Soldier> soldiers;
    private Empire empire;
    private boolean gameOver;

    /**
     * Constructs a new GameMap with initialized elements.
     * Effects: Initializes the game map with a tamer, dragons, soldiers, and an
     * empire.
     * Modifies: this
     */
    public GameMap() {
        this.soldiers = new ArrayList<>(List.of(Soldier.generateSoldiers()));
        this.dragons = new ArrayList<>(List.of(Dragon.generateDragons()));
        Dragon.setSoldierPositions(soldiers.toArray(new Soldier[0]));
        this.empire = new Empire(75);
        this.tamer = new DragonTamer(dragons);
        this.tamer.setPosition(0, 9);
        this.gameOver = false;
    }

    public DragonTamer getTamer() {
        return tamer;
    }

    public List<Dragon> getDragons() {
        return dragons;
    }

    public List<Soldier> getSoldiers() {
        return soldiers;
    }

    public Empire getEmpire() {
        return empire;
    }

    /**
     * Checks if the player has won the game.
     * Effects: Returns true if the tamer reaches the empire and has enough power to
     * defeat it.
     */
    public boolean checkWinCondition() {
        return tamer.getPosX() == empire.getPosX()
                &&
                tamer.getPosY() == empire.getPosY()
                &&
                tamer.getTotalPower() > empire.getBattlePower();
    }

    /**
     * Checks if the player has lost the game.
     * Effects: Returns true if the tamer encounters a soldier with greater power.
     */
    public boolean checkLoseCondition() {
        for (Soldier soldier : soldiers) {
            if (soldier.getPosX() == tamer.getPosX() && soldier.getPosY() == tamer.getPosY()) {
                return tamer.getTotalPower() < soldier.getPower();
            }
        }
        return false;
    }

    public void setGameOver() {
        this.gameOver = true;
    }

    public void setGameOver(boolean gameOver) {
        this.gameOver = gameOver;
    }

    /**
     * Checks if the game is over.
     * Effects: Returns true if the game has ended.
     */
    public boolean isGameOver() {
        return gameOver;
    }

    /**
     * Adds a soldier to the game.
     * Effects: Adds a soldier to the list of soldiers if it is not null.
     * Modifies: this.soldiers
     */
    public void addSoldier(Soldier soldier) {
        if (soldier != null) {
            soldiers.add(soldier);
        }
    }

    /**
     * Adds a dragon to the game.
     * Effects: Adds a dragon to the list of dragons if it is not null.
     * Modifies: this.dragons
     */
    public void addDragon(Dragon dragon) {
        if (dragon != null) {
            dragons.add(dragon);
            String logMessage = dragon.getType() + " on (" + dragon.getPosX() + ", " + dragon.getPosY()
                    + ") was added to the game.";
            EventLog.getInstance().logEvent(new Event(logMessage));
        }

    }

    /**
     * Requires: dragon is not null and exists in the list of dragons
     * Modifies: this.dragons, EventLog
     * Effects: removes the given dragon from the game if it exists, and logs the
     * removal event
     */
    public void removeDragon(Dragon dragon) {
        if (dragon != null && dragons.contains(dragon)) {
            Iterator<Dragon> iterator = dragons.iterator();

            while (iterator.hasNext()) {
                Dragon d = iterator.next();
                if (d.equals(dragon)) {
                    iterator.remove();
                    String logMessage = dragon.getType() + " on (" + dragon.getPosX() + ", " + dragon.getPosY()
                            + ") was removed from the game.";

                    EventLog.getInstance().logEvent(new Event(logMessage));
                    break;
                }
            }
        }
    }

    /**
     * Requires: nothing
     * Modifies: nothing
     * Effects: returns a formatted string listing all remaining (not summoned)
     * dragons on the map;
     * if none remain, returns a message indicating that
     */
    public String viewRemainingDragons() {
        StringBuilder logMessage = new StringBuilder("🐉 Remaining Dragons on the Map:\n");

        boolean hasRemaining = false;
        for (Dragon dragon : dragons) {
            if (!dragon.isSummoned()) {
                hasRemaining = true;
                logMessage.append("- ")
                        .append(dragon.getType())
                        .append(" | Power: ")
                        .append(dragon.getPower())
                        .append(" | Position: (")
                        .append(dragon.getPosX())
                        .append(", ")
                        .append(dragon.getPosY())
                        .append(")\n");
            }
        }

        if (!hasRemaining) {
            logMessage.append("No remaining dragons to collect.");
        }

        return logMessage.toString();
    }

    /**
     * Converts the game map to a JSON representation.
     * Effects: Returns a JSONObject containing all relevant game map data.
     */
    @Override
    public JSONObject toJson() {
        EventLog.getInstance().logEvent(new Event("Game state was saved."));
        JSONObject json = new JSONObject();
        json.put("tamer", tamer.toJson());

        JSONArray dragonsArray = new JSONArray();
        for (Dragon d : dragons) {
            dragonsArray.put(d.toJson());
        }
        json.put("dragons", dragonsArray);

        json.put("gameOver", gameOver);
        return json;
    }

    public void setDragons(List<Dragon> dragons) {
        this.dragons = new ArrayList<>(dragons);
    }

    public void setSoldiers(List<Soldier> soldiers) {
        this.soldiers = new ArrayList<>(soldiers);
    }

    public void setEmpire(Empire empire) {
        this.empire = empire;
    }

    /**
     * Requires: nothing
     * Modifies: EventLog (adds a log message)
     * Effects: logs the current state of remaining dragons and prints all events in
     * the EventLog to the console
     */
    public void printEventLog() {
        System.out.println("\n=== Event Log ===");
        String remainingDragonsInfo = viewRemainingDragons();
        EventLog.getInstance().logEvent(new Event(remainingDragonsInfo.trim()));

        for (Event event : EventLog.getInstance()) {
            System.out.println(event);
        }
        System.out.println("=================");
    }

}