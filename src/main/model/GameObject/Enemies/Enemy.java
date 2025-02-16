package model.GameObject.Enemies;

import model.GameObject.GameObject;

public abstract class Enemy extends GameObject {
    
    protected int health;
    protected int posX;
    protected int posY;

    // MODIFIES: This
    // EFFECTS: Deduct damage from health (doesn't matter if damage > health)
    public int takeDamage(int damage){
        health -= damage;

        return health;
    }
    
}
