package model.gameobject.items;

import org.json.JSONObject;

import model.gameobject.GameObject;
import persistence.Writable;

// Abstract class for all items. Every item has a name.
public abstract class Item extends GameObject implements Writable {

    protected String name;
    protected String description;
    
    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public abstract JSONObject toJson();
} 