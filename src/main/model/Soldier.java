package model;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class Soldier {
    private int power;
    private int posX;
    private int posY;
    private static final int BOUNDARY_X = 10;
    private static final int BOUNDARY_Y = 10;
    private static final int TOTAL_SOLDIERS = 4;
    private static final int FIXED_POWER = 20;

    public Soldier() {
        this.power = FIXED_POWER;
    }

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

    public static Soldier[] generateSoldiers() {
        Soldier[] soldiers = new Soldier[TOTAL_SOLDIERS];
        Set<String> occupiedPositions = new HashSet<>();
        for (int i = 0; i < TOTAL_SOLDIERS; i++) {
            soldiers[i] = new Soldier();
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
}
