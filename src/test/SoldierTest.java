import model.Soldier;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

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
    public void testGenerateSoldiersCount() {
        assertEquals(4, soldiers.length);
    }

    @Test
    public void testSoldiersHaveFixedPower() {
        for (Soldier s : soldiers) {
            assertEquals(20, s.getPower());
        }
    }

    @Test
    public void testSoldiersPositionsUnique() {
        Set<String> positions = new HashSet<>();
        for (Soldier s : soldiers) {
            String pos = s.getPosX() + "," + s.getPosY();
            assertFalse(positions.contains(pos));
            positions.add(pos);
        }
    }
}
