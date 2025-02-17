package model;

import java.util.ArrayList;

import model.achievements.Achievement;
import model.achievements.BeatTutorial;
import model.gameobject.Player;
import model.gameobject.items.Item;

// Everything relating to the game itself, such as achivements, the level stage, whether game is over/completed.
public class Game {
    
    private ArrayList<Achievement> achievements;
    private boolean isOver;
    private boolean gameCompleted;
    private Player player;
    private int level;
    private int lastLevel;
    private boolean isBeatTutorial;
    private BeatTutorial beatTutorial;
    private ArrayList<Item> items;

    public Game(Player player) {
        achievements = new ArrayList<>();
        isOver = false;
        gameCompleted = false;
        level = 1;
        lastLevel = 10;
        isBeatTutorial = false;
        beatTutorial = new BeatTutorial();
        this.player = player;
        items = new ArrayList<>();
    }

    public int getLevel() {
        return level;
    }

    public boolean getIsBeatTutorial() {
        return isBeatTutorial;
    }

    public ArrayList<Achievement> getAchievements() {
        return achievements;
    }

    public ArrayList<Item> getItems() {
        return items;
    }

    // MODIFIES: This
    // EFFECTS: Goes to next level
    public void nextLevel() {
        level++;
    }

    // MODIFIES: This
    // EFFECTS: Ends game if last level is completed.
    public boolean lastLevel() {
        if (level > lastLevel) {
            gameCompleted = true;
        }

        return gameCompleted;
    }

    // MODIFIES: This
    // EFFECTS: if player health is less than or equal to zero, end game. Return whether game is over.
    public boolean isGameOver() {
        if (player.getHealth() == 0) {
            isOver = true;
        }
        return isOver;
    }

    // MODIFIES: This
    // EFFECTS: Beat tutorial
    public void beatTutorial() {
        isBeatTutorial = true;
        achievements.add(beatTutorial);
    }

    // MODIFEIS: This
    // EFFECTS: returns whether the given achievement is completed
    public boolean containsAchievement(Achievement subAchievement) {

        boolean containsAchivement = false;

        for (Achievement achievement: achievements) {
            if (achievement.getClass() == subAchievement.getClass()) {
                containsAchivement = true;
            }
        }
        return containsAchivement;
    }
}
