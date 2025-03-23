package model;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

import org.json.JSONObject;

import persistence.Writable;

/**
 * Represents a Dragon in the game.
 * Each dragon has a type, power, position, and summoned state.
 * Dragons are randomly placed but do not overlap with soldiers.
 */
public class Dragon implements Writable {
    private String type;
    private int power;
    private int posX;
    private int posY;
    private boolean summoned;
    private static final int BOUNDARY_X = 10;
    private static final int BOUNDARY_Y = 10;
    private static final int TOTAL_DRAGONS = 6;
    private static final int FIXED_POWER = 30;
    private static Set<String> soldierPositions = new HashSet<>();

    /**
     * Constructs a Dragon with the specified type and power.
     * Effects: Initializes a dragon with a given type and power, and places it at a
     * unique position.
     * Modifies: this
     */
    public Dragon(String type, int power) {
        this.type = type;
        this.power = power;
        Random rand = new Random();
        do {
            this.posX = rand.nextInt(BOUNDARY_X);
            this.posY = rand.nextInt(BOUNDARY_Y);
        } while (soldierPositions.contains(this.posX + "," + this.posY));
        this.summoned = false;
    }

    /**
     * Constructs a Dragon with a fixed power.
     * Effects: Initializes a dragon with a given type and fixed power.
     * Modifies: this
     */
    public Dragon(String type) {
        this(type, FIXED_POWER);
    }

    /**
     * Sets the positions of soldiers to prevent dragon placement conflicts.
     * Effects: Updates the set of occupied positions by soldiers.
     * Modifies: soldierPositions
     */
    public static void setSoldierPositions(Soldier[] soldiers) {
        soldierPositions.clear();
        for (Soldier soldier : soldiers) {
            soldierPositions.add(soldier.getPosX() + "," + soldier.getPosY());
        }
    }

    /**
     * Generates an array of dragons with unique positions.
     * Effects: Creates and returns an array of dragons.
     * Modifies: occupied positions on the map
     */
    public static Dragon[] generateDragons() {
        Dragon[] dragons = new Dragon[TOTAL_DRAGONS];
        Set<String> dragonPositions = new HashSet<>();
        dragonPositions.add("0,9");  
        dragonPositions.add("9,0");  
    
        for (int i = 0; i < TOTAL_DRAGONS; i++) {
            Dragon newDragon;
            do {
                newDragon = new Dragon("Dragon" + (i + 1));
            } while (dragonPositions.contains(newDragon.getPosX() + "," + newDragon.getPosY()));
    
            dragons[i] = newDragon;
            dragonPositions.add(newDragon.getPosX() + "," + newDragon.getPosY());
        }
        return dragons;  
    }

    /**  
     * Checks if the dragon has been summoned.
     * Effects: Returns whether the dragon is summoned.
     */
    public boolean isSummoned() {
        return summoned;
    }

    /**
     * Summons the dragon.
     * Effects: Marks the dragon as summoned.
     * Modifies: this.summoned
     */
    public void summon() {
        this.summoned = true;
    }

    /**
     * Gets the type of the dragon.
     * Effects: Returns the type of the dragon.
     */
    public String getType() {
        return type;
    }

    /**
     * Gets the power of the dragon.
     * Effects: Returns the power of the dragon.
     */
    public int getPower() {
        return power;
    }

    /**
     * Gets the X position of the dragon.
     * Effects: Returns the X coordinate of the dragon.
     */
    public int getPosX() {
        return posX;
    }

    /**
     * Gets the Y position of the dragon.
     * Effects: Returns the Y coordinate of the dragon.
     */
    public int getPosY() {
        return posY;
    }

    /**
     * Converts the Dragon object to a JSON representation.
     * Effects: Returns a JSONObject containing dragon details.
     */
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("type", type);
        json.put("power", power);
        json.put("posX", posX);
        json.put("posY", posY);
        json.put("summoned", summoned);
        return json;
    }

    /**
     * Sets the position of the dragon.
     * Effects: Updates the dragon's position.
     * Modifies: this.posX, this.posY
     */
    public void setPosition(int x, int y) {
        this.posX = x;
        this.posY = y;
    }
}
