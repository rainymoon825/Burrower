package model.gameobject.enemies;

// A spider enemy class. A spider has low health and is able to jump, high or low.
// 
// For Spider(0,0),
// jump("high") -> posY = -10
// jump ("low") -> posY = -15
public class Spider extends Enemy {

    public Spider(int x, int y) {
        health = 3;
        posX = x;
        posY = y;
    }

    // REQUIRES: strength is either high or low
    // MODIFIES: This
    // EFFECTS: Move up by 5.

    public void jump(String strength) {
        if (strength.equals("high")) {
            posY -= 10;
        }
        else if (strength.equals("low")) {
            posY -= 5;
        }
    }
}
