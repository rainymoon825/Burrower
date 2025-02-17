package model.gameobject;

// Abstract class for all game objects, meaning they exist somewhere in the map thus have x and y positions.
public abstract class GameObject {

    protected int posX;
    protected int posY;

    public int getPosX() {
        return posX;
    }

    public int getPosY() {
        return posY;
    }
}
