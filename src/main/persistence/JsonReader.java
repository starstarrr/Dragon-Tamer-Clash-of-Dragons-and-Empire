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
        String jsonData = new String(Files.readAllBytes(Paths.get(source)));
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseDragonTamer(jsonObject);
    }

    /**
     * Reads a Dragon from file and returns it.
     * Effects: Loads and returns a Dragon object from the file.
     * Modifies: none
     */
    public Dragon readDragon() throws IOException {
        String jsonData = new String(Files.readAllBytes(Paths.get(source)));
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseDragon(jsonObject);
    }

    /**
     * Reads a Soldier from file and returns it.
     * Effects: Loads and returns a Soldier object from the file.
     * Modifies: none
     */
    public Soldier readSoldier() throws IOException {
        String jsonData = new String(Files.readAllBytes(Paths.get(source)));
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseSoldier(jsonObject);
    }

    /**
     * Reads an Empire from file and returns it.
     * Effects: Loads and returns an Empire object from the file.
     * Modifies: none
     */
    public Empire readEmpire() throws IOException {
        String jsonData = new String(Files.readAllBytes(Paths.get(source)));
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseEmpire(jsonObject);
    }

    /**
     * Parses a DragonTamer from JSON.
     * Effects: Constructs and returns a DragonTamer object.
     * Modifies: none
     */
    private DragonTamer parseDragonTamer(JSONObject jsonObject) {
        DragonTamer tamer = new DragonTamer();
        tamer.setPosition(jsonObject.getInt("posX"), jsonObject.getInt("posY"));

        JSONArray collectedDragonsArray = jsonObject.getJSONArray("collectedDragons");
        List<Dragon> collectedDragons = new ArrayList<>();
        for (Object obj : collectedDragonsArray) {
            JSONObject dragonJson = (JSONObject) obj;
            Dragon dragon = parseDragon(dragonJson);
            collectedDragons.add(dragon);
        }
        tamer.setCollectedDragons(collectedDragons);

        return tamer;
    }

    /**
     * Parses a Dragon from JSON.
     * Effects: Constructs and returns a Dragon object.
     * Modifies: none
     */
    private Dragon parseDragon(JSONObject jsonObject) {
        String type = jsonObject.getString("type");
        int power = jsonObject.getInt("power");
        int posX = jsonObject.getInt("posX");
        int posY = jsonObject.getInt("posY");
        boolean summoned = jsonObject.getBoolean("summoned");

        Dragon dragon = new Dragon(type, power);
        dragon.setPosition(posX, posY);
        if (summoned) {
            dragon.summon();
        }
        return dragon;
    }

    /**
     * Parses a Soldier from JSON.
     * Effects: Constructs and returns a Soldier object with a fixed power.
     * Modifies: none
     */
    private Soldier parseSoldier(JSONObject jsonObject) {
        Soldier soldier = new Soldier();
        soldier.setPosition(jsonObject.getInt("posX"), jsonObject.getInt("posY"));
        soldier.setPower(20);
        return soldier;
    }

    /**
     * Parses an Empire from JSON.
     * Effects: Constructs and returns an Empire object.
     * Modifies: none
     */
    private Empire parseEmpire(JSONObject jsonObject) {
        Empire empire = new Empire();
        empire.setBattlePower(jsonObject.getInt("battlePower"));
        return empire;
    }

    /**
     * Reads a GameMap from file and returns it.
     * Effects: Loads and returns a GameMap object from the file.
     * Modifies: none
     */
    public GameMap readGameMap() throws IOException {
        String jsonData = new String(Files.readAllBytes(Paths.get(source)));
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseGameMap(jsonObject);
    }

    private GameMap parseGameMap(JSONObject jsonObject) {
        GameMap gameMap = new GameMap();

        parseTamer(jsonObject.getJSONObject("tamer"), gameMap);
        parseDragons(jsonObject.getJSONArray("dragons"), gameMap);
        parseSoldiers(jsonObject.getJSONArray("soldiers"), gameMap);

        gameMap.setGameOver(jsonObject.getBoolean("gameOver"));

        return gameMap;
    }

    /**
     * Parses the tamer object and updates the game map.
     */
    private void parseTamer(JSONObject tamerJson, GameMap gameMap) {
        gameMap.getTamer().moveTo(tamerJson.getInt("posX"), tamerJson.getInt("posY"));

        JSONArray collectedDragonsArray = tamerJson.getJSONArray("collectedDragons");
        for (Object obj : collectedDragonsArray) {
            JSONObject dragonJson = (JSONObject) obj;
            Dragon dragon = parseDragon(dragonJson);
            gameMap.getTamer().summonDragon(dragon);
        }
    }

    /**
     * Parses the dragons list and updates the game map.
     */
    private void parseDragons(JSONArray dragonsArray, GameMap gameMap) {
        List<Dragon> dragons = new ArrayList<>();
        for (Object obj : dragonsArray) {
            JSONObject dragonJson = (JSONObject) obj;
            dragons.add(parseDragon(dragonJson));
        }
        gameMap.setDragons(dragons);
    }

    /**
     * Parses the soldiers list and updates the game map.
     */
    private void parseSoldiers(JSONArray soldiersArray, GameMap gameMap) {
        List<Soldier> soldiers = new ArrayList<>();
        for (Object obj : soldiersArray) {
            JSONObject soldierJson = (JSONObject) obj;
            soldiers.add(parseSoldier(soldierJson));
        }
        gameMap.setSoldiers(soldiers);
    }

}
