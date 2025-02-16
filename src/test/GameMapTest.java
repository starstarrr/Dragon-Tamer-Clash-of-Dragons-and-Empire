import model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.HashSet;
import java.util.Set;

/**
 * Unit tests for the GameMap class.
 */
public class GameMapTest {
    private GameMap game;

    @BeforeEach
    public void setUp() {
        game = new GameMap();
    }

    @Test
    public void testWinCondition() {
        game.getTamer().collectStrongDragons(200);
        game.getTamer().moveTo(game.getEmpire().getPosX(), game.getEmpire().getPosY());
        assertTrue(game.checkWinCondition(), "Tamer should win when reaching the empire with enough power.");
    }

    @Test
    public void testLoseCondition() {
        Soldier strongSoldier = new Soldier(game.getTamer().getTotalPower() + 10);
        Set<String> occupiedPositions = new HashSet<>();
        game.getTamer().moveTo(5, 5); // Ensure tamer moves to a new position
        strongSoldier.setPosition(occupiedPositions);

        game.addSoldier(strongSoldier);
        game.getTamer().moveTo(strongSoldier.getPosX(), strongSoldier.getPosY());

        assertTrue(game.checkLoseCondition(), "Tamer should lose when encountering a stronger soldier.");
    }

    @Test
    public void testTamerDoesNotLoseWhenStronger() {
        Soldier weakSoldier = new Soldier(game.getTamer().getTotalPower() - 10);
        Set<String> occupiedPositions = new HashSet<>();
        game.getTamer().moveTo(3, 3);
        weakSoldier.setPosition(occupiedPositions);

        game.addSoldier(weakSoldier);
        game.getTamer().moveTo(weakSoldier.getPosX(), weakSoldier.getPosY());

        assertFalse(game.checkLoseCondition(), "Tamer should not lose when stronger than the soldier.");
    }

    @Test
    public void testAddSoldier() {
        Soldier newSoldier = new Soldier(30);
        int initialCount = game.getSoldiers().length;

        game.addSoldier(newSoldier);
        assertEquals(initialCount + 1, game.getSoldiers().length, "New soldier should be added.");
    }
}

