package model.gameobject.items;

import org.json.JSONObject;

// The gloves item, placed at x,y.
public class Gloves extends Item {


    public Gloves(int x, int y) {
        name = "Gloves";
        posX = x;
        posY = y;
    }

    @Override
    // EFFECTS: Convert/save as json, and return the jsonObject
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("posX", posX);
        json.put("posY", posY);
        return json;
    }
}
