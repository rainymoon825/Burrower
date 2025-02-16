package model.GameObject.Enemies;

import model.GameObject.GameObject;

public abstract class Enemy extends GameObject {
    
    protected int health;

    // MODIFIES: This
    // EFFECTS: Deduct damage from health. If health goes below zero, make health zero. Return health after taking damage.
    public int takeDamage(int damage){
        
        if (health - damage <= 0){
            health = 0;
        }

        else {
            health -= damage;
        }

        return health;
    }

    public int getHealth(){
        return health;
    }
    
}
