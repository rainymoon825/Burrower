package model.Achievements;

public abstract class Achievement {
    
    protected String name;
    protected boolean isDone = false;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    
}
