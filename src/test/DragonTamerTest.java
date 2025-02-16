
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.Dragon;
import model.DragonTamer;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

public class DragonTamerTest {
    private DragonTamer tamer;
    private List<Dragon> availableDragons;

    @BeforeEach
    public void setUp() {

        availableDragons = new ArrayList<>();
        for (int i = 0; i < 6; i++) {
            availableDragons.add(new Dragon("Dragon" + (i + 1), 10 + i * 5));
        }
        tamer = new DragonTamer(availableDragons);
    }

    @Test
    public void testInitialPosition() {
        assertEquals(0, tamer.getPosX());
        assertEquals(0, tamer.getPosY());
    }

    @Test
    public void testMoveWithinBoundary() {
        tamer.move(3, 4);
        assertEquals(3, tamer.getPosX());
        assertEquals(4, tamer.getPosY());

        tamer.move(2, 2);
        assertEquals(5, tamer.getPosX());
        assertEquals(6, tamer.getPosY());
    }

    @Test
    public void testMoveOutOfBounds() {
        tamer.move(15, 15);
        assertEquals(0, tamer.getPosX());
        assertEquals(0, tamer.getPosY());

        tamer.move(-1, -1);
        assertEquals(0, tamer.getPosX());
        assertEquals(0, tamer.getPosY());
    }

    @Test
    public void testSummonDragon() {
        Dragon dragon = availableDragons.get(0);
        tamer.summonDragon(dragon);
        assertTrue(dragon.isSummoned());
        assertEquals(1, tamer.getCollectedDragons().size());
    }

    @Test
    public void testCannotSummonSameDragonTwice() {
        Dragon dragon = availableDragons.get(0);
        tamer.summonDragon(dragon);
        tamer.summonDragon(dragon);
        assertEquals(1, tamer.getCollectedDragons().size());
    }

    @Test
    public void testGetTotalPower() {
        Dragon d1 = availableDragons.get(0);
        Dragon d2 = availableDragons.get(1);
        tamer.summonDragon(d1);
        tamer.summonDragon(d2);
        assertEquals(d1.getPower() + d2.getPower(), tamer.getTotalPower());
    }

    @Test
    public void testCollectStrongDragonsEnoughPower() {
        tamer.collectStrongDragons(40);
        assertTrue(tamer.getTotalPower() >= 40);
        assertTrue(tamer.getCollectedDragons().size() > 0);
    }

    @Test
    public void testCollectStrongDragonsNotExceedAvailable() {
        tamer.collectStrongDragons(1000);
        assertEquals(availableDragons.size(), tamer.getCollectedDragons().size());
    }

    @Test
    public void testMoveTo() {
        tamer.moveTo(9, 9);
        assertEquals(9, tamer.getPosX());
        assertEquals(9, tamer.getPosY());
    }

    @Test
    public void testMoveToOutOfBounds() {
        tamer.moveTo(15, 15);
        assertNotEquals(15, tamer.getPosX()); 
        assertNotEquals(15, tamer.getPosY());
    }

}
