package model;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class Dragon {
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

    public Dragon(String type) {
        this(type, FIXED_POWER);
    }

    public static void setSoldierPositions(Soldier[] soldiers) {
        soldierPositions.clear();
        for (Soldier soldier : soldiers) {
            soldierPositions.add(soldier.getPosX() + "," + soldier.getPosY());
        }
    }

    public static Dragon[] generateDragons() {
        Dragon[] dragons = new Dragon[TOTAL_DRAGONS];
        Set<String> dragonPositions = new HashSet<>();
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

    public boolean isSummoned() {
        return summoned;
    }

    public void summon() {
        this.summoned = true;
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
}
