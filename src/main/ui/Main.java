package ui;

import model.Game;
import model.achievements.BeatTutorial;
import model.gameobject.Player;
import model.gameobject.items.Gloves;
import model.gameobject.items.Sword;

public class Main {

    // Press i, m, i to see view/adding to list capabilities
    public static void main(String[] args) {

        Player player = new Player(0, 100);
        player.getItems().add(new Sword(0,0)); // This is code just to demonstrate the ability to view items
        Game game = new Game(player);
        game.getItems().add(new Gloves(0, 100)); // This is code just to demonstrate the ability for user to add items to list of items
        game.getAchievements().add(new BeatTutorial()); // This is code just to demonstrate the ability to view list of achievements
        Controls controls = new Controls(player);
        controls.startGame();
    }
}
