package model.gameobject;

import javax.swing.ImageIcon;

// Abstract class for all game objects, meaning they exist somewhere in the map thus have x and y positions.
public abstract class GameObject {

    protected int posX;
    protected int posY;
    protected int sizeX;
    protected int sizeY;
    protected ImageIcon image;

    public int getPosX() {
        return posX;
    }

    public int getPosY() {
        return posY;
    }

    public int getSizeX() {
        return sizeX;
    }

    public int getSizeY() {
        return sizeY;
    }

    public ImageIcon getIcon() {
        return image;
    }


}
