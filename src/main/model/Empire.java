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
     */
    public Empire() {
        this.battlePower = FIXED_BATTLE_POWER;
    }

    /**
     * Retrieves the empire's battle power.
     */
    public int getBattlePower() {
        return battlePower;
    }

    /**
     * Determines if the player has won the game by comparing battle power.
     */
    public boolean isDefeated(int totalDragonPower) {
        return totalDragonPower > this.battlePower;
    }

    public int getPosX() {
        return EMPIRE_X;
    }

    public int getPosY() {
        return EMPIRE_Y;
    }

}
