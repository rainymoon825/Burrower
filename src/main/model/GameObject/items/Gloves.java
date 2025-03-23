package model.gameobject.items;

import javax.swing.ImageIcon;

import org.json.JSONObject;

// The gloves item, placed at x,y.
public class Gloves extends Item {
    
    public Gloves(int x, int y) {
        name = "Gloves";
        posX = x;
        posY = y;
        sizeX = 30;
        sizeY = 20;
        image = new ImageIcon("images/gloves.png");
        description = "This glove allows you to throw bombs straight!";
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
