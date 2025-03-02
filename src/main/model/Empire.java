package model;

import java.util.Random;

import org.json.JSONObject;

import persistence.Writable;

/**
 * Represents the Empire, which serves as the final opponent in the game.
 * The empire has a randomly assigned battle power that the player must exceed
 * to win.
 */
public class Empire implements Writable {
    private int battlePower;
    private static final int MIN_POWER = 50;
    private static final int MAX_POWER = 100;
    private static final int EMPIRE_X = 9;
    private static final int EMPIRE_Y = 9;

    /**
     * Constructs an Empire with a random battle power within the predefined range.
     * Requires: Nothing
     * Modifies: this.battlePower
     * Effects: Initializes the empire with a randomly assigned battle power between
     * MIN_POWER and MAX_POWER.
     */
    public Empire() {
        this.battlePower = MIN_POWER + new Random().nextInt(MAX_POWER - MIN_POWER + 1);
    }

    /**
     * Retrieves the empire's battle power.
     * Requires: Nothing
     * Modifies: Nothing
     * Effects: Returns the current battle power of the empire.
     */
    public int getBattlePower() {
        return battlePower;
    }

    /**
     * Determines if the player has won the game by comparing battle power.
     * Requires: totalDragonPower must be a non-negative integer.
     * Modifies: Nothing
     * Effects: Returns true if the total power of the dragons is greater than the
     * empire’s power, otherwise false.
     */
    public boolean isDefeated(int totalDragonPower) {
        return totalDragonPower > this.battlePower;
    }

    public int getPosX() {
        return EMPIRE_X;
    }

    /**
     * Gets the fixed Y position of the empire.
     * Requires: Nothing
     * Modifies: Nothing
     * Effects: Returns the Y coordinate of the empire (always 9).
     */
    public int getPosY() {
        return EMPIRE_Y;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("battlePower", battlePower);

        json.put("posX", EMPIRE_X);
        json.put("posY", EMPIRE_Y);

        return json;
    }

}
