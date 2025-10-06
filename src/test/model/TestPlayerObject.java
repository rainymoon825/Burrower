package model;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.gameobject.PlayerObject;
import model.gameobject.items.Gloves;
import model.gameobject.items.Sword;

public class TestPlayerObject {
    

    Player testPlayer;
    PlayerObject testPlayerObject;
    Game testGame;
    
    @BeforeEach
    void runBefore() {
        testPlayerObject = new PlayerObject(0, 50);
        testPlayer = new Player(testPlayerObject);
        testGame = new Game(testPlayer);
    }
    

    @Test
    void testJump() {
        assertEquals(50, testPlayerObject.getPosY());
        testPlayerObject.jump(5);
        assertEquals(45, testPlayerObject.getPosY());
        testPlayerObject.jump(10);
        assertEquals(35, testPlayerObject.getPosY());
    }

    @Test
    void testRun() {
        assertEquals(0, testPlayerObject.getPosX());
        testPlayerObject.run(10);
        assertEquals(10, testPlayerObject.getPosX());
    }
}