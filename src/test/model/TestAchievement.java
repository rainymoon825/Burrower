package model;

import static org.junit.jupiter.api.Assertions.assertEquals;


import org.json.JSONObject;

import org.junit.jupiter.api.Test;

import model.achievements.BeatTutorial;

public class TestAchievement {

    
    @Test
    void testSwordToJson() {
        BeatTutorial beatTutorial = new BeatTutorial();
        JSONObject json = beatTutorial.toJson();

        assertEquals("You beat the tutorial!", json.getString("name"));
    }

}
