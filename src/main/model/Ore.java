package model;

public class Ore {
    
    public enum Type {Copper, Iron, Steel};

    private Type type;

    // Constructor that accepts the Type enum
    public Ore(Type type) {
        this.type = type;
    }

    public Type getType() {
        return type;
    }

}
