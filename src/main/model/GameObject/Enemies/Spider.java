package model.GameObject.Enemies;

public class Spider extends Enemy{

    public Spider(int x, int y){
        health = 10;
        posX = x;
        posY = y;
    }

    // MODIFIES: This
    // EFFECTS: Move up by 5. If spider is too close to top, only jump to ceiling level
    public void jump(){
        if (posY >=5) {
            posY -= 5;
        }
        else {
            posY = 0;
        }
    }
}
