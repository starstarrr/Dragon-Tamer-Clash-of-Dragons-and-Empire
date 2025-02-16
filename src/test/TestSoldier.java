import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.Soldier;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashSet;
import java.util.Set;

public class TestSoldier {
    private Soldier[] soldiers;

    @BeforeEach
    public void setUp() {
        soldiers = Soldier.generateSoldiers();
    }

    @Test
    public void testGenerateSoldiersSize() {
        assertTrue(soldiers.length >= 4 && soldiers.length <= 8);
    }

    @Test
    public void testSoldiersHaveValidPower() {
        for (Soldier s : soldiers) {
            assertTrue(s.getPower() >= 10 && s.getPower() <= 50);
        }
    }

    @Test
    public void testSoldiersWithinBounds() {
        for (Soldier s : soldiers) {
            assertTrue(s.getX() >= 0 && s.getX() < 10);
            assertTrue(s.getY() >= 0 && s.getY() < 10);
        }
    }

    @Test
    public void testSoldiersHaveUniquePositions() {
        Set<String> positions = new HashSet<>();
        for (Soldier s : soldiers) {
            String pos = s.getX() + "," + s.getY();
            assertFalse(positions.contains(pos));
            positions.add(pos);
        }
    }
}

