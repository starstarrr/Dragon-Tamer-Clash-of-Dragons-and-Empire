import model.Dragon;
import model.Soldier;
import model.Empire;
import model.DragonTamer;
import model.GameMap;
import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class JsonWriterTest extends JsonTest {

    @Test
    public void testDragonToJson() {
        Dragon dragon = new Dragon("FireDragon", 42);
        JSONObject json = dragon.toJson();
        assertEquals("FireDragon", json.getString("type"));
        assertEquals(42, json.getInt("power"));
        assertTrue(json.has("posX"));
        assertTrue(json.has("posY"));
        assertTrue(json.has("summoned"));
        int x = json.getInt("posX");
        int y = json.getInt("posY");
        assertTrue(x >= 0 && x < 10);
        assertTrue(y >= 0 && y < 10);
        assertFalse(json.getBoolean("summoned"));
    }

    @Test
    public void testSoldierToJson() {
        Soldier soldier = new Soldier(30);
        JSONObject json = soldier.toJson();
        assertEquals(30, json.getInt("power"));
        assertTrue(json.has("posX"));
        assertTrue(json.has("posY"));
    }

    @Test
    public void testEmpireToJson() {
        Empire empire = new Empire();
        JSONObject json = empire.toJson();
        assertTrue(json.has("battlePower"));
        int p = json.getInt("battlePower");
        assertTrue(p >= 50 && p <= 100);
    }

    @Test
    public void testDragonTamerToJson() {
        Dragon d1 = new Dragon("TestDragon1", 10);
        Dragon d2 = new Dragon("TestDragon2", 20);
        DragonTamer tamer = new DragonTamer(List.of(d1, d2));
        tamer.summonDragon(d1);
        JSONObject json = tamer.toJson();
        assertTrue(json.has("posX"));
        assertTrue(json.has("posY"));
        JSONArray collected = json.getJSONArray("collectedDragons");
        assertEquals(1, collected.length());
        JSONObject first = collected.getJSONObject(0);
        assertEquals("TestDragon1", first.getString("type"));
        assertEquals(10, first.getInt("power"));
        assertTrue(first.getBoolean("summoned"));
    }

    @Test
    public void testGameMapToJson() {
        GameMap gm = new GameMap();
        JSONObject json = gm.toJson();
        assertTrue(json.has("gameOver"));
        assertFalse(json.getBoolean("gameOver"));
        assertTrue(json.has("empire"));
        JSONObject empireJson = json.getJSONObject("empire");
        assertTrue(empireJson.has("battlePower"));
        assertTrue(json.has("tamer"));
        JSONObject tamerJson = json.getJSONObject("tamer");
        assertTrue(tamerJson.has("posX"));
        assertTrue(tamerJson.has("posY"));
        assertTrue(tamerJson.has("collectedDragons"));
        assertTrue(json.has("dragons"));
        JSONArray dragonsArray = json.getJSONArray("dragons");
        assertNotNull(dragonsArray);
        assertTrue(json.has("soldiers"));
        JSONArray soldiersArray = json.getJSONArray("soldiers");
        assertNotNull(soldiersArray);
    }
}
