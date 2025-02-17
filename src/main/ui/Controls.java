package ui;

import java.util.Scanner;

import model.Game;
import model.achievements.Achievement;
import model.gameobject.Player;
import model.gameobject.items.Item;


public class Controls {
    
    // https://www.w3schools.com/java/java_user_input.asp

    Scanner scan;
    Game game;
    Player player;

    public Controls(Player player) {
        this.player = player;
        this.scan = new Scanner(System.in);
        this.game = new Game(player);
        startGame();
    }

    @SuppressWarnings("methodlength")
    public void startGame() {

        while (true) {
            String input;

            input = scan.nextLine();
            
            if (input.equals("a")) {
                // Move left
                player.run(-5);
                System.out.println("X = " + player.getPosX());
            } else if (input.equals("d")) {
                // Move right
                player.run(5);
                System.out.println("X = " + player.getPosX());
            } else if (input.equals("w")) {
                // Jump
                player.jump(5);
                System.out.println("Y = " + player.getPosY());
            } else if (input.equals("i")) {
                // Open inventory
                System.out.println("Opened inventory, List of items you own:");

                for (Item item : player.getItems()) {
                    System.out.println(item.getName());
                }
            } else if (input.equals("o")) {
                // See list of achivements
                System.out.println("List of achievements you completed:");

                for (Achievement achievement: game.getAchievements()) {
                    System.out.println(achievement.getName());
                }
            } else if (input.equals("j")) {
                // Throw bomb
                player.throwBomb();
                System.out.println("Threw bomb!");
            } else if (input.equals("b")) {
                // Excavate
                System.out.println("You excavated a block");
            } else if (input.equals("n")) {
                // Attack
                System.out.println("You attacked");
            } else if (input.equals("m")) {
                // Obtain item / pick something up (coming)
                for (Item item: game.getItems()) {
                    if (player.obtainItem(item)) {
                        player.obtainItem(item);
                        System.out.println("You obtained items!");
                    }
                }
            } else if (input.equals("q")) {
                // Quit the game
                System.out.println("Bye!");
                break;
            }
            System.out.println("Player Health = " + player.getHealth()); 
        }
        scan.close();
    }
}
