package model;

import java.util.Random;

public class Soldier {
    private int power;
    private int x, y;
    private static final int BOUNDARY_X = 10;
    private static final int BOUNDARY_Y = 10;
    private static final int MIN_SOLDIERS = 4;
    private static final int MAX_SOLDIERS = 8;

    public Soldier(int power) {
        
    }

    public int getPower() {
        return -1;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public static Soldier[] generateSoldiers() {
        return null;
    }
}
