

import model.*;
import static org.junit.jupiter.api.Assertions.*;

public class JsonTest {

    protected void checkDragon(String type, int power, int posX, int posY, boolean summoned, Dragon dragon) {
        assertEquals(type, dragon.getType());
        assertEquals(power, dragon.getPower());
        assertEquals(posX, dragon.getPosX());
        assertEquals(posY, dragon.getPosY());
        assertEquals(summoned, dragon.isSummoned());
    }

    protected void checkSoldier(int expectedPosX, int expectedPosY, int expectedPower, Soldier actualSoldier) {
        assertEquals(expectedPosX, actualSoldier.getPosX());
        assertEquals(expectedPosY, actualSoldier.getPosY());
        assertEquals(expectedPower, actualSoldier.getPower());
    }

    protected void checkTamerPosition(int posX, int posY, DragonTamer tamer) {
        assertEquals(posX, tamer.getPosX());
        assertEquals(posY, tamer.getPosY());
    }

    
}
