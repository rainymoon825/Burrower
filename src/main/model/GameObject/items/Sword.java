package model.gameobject.items;

import javax.swing.ImageIcon;

import org.json.JSONObject;

// The sword item, placed at x,y
public class Sword extends Item {
      

    public Sword(int x, int y) {
        name = "Sword";
        posX = x;
        posY = y;
        sizeX = 15;
        sizeY = 40;
        image = new ImageIcon("images/sword.png");
        description = "This sword increases your attack greatly!";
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
