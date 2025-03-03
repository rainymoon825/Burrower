package persistence;

import org.json.JSONObject;

public interface Writable {
    // Referenced: JsonSerializationDemo project

    // EFFECTS: returns this as JSON object
    JSONObject toJson();
}
