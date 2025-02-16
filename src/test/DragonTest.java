

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.Dragon;
import model.Soldier;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashSet;
import java.util.Set;

public class DragonTest {
    private Dragon dragon;
    private Soldier[] soldiers;

    @BeforeEach
    public void setUp() {
        soldiers = Soldier.generateSoldiers(); 
        Dragon.setSoldierPositions(soldiers);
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
        int x = dragon.getX();
        assertTrue(x >= 0 && x < 10);
    }

    @Test
    public void testGetYWithinBounds() {
        int y = dragon.getY();
        assertTrue(y >= 0 && y < 10);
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

    @Test
    public void testGenerateDragons() {
        Dragon[] dragons = Dragon.generateDragons();
        assertEquals(6, dragons.length); 

        Set<String> positions = new HashSet<>();
        for (Dragon d : dragons) {
            assertNotNull(d.getType());
            assertTrue(d.getPower() >= 10 && d.getPower() <= 50);
            assertTrue(d.getX() >= 0 && d.getX() < 10);
            assertTrue(d.getY() >= 0 && d.getY() < 10);
            String pos = d.getX() + "," + d.getY();
            assertFalse(positions.contains(pos)); 
            positions.add(pos);
        }
    }

    @Test
    public void testDragonDoesNotOverlapWithSoldiers() {
        Dragon[] dragons = Dragon.generateDragons();
        for (Dragon d : dragons) {
            for (Soldier s : soldiers) {
                assertFalse(d.getX() == s.getX() && d.getY() == s.getY()); 
            }
        }
    }
}
