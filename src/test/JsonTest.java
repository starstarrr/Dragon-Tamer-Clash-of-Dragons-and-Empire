
import model.Dragon;
import model.DragonTamer;
import model.Empire;
import model.GameMap;
import model.Soldier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class JsonTest {

    // Checks core fields of a Dragon
    protected void checkDragon(String expectedType,
            int expectedPower,
            int expectedPosX,
            int expectedPosY,
            boolean expectedSummoned,
            Dragon actual) {
        assertEquals(expectedType, actual.getType());
        assertEquals(expectedPower, actual.getPower());
        assertEquals(expectedPosX, actual.getPosX());
        assertEquals(expectedPosY, actual.getPosY());
        if (expectedSummoned) {
            assertTrue(actual.isSummoned());
        } else {

            assertFalse(actual.isSummoned());
        }
    }

    // Checks core fields of a Soldier
    protected void checkSoldier(int expectedPower,
            int expectedPosX,
            int expectedPosY,
            Soldier actual) {
        assertEquals(expectedPower, actual.getPower());
        assertEquals(expectedPosX, actual.getPosX());
        assertEquals(expectedPosY, actual.getPosY());
    }

    // Checks the battle power of an Empire (posX and posY are fixed in the class)
    protected void checkEmpire(int expectedBattlePower, Empire actual) {
        assertEquals(expectedBattlePower, actual.getBattlePower());

        assertEquals(9, actual.getPosX());
        assertEquals(9, actual.getPosY());
    }

    // Checks core fields of a DragonTamer
    protected void checkDragonTamer(int expectedPosX,
            int expectedPosY,
            int expectedCollectedCount,
            DragonTamer actual) {
        assertEquals(expectedPosX, actual.getPosX());
        assertEquals(expectedPosY, actual.getPosY());
        assertEquals(expectedCollectedCount, actual.getCollectedDragons().size());
    }

    // Checks if a GameMap is in a certain state
    protected void checkGameMap(boolean expectedGameOver,
            int expectedDragonCount,
            int expectedSoldierCount,
            GameMap actual) {

        assertEquals(expectedDragonCount, actual.getDragons().size());
        assertEquals(expectedSoldierCount, actual.getSoldiers().size());
        if (expectedGameOver) {
            assertTrue(actual.isGameOver());
        } else {
            assertFalse(actual.isGameOver());
        }
    }
}
