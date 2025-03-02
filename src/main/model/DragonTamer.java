package model;

import java.util.ArrayList;
import java.util.List;

public class DragonTamer {
    private int posX;
    private int posY;
    private List<Dragon> collectedDragons;
    private static final int BOUNDARY_X = 10;
    private static final int BOUNDARY_Y = 10;
    private List<Dragon> availableDragons;

    public DragonTamer(List<Dragon> availableDragons) {
        this.posX = 0;
        this.posY = 0;
        this.collectedDragons = new ArrayList<>();
        this.availableDragons = availableDragons;
    }

    public void move(int dx, int dy) {
        int newX = this.posX + dx;
        int newY = this.posY + dy;
        if (newX >= 0 && newX < BOUNDARY_X && newY >= 0 && newY < BOUNDARY_Y) {
            this.posX = newX;
            this.posY = newY;
        }
    }

    public int getPosX() {
        return posX;
    }

    public int getPosY() {
        return posY;
    }

    public void summonDragon(Dragon dragon) {
        if (!dragon.isSummoned()) {
            dragon.summon();
            collectedDragons.add(dragon);
        }
    }

    public List<Dragon> getCollectedDragons() {
        return collectedDragons;
    }

    public int getTotalPower() {
        int totalPower = 0;
        for (Dragon dragon : collectedDragons) {
            totalPower += dragon.getPower();
        }
        return totalPower;
    }

    public void collectStrongDragons(int power) {
        int accumulatedPower = 0;
        for (Dragon dragon : availableDragons) {
            if (!dragon.isSummoned()) {
                summonDragon(dragon);
                accumulatedPower += dragon.getPower();
            }
            if (accumulatedPower >= power) {
                break;
            }
        }
    }


    public void moveTo(int x, int y) {
        if (x >= 0 && x < BOUNDARY_X && y >= 0 && y < BOUNDARY_Y) {
            this.posX = x;
            this.posY = y;
        }
    }
}
