package persistence;
import org.json.JSONObject;

/**
 * Represents data that can be written as JSON.
 */
public interface Writable {
    // EFFECTS: returns this as JSON object
    JSONObject toJson();

}
