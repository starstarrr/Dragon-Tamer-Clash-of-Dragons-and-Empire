package model;

import org.json.JSONObject;

/**
 * Represents the Empire, which serves as the final opponent in the game.
 * The empire has a fixed battle power that the player must exceed to win.
 */
public class Empire {
    private int battlePower;
    private static final int EMPIRE_X = 9;
    private static final int EMPIRE_Y = 9;
    private static final int FIXED_BATTLE_POWER = 75;

    /**
     * Constructs an Empire with a fixed battle power.
     * Effects: Initializes an empire with a predetermined battle power.
     * Modifies: this
     */
    public Empire() {
        this.battlePower = FIXED_BATTLE_POWER;
    }

    /**
     * Retrieves the empire's battle power.
     * Effects: Returns the current battle power of the empire.
     */
    public int getBattlePower() {
        return battlePower;
    }

    /**
     * Determines if the player has won the game by comparing battle power.
     * Requires: totalDragonPower must be a non-negative integer.
     * Effects: Returns true if the player's total dragon power exceeds the empire's
     * power.
     */
    public boolean isDefeated(int totalDragonPower) {
        return totalDragonPower > this.battlePower;
    }

    /**
     * Gets the X position of the empire.
     * Effects: Returns the fixed X coordinate of the empire.
     */
    public int getPosX() {
        return EMPIRE_X;
    }

    /**
     * Gets the Y position of the empire.
     * Effects: Returns the fixed Y coordinate of the empire.
     */
    public int getPosY() {
        return EMPIRE_Y;
    }

    /**
     * Sets the battle power of the empire.
     * Requires: power must be a non-negative integer.
     * Effects: Updates the battle power of the empire.
     * Modifies: this.battlePower
     */
    public void setBattlePower(int power) {
        this.battlePower = power;
    }

    /**
     * Converts the Empire object to a JSON representation.
     * Effects: Returns a JSONObject containing the empire's details.
     */
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("battlePower", battlePower);
        json.put("posX", EMPIRE_X);
        json.put("posY", EMPIRE_Y);
        return json;
    }

    /**
     * Constructs an Empire with the specified battle power.
     * Requires: battlePower > 0
     * Modifies: this
     * Effects: Initializes an Empire object with the given battlePower value.
     */
    public Empire(int battlePower) {
        this.battlePower = battlePower;
    }

}
