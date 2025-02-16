
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.Dragon;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashSet;
import java.util.Set;

public class TestDragon {
    private Dragon dragon;

    @BeforeEach
    public void setUp() {
        dragon = new Dragon("Fire", 50);
    }

    @Test
    public void testGetType() {
        assertEquals("Fire", dragon.getType());
    }

    @Test
    public void testGetPower() {
        assertEquals(50, dragon.getPower());
    }

    @Test
    public void testGetXWithinBounds() {
        assertTrue(dragon.getX() >= 0 && dragon.getX() < 10);
    }

    @Test
    public void testGetYWithinBounds() {
        assertTrue(dragon.getY() >= 0 && dragon.getY() < 10);
    }

    @Test
    public void testUniquePositions() {
        Set<String> positions = new HashSet<>();
        for (int i = 0; i < 100; i++) {
            Dragon tempDragon = new Dragon("Water", 30);
            String pos = tempDragon.getX() + "," + tempDragon.getY();
            positions.add(pos);
        }
        assertTrue(positions.size() > 1);
    }

    @Test
    public void testIsInitiallyNotSummoned() {
        assertFalse(dragon.isSummoned());
    }

    @Test
    public void testSummon() {
        dragon.summon();
        assertTrue(dragon.isSummoned());
    }
}
