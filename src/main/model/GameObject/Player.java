package model.gameobject;

import java.util.ArrayList;

import javax.swing.ImageIcon;

import org.json.JSONArray;
import org.json.JSONObject;

import model.Event;
import model.EventLog;
import model.Game;
import model.PickAxe;
import model.gameobject.items.Gloves;
import model.gameobject.items.Item;
import model.gameobject.items.Sword;
import persistence.Writable;

// The player class includes every function relating to the player, which includes:
// helath, number of bombs, attack stat, list of items, whether the palyer has the glove item, 
// player movement, taking damage/healing, and picking up items
public class Player extends GameObject implements Writable {

    private int health;
    private int numBomb;
    private int attack;
    private ArrayList<Item> items;
    private boolean isThrowStraight;
    private PickAxe pickaxe;
    private int jumpCount;
    private Game game;
    // REQUIRES: x and y are within bounds of the map
    // EFFECTS: Create player at position (x,y), with 10 health, 
    // zero bombs, no items, and a empty list of achievements

    public Player(int x, int y) {
        posX = x;
        posY = y;
        health = 10;
        numBomb = 2;
        attack = 10;
        items = new ArrayList<>();
        isThrowStraight = false;
        pickaxe = new PickAxe();
        image = new ImageIcon("images/player.png");
        jumpCount = 0;
    }
    
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("posX", posX);
        json.put("posY", posY);
        json.put("health", health);
        json.put("numBomb", numBomb);
        json.put("attack", attack);
        json.put("items", new JSONArray(items));
        json.put("isThrowStraight", isThrowStraight);
        json.put("game", game);
        return json;
    }

    
    public void addItem(Item item) {
        if (!this.containsItem(item)){
            items.add(item);
            EventLog.getInstance().logEvent(new Event("Added item to player inventory of items: " + item.getName()));
        }
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    public void setHealth(int health) {
        this.health = health;
    }
    
    public void setNumBomb(int numBomb) {
        this.numBomb = numBomb;
    }

    public void setIsThrowStraight(boolean isThrowStraight) {
        this.isThrowStraight = isThrowStraight;
    }

    public int getHealth() {
        return health;
    }

    public int getNumBomb() {
        return numBomb;
    }

    public int getAttack() {
        return attack;
    }

    public void setGame(Game game) {
        this.game = game;
    }

    public Game getGame() {
        return game;
    }

    public ArrayList<Item> getItems() {
        return items;
    }

    public boolean getIsThrowStraight() {
        return isThrowStraight;
    }

    public PickAxe getPickaxe() {
        return pickaxe;
    }

    public int getJumpCount() {
        return jumpCount;
    }

    // MODIFIES: This
    // EFFECTS: Increase number of bombs by 2
    public void obtainBombbox() {
        numBomb += 2;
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

    // MODIFIES: This
    // EFFECTS: If player has gloves, set isThrowStraight to true.
    public void haveGloves() {
        if (containsItem(new Gloves(0, 0))) {
            isThrowStraight = true;
        }
    }

    // MODIFIES: This
    // EFFECTS: Checks if player has sword. If they do, increase attack by 15
    public void haveSword() {
        if (containsItem(new Sword(0, 0))) {
            attack += 15;
        }
    }

    // MODIFIES: This
    // EFFECTS: Decrease number of bombs by 1. If there's no bombs, numBomb does not decrease.
    public void throwBomb() {
        if (numBomb != 0) {
            numBomb -= 1;
        }
    }

    // MODIFIES: This
    // EFFECTS: Decrease player's y position by jumpheight
    public void jump(int jumpHeight) {
        posY -= jumpHeight;
        jumpCount += 1;
    }

    // MODIFIES: This
    // EFFECTS: Move player's x position by moveDistance
    public void run(int moveDistance) {
        posX += moveDistance;
    }

    // REQUIRES: health > 0
    // MODIFIES: This
    // EFFECTS: Deduct damage from current health; if health goes below zero, set health to zero. 
    // Return health after taking damage.
    public int takeDamage(int damage) {

        if (health - damage <= 0) {
            health = 0;
        } else {
            health -= damage;
        }

        return health;
    }

    // REQUIRES: health > 0
    // MODIFIES: This
    // EFFECTS: Add healAmount to current health. Return health after heal.
    public int heal(int healAmount) {
        if (health != 0) {
            health += healAmount;
        }

        return health;
    }

    // MODIFIES: This
    // EFFECTS: Return whether player is able to obtain the item. 
    // Only able to when x,y distance are both less than 100 from item.
    // Adds item to list of player's items
    public boolean obtainItem(Item item) {
        if (Math.abs(posX - item.getPosX()) < 50 && Math.abs(posY - item.getPosY()) < 50 && !containsItem(item)) {

            this.addItem(item);
            return true;
        }
        return false;
    }


    public void enable(Item item) {
        if (this.containsItem(item)) {
            if (item.getName() == "Gloves") {
                haveGloves();
            } else if (item.getName() == "Sword") {
                haveSword();
            }
            EventLog.getInstance().logEvent(new Event("Enabled: " + item.getName()));
        }
    }

    public void disable(Item item) {
        if (this.containsItem(item)) {
            if (item.getName() == "Gloves") {
                isThrowStraight = false;
            } else if (item.getName() == "Sword") {
                attack -= 15;
            }
            EventLog.getInstance().logEvent(new Event("Disabled: " + item.getName()));
        }
    }

    public boolean isEnabled(Item item) {
        if (this.containsItem(item)) {
            if (item.getName() == "Gloves") {
                return isThrowStraight;
            } else if (item.getName() == "Sword") {
                return (attack == 25);
            }
        }
        return false;
    }
}
