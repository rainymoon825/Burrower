package model.GameObject.Enemies;

public class Spider extends Enemy{

    public Spider(int x, int y){
        health = 10;
        posX = x;
        posY = y;
    }

    // REQUIRES: strength is either high or low
    // MODIFIES: This
    // EFFECTS: Move up by 5.
    
    public void jump(String strength){
        if (strength == "high"){
            posY -= 10;
        }
        else if (strength == "low"){
            posY -= 5;
        }
    }
}
