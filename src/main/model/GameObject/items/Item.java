package model.gameobject.items;

import model.gameobject.GameObject;

// Abstract class for all items. Every item has a name.
public abstract class Item extends GameObject {

    protected String name;

    public String getName() {
        return name;
    }
} 