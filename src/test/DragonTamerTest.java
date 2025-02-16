import static org.junit.Assert.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import model.Dragon;
import model.DragonTamer;
import model.Soldier;

public class DragonTamerTest {

    DragonTamer tamer;

    @BeforeEach
    public void setUp() {
        tamer = new DragonTamer();
    }

    @Test
    public void testInitialPosition() {
        assertEquals(0, tamer.getX());
        assertEquals(0, tamer.getY());
    }

    @Test
    public void testMoveWithinBoundary() {
        tamer.move(5, 5);
        assertEquals(5, tamer.getX());
        assertEquals(5, tamer.getY());
    }

    @Test
    public void testMoveOutOfBounds() {
        tamer.move(15, 15);
        assertEquals(0, tamer.getX());
        assertEquals(0, tamer.getY());
        tamer.move(5, 5);
        assertEquals(5, tamer.getX());
        assertEquals(5, tamer.getY());

        tamer.move(10, 10);
        assertEquals(5, tamer.getX());
        assertEquals(5, tamer.getY());

    }

    @Test
    public void testSummonDragon() {
        Dragon dragon = new Dragon("Fire", 10); 
        tamer.summonDragon(dragon);
        assertEquals(1, tamer.getCollectedDragons().size());
    }

    @Test
    public void testTotalPower() {
        tamer.summonDragon(new Dragon("Fire", 10));
        tamer.summonDragon(new Dragon("Ice", 20));
        assertEquals(30, tamer.getTotalPower());
    }
}
