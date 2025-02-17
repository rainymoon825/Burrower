package ui;

import model.gameobject.Player;

public class Main {

    public static void main(String[] args) {

        Player player = new Player(0, 100);
        Controls controls = new Controls(player);

        controls.startGame();
    }
}
