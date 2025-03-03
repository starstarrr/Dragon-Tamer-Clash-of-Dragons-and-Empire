import model.Dragon;
import model.Soldier;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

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
        dragon = new Dragon("Fire Dragon", 50);
    }

    @Test
    public void testGetType() {
        assertEquals("Fire Dragon", dragon.getType());
    }

    @Test
    public void testGetPower() {
        assertEquals(50, dragon.getPower());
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
            assertEquals(30, d.getPower());  
            String pos = d.getPosX() + "," + d.getPosY();
            assertFalse(positions.contains(pos)); 
            positions.add(pos);
        }
    }

    
}
