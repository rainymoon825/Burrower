package model;

// The map. In every stage, the size of the map is randomized. Both the horizontal/vertical map size are randomized within three values.
public class Map {
    
    int mapX;
    int mapY;

    // EFFECTS: Create a new map with random map size
    public Map(){
        mapX = randomizeMapSizeX();
        mapY = randomizeMapSizeY();
    }

    public int getMapX() {
        return mapX;
    }

    public int getMapY() {
        return mapY;
    }

    // EFFECTS: generate one of three horizontal map lengths
    public int randomizeMapSizeX(){
        int rn = (int) (Math.random() * 3);
        
        if (rn == 0){
            return 80;
        }

        else if (rn == 1){
            return 100;
        }

        else {
            return 120;
        }
    }

    // EFFECTS: generate one of three vertical map lengths
    // Reference: https://www.w3schools.com/java/java_howto_random_number.asp
    public int randomizeMapSizeY(){
        int rn = (int) (Math.random() * 3);
        
        if (rn == 0){
            return 50;
        }

        else if (rn == 1){
            return 70;
        }

        else {
            return 90;
        }
    }
}
