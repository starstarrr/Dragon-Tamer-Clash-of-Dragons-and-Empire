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


    @Test
    public void testSoldierConstructor() {
        Soldier soldier = new Soldier(3, 5, 25);
        assertEquals(3, soldier.getPosX());
        assertEquals(5, soldier.getPosY());
        assertEquals(25, soldier.getPower());
    }

    @Test
    public void testSetPower() {
        Soldier soldier = new Soldier(1, 1, 15);
        soldier.setPower(30);
        assertEquals(30, soldier.getPower());
    }

    @Test
    public void testSetPosition() {
        Soldier soldier = new Soldier(0, 0, 20);
        soldier.setPosition(4, 7);
        assertEquals(4, soldier.getPosX());
        assertEquals(7, soldier.getPosY());
    }

    @Test
    public void testPositionAvoidConflictWithEmpireAndTamer() {
        Set<String> positions = new HashSet<>();
        positions.add("0,9");  
        positions.add("9,0");  
        for (Soldier s : soldiers) {
            String pos = s.getPosX() + "," + s.getPosY();
            assertFalse(positions.contains(pos), "Soldier should not be at (0,9) or (9,0)");
        }
    }



}
