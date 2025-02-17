package model.gameobject.enemies;

import model.gameobject.GameObject;

// An abstract class for all enemies. All enemies have a certain health, and take damage.
//
// For an enemy with health 10,
// takeDamage(5) -> reduces health to 5
// takeDamage(3) -> reduces health to 2
// takeDamage(5) -> reduces health to 0
public abstract class Enemy extends GameObject {
    
    protected int health;

    // MODIFIES: This
    // EFFECTS: Deduct dmg from health. If health goes below zero, make health zero. Return health after taking damage.
    public int takeDamage(int damage) {
        
        if (health - damage <= 0) {
            health = 0;
        } else {
            health -= damage;
        }

        return health;
    }

    public int getHealth() {
        return health;
    }
    
}
