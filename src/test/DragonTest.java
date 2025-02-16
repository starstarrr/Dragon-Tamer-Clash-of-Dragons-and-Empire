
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
        int x = dragon.getPosX();
        assertTrue(x >= 0 && x < 10);
    }

    @Test
    public void testGetYWithinBounds() {
        int y = dragon.getPosY();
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
            assertTrue(d.getPosX() >= 0 && d.getPosX() < 10);
            assertTrue(d.getPosY() >= 0 && d.getPosY() < 10);
            String pos = d.getPosX() + "," + d.getPosY();
            assertFalse(positions.contains(pos));
            positions.add(pos);
        }
    }

    @Test
    public void testDragonDoesNotOverlapWithSoldiers() {
        Dragon[] dragons = Dragon.generateDragons();
        Set<String> soldierPositions = new HashSet<>();

        for (Soldier s : soldiers) {
            soldierPositions.add(s.getPosX() + "," + s.getPosY());
        }

        for (Dragon d : dragons) {
            String pos = d.getPosX() + "," + d.getPosY();
            assertFalse(soldierPositions.contains(pos));
        }
    }


}
