package model;

import model.gameobject.Ore;

// A pickaxe that the user can use to remove blocks. Using the pickaxe reduces its durability by one.
// Initially has zero durability, but ores increase its durability. Different types of ore upgrade it by different amounts.
public class PickAxe {

    int durability;

    // EFFECTS: Create a pickaxe with zero durability
    public PickAxe(){
        durability = 0;
    }

    public int getDurability() {
        return durability;
    }
    
    // MODIFIES: This
    // EFFECTS: Reduce durability by 1. If durability is already zero, stay at zero
    public void usePickAxe(){
        if (durability != 0){
            durability--;
        }
    }

    // MODIFIES: this
    // EFFECTS: Increase durability depending on type of ore
    public void obtainOre(Ore ore){
        if (ore.getType() == Ore.Type.Copper){
            durability += 1;
        }
        else if (ore.getType() == Ore.Type.Iron){
            durability += 3;
        }
        else if (ore.getType() == Ore.Type.Steel){
            durability += 5;
        }
    }
    
}
