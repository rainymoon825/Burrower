package model.gameobject;

import javax.swing.ImageIcon;

import org.json.JSONObject;

import model.Game;
import persistence.Writable;

// The player class includes every function relating to the player, which includes:
// helath, number of bombs, attack stat, list of items, whether the palyer has the glove item, 
// player movement, taking damage/healing, and picking up items
public class PlayerObject extends GameObject implements Writable {

    private int jumpCount;
    private Game game;
    private int velocityY;
    private int velocityX;
    private int accelerationY;
    private boolean onGround;

    // REQUIRES: x and y are within bounds of the map
    // EFFECTS: Create player at position (x,y), with 10 health, 
    // zero bombs, no items, and a empty list of achievements

    public PlayerObject(int x, int y) {
        posX = x;
        posY = y;
        jumpCount = 0;
        velocityX = 0;
        velocityY = 0;
        accelerationY = 0;
        onGround = true;
        image = new ImageIcon("images/player.png");
    }

    public void update() {

        if (!onGround) {
            velocityY += accelerationY;
        }

        posX += velocityX;
        posY += velocityY;

        // TODO: Edit after adding blocks
        if (posY >= 100) {
            posY = 100;
            velocityY = 0;
            onGround = true;
        }
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("posX", posX);
        json.put("posY", posY);
        json.put("game", game);
        return json;
    }

    
    // MODIFIES: This
    // EFFECTS: increase y velocity by power
    public void jump(int power) {
        if (onGround) {
            velocityY = -power;
        }
        jumpCount += 1;
    }

    // MODIFIES: This
    // EFFECTS: Move player's x position by moveDistance
    public void run(int dx) {
        posX += dx;
    }

    public void setGame(Game game) {
        this.game = game;
    }

    public Game getGame() {
        return game;
    }

    

    public int getJumpCount() {
        return jumpCount;
    }
}
