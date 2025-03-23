package model;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.gameobject.Player;
import model.gameobject.items.Gloves;
import model.gameobject.items.Sword;

public class TestPlayer {
    

    Player testPlayer;
    Game testGame;
    
    @BeforeEach
    void runBefore() {
        testGame = new Game(testPlayer);
        testPlayer = new Player(0, 50);
    }

    @Test
    void testObtainBombBoxAndThrowBomb() {
        assertEquals(2, testPlayer.getNumBomb());
        testPlayer.obtainBombbox();
        assertEquals(4, testPlayer.getNumBomb());
        testPlayer.throwBomb();
        assertEquals(3, testPlayer.getNumBomb());
        testPlayer.throwBomb();
        assertEquals(2, testPlayer.getNumBomb());
        testPlayer.throwBomb();
        assertEquals(1, testPlayer.getNumBomb());
        testPlayer.throwBomb();
        assertEquals(0, testPlayer.getNumBomb());
        testPlayer.throwBomb();
        assertEquals(0, testPlayer.getNumBomb());
    }

    @Test
    void testContainsItem() {
        assertFalse(testPlayer.containsItem(new Gloves(0,0)));
        assertFalse(testPlayer.containsItem(new Sword(0,00)));

        testPlayer.getItems().add(new Gloves(0,0));
        assertTrue(testPlayer.containsItem(new Gloves(0,0)));

        testPlayer.getItems().add(new Sword(0,0));
        assertTrue(testPlayer.containsItem(new Sword(0,0)));
    }

    @Test
    void testHaveGloves() {
        assertFalse(testPlayer.getIsThrowStraight());
        testPlayer.getItems().add(new Gloves(0,0));
        testPlayer.haveGloves();
        assertTrue(testPlayer.getIsThrowStraight());
    }

    @Test
    void testHaveSword() {
        assertEquals(10, testPlayer.getAttack());
        testPlayer.getItems().add(new Sword(0,0));
        testPlayer.haveSword();
        assertEquals(25, testPlayer.getAttack());
    }

    @Test
    void testJump() {
        assertEquals(50, testPlayer.getPosY());
        testPlayer.jump(5);
        assertEquals(45, testPlayer.getPosY());
        testPlayer.jump(10);
        assertEquals(35, testPlayer.getPosY());
    }

    @Test
    void testRun() {
        assertEquals(0, testPlayer.getPosX());
        testPlayer.run(10);
        assertEquals(10, testPlayer.getPosX());
    }

    @Test
    void testTakeDamage() {
        assertEquals(10, testPlayer.getHealth());
        assertEquals(3, testPlayer.takeDamage(7));
        assertEquals(0,  testPlayer.takeDamage(7));
    }

    @Test
    void testHeal() {
        assertEquals(10, testPlayer.getHealth());
        assertEquals(15, testPlayer.heal(5));
        assertEquals(0, testPlayer.takeDamage(18));
        assertEquals(0, testPlayer.heal(100));
    }

    @Test
    void testItemGetName() {
        testPlayer.getItems().add(new Gloves(0,0));
        testPlayer.getItems().add(new Sword(0,0));
        assertEquals("Gloves", testPlayer.getItems().get(0).getName());
        assertEquals("Sword", testPlayer.getItems().get(1).getName());
    }

    @Test 
    void testObtainItem() {
        assertFalse(testPlayer.containsItem(new Gloves(0,0)));
        assertFalse(testPlayer.obtainItem(new Gloves(0,0)));
        assertFalse(testPlayer.obtainItem(new Sword(-10,0)));
        assertFalse(testPlayer.obtainItem(new Sword(1,-1)));
        assertFalse(testPlayer.obtainItem(new Sword(0,0)));
        assertTrue(testPlayer.obtainItem(new Gloves(0,1)));
    }
}