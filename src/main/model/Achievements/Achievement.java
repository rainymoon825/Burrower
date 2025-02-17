package model.achievements;

// An abstract class for all achivements. Every achievement has a name.
public abstract class Achievement {
    
    protected String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    
}
