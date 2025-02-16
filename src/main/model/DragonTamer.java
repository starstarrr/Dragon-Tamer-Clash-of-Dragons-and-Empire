package model;

import java.util.ArrayList;
import java.util.List;

public class DragonTamer {
    private int x, y;
    private List<Dragon> collectedDragons;
    private static final int BOUNDARY_X = 10;
    private static final int BOUNDARY_Y = 10;

    public DragonTamer() {
        this.x = 0;
        this.y = 0;
        this.collectedDragons = new ArrayList<>();
    }

    // Moves the dragon tamer within the screen boundary
    // Requires: dx, dy must keep tamer within screen bounds
    // Modifies: this.x, this.y
    // Effects: Updates the position if within screen boundaries
    public void move(int dx, int dy) {
        
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    // Summons a dragon to join the tamer's collection
    // Requires: dragon should not be null
    // Modifies: this.collectedDragons
    // Effects: Adds the given dragon to the collection
    public void summonDragon(Dragon dragon) {
        
    }

    // Computes the total battle power of collected dragons using a simple loop
    // Requires: collectedDragons may be empty
    // Modifies: nothing
    // Effects: Returns the sum of all collected dragons' power
    public int getTotalPower() {
        return 0;
    }

    // Gets the list of collected dragons
    // Requires: nothing
    // Modifies: nothing
    // Effects: Returns the list of dragons with details
    public List<Dragon> getCollectedDragons() {
        return null;
    }
}
