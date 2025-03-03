package model;

import static org.junit.jupiter.api.Assertions.assertEquals;


import org.json.JSONObject;

import org.junit.jupiter.api.Test;

import model.gameobject.items.Gloves;
import model.gameobject.items.Sword;

public class TestItem {

    
    @Test
    void testSwordToJson() {
        Sword sword = new Sword(20, 30);
        JSONObject json = sword.toJson();

        assertEquals("Sword", json.getString("name"));
        assertEquals(20, json.getInt("posX"));
        assertEquals(30, json.getInt("posY"));
    }

    @Test
    void testGlovesToJson() {
        Gloves gloves = new Gloves(10, 10);
        JSONObject json = gloves.toJson();

        assertEquals("Gloves", json.getString("name"));
        assertEquals(10, json.getInt("posX"));
        assertEquals(10, json.getInt("posY"));
    }

}
