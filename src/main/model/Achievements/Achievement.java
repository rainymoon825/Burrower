package model.Achievements;

public abstract class Achievement {
    
    protected String name;
    protected boolean isDone = false;

    protected String getName() {
        return name;
    }

    protected boolean getIsDone(){
        return isDone;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setIsDone(Boolean isDone){
        this.isDone = isDone;
    }

    
}
