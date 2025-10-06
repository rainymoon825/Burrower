package model;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.achievements.BeatTutorial;
import model.gameobject.PlayerObject;
import model.gameobject.items.Gloves;
import model.gameobject.items.Sword;


public class TestGame {
    
    Game testGame;
    PlayerObject testPlayerObject;
    Player testPlayer;
    BeatTutorial testBeatTutorial;
    Sword testSword;
    Gloves testGloves;

    @BeforeEach
    void runBefore() {
        testPlayerObject = new PlayerObject(0, 0);
        testPlayer = new Player(testPlayerObject);
        testGame = new Game(testPlayer);
        testBeatTutorial = new BeatTutorial();
    }

    @Test
    void testGetAchievements() {
        assertEquals(0, testGame.getAchievements().size());
        testGame.setIsBeatTutorial(true);
        testGame.isBeatTutorial();
        assertEquals(1, testGame.getAchievements().size());
        assertTrue(testGame.containsAchievement(testBeatTutorial));
    }

    @Test
    void testGetItems() {

        testGloves = new Gloves(0, 0);
        testSword = new Sword(0, 0);

        assertEquals(0, testGame.getItems().size());
        testGame.getItems().add(new Gloves(1, 1));
        testGame.getItems().add(new Sword(2, 3));
        assertEquals(2, testGame.getItems().size());
        assertEquals(testGloves.getClass(), testGame.getItems().get(0).getClass());
        assertEquals(testSword.getClass(), testGame.getItems().get(1).getClass());
    }

    @Test
    void testLastLevel() {
        assertFalse(testGame.lastLevel());

        for (int i = 0; i < 9; i++) {
            testGame.nextLevel();
        }

        assertEquals(10, testGame.getLevel());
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
    void testBeatTutorial() {
        assertEquals("You beat the tutorial!", testBeatTutorial.getName());
        assertFalse(testGame.getIsBeatTutorial());
        testGame.setIsBeatTutorial(true);
        testGame.isBeatTutorial();
        assertTrue(testGame.getIsBeatTutorial());
        assertTrue(testGame.containsAchievement(testBeatTutorial));

    }

}
