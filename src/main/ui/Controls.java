package ui;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

import model.Game;
import model.achievements.Achievement;
import model.gameobject.Player;
import model.gameobject.items.Item;
import persistence.JsonReader;
import persistence.JsonWriter;

public class Controls {
    
    // Referenced: https://www.w3schools.com/java/java_user_input.asp
    // Referenced: JsonSerializationDemo project

    private static final String JSON_STORE = "./data/save.json";
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;
    Scanner scan;
    Game game;
    
    public Controls(Player player) {
        scan = new Scanner(System.in);
        this.game = new Game(player);
        this.jsonWriter = new JsonWriter(JSON_STORE);
        this.jsonReader = new JsonReader(JSON_STORE);
        startGame();
    }

    // EFFECTS: saves the game to file
    private void saveGame() {
        try {
            jsonWriter.open();
            jsonWriter.write(game);
            jsonWriter.close();
            System.out.println("Saved to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads game from file
    private void loadGame() {
        try {
            game = jsonReader.read();
            System.out.println("Loaded from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }

    @SuppressWarnings("methodlength")
    public void startGame() {

        while (true) {
            String input;

            input = scan.next();
            
            if (input.equals("c")){
                loadGame();
            }
            else if (input.equals("a")) {
                // Move left
                game.getPlayer().run(-5);
                System.out.println("X = " + game.getPlayer().getPosX());
            } else if (input.equals("d")) {
                // Move right
                game.getPlayer().run(5);
                System.out.println("X = " + game.getPlayer().getPosX());
            } else if (input.equals("w")) {
                // Jump
                game.getPlayer().jump(5);
                System.out.println("Y = " + game.getPlayer().getPosY());
            } else if (input.equals("i")) {
                // Open inventory
                System.out.println("Opened inventory, List of items you own:");

                for (Item item : game.getPlayer().getItems()) {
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
                game.getPlayer().throwBomb();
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
                    if (game.getPlayer().obtainItem(item)) {
                        System.out.println("You obtained item(s)!");
                    }
                }
            } else if (input.equals("q")) {
                // Quit the game
                System.out.println("Would you like to save your progress?");

                String nextInput = scan.next();

                if (nextInput.equals("y")){
                    saveGame();
                    System.out.println("Exited after saving");
                    break;
                }
                else if (nextInput.equals("n")){
                    System.out.println("Exited without saving");
                    break;
                }
            }
            System.out.println("Player Health = " + game.getPlayer().getHealth()); 
        }
        scan.close();
    }
}
