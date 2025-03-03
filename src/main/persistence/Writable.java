package persistence;

import org.json.JSONObject;

/**
 * Interface for objects that can be converted to JSON.
 * Ensures that implementing classes provide a method to return their JSON representation.
 */
public interface Writable {
    /**
     * Returns this object as a JSON representation.
     * Effects: Converts the object to a JSON format.
     * Modifies: none
     */
    JSONObject toJson();
}
