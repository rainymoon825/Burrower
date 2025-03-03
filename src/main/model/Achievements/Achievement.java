package model.achievements;

import org.json.JSONObject;

import persistence.Writable;

// An abstract class for all achivements. Every achievement has a name.
public abstract class Achievement implements Writable {
    
    protected String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public abstract JSONObject toJson();
}
