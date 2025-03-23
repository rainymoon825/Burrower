package ui;

import model.Game;
import model.Map;
import model.gameobject.Player;

public class Main {


    public static void main(String[] args) {

        Player player = new Player(200,200);
        Game game = new Game(player);
        Map map = new Map();
        new Spelunker(game, map);
        /* 
        Player player = new Player(0, 100);
        Game game = new Game(player);
        game.addItem(new Sword(0, 100)); // add sword to game
        game.addAchievement(new BeatTutorial()); // add achievement to game
        Controls controls = new Controls(game);
        controls.startGame();
        */ 
    }
}
