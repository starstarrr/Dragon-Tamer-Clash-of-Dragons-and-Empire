import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.Dragon;
import model.Soldier;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashSet;
import java.util.Set;

public class SoldierTest {
    private Soldier[] soldiers;

    @BeforeEach
    public void setUp() {
        soldiers = Soldier.generateSoldiers();
    }

    @Test
    public void testGenerateSoldiersSize() {
        assertTrue(soldiers.length >= 3 && soldiers.length <= 5);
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
            assertTrue(s.getPosX() >= 0 && s.getPosX() < 10);
            assertTrue(s.getPosY() >= 0 && s.getPosY() < 10);
        }
    }

    @Test
    public void testSoldiersDoNotOverlapWithDragons() {
        Soldier[] soldiers = Soldier.generateSoldiers();
        Set<String> soldierPositions = new HashSet<>();

        for (Soldier s : soldiers) {
            soldierPositions.add(s.getPosX() + "," + s.getPosY());
        }

        Dragon.setSoldierPositions(soldiers); 
        Dragon[] dragons = Dragon.generateDragons();

        for (Dragon d : dragons) {
            String pos = d.getPosX() + "," + d.getPosY();
            assertFalse(soldierPositions.contains(pos));
        }
    }

}
