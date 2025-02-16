package model;

import java.util.Arrays;
import java.util.List;

/**
 * Represents the game map, containing the tamer, dragons, soldiers, and the empire.
 * It manages movement, interactions, win/loss conditions, and overall game state.
 */
public class GameMap {
    private DragonTamer tamer;
    private List<Dragon> dragons;
    private Soldier[] soldiers;
    private Empire empire;

    /**
     * Initializes the game with a tamer, random dragons, soldiers, and the empire.
     * Requires: Nothing
     * Modifies: this.tamer, this.dragons, this.soldiers, this.empire
     * Effects: Initializes the game entities and ensures no overlapping positions.
     */
    public GameMap() {
        this.dragons = Arrays.asList(Dragon.generateDragons());
        this.soldiers = Soldier.generateSoldiers();
        this.empire = new Empire();
        this.tamer = new DragonTamer(dragons);
    }

    public DragonTamer getTamer() {
        return tamer;
    }

    public Soldier[] getSoldiers() {
        return soldiers;
    }

    public Empire getEmpire() {
        return empire;
    }

    /**
     * Checks if the tamer has won by reaching the empire with sufficient power.
     * Requires: Nothing
     * Modifies: Nothing
     * Effects: Returns true if tamer's power is greater than the empire's.
     */
    public boolean checkWinCondition() {
        return tamer.getPosX() == empire.getPosX() &&
               tamer.getPosY() == empire.getPosY() &&
               tamer.getTotalPower() > empire.getBattlePower();
    }

    /**
     * Checks if the tamer has lost by encountering a stronger soldier.
     * Requires: Nothing
     * Modifies: Nothing
     * Effects: Returns true if any soldier at the same position has more power than the tamer.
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
     * Adds a new soldier to the map (used in testing).
     * Requires: soldier is not null
     * Modifies: this.soldiers
     * Effects: Adds a soldier to the existing soldiers array.
     */
    public void addSoldier(Soldier soldier) {
        Soldier[] newSoldiers = new Soldier[soldiers.length + 1];
        System.arraycopy(soldiers, 0, newSoldiers, 0, soldiers.length);
        newSoldiers[soldiers.length] = soldier;
        soldiers = newSoldiers;
    }
}
