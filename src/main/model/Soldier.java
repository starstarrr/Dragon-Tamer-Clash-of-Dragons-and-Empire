package model;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

/**
 * Represents a Soldier in the game.
 * Soldiers have a fixed power and unique positions on the map.
 */
public class Soldier {
    private int power;
    private int posX;
    private int posY;
    private static final int BOUNDARY_X = 10;
    private static final int BOUNDARY_Y = 10;
    private static final int TOTAL_SOLDIERS = 4;
    private static final int FIXED_POWER = 20;

    /**
     * Constructs a Soldier with a fixed power.
     * Effects: Initializes a soldier with a fixed power value.
     * Modifies: this
     */
    public Soldier() {
        this.power = FIXED_POWER;
    }

    /**
     * Sets a unique position for the soldier on the map.
     * Requires: occupiedPositions is a valid set tracking occupied positions.
     * Effects: Updates the soldier's position ensuring no overlap.
     * Modifies: this.posX, this.posY
     */
    public void setPosition(Set<String> occupiedPositions) {
        Random rand = new Random();
        String pos;
        do {
            this.posX = rand.nextInt(BOUNDARY_X);
            this.posY = rand.nextInt(BOUNDARY_Y);
            pos = this.posX + "," + this.posY;
        } while (occupiedPositions.contains(pos));
        occupiedPositions.add(pos);
    }

    /**
     * Manually sets the soldier's position on the map.
     * Effects: Updates the soldier's coordinates.
     * Modifies: this.posX, this.posY
     */
    public void setPosition(int x, int y) {
        this.posX = x;
        this.posY = y;
    }

    /**
     * Generates an array of soldiers with unique positions.
     * Effects: Returns an array of soldiers with distinct positions.
     */
    public static Soldier[] generateSoldiers() {
        Soldier[] soldiers = new Soldier[TOTAL_SOLDIERS];
        Set<String> occupiedPositions = new HashSet<>();
        occupiedPositions.add("0,9");
        occupiedPositions.add("9,0"); // 避免和 Empire 重叠

        for (int i = 0; i < TOTAL_SOLDIERS; i++) {
            soldiers[i] = new Soldier();
            soldiers[i].setPosition(occupiedPositions);
        }
        return soldiers;
    }

    /**
     * Retrieves the soldier's power.
     * Effects: Returns the power level of this soldier.
     */
    public int getPower() {
        return power;
    }

    /**
     * Retrieves the soldier's X-coordinate.
     * Effects: Returns the X position of this soldier.
     */
    public int getPosX() {
        return posX;
    }

    /**
     * Retrieves the soldier's Y-coordinate.
     * Effects: Returns the Y position of this soldier.
     */
    public int getPosY() {
        return posY;
    }

    /**
     * Sets the soldier's power level.
     * Effects: Updates the soldier's power value.
     * Modifies: this.power
     */
    public void setPower(int power) {
        this.power = power;
    }

    /**
     * Constructs a Soldier with specified position and power.
     * Requires: x, y are valid positions within the grid boundaries.
     * Modifies: this
     * Effects: Initializes a soldier with the given position and power.
     */
    public Soldier(int x, int y, int power) {
        this.posX = x;
        this.posY = y;
        this.power = power;
    }

}
