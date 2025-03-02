package model;

import java.util.ArrayList;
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
     * Initializes the game with a tamer, random dragons, soldiers, and the empire.
     * Requires: Nothing
     * Modifies: this.tamer, this.dragons, this.soldiers, this.empire
     * Effects: Initializes the game entities and ensures no overlapping positions.
     */
    public GameMap() {
        this.dragons = new ArrayList<>(List.of(Dragon.generateDragons()));
        this.soldiers = new ArrayList<>(List.of(Soldier.generateSoldiers()));
        this.empire = new Empire();
        this.tamer = new DragonTamer(dragons);
        this.gameOver = false;
    }

    public DragonTamer getTamer() {
        return tamer;
    }

    public List<Soldier> getSoldiers() {
        return soldiers;
    }

    public Empire getEmpire() {
        return empire;
    }

    public List<Dragon> getDragons() {
        return dragons;
    }

    /**
     * Checks if the tamer has won by reaching the empire with sufficient power.
     * Requires: Nothing
     * Modifies: Nothing
     * Effects: Returns true if tamer's power is greater than the empire's.
     */
    public boolean checkWinCondition() {
        return tamer.getPosX() == empire.getPosX()
                &&
                tamer.getPosY() == empire.getPosY()
                &&
                tamer.getTotalPower() > empire.getBattlePower();
    }

    /**
     * Checks if the tamer has lost by encountering a stronger soldier.
     * Requires: Nothing
     * Modifies: Nothing
     * Effects: Returns true if any soldier at the same position has more power than
     * the tamer.
     */
    public boolean checkLoseCondition() {
        for (Soldier soldier : soldiers) {
            if (soldier.getPosX() == tamer.getPosX() && soldier.getPosY() == tamer.getPosY()) {
                if (tamer.getTotalPower() < soldier.getPower()) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Adds a new soldier to the map.
     * Requires: soldier is not null
     * Modifies: this.soldiers
     * Effects: Adds a soldier to the existing soldiers list.
     */
    public void addSoldier(Soldier soldier) {
        if (soldier != null) {
            soldiers.add(soldier);
        }
    }

    /**
     * Adds a new dragon to the map.
     * Requires: dragon is not null
     * Modifies: this.dragons
     * Effects: Adds a dragon to the list.
     */
    public void addDragon(Dragon dragon) {
        if (dragon != null) {
            dragons.add(dragon);
        }
    }

    /**
     * Checks if a given position is occupied by a dragon or a soldier.
     * Requires: x, y within bounds
     * Modifies: Nothing
     * Effects: Returns true if a position is occupied.
     */
    public boolean positionOccupied(int x, int y) {
        for (Soldier soldier : soldiers) {
            if (soldier.getPosX() == x && soldier.getPosY() == y) {
                return true;
            }
        }
        for (Dragon dragon : dragons) {
            if (dragon.getPosX() == x && dragon.getPosY() == y) {
                return true;
            }
        }
        return false;
    }

    public void setGameOver() {
        this.gameOver = true;
    }

    /**
     * Checks if the game is over.
     * Requires: Nothing
     * Modifies: Nothing
     * Effects: Returns true if the game is over, otherwise returns false.
     */
    public boolean isGameOver() {
        return gameOver;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("gameOver", gameOver);

        // empire
        json.put("empire", empire.toJson());

        // tamer
        json.put("tamer", tamer.toJson());

        // dragons
        JSONArray dragonArray = new JSONArray();
        for (Dragon d : dragons) {
            dragonArray.put(d.toJson());
        }
        json.put("dragons", dragonArray);

        // soldiers
        JSONArray soldierArray = new JSONArray();
        for (Soldier s : soldiers) {
            soldierArray.put(s.toJson());
        }
        json.put("soldiers", soldierArray);

        return json;
    }
}
