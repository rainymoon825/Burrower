package model;

import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONObject;

import model.achievements.Achievement;
import model.achievements.BeatTutorial;
import model.gameobject.Player;
import model.gameobject.items.Item;
import persistence.Writable;

// Everything relating to the game itself, such as achivements, the level stage, whether game is over/completed.
public class Game implements Writable {
    
    private ArrayList<Achievement> achievements;
    private boolean isOver;
    private boolean gameCompleted;
    private Player player;
    private int level;
    private static int lastLevel = 10;
    private boolean isBeatTutorial;
    private BeatTutorial beatTutorial;
    private ArrayList<Item> items;

    public Game(Player player) {
        achievements = new ArrayList<>();
        isOver = false;
        gameCompleted = false;
        level = 1;
        isBeatTutorial = false;
        beatTutorial = new BeatTutorial();
        this.player = player;
        items = new ArrayList<>();
    }
    
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("achievements", new JSONArray(achievements));
        json.put("isOver", isOver);
        json.put("gameCompleted", gameCompleted);
        json.put("level", level);
        json.put("isBeatTutorial", isBeatTutorial);
        json.put("player", player.toJson());
        json.put("items", new JSONArray(items));
        return json;
    }

    public void addAchievement(Achievement achievement) {
        achievements.add(achievement);
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public void setIsOver(Boolean isOver) {
        this.isOver = isOver;
    }

    public void setGameCompleted(Boolean gameCompleted) {
        this.gameCompleted = gameCompleted;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public void setIsBeatTutorial(boolean isBeatTutorial) {
        this.isBeatTutorial = isBeatTutorial;
    }

    public boolean getIsOver() {
        return isOver;
    }

    public boolean getGameCompleted() {
        return gameCompleted;
    }

    public int getLevel() {
        return level;
    }

    public Player getPlayer() {
        return player;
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

    // MODIFIES: This
    // EFFECTS: Return whether if player has item.
    public boolean containsItem(Item subItem) {

        boolean containsItem = false;

        for (Item item: items) {
            if (item.getClass() == subItem.getClass()) {
                containsItem = true;
            }
        }
        return containsItem;
    }
}
