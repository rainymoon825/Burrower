package model.GameObject;

import java.util.ArrayList;

import model.Items.Gloves;
import model.Items.Item;
import model.Items.Sword;

public class Player extends GameObject {

    private int health;
    private int numBomb;
    private int attack;
    private ArrayList<Item> items;
    private boolean isThrowStraight;

    // REQUIRES: x and y are within bounds of the map
    // EFFECTS: Create player at position (x,y), with 10 health, 
    // zero bombs, no items, and a empty list of achievements

    public Player(int x, int y) {
        posX = x;
        posY = y;
        health = 10;
        numBomb = 0;
        attack = 10;
        items = new ArrayList<>();
        isThrowStraight = false;
    }

    public int getHealth() {
        return health;
    }

    public int getNumBomb() {
        return numBomb;
    }

    public int getAttack(){
        return attack;
    }

    public ArrayList<Item> getItems() {
        return items;
    }

    public boolean getIsThrowStraight(){
        return isThrowStraight;
    }

    // MODIFIES: This
    // EFFECTS: Increase number of bombs by 2
    public void obtainBombbox(){
        numBomb += 2;
    }

    // MODIFIES: This
    // EFFECTS: Return whether if player has item.
    public boolean containsItem(Item subItem){

        boolean containsItem = false;

        for (Item item: items){
            if (item.getClass() == subItem.getClass()){
                containsItem = true;
            }
        }
        return containsItem;
    }

    // MODIFIES: This
    // EFFECTS: If player has gloves, set isThrowStraight to true.
    public void haveGloves(){
        if (containsItem(new Gloves())){
            isThrowStraight = true;
        }
    }

    // MODIFIES: This
    // EFFECTS: Checks if player has sword. If they do, set attack to 25.
    public void haveSword(){
        if (containsItem(new Sword())){
            attack = 25;
        }
    }

    // MODIFIES: This
    // EFFECTS: Decrease number of bombs by 1. If there's no bombs, numBomb does not decrease.
    public void throwBomb(){
        if (numBomb !=0){
            numBomb -= 1;
        }
    }

    // MODIFIES: This
    // EFFECTS: Decrease player's y position by jumpheight
    public void jump(int jumpHeight){
        posY -= jumpHeight;
    }

    // MODIFIES: This
    // EFFECTS: Move player's x position by moveDistance
    public void run(int moveDistance){
        posX += moveDistance;
    }

    // REQUIRES: health > 0
    // MODIFIES: This
    // EFFECTS: Deduct damage from current health; if health goes below zero, set health to zero. Return health after taking damage.
    public int takeDamage(int damage){

        if (health - damage <= 0){
            health = 0;
        }

        else {
            health -= damage;
        }

        return health;
    }

    // REQUIRES: health > 0
    // MODIFIES: This
    // EFFECTS: Add healAmount to current health. Return health after heal.
    public int heal(int healAmount){
        if (health != 0){
            health += healAmount;
        }

        return health;
    }
}
