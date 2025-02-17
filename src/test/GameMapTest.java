

import model.*;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

import java.util.List;

public class GameMapTest {
    private GameMap gameMap;
    private DragonTamer tamer;
    private Empire empire;

    @Before
    public void setUp() {
        gameMap = new GameMap();
        tamer = gameMap.getTamer();
        empire = gameMap.getEmpire();
    }

    @Test
    public void testCheckWinConditionTrue() {
        tamer.collectStrongDragons(empire.getBattlePower() + 10);
        tamer.move(empire.getPosX(), empire.getPosY());
        assertTrue(gameMap.checkWinCondition());
    }

    @Test
    public void testCheckWinConditionFalse() {
        tamer.move(empire.getPosX(), empire.getPosY());
        assertFalse(gameMap.checkWinCondition());
    }

    @Test
    public void testCheckLoseConditionTrue() {
        Soldier strongSoldier = new Soldier(tamer.getTotalPower() + 10);
        while (gameMap.positionOccupied(strongSoldier.getPosX(), strongSoldier.getPosY())) {
            strongSoldier = new Soldier(tamer.getTotalPower() + 10);
        }
        gameMap.addSoldier(strongSoldier);
    
        tamer.move(strongSoldier.getPosX() - tamer.getPosX(), strongSoldier.getPosY() - tamer.getPosY());
        assertTrue(gameMap.checkLoseCondition());
    }

    @Test
    public void testCheckLoseConditionFalse() {
        assertFalse(gameMap.checkLoseCondition());
    }

    @Test
    public void testAddSoldier() {
        Soldier newSoldier = new Soldier(20);
        gameMap.addSoldier(newSoldier);
        assertTrue(gameMap.getSoldiers().contains(newSoldier));
    }

    @Test
    public void testAddDragon() {
        Dragon newDragon = new Dragon("Fire", 30);
        gameMap.addDragon(newDragon);
        assertTrue(gameMap.getDragons().contains(newDragon));
    }

    @Test
    public void testPositionOccupiedBySoldier() {
        Soldier testSoldier = gameMap.getSoldiers().get(0);
        assertTrue(gameMap.positionOccupied(testSoldier.getPosX(), testSoldier.getPosY()));
    }

    @Test
    public void testPositionOccupiedByDragon() {
        Dragon testDragon = gameMap.getDragons().get(0);
        assertTrue(gameMap.positionOccupied(testDragon.getPosX(), testDragon.getPosY()));
    }

    @Test
    public void testPositionNotOccupied() {
        assertFalse(gameMap.positionOccupied(0, 0));
    }

    @Test
    public void testSetGameOver() {
        gameMap.setGameOver();
        assertTrue(gameMap.isGameOver());
    }

    @Test
    public void testIsGameOverInitialState() {
        assertFalse(gameMap.isGameOver());
    }
}
