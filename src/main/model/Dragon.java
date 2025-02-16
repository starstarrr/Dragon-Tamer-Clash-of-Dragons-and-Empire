package model;

import java.util.Random;

public class Dragon {
    private String type;
    private int power;
    private int x, y;
    private boolean summoned;
    private static final int BOUNDARY_X = 10;
    private static final int BOUNDARY_Y = 10;

    public Dragon(String type, int power) {
        this.type = type;
        this.power = power;
        this.x = new Random().nextInt(BOUNDARY_X);
        this.y = new Random().nextInt(BOUNDARY_Y);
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
    
}