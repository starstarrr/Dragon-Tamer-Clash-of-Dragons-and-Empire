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
        
    }

    /**
     * Opens the writer; throws FileNotFoundException if the file cannot be opened.
     * Effects: Opens the file for writing.
     * Modifies: this
     */
    public void open() throws FileNotFoundException {
        
    }

    /**
     * Writes the JSON representation of a DragonTamer to the file.
     * Effects: Writes a DragonTamer object to the file.
     * Modifies: this
     */
    public void writeTamer(DragonTamer tamer) {
        
    }

    /**
     * Writes the JSON representation of a single Dragon to the file.
     * Effects: Writes a Dragon object to the file.
     * Modifies: this
     */
    public void writeDragon(Dragon dragon) {
        
    }

    /**
     * Writes the JSON representation of a single Soldier to the file.
     * Effects: Writes a Soldier object to the file.
     * Modifies: this
     */
    public void writeSoldier(Soldier soldier) {
        
    }

    /**
     * Writes the JSON representation of an Empire to the file.
     * Effects: Writes an Empire object to the file.
     * Modifies: this
     */
    public void writeEmpire(Empire empire) {
     
    }

    /**
     * Closes the writer.
     * Effects: Closes the file.
     * Modifies: this
     */
    public void close() {
        
    }

    /**
     * Saves JSON string to file.
     * Effects: Writes a JSON string to the file.
     * Modifies: this
     */
    private void saveToFile(String json) {
        
    }

    /**
     * Converts a Dragon to JSON.
     * Effects: Converts a Dragon object into a JSONObject.
     * Modifies: none
     */
    private JSONObject dragonToJson(Dragon dragon) {
        JSONObject json = new JSONObject();
       
        return json;
    }

    /**
     * Converts a Soldier to JSON.
     * Effects: Converts a Soldier object into a JSONObject.
     * Modifies: none
     */
    private JSONObject soldierToJson(Soldier soldier) {
        JSONObject json = new JSONObject();
        
        return json;
    }

    /**
     * Converts the Empire to JSON.
     * Effects: Converts an Empire object into a JSONObject.
     * Modifies: none
     */
    private JSONObject empireToJson(Empire empire) {
        JSONObject json = new JSONObject();
        
        return json;
    }

    /**
     * Writes the JSON representation of the GameMap to the file.
     * Effects: Writes a GameMap object to the file.
     * Modifies: this
     */
    public void writeGameMap(GameMap gameMap) {
        JSONObject json = new JSONObject();
      
        saveToFile(json.toString(INDENT_FACTOR));
    }

    /**
     * Converts DragonTamer to JSON.
     * Effects: Converts a DragonTamer object into a JSONObject.
     * Modifies: none
     */
    private JSONObject dragonTamerToJson(DragonTamer tamer) {
        JSONObject json = new JSONObject();
       
        return json;
    }

    /**
     * Converts list of dragons to JSON array.
     * Effects: Converts a list of Dragon objects into a JSONArray.
     * Modifies: none
     */
    private JSONArray dragonsToJson(List<Dragon> dragons) {
        JSONArray jsonArray = new JSONArray();
        
        return jsonArray;
    }

    /**
     * Converts list of soldiers to JSON array.
     * Effects: Converts a list of Soldier objects into a JSONArray.
     * Modifies: none
     */
    private JSONArray soldiersToJson(List<Soldier> soldiers) {
        JSONArray jsonArray = new JSONArray();
        
        return jsonArray;
    }
}
