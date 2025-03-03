package persistence;

import model.*;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a reader that reads JSON representation of an object from a file.
 */
public class JsonReader {
    private String source;

    /**
     * Constructs a JsonReader to read from the specified file.
     * Effects: Initializes a JsonReader with a file source.
     * Modifies: this
     */
    public JsonReader(String source) {
        this.source = source;
    }

    /**
     * Reads a DragonTamer from file and returns it.
     * Effects: Loads and returns a DragonTamer object from the file.
     * Modifies: none
     */
    public DragonTamer readDragonTamer() throws IOException {
        return null;
    }

    /**
     * Reads a Dragon from file and returns it.
     * Effects: Loads and returns a Dragon object from the file.
     * Modifies: none
     */
    public Dragon readDragon() throws IOException {
        return null;
    }

    /**
     * Reads a Soldier from file and returns it.
     * Effects: Loads and returns a Soldier object from the file.
     * Modifies: none
     */
    public Soldier readSoldier() throws IOException {
       return null;
    }

    /**
     * Reads an Empire from file and returns it.
     * Effects: Loads and returns an Empire object from the file.
     * Modifies: none
     */
    public Empire readEmpire() throws IOException {
       return null;
    }

    /**
     * Parses a DragonTamer from JSON.
     * Effects: Constructs and returns a DragonTamer object.
     * Modifies: none
     */
    private DragonTamer parseDragonTamer(JSONObject jsonObject) {
        return null;
    }

    /**
     * Parses a Dragon from JSON.
     * Effects: Constructs and returns a Dragon object.
     * Modifies: none
     */
    private Dragon parseDragon(JSONObject jsonObject) {
        return null;
    }

    /**
     * Parses a Soldier from JSON.
     * Effects: Constructs and returns a Soldier object with a fixed power.
     * Modifies: none
     */
    private Soldier parseSoldier(JSONObject jsonObject) {
        Soldier soldier = new Soldier();
        
        return soldier;
    }

    /**
     * Parses an Empire from JSON.
     * Effects: Constructs and returns an Empire object.
     * Modifies: none
     */
    private Empire parseEmpire(JSONObject jsonObject) {
        Empire empire = new Empire();
       
        return empire;
    }

    /**
     * Reads a GameMap from file and returns it.
     * Effects: Loads and returns a GameMap object from the file.
     * Modifies: none
     */
    public GameMap readGameMap() throws IOException {
        return null;
    }

    private GameMap parseGameMap(JSONObject jsonObject) {
        return null;
    }

    /**
     * Parses the tamer object and updates the game map.
     */
    private void parseTamer(JSONObject tamerJson, GameMap gameMap) {
        
    }

    /**
     * Parses the dragons list and updates the game map.
     */
    private void parseDragons(JSONArray dragonsArray, GameMap gameMap) {
       
    }

    /**
     * Parses the soldiers list and updates the game map.
     */
    private void parseSoldiers(JSONArray soldiersArray, GameMap gameMap) {
        
    }

}
