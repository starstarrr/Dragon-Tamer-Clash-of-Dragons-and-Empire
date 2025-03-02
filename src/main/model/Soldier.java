package model;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

import org.json.JSONObject;

import persistence.Writable;

/**
 * Represents a Soldier in the game.
 * Soldiers have power levels and unique positions on the map.
 * The tamer must have more power to defeat them; otherwise, the game ends.
 */
public class Soldier implements Writable {
    private int power;
    private int posX;
    private int posY;
    private static final int BOUNDARY_X = 10;
    private static final int BOUNDARY_Y = 10;
    private static final int MIN_SOLDIERS = 3;
    private static final int MAX_SOLDIERS = 5;

    /**
     * Requires: power must be a positive integer.
     * Modifies: this.power
     * Effects: Initializes the soldier with the given power.
     */
    public Soldier(int power) {
        this.power = power;
    }

    /**
     * Requires: occupiedPositions is a valid Set of already occupied positions.
     * Modifies: this.x, this.y, occupiedPositions
     * Effects: Assigns a unique position to the soldier within the defined
     * boundary.
     */
    public void setPosition(Set<String> occupiedPositions) {
        Random random = new Random();
        String pos;
        do {
            this.posX = random.nextInt(BOUNDARY_X);
            this.posY = random.nextInt(BOUNDARY_Y);
            pos = this.posX + "," + this.posY;
        } while (occupiedPositions.contains(pos)); // Ensure no overlap
        occupiedPositions.add(pos);
    }

    /**
     * Requires: Nothing
     * Modifies: Soldiers' positions and ensures uniqueness in occupied positions.
     * Effects: Returns an array of soldiers (4 to 8 in quantity) with unique
     * positions.
     */
    public static Soldier[] generateSoldiers() {
        Random random = new Random();
        int numSoldiers = MIN_SOLDIERS + random.nextInt(MAX_SOLDIERS - MIN_SOLDIERS + 1);
        Soldier[] soldiers = new Soldier[numSoldiers];
        Set<String> occupiedPositions = new HashSet<>();

        for (int i = 0; i < numSoldiers; i++) {
            soldiers[i] = new Soldier(10 + random.nextInt(41)); // Power between 10-50
            soldiers[i].setPosition(occupiedPositions);
        }

        return soldiers;
    }

    public int getPower() {
        return power;
    }

    public int getPosX() {
        return posX;
    }

    public int getPosY() {
        return posY;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("power", power);
        json.put("posX", posX);
        json.put("posY", posY);
        return json;
    }
}
