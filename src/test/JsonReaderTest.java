
import model.*;
import persistence.JsonReader;
import persistence.JsonWriter;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import static org.junit.jupiter.api.Assertions.*;

public class JsonReaderTest extends JsonTest {

    @Test
    public void testReaderForDragonTamer() {
        try {
            JsonReader reader = new JsonReader("./data/testWriterForDragonTamer.json");
            DragonTamer loadedTamer = reader.readDragonTamer();

            assertNotNull(loadedTamer);
            assertEquals(3, loadedTamer.getPosX());
            assertEquals(4, loadedTamer.getPosY());
            assertEquals(1, loadedTamer.getCollectedDragons().size());

            checkDragon("Fire Dragon", 50, 5, 6, false, loadedTamer.getCollectedDragons().get(0));
        } catch (IOException e) {
            fail("Couldn't read file");
        }
    }

    @Test
    public void testReaderForDragon() {
        try {
            JsonReader reader = new JsonReader("./data/testWriterForDragon.json");
            Dragon loadedDragon = reader.readDragon();

            assertNotNull(loadedDragon);
            checkDragon("Water Dragon", 40, 2, 3, false, loadedDragon);
        } catch (IOException e) {
            fail("Couldn't read file");
        }
    }  

    @Test
    public void testReaderForSoldier() {
        try {
            JsonReader reader = new JsonReader("./data/testWriterForSoldier.json");
            Soldier loadedSoldier = reader.readSoldier();

            assertNotNull(loadedSoldier);
            checkSoldier(1, 2,20, loadedSoldier);
        } catch (IOException e) {
            fail("Couldn't read file");
        }
    }

    @Test
    public void testReaderForEmpire() {
        try {
            JsonReader reader = new JsonReader("./data/testWriterForEmpire.json");
            Empire loadedEmpire = reader.readEmpire();

            assertNotNull(loadedEmpire);
            assertEquals(9, loadedEmpire.getPosX());
            assertEquals(9, loadedEmpire.getPosY());
            assertEquals(75, loadedEmpire.getBattlePower());
        } catch (IOException e) {
            fail("Couldn't read file");
        }
    }

    @Test
    public void testReaderForGameMap() {
        try {
            JsonReader reader = new JsonReader("./data/testWriterForGameMap.json");
            GameMap loadedGameMap = reader.readGameMap();

            assertNotNull(loadedGameMap);
            assertEquals(1, loadedGameMap.getDragons().size());
            assertEquals(1, loadedGameMap.getSoldiers().size());

           
            checkDragon("Fire Dragon", 50, 5, 6, true, loadedGameMap.getDragons().get(0));

            
            checkSoldier(7, 8, 20, loadedGameMap.getSoldiers().get(0));

        
            assertFalse(loadedGameMap.isGameOver());
        } catch (IOException e) {
            fail("Couldn't read file");
        }
    }
}
