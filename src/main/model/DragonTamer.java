package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

/**
 * Represents a Dragon Tamer in the game.
 * The tamer has a position on the map and collects dragons.
 * The tamer can move, summon dragons, and calculate total power.
 */
public class DragonTamer implements Writable {
    private int posX;
    private int posY;
    private List<Dragon> collectedDragons;
    private static final int BOUNDARY_X = 10;
    private static final int BOUNDARY_Y = 10;
    private List<Dragon> availableDragons;

    /**
     * Constructs a DragonTamer with a list of available dragons.
     * Effects: Initializes a tamer at position (0,0) with an empty collection of
     * dragons.
     * Modifies: this
     */
    public DragonTamer(List<Dragon> availableDragons) {
        this.posX = 0;
        this.posY = 0;
        this.collectedDragons = new ArrayList<>();
        this.availableDragons = availableDragons;
    }

    /**
     * Constructs a DragonTamer with no available dragons.
     * Effects: Initializes a tamer at position (0,0) with an empty collection of
     * dragons.
     * Modifies: this
     */
    public DragonTamer() {
        this.posX = 0;
        this.posY = 0;
        this.collectedDragons = new ArrayList<>();
        this.availableDragons = new ArrayList<>();
    }

    /**
     * Moves the tamer by a specified distance.
     * Requires: dx and dy must be within valid movement bounds.
     * Effects: Updates the tamer's position.
     * Modifies: this.posX, this.posY
     */
    public void move(int dx, int dy) {
        int newX = this.posX + dx;
        int newY = this.posY + dy;
        if (newX >= 0 && newX < BOUNDARY_X && newY >= 0 && newY < BOUNDARY_Y) {
            this.posX = newX;
            this.posY = newY;
        }
    }

    /**
     * Sets the tamer's position.
     * Effects: Updates the tamer's position.
     * Modifies: this.posX, this.posY
     */
    public void setPosition(int x, int y) {
        this.posX = x;
        this.posY = y;
    }

    /**
     * Gets the X position of the tamer.
     * Effects: Returns the tamer's X coordinate.
     */
    public int getPosX() {
        return posX;
    }

    /**
     * Gets the Y position of the tamer.
     * Effects: Returns the tamer's Y coordinate.
     */
    public int getPosY() {
        return posY;
    }

    /**
     * Summons a dragon and adds it to the tamer's collection.
     * Requires: The dragon must not already be collected.
     * Effects: Adds the dragon to the collected list.
     * Modifies: this.collectedDragons
     */
    public void summonDragon(Dragon dragon) {
        if (!collectedDragons.contains(dragon)) {
            collectedDragons.add(dragon);
        }
    }

    /**
     * Gets the list of collected dragons.
     * Effects: Returns the list of collected dragons.
     */
    public List<Dragon> getCollectedDragons() {
        StringBuilder logMessage = new StringBuilder("🐉 Collected Dragons:\n");

        if (collectedDragons.isEmpty()) {
            logMessage.append("No dragons have been collected yet.");
        } else {
            for (Dragon dragon : collectedDragons) {
                logMessage.append(" - ")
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
        EventLog.getInstance().logEvent(new Event(logMessage.toString().trim()));

        return collectedDragons;
    }

    /**
     * Sets the collected dragons.
     * Effects: Updates the collected dragons list.
     * Modifies: this.collectedDragons
     */
    public void setCollectedDragons(List<Dragon> dragons) {
        this.collectedDragons = dragons;
    }

    /**
     * Sets the available dragons in the game.
     * Effects: Updates the available dragons list.
     * Modifies: this.availableDragons
     */
    public void setAvailableDragons(List<Dragon> dragons) {
        this.availableDragons = dragons;
    }

    /**
     * Calculates the total power of all collected dragons.
     * Effects: Returns the sum of power of all collected dragons.
     */
    public int getTotalPower() {
        int totalPower = 0;
        for (Dragon dragon : collectedDragons) {
            totalPower += dragon.getPower();
        }
        return totalPower;
    }

    /**
     * Collects dragons until a specified power threshold is reached.
     * Requires: power > 0
     * Effects: Adds dragons to the collected list until the threshold is met.
     * Modifies: this.collectedDragons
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
     * Moves the tamer to a specific position.
     * Requires: The target position must be within the map bounds.
     * Effects: Updates the tamer's position.
     * Modifies: this.posX, this.posY
     */
    public void moveTo(int x, int y) {
        if (x >= 0 && x < BOUNDARY_X && y >= 0 && y < BOUNDARY_Y) {
            this.posX = x;
            this.posY = y;
        }
    }

    /**
     * Converts the DragonTamer object to a JSON representation.
     * Effects: Returns a JSONObject containing tamer details.
     */
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("posX", posX);
        json.put("posY", posY);

        JSONArray collectedDragonsArray = new JSONArray();
        for (Dragon d : collectedDragons) {
            collectedDragonsArray.put(d.toJson());
        }
        json.put("collectedDragons", collectedDragonsArray);

        JSONArray availableDragonsArray = new JSONArray();
        for (Dragon d : availableDragons) {
            availableDragonsArray.put(d.toJson());
        }
        json.put("availableDragons", availableDragonsArray);

        return json;
    }

}
