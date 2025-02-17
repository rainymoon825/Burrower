package model.gameobject;

// An ore of three types: copper, iron, and steel.
public class Ore extends GameObject {
    
    public enum Type { 
        Copper, 
        Iron, 
        Steel 
    }

    private Type type;

    // REQUIRES: type is one of copper, iron, steel
    // EFFECTS: creates an ore of the specified type
    public Ore(Type type) {
        this.type = type;
    }

    public Type getType() {
        return type;
    }

}
