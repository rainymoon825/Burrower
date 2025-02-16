package model.GameObject;

public class Bomb extends GameObject {
    

    int timeLeft;
    boolean isExploded;

    // EFFECTS: Create a bomb that explodes in 4 seconds.
    public Bomb(){

        timeLeft = 4;
        isExploded = false;
    }

    public int getTimeLeft(){
        return timeLeft;
    }

    public boolean getIsExploded(){
        return isExploded;
    }

    // EFFECTS: explode the bomb
    public void explode(){
        isExploded = true;
    }

}
