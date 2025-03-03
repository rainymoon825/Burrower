package model.achievements;

import org.json.JSONObject;

// A subclass of achivement; this achivement has the name "You beat the tutorial!", and an instance of 
// this class will be added to the list of achivements of the player class, when they complete the tutorial.

public class BeatTutorial extends Achievement {
    
    // EFFECTS: Create beatTutorial achivement with name "You beat the tutorial!"
    public BeatTutorial() {
        setName("You beat the tutorial!");
    }

    @Override
    // EFFECTS: Convert/save as json, and return the jsonObject
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        return json;
    }
}
