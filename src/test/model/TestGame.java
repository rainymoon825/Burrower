package model;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.Achievements.BeatTutorial;
import model.GameObject.Player;


public class TestGame {
    
    Game testGame;
    Player testPlayer;
    BeatTutorial testBeatTutorial;

    @BeforeEach
    void runBefore() {
        testPlayer = new Player(0, 0);
        testGame = new Game(testPlayer);
        testBeatTutorial = new BeatTutorial();
    }

    @Test
    void testLastLevel(){
        assertFalse(testGame.lastLevel());

        for (int i = 0; i < 9; i++) {
            testGame.nextLevel();
        }

        assertEquals (10, testGame.getLevel());
        assertFalse(testGame.lastLevel());
        testGame.nextLevel();
        assertTrue(testGame.lastLevel());
    }

    @Test
    void testGameOverZero() {
        assertFalse(testGame.isGameOver());
        testPlayer.takeDamage(9);
        assertFalse(testGame.isGameOver());
        testPlayer.takeDamage(1);
        assertTrue(testGame.isGameOver());
    }

    @Test
    void testBeatTutorial(){
        assertEquals("You beat the tutorial!", testBeatTutorial.getName());
        assertFalse(testGame.getIsBeatTutorial());
        testGame.beatTutorial();
        assertTrue(testGame.getIsBeatTutorial());
        assertTrue(testGame.containsAchievement(testBeatTutorial));

    }






}
