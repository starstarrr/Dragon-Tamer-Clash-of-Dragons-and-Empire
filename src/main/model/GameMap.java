package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents the game map, containing the tamer, dragons, soldiers, and the
 * empire.
 * It manages movement, interactions, win/loss conditions, and overall game
 * state.
 */
public class GameMap {
    private DragonTamer tamer;
    private List<Dragon> dragons;
    private List<Soldier> soldiers;
    private Empire empire;
    private boolean gameOver;

    public GameMap() {
        this.soldiers = new ArrayList<>(List.of(Soldier.generateSoldiers()));
        this.dragons = new ArrayList<>(List.of(Dragon.generateDragons()));
        Dragon.setSoldierPositions(soldiers.toArray(new Soldier[0]));
        this.empire = new Empire();
        this.tamer = new DragonTamer(dragons);
        this.gameOver = false;
    }

    public DragonTamer getTamer() {
        return tamer;
    }

    public List<Dragon> getDragons() {
        return dragons;
    }

    public List<Soldier> getSoldiers() {
        return soldiers;
    }

    public Empire getEmpire() {
        return empire;
    }

    public boolean checkWinCondition() {
        return tamer.getPosX() == empire.getPosX()
                &&
                tamer.getPosY() == empire.getPosY()
                &&
                tamer.getTotalPower() > empire.getBattlePower();
    }

    public boolean checkLoseCondition() {
        for (Soldier soldier : soldiers) {
            if (soldier.getPosX() == tamer.getPosX() && soldier.getPosY() == tamer.getPosY()) {
                return tamer.getTotalPower() < soldier.getPower();
            }
        }
        return false;
    }

    public void setGameOver() {
        this.gameOver = true;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public void addSoldier(Soldier soldier) {
        if (soldier != null) {
            soldiers.add(soldier);
        }
    }

    public void addDragon(Dragon dragon) {
        if (dragon != null) {
            dragons.add(dragon);
        }
    }
}
