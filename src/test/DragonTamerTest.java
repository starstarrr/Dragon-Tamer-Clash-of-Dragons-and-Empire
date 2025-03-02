import model.Dragon;
import model.DragonTamer;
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
    public void testCollectStrongDragons() {
        tamer.collectStrongDragons(40);
        assertTrue(tamer.getTotalPower() >= 40);
    }
}
