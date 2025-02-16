package model;

import java.util.ArrayList;

import model.Achievements.Achievement;
import model.GameObject.Player;

public class Game {
    
    private ArrayList<Achievement> achievements;
    private boolean isOver;
    private Player player;
    private int level;

    Game(){
        achievements = new ArrayList<>();
        isOver = false;
        level = 1;
    }

    public ArrayList<Achievement> getAchievements() {
        return achievements;
    }

    public boolean getIsOver(){
        return isOver;
    }

    public int getLevel() {
        return level;
    }
    
    // EFFECTS: ends game
    public void gameOver(){
        if (player.getHealth() <= 0){
            isOver = true;
        }
    }
}
