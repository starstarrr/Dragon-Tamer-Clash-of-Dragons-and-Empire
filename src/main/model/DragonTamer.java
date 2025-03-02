package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

/**
 * Represents the Dragon Tamer controlled by the player.
 * The tamer can move, collect dragons, and interact with the game world.
 * The tamer's strength depends on the power of collected dragons.
 */

public class DragonTamer implements Writable {
    private int posX;
    private int posY;
    private List<Dragon> collectedDragons;
    private static final int BOUNDARY_X = 10;
    private static final int BOUNDARY_Y = 10;
    private List<Dragon> availableDragons;

    /**
     * Constructs a DragonTamer at the initial position.
     * Requires: Nothing
     * Modifies: this.posX, this.posY, this.collectedDragons, this.availableDragons
     * Effects: Initializes the tamer's position and creates empty lists for
     * dragons.
     */
    public DragonTamer(List<Dragon> availableDragons) {
        this.posX = 0;
        this.posY = 0;
        this.collectedDragons = new ArrayList<>();
        this.availableDragons = availableDragons;
    }

    /**
     * Moves the dragon tamer within the screen boundary.
     * Requires: dx, dy must keep tamer within screen bounds
     * Modifies: this.posX, this.posY
     * Effects: Updates the position if within screen boundaries.
     */
    public void move(int dx, int dy) {
        int newX = this.posX + dx;
        int newY = this.posY + dy;
        if (newX >= 0 && newX < BOUNDARY_X && newY >= 0 && newY < BOUNDARY_Y) {
            this.posX = newX;
            this.posY = newY;
        }
    }

    public int getPosX() {
        return posX;
    }

    public int getPosY() {
        return posY;
    }

    /**
     * Summons a dragon to join the tamer's collection.
     * Requires: dragon should not be null and must not be summoned before
     * Modifies: this.collectedDragons, dragon
     * Effects: Adds the given dragon to the collection and marks it as summoned.
     */
    public void summonDragon(Dragon dragon) {
        if (!dragon.isSummoned()) {
            dragon.summon();
            collectedDragons.add(dragon);
        }
    }

    /**
     * Computes the total battle power of collected dragons using a simple loop.
     * Requires: collectedDragons may be empty
     * Modifies: nothing
     * Effects: Returns the sum of all collected dragons' power.
     */
    public int getTotalPower() {
        int totalPower = 0;
        for (Dragon dragon : collectedDragons) {
            totalPower += dragon.getPower();
        }
        return totalPower;
    }

    /**
     * Gets the list of collected dragons.
     * Requires: nothing
     * Modifies: nothing
     * Effects: Returns the list of dragons with details.
     */
    public List<Dragon> getCollectedDragons() {
        return collectedDragons;
    }

    /**
     * Collects enough dragons to reach the given total battle power.
     * Requires: power >= 0
     * Modifies: this.collectedDragons, availableDragons
     * Effects: Iterates through available dragons and summons them until reaching
     * the given power.
     */
    public void collectStrongDragons(int power) {
        int accumulatedPower = 0;

        for (Dragon dragon : availableDragons) {
            if (!dragon.isSummoned()) {
                summonDragon(dragon);
                accumulatedPower += dragon.getPower();
            }
            if (accumulatedPower >= power) {
                break;
            }
        }
    }

    /**
     * Moves the dragon tamer to a specific position if within bounds.
     * Requires: x and y must be within screen boundaries.
     * Modifies: this.posX, this.posY
     * Effects: Sets the tamer's position to (x, y) if within bounds.
     */
    public void moveTo(int x, int y) {
        if (x >= 0 && x < BOUNDARY_X && y >= 0 && y < BOUNDARY_Y) {
            this.posX = x;
            this.posY = y;
        }
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("posX", posX);
        json.put("posY", posY);

        JSONArray collected = new JSONArray();
        for (Dragon d : collectedDragons) {
            collected.put(d.toJson());
        }
        json.put("collectedDragons", collected);

        JSONArray available = new JSONArray();
        for (Dragon d : availableDragons) {
            available.put(d.toJson());
        }
        json.put("availableDragons", available);


        return json;
    }

}
