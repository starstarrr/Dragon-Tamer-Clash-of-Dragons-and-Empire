package model;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class Soldier {
    private int power;
    private int x, y;
    private static final int BOUNDARY_X = 10;
    private static final int BOUNDARY_Y = 10;
    private static final int MIN_SOLDIERS = 4;
    private static final int MAX_SOLDIERS = 8;

    public Soldier(int power) {
        
    }

    public void setPosition(Set<String> occupiedPositions) {
        
    }

    public int getPower() {
        return 0;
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
