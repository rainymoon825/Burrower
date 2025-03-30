package ui;

import model.Game;
import model.gameobject.Player;

// Run this class
public class Main {

    public static void main(String[] args) {

        Player player = new Player(200,200);
        Game game = new Game(player);
        new Spelunker(game);
    }
}
