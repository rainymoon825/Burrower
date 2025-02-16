package model.GameObject;

import java.util.ArrayList;

import model.Items.Item; 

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

    }

    // MODIFIES: This
    // EFFECTS: Checks if player has glove. If they do, set isThrowStraight to true.
    public void doesHaveGlove(){

    }

    // MODIFIES: This
    // EFFECTS: Checks if player has sword. If they do, set attack to 25.
    public void doesHaveSword(){

    }

    // MODIFIES: This, Bomb
    // EFFECTS: Throw a bomb, whether straight or curved. Decrease number of bomb by 1.
    public void throwBomb(){
    }

    // MODIFIES: This
    // EFFECTS: Decrease player's y position by jumpheight
    public void jump(int jumpHeight){

    }

    // MODIFIES: This
    // EFFECTS: Move player's x position by moveDistance
    public void run(int moveDistance){

    }

}
