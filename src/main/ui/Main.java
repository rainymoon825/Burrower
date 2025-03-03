package ui;

import model.Game;
import model.achievements.BeatTutorial;
import model.gameobject.Player;
import model.gameobject.items.Sword;

public class Main {

    public static void main(String[] args) {

        Player player = new Player(0, 100);
        Game game = new Game(player);
        game.addItem(new Sword(0, 100)); // add sword to game
        game.addAchievement(new BeatTutorial()); // add achievement to game
        Controls controls = new Controls(player);
        controls.startGame();
    }
}
