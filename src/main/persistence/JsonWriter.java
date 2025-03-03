package persistence;

import model.*;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.List;

/**
 * Represents a writer that writes JSON representation of an object to a file.
 */
public class JsonWriter {
    private static final int INDENT_FACTOR = 4;
    private PrintWriter writer;
    private String destination;

    /**
     * Constructs a JsonWriter to write to the specified file.
     * Effects: Initializes a JsonWriter with a file destination.
     * Modifies: this
     */
    public JsonWriter(String destination) {
        this.destination = destination;
    }

    /**
     * Opens the writer; throws FileNotFoundException if the file cannot be opened.
     * Effects: Opens the file for writing.
     * Modifies: this
     */
    public void open() throws FileNotFoundException {
        writer = new PrintWriter(destination);
    }

    /**
     * Writes the JSON representation of a DragonTamer to the file.
     * Effects: Writes a DragonTamer object to the file.
     * Modifies: this
     */
    public void writeTamer(DragonTamer tamer) {
        JSONObject json = dragonTamerToJson(tamer);
        saveToFile(json.toString(INDENT_FACTOR));
    }

    /**
     * Writes the JSON representation of a single Dragon to the file.
     * Effects: Writes a Dragon object to the file.
     * Modifies: this
     */
    public void writeDragon(Dragon dragon) {
        JSONObject json = dragonToJson(dragon);
        saveToFile(json.toString(INDENT_FACTOR));
    }

    /**
     * Writes the JSON representation of a single Soldier to the file.
     * Effects: Writes a Soldier object to the file.
     * Modifies: this
     */
    public void writeSoldier(Soldier soldier) {
        JSONObject json = soldierToJson(soldier);
        saveToFile(json.toString(INDENT_FACTOR));
    }

    /**
     * Writes the JSON representation of an Empire to the file.
     * Effects: Writes an Empire object to the file.
     * Modifies: this
     */
    public void writeEmpire(Empire empire) {
        JSONObject json = empireToJson(empire);
        saveToFile(json.toString(INDENT_FACTOR));
    }

    /**
     * Closes the writer.
     * Effects: Closes the file.
     * Modifies: this
     */
    public void close() {
        writer.close();
    }

    /**
     * Saves JSON string to file.
     * Effects: Writes a JSON string to the file.
     * Modifies: this
     */
    private void saveToFile(String json) {
        writer.print(json);
    }

    /**
     * Converts a Dragon to JSON.
     * Effects: Converts a Dragon object into a JSONObject.
     * Modifies: none
     */
    private JSONObject dragonToJson(Dragon dragon) {
        JSONObject json = new JSONObject();
        json.put("type", dragon.getType());
        json.put("power", dragon.getPower());
        json.put("posX", dragon.getPosX());
        json.put("posY", dragon.getPosY());
        json.put("summoned", dragon.isSummoned());
        return json;
    }

    /**
     * Converts a Soldier to JSON.
     * Effects: Converts a Soldier object into a JSONObject.
     * Modifies: none
     */
    private JSONObject soldierToJson(Soldier soldier) {
        JSONObject json = new JSONObject();
        json.put("power", soldier.getPower());
        json.put("posX", soldier.getPosX());
        json.put("posY", soldier.getPosY());
        return json;
    }

    /**
     * Converts the Empire to JSON.
     * Effects: Converts an Empire object into a JSONObject.
     * Modifies: none
     */
    private JSONObject empireToJson(Empire empire) {
        JSONObject json = new JSONObject();
        json.put("battlePower", empire.getBattlePower());
        json.put("posX", empire.getPosX());
        json.put("posY", empire.getPosY());
        return json;
    }

    /**
     * Writes the JSON representation of the GameMap to the file.
     * Effects: Writes a GameMap object to the file.
     * Modifies: this
     */
    public void writeGameMap(GameMap gameMap) {
        JSONObject json = new JSONObject();
        json.put("tamer", dragonTamerToJson(gameMap.getTamer()));
        json.put("dragons", dragonsToJson(gameMap.getDragons()));
        json.put("soldiers", soldiersToJson(gameMap.getSoldiers()));
        json.put("gameOver", gameMap.isGameOver());
        saveToFile(json.toString(INDENT_FACTOR));
    }

    /**
     * Converts DragonTamer to JSON.
     * Effects: Converts a DragonTamer object into a JSONObject.
     * Modifies: none
     */
    private JSONObject dragonTamerToJson(DragonTamer tamer) {
        JSONObject json = new JSONObject();
        json.put("posX", tamer.getPosX());
        json.put("posY", tamer.getPosY());

        JSONArray collectedDragonsArray = new JSONArray();
        for (Dragon d : tamer.getCollectedDragons()) {
            collectedDragonsArray.put(dragonToJson(d));
        }
        json.put("collectedDragons", collectedDragonsArray);

        return json;
    }

    /**
     * Converts list of dragons to JSON array.
     * Effects: Converts a list of Dragon objects into a JSONArray.
     * Modifies: none
     */
    private JSONArray dragonsToJson(List<Dragon> dragons) {
        JSONArray jsonArray = new JSONArray();
        for (Dragon d : dragons) {
            jsonArray.put(dragonToJson(d));
        }
        return jsonArray;
    }

    /**
     * Converts list of soldiers to JSON array.
     * Effects: Converts a list of Soldier objects into a JSONArray.
     * Modifies: none
     */
    private JSONArray soldiersToJson(List<Soldier> soldiers) {
        JSONArray jsonArray = new JSONArray();
        for (Soldier s : soldiers) {
            jsonArray.put(soldierToJson(s));
        }
        return jsonArray;
    }
}
