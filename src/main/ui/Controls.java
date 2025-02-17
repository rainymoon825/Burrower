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

    public Controls(Player player){
        this.player = player;
        this.scan = new Scanner(System.in);
        this.game = new Game(player);
        startGame();
    }

    public void startGame(){

        while(true){
            String input;

            input = scan.nextLine();

            // Move left
            if (input.equals("a")){
                player.run(-5);
                System.out.println("X = " + player.getPosX());
            }
            // Move right
            else if (input.equals("d")){
                player.run(5);
                System.out.println("X = " + player.getPosX());
            }
            // Jump
            else if (input.equals("w")){
                player.jump(5);
                System.out.println("Y = " + player.getPosY());
            }

            // Open inventory
            else if (input.equals("i")){
                System.out.println("Opened inventory, List of items you own:");

                for (Item item : player.getItems()) {
                    System.out.println(item.getName());
                }
            }

            // See list of achivements
            else if (input.equals("o")){
                System.out.println("List of achievements you completed:");

                for (Achievement achievement: game.getAchievements()) {
                    System.out.println(achievement.getName());
                }
            }

            // Throw bomb
            else if (input.equals("j")){
                player.throwBomb();
                System.out.println("Threw bomb!");
            }

            // Excavate
            else if (input.equals("b")){
                System.out.println("You excavated a block");
            }

            // Attack
            else if (input.equals("n")){
                System.out.println("You attacked");
            }

            // Obtain item / pick something up (coming)
            else if (input.equals("m")){

                for (Item item: game.getItems()){
                    if (player.obtainItem(item)){
                        player.obtainItem(item);
                        System.out.println("You obtained items!");
                    }
                }
            }

            // Quit the game
            else if (input.equals("q")){
                System.out.println("Bye!");
                break;
            }

            System.out.println("Player Health = " + player.getHealth());
            
        }
        scan.close();
    }
}
