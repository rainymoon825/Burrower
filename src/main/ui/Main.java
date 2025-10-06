package ui;

import model.Game;
import model.Player;
import model.gameobject.PlayerObject;

// Run this class
public class Main {

    public static void main(String[] args) {

        PlayerObject playerObj = new PlayerObject(200, 200);
        Player player = new Player(playerObj);
        Game game = new Game(player);
        new Burrower(game);
    }
}
