package model;

import java.util.ArrayList; 

public class Player {

    private int posX;
    private int posY;
    private int health;
    private int numBomb;
    private ArrayList<Item> items;
    private ArrayList<Quest> quests;
    private ArrayList<Achievement> achievements;

    public Player(int x, int y) {
        posX = x;
        posY = y;
        health = 10;
        numBomb = 0;
        items = new ArrayList<>();
        quests = new ArrayList<>();
        achievements = new ArrayList<>();
    }

    public int getPosX() {
        return posX;
    }

    public int getPosY() {
        return posY;
    }

    public int getHealth() {
        return health;
    }

    public int getNumBomb() {
        return numBomb;
    }

    public ArrayList<Item> getItems() {
        return items;
    }

    public ArrayList<Quest> getQuests() {
        return quests;
    }

    public ArrayList<Achievement> getAchievements() {
        return achievements;
    }

    public void obtainBombbox(){
        numBomb += 2;
    }

}
