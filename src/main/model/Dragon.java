package model;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class Dragon {
    private String type;
    private int power;
    private int x, y;
    private boolean summoned;
    private static final int BOUNDARY_X = 10;
    private static final int BOUNDARY_Y = 10;
    private static final int TOTAL_DRAGONS = 6;
    private static Set<String> soldierPositions = new HashSet<>(); // 记录士兵位置，避免重叠

    public Dragon(String type, int power) {
        this.type = type;
        this.power = power;
        do {
            this.x = new Random().nextInt(BOUNDARY_X);
            this.y = new Random().nextInt(BOUNDARY_Y);
        } while (soldierPositions.contains(this.x + "," + this.y)); // 确保不会与士兵重叠
        this.summoned = false;
    }

    public String getType() {
        return type;
    }

    public int getPower() {
        return power;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public boolean isSummoned() {
        return summoned;
    }

    public void summon() {
        this.summoned = true;
    }

    public static void setSoldierPositions(Soldier[] soldiers) {
        soldierPositions.clear(); // 先清空，避免重复调用导致数据错误
        for (Soldier soldier : soldiers) {
            soldierPositions.add(soldier.getX() + "," + soldier.getY());
        }
    }

    public static Dragon[] generateDragons() {
        Dragon[] dragons = new Dragon[TOTAL_DRAGONS];
        Set<String> dragonPositions = new HashSet<>();

        for (int i = 0; i < TOTAL_DRAGONS; i++) {
            Dragon newDragon;
            do {
                newDragon = new Dragon("Dragon" + (i + 1), 10 + new Random().nextInt(41));
            } while (dragonPositions.contains(newDragon.getX() + "," + newDragon.getY())); // 确保龙不会重叠

            dragons[i] = newDragon;
            dragonPositions.add(newDragon.getX() + "," + newDragon.getY());
        }

        return dragons;
    }
}
