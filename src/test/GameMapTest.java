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
    public void testGameStartsNotOver() {
        assertFalse(gameMap.isGameOver(), "Game should not be over at the start.");
    }

    @Test
    public void testCheckWinConditionFalseAtStart() {
        assertFalse(gameMap.checkWinCondition(), "Win condition should be false at the start.");
    }

    @Test
    public void testCheckWinConditionTrue() {
        tamer.collectStrongDragons(empire.getBattlePower() + 10);
        tamer.moveTo(empire.getPosX(), empire.getPosY());

        assertTrue(gameMap.checkWinCondition(), "Tamer should win if he has more power than empire.");
    }

    @Test
    public void testCheckLoseConditionFalseAtStart() {
        assertFalse(gameMap.checkLoseCondition(), "Lose condition should be false at the start.");
    }

    @Test
    public void testCheckLoseConditionTrue() {

        Soldier strongSoldier = new Soldier();
        while (strongSoldier.getPower() <= tamer.getTotalPower()) {
            strongSoldier = new Soldier();
        }

        gameMap.addSoldier(strongSoldier);
        tamer.moveTo(strongSoldier.getPosX(), strongSoldier.getPosY());

        assertTrue(gameMap.checkLoseCondition(), "Tamer should lose if encountering a stronger soldier.");
    }

    @Test
    public void testSetGameOver() {
        gameMap.setGameOver();
        assertTrue(gameMap.isGameOver(), "Game should be over after calling setGameOver().");
    }

    @Test
    public void testAddDragon() {
        Dragon newDragon = new Dragon("Extra Dragon", 40);
        gameMap.addDragon(newDragon);
        assertTrue(gameMap.getDragons().contains(newDragon), "Dragon should be added to the game map.");
        assertEquals(7, gameMap.getDragons().size(), "Total number of dragons should be 7 after adding one.");
    }

    @Test
    public void testGetTamer() {
        assertNotNull(gameMap.getTamer(), "Tamer should not be null.");
    }

    @Test
    public void testGetDragons() {
        assertEquals(6, gameMap.getDragons().size(), "Initial number of dragons should be 6.");
    }

    @Test
    public void testGetSoldiers() {
        assertNotNull(gameMap.getSoldiers(), "Soldiers list should not be null.");
        assertTrue(gameMap.getSoldiers().size() > 0, "There should be at least one soldier.");
    }

    @Test
    public void testGetEmpire() {
        assertNotNull(gameMap.getEmpire(), "Empire should not be null.");
    }

    @Test
    void testCheckWinConditionWrongPosition() {
        tamer.moveTo(empire.getPosX() - 1, empire.getPosY());
        tamer.summonDragon(new Dragon("Fire Dragon", 100));
        assertFalse(gameMap.checkWinCondition());
    }

    @Test
    void testToJson() {
        JSONObject json = gameMap.toJson();
        assertNotNull(json);
        assertTrue(json.has("tamer"));
        assertTrue(json.has("dragons"));
        assertTrue(json.has("gameOver"));
    }

}
