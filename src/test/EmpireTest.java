
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.Empire;

import static org.junit.jupiter.api.Assertions.*;

import org.json.JSONObject;

public class EmpireTest {
    private Empire empire;

    @BeforeEach
    public void setUp() {
        empire = new Empire();
    }

    @Test
    public void testBattlePowerWithinRange() {
        int power = empire.getBattlePower();
        assertTrue(power >= 50 && power <= 100);
    }

    @Test
    public void testIsDefeatedWhenTotalDragonPowerIsHigher() {
        int empirePower = empire.getBattlePower();
        int totalDragonPower = empirePower + 10;
        assertTrue(empire.isDefeated(totalDragonPower));
    }

    @Test
    public void testIsNotDefeatedWhenTotalDragonPowerIsEqual() {
        int empirePower = empire.getBattlePower();
        int totalDragonPower = empirePower;
        assertFalse(empire.isDefeated(totalDragonPower));
    }

    @Test
    public void testIsNotDefeatedWhenTotalDragonPowerIsLower() {
        int empirePower = empire.getBattlePower();
        int totalDragonPower = empirePower - 10;
        assertFalse(empire.isDefeated(totalDragonPower));
    }

    @Test
    public void testEmpirePositionIsFixed() {
        assertEquals(9, empire.getPosX());
        assertEquals(9, empire.getPosY());
    }


    @Test
    void testToJson() {
        JSONObject json = empire.toJson();
        assertEquals(75, json.getInt("battlePower")); 
        assertEquals(9, json.getInt("posX")); 
        assertEquals(9, json.getInt("posY"));
    }



}
