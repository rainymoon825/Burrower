package model;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.GameObject.Player;
import model.Items.Gloves;
import model.Items.Sword;



public class TestPlayer {
    

    Player testPlayer;

    @BeforeEach
    void runBefore() {
       testPlayer = new Player(0, 7);
    }

    @Test
    void testObtainBombBoxAndThrowBomb(){
        assertEquals(0, testPlayer.getNumBomb());
        testPlayer.obtainBombbox();
        assertEquals(2, testPlayer.getNumBomb());
        testPlayer.throwBomb();
        assertEquals(1, testPlayer.getNumBomb());
        testPlayer.throwBomb();
        assertEquals(0, testPlayer.getNumBomb());
        testPlayer.throwBomb();
        assertEquals(0, testPlayer.getNumBomb());
    }

    @Test
    void testDoesHaveGloves(){
        assertFalse(testPlayer.getIsThrowStraight());
        testPlayer.getItems().add(new Gloves());
        testPlayer.doesHaveGloves();
        assertTrue(testPlayer.getIsThrowStraight());
    }

    @Test
    void testDoesHaveSword(){
        assertEquals(5, testPlayer.getAttack());
        testPlayer.getItems().add(new Sword());
        testPlayer.doesHaveSword();
        assertEquals(25, testPlayer.getAttack());
    }

    @Test
    void testJump(){
        assertEquals(7, testPlayer.getPosY());
        testPlayer.jump(5);
        assertEquals(2, testPlayer.getPosY());
        testPlayer.jump(10);
        assertEquals(-8, testPlayer.getPosY());
    }

    @Test
    void testRun(){
        assertEquals(0, testPlayer.getPosX());
        testPlayer.run(10);
        assertEquals(10, testPlayer.getPosX());
    }

    @Test
    void testTakeDamage(){
        assertEquals(10, testPlayer.getHealth());
        testPlayer.takeDamage(7);
        assertEquals(3, testPlayer.getHealth());
        testPlayer.takeDamage(7);
        assertEquals(0, testPlayer.getHealth());
    }

    @Test
    void testHeal(){
        assertEquals(10, testPlayer.getHealth());
        testPlayer.heal(5);
        assertEquals(15, testPlayer.getHealth());
        testPlayer.takeDamage(18);
        assertEquals(0, testPlayer.getHealth());
        testPlayer.heal(100);
        assertEquals(0, testPlayer.getHealth());
    }
}