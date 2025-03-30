package model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import org.json.JSONArray;
import org.json.JSONObject;

import model.achievements.Achievement;
import model.achievements.BeatTutorial;
import model.achievements.JumpOnce;
import model.gameobject.Player;
import model.gameobject.items.Item;
import persistence.Writable;

// Everything relating to the game itself, such as achivements, the level stage, whether game is over/completed.
public class Game implements Writable {
    
    private Set<Achievement> achievements;
    private boolean isOver;
    private boolean gameCompleted;
    private Player player;
    private int level;
    private static int lastLevel = 10;
    private boolean isBeatTutorial;
    private BeatTutorial beatTutorial;
    private JumpOnce jumpOnce;
    private ArrayList<Item> items;
    private Map map;
    private int mapX;
    private int mapY;

    public Game(Player player) {
        achievements = new HashSet<>();
        isOver = false;
        gameCompleted = false;
        level = 1;
        isBeatTutorial = false;
        beatTutorial = new BeatTutorial();
        jumpOnce = new JumpOnce();
        this.player = player;
        items = new ArrayList<>();
        map = new Map();
        mapX = map.getMapX();
        mapY = map.getMapX();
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
        json.put("mapX", mapX);
        json.put("mapY", mapY);
        return json;
    }

    public void setMapX(int mapX) {
        this.mapX = mapX;
    }

    public void setMapY(int mapY) {
        this.mapY = mapY;
    }

    public void addAchievement(Achievement achievement) {
        achievements.add(achievement);
        EventLog.getInstance().logEvent(new Event("Added achievement to list of player's achievements: " + achievement.getName()));
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public void removeItem(Item item) {
        items.remove(item);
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

    public Set<Achievement> getAchievements() {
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
    public void isBeatTutorial() {
        if (isBeatTutorial = true && !containsAchievement(beatTutorial)) {
            this.addAchievement(beatTutorial);
        }
    }

    // MODIFIES: This
    // EFFECTS: add jumpOnce achievement to list of achievements
    public void isJumpOnceAchievement() {
        if (player.getJumpCount() >= 1 && !containsAchievement(jumpOnce)) {
            this.addAchievement(jumpOnce);
        }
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

    public void printLog() {
        for (Event event : EventLog.getInstance()) {
            System.out.println(event);
        }
    }
}
