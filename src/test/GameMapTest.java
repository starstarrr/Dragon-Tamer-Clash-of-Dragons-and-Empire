

import model.GameMap;
import model.DragonTamer;
import model.Empire;
import model.Dragon;
import model.Soldier;

import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class GameMapTest {
    private GameMap gameMap;
    private DragonTamer tamer;
    private Empire empire;

    @BeforeEach
    public void setUp() {
        gameMap = new GameMap();
        tamer = gameMap.getTamer();
        empire = gameMap.getEmpire();
    }

    @Test
    public void testSetEmpire() {
        Empire newEmpire = new Empire(100);
        gameMap.setEmpire(newEmpire);
        assertEquals(newEmpire, gameMap.getEmpire(), "Empire should be updated with the new empire object.");
    }

    @Test
    public void testAddSoldier() {
        Soldier newSoldier = new Soldier(2, 2, 25);
        gameMap.addSoldier(newSoldier);
        
        assertTrue(gameMap.getSoldiers().contains(newSoldier), "New soldier should be added to the game.");
    }

    @Test
    public void testAddDragon() {
        Dragon newDragon = new Dragon("New Dragon", 35);
        gameMap.addDragon(newDragon);

        assertTrue(gameMap.getDragons().contains(newDragon), "New dragon should be added to the game.");
        assertEquals(7, gameMap.getDragons().size(), "Total number of dragons should be 7 after adding one.");
    }

    @Test
    public void testCheckWinConditionTrue() {
        tamer.collectStrongDragons(empire.getBattlePower() + 10);
        tamer.moveTo(empire.getPosX(), empire.getPosY());

        assertTrue(gameMap.checkWinCondition(), "Tamer should win if his total power is greater than Empire's power.");
    }

    @Test
    public void testCheckWinConditionFalse() {
        tamer.moveTo(empire.getPosX(), empire.getPosY());
        assertFalse(gameMap.checkWinCondition(), "Tamer should not win if his power is insufficient.");
    }

    @Test
    public void testCheckLoseConditionTrue() {
        Soldier strongSoldier = new Soldier(0, 0, 100);
        gameMap.addSoldier(strongSoldier);
        tamer.moveTo(strongSoldier.getPosX(), strongSoldier.getPosY());

        assertTrue(gameMap.checkLoseCondition(), "Tamer should lose if he encounters a stronger soldier.");
    }

    @Test
    public void testCheckLoseConditionFalse() {
        assertFalse(gameMap.checkLoseCondition(), "Tamer should not lose when no soldier is encountered.");
    }

    @Test
    public void testToJson() {
        JSONObject json = gameMap.toJson();
        assertNotNull(json);
        assertTrue(json.has("tamer"));
        assertTrue(json.has("dragons"));
        assertTrue(json.has("gameOver"));
    }

    @Test
    public void testGetTamer() {
        assertNotNull(gameMap.getTamer(), "Tamer should not be null.");
    }

    @Test
    public void testGetEmpire() {
        assertNotNull(gameMap.getEmpire(), "Empire should not be null.");
    }

    @Test
    public void testGetDragons() {
        assertNotNull(gameMap.getDragons(), "Dragons list should not be null.");
        assertEquals(6, gameMap.getDragons().size(), "Initial number of dragons should be 6.");
    }

    @Test
    public void testGetSoldiers() {
        assertNotNull(gameMap.getSoldiers(), "Soldiers list should not be null.");
        assertTrue(gameMap.getSoldiers().size() > 0, "There should be at least one soldier.");
    }
}
