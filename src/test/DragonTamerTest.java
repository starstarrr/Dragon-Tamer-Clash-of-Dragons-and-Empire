import model.Dragon;
import model.DragonTamer;

import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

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
    }

    @Test
    public void testMoveOutOfBoundary() {
        tamer.move(15, 15);
        assertTrue(tamer.getPosX() < 10);
        assertTrue(tamer.getPosY() < 10);
    }

    @Test
    public void testMoveToValidPosition() {
        tamer.moveTo(5, 5);
        assertEquals(5, tamer.getPosX());
        assertEquals(5, tamer.getPosY());
    }

    @Test
    public void testMoveToInvalidPosition() {
        tamer.moveTo(12, 12);
        assertTrue(tamer.getPosX() < 10);
        assertTrue(tamer.getPosY() < 10);
    }

    @Test
    public void testSetAvailableDragons() {
        List<Dragon> newDragons = new ArrayList<>();
        newDragons.add(new Dragon("Fire Dragon", 50));
        tamer.setAvailableDragons(newDragons);

    }

    @Test
    public void testSummonDragon() {
        Dragon dragon = availableDragons.get(0);
        tamer.summonDragon(dragon);
        assertFalse(dragon.isSummoned());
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
    public void testCollectStrongDragons() {
        tamer.collectStrongDragons(40);
        assertTrue(tamer.getTotalPower() >= 40);
    }

    @Test
    public void testToJson() {
        tamer.summonDragon(availableDragons.get(0));
        JSONObject json = tamer.toJson();
        assertEquals(0, json.getInt("posX"));
        assertEquals(0, json.getInt("posY"));
        assertTrue(json.getJSONArray("collectedDragons").length() > 0);
    }

}
