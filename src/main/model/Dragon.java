package model;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;
import org.json.JSONObject;

import persistence.Writable;

/**
 * Represents a Dragon in the game.
 * Each dragon has a type, power, and a position on the map.
 * Dragons can be summoned by the tamer and must not overlap with soldiers.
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
    private static Set<String> soldierPositions = new HashSet<>(); // Stores soldier positions to avoid overlap

    /**
     * Constructs a Dragon with a given type and power, ensuring it does not overlap
     * with soldiers.
     * Requires: type is a non-null string, power is a positive integer.
     * Modifies: this.type, this.power, this.x, this.y, this.summoned
     * Effects: Initializes a dragon with a random position that does not overlap
     * with any soldier.
     */
    public Dragon(String type, int power) {
        this.type = type;
        this.power = power;
        do {
            this.posX = new Random().nextInt(BOUNDARY_X);
            this.posY = new Random().nextInt(BOUNDARY_Y);
        } while (soldierPositions.contains(this.posX + "," + this.posY)); // Ensures no overlap with soldiers
        this.summoned = false;
    }

    public String getType() {
        return type;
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

    /**
     * Checks if the dragon has been summoned.
     * Requires: Nothing
     * Modifies: Nothing
     * Effects: Returns true if the dragon has been summoned, otherwise returns
     * false.
     */
    public boolean isSummoned() {
        return summoned;
    }

    /**
     * Marks this dragon as summoned.
     * Requires: Dragon must not have been summoned before.
     * Modifies: this.summoned
     * Effects: Sets the summoned status of this dragon to true.
     */
    public void summon() {
        this.summoned = true;
    }

    /**
     * Stores the positions of all soldiers to prevent dragons from overlapping with
     * them.
     * Requires: soldiers is a valid array of Soldier objects.
     * Modifies: soldierPositions
     * Effects: Updates soldierPositions with the coordinates of each soldier.
     */
    public static void setSoldierPositions(Soldier[] soldiers) {
        soldierPositions.clear();
        for (Soldier soldier : soldiers) {
            soldierPositions.add(soldier.getPosX() + "," + soldier.getPosY());
        }
    }

    /**
     * Generates an array of dragons with unique positions, ensuring they do not
     * overlap with soldiers or each other.
     * Requires: Nothing
     * Modifies: Dragon instances and their positions
     * Effects: Returns an array of TOTAL_DRAGONS dragons, each with a unique
     * position.
     */
    public static Dragon[] generateDragons() {
        Dragon[] dragons = new Dragon[TOTAL_DRAGONS];
        Set<String> dragonPositions = new HashSet<>();

        for (int i = 0; i < TOTAL_DRAGONS; i++) {
            Dragon newDragon;
            do {
                newDragon = new Dragon("Dragon" + (i + 1), 10 + new Random().nextInt(41));
            } while (dragonPositions.contains(newDragon.getPosX() + ","
                    + newDragon.getPosY())); // Ensures unique dragon positions

            dragons[i] = newDragon;
            dragonPositions.add(newDragon.getPosX() + "," + newDragon.getPosY());
        }

        return dragons;
    }


    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("type", type);
        json.put("power", power);
        json.put("posX", posX);
        json.put("posY", posY);
        json.put("summoned", summoned);
        return json;
    }
}
