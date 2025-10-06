package model;

import java.util.Random;
import java.util.Set;

public class Room {
    
    public enum Opening { 
        Up,
        Down,
        Left,
        Right 
    }

    private int[][] structure;
    private Set<Opening> opening;
    
    public Room(int[][] structure, Set<Opening> opening) {
        this.structure = structure;
        this.opening = opening;
    }

    public boolean isSufficient(Set<Opening> requiredOpening) {
        return opening.containsAll(requiredOpening);
    }

    public int[][] getStructure() {
        return structure;
    }

    public Set<Opening> getOpening() {
        return opening;
    }
}
