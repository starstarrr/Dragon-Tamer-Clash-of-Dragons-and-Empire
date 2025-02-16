package model;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class Soldier {
    private int power;
    private int x, y;
    private static final int BOUNDARY_X = 10;
    private static final int BOUNDARY_Y = 10;
    private static Set<String> occupiedPositions = new HashSet<>();

    public Soldier(int power) {
        this.power = power;
        do {
            this.x = new Random().nextInt(BOUNDARY_X);
            this.y = new Random().nextInt(BOUNDARY_Y);
        } while (!occupiedPositions.add(this.x + "," + this.y));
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

    public static Soldier[] generateSoldiers() {
        Random random = new Random();
        int numSoldiers = 4 + random.nextInt(3);
        Soldier[] soldiers = new Soldier[numSoldiers];

        for (int i = 0; i < numSoldiers; i++) {
            int power = 10 + random.nextInt(41);
            soldiers[i] = new Soldier(power);
        }

        return soldiers;
    }
}

