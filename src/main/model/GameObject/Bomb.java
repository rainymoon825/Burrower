package model.GameObject;

import java.util.Timer;
import java.util.TimerTask;

public class Bomb extends GameObject {
    
    private boolean isExploded;
    private Timer timer;
    private TimerTask timerTask;

    // EFFECTS: Create a bomb that explodes in 4 seconds.
    // Reference: https://www.baeldung.com/java-timer-and-timertask
    public Bomb(){
        isExploded = false;
        timer = new Timer();
    }

    
    public boolean getIsExploded(){
        return isExploded;
    }

    // MODIFIES: This
    // EFFECTS: start 4s countdown
    public void startTimer(){
        timerTask = new TimerTask(){
            
            public void run(){
                explode();
            }
        };

        timer.schedule(timerTask, 4000);
    }

    // MODIFIES: This
    // EFFECTS: explode the bomb
    public void explode(){
        isExploded = true;
    }

}
