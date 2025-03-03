package model.gameobject.items;

import org.json.JSONObject;

import model.gameobject.GameObject;
import persistence.Writable;

// Abstract class for all items. Every item has a name.
public abstract class Item extends GameObject implements Writable {

    protected String name;

    public String getName() {
        return name;
    }

    @Override
    public abstract JSONObject toJson();
} 