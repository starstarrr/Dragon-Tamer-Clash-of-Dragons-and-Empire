
import model.*;
import persistence.JsonReader;
import persistence.JsonWriter;
import java.util.*;

import org.junit.jupiter.api.Test;
import java.io.IOException; 
import static org.junit.jupiter.api.Assertions.*;

public class JsonWriterTest extends JsonTest {

    @Test
    public void testWriterForDragonTamer() {
        try {
            DragonTamer tamer = new DragonTamer();
            tamer.moveTo(3, 4);
            Dragon dragon = new Dragon("Fire Dragon", 50);
            dragon.setPosition(5, 6);
            tamer.summonDragon(dragon);

            JsonWriter writer = new JsonWriter("./data/testWriterForDragonTamer.json");
            writer.open();
            writer.writeTamer(tamer);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterForDragonTamer.json");
            DragonTamer loadedTamer = reader.readDragonTamer();

            assertNotNull(loadedTamer);
            assertEquals(3, loadedTamer.getPosX());
            assertEquals(4, loadedTamer.getPosY());
            assertEquals(1, loadedTamer.getCollectedDragons().size());

            checkDragon("Fire Dragon", 50, 5, 6, false, loadedTamer.getCollectedDragons().get(0));
        } catch (IOException e) {
            fail("Couldn't write or read file");
        }
    }

    @Test
    public void testWriterForDragon() {
        try {
            Dragon dragon = new Dragon("Water Dragon", 40);
            dragon.setPosition(2, 3);

            JsonWriter writer = new JsonWriter("./data/testWriterForDragon.json");
            writer.open();
            writer.writeDragon(dragon);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterForDragon.json");
            Dragon loadedDragon = reader.readDragon();

            assertNotNull(loadedDragon);
            checkDragon("Water Dragon", 40, 2, 3, false, loadedDragon);
        } catch (IOException e) {
            fail("Couldn't write or read file");
        }
    }

    @Test
    public void testWriterForSoldier() {
        try {
            Soldier soldier = new Soldier();
            soldier.setPosition(1, 2);

            JsonWriter writer = new JsonWriter("./data/testWriterForSoldier.json");
            writer.open();
            writer.writeSoldier(soldier);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterForSoldier.json");
            Soldier loadedSoldier = reader.readSoldier();

            assertNotNull(loadedSoldier);
            checkSoldier(1, 2, 20, loadedSoldier);
        } catch (IOException e) {
            fail("Couldn't write or read file");
        }
    }

    @Test
    public void testWriterForEmpire() {
        try {
            Empire empire = new Empire();

            JsonWriter writer = new JsonWriter("./data/testWriterForEmpire.json");
            writer.open();
            writer.writeEmpire(empire);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterForEmpire.json");
            Empire loadedEmpire = reader.readEmpire();

            assertNotNull(loadedEmpire);
            assertEquals(9, loadedEmpire.getPosX());
            assertEquals(9, loadedEmpire.getPosY());
            assertEquals(75, loadedEmpire.getBattlePower());
        } catch (IOException e) {
            fail("Couldn't write or read file");
        }
    }

    @SuppressWarnings("methodlength") 
    @Test
    public void testWriterForGameMap() {

        try {

            DragonTamer tamer = new DragonTamer();
            tamer.moveTo(3, 4);

            Dragon dragon = new Dragon("Fire Dragon", 50);
            dragon.setPosition(5, 6);
            dragon.summon();

            Soldier soldier = new Soldier();
            soldier.setPosition(7, 8);
            soldier.setPower(30);

            List<Dragon> dragons = new ArrayList<>();
            dragons.add(dragon);

            List<Soldier> soldiers = new ArrayList<>();
            soldiers.add(soldier);

            GameMap gameMap = new GameMap();
            gameMap.setGameOver(false);
            gameMap.setDragons(dragons);
            gameMap.setSoldiers(soldiers);

            JsonWriter writer = new JsonWriter("./data/testWriterForGameMap.json");
            writer.open();
            writer.writeGameMap(gameMap);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterForGameMap.json");
            GameMap loadedGameMap = reader.readGameMap();

            assertNotNull(loadedGameMap);
            assertEquals(1, loadedGameMap.getDragons().size());
            assertEquals(1, loadedGameMap.getSoldiers().size());

            checkDragon("Fire Dragon", 50, 5, 6, true, loadedGameMap.getDragons().get(0));

            checkSoldier(7, 8, 20, loadedGameMap.getSoldiers().get(0));

            assertFalse(loadedGameMap.isGameOver());
        } catch (IOException e) {
            fail("Couldn't write or read file");
        }
    }

}
